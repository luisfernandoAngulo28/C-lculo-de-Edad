package com.example.clculodeedad

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.clculodeedad.databinding.ActivitySecondBinding
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private var birthDateString: String = ""
    private var ageText: String = ""
    private var daysLived: Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener la fecha de nacimiento del Intent
        birthDateString = intent.getStringExtra("BIRTH_DATE") ?: ""
        
        // Mostrar la fecha de nacimiento
        binding.tvBirthDate.text = birthDateString

        // Calcular y mostrar la edad
        if (birthDateString.isNotEmpty()) {
            calculateAge(birthDateString)
        }

        // Configurar botón de volver
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        // Configurar botón de compartir
        binding.btnShare.setOnClickListener {
            shareResult()
        }
    }

    private fun calculateAge(birthDateString: String) {
        try {
            // Parsear la fecha de nacimiento
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val birthDate = LocalDate.parse(birthDateString, formatter)
            
            // Obtener la fecha actual
            val currentDate = LocalDate.now()
            
            // Calcular el período entre la fecha de nacimiento y la fecha actual
            val period = Period.between(birthDate, currentDate)
            
            // Obtener años, meses y días
            val years = period.years
            val months = period.months
            val days = period.days
            
            // Mostrar el resultado
            ageText = getString(R.string.age_format, years, months, days)
            binding.tvAge.text = ageText
            
            // Calcular día de la semana de nacimiento
            val dayOfWeek = getDayOfWeekInSpanish(birthDate.dayOfWeek)
            binding.tvBornDay.text = dayOfWeek
            
            // Calcular días totales vividos
            daysLived = ChronoUnit.DAYS.between(birthDate, currentDate)
            binding.tvDaysLived.text = getString(R.string.days_format, daysLived)
            
            // Calcular próximo cumpleaños
            calculateNextBirthday(birthDate, currentDate)
            
        } catch (e: Exception) {
            binding.tvAge.text = getString(R.string.error_calculate)
        }
    }
    
    private fun calculateNextBirthday(birthDate: LocalDate, currentDate: LocalDate) {
        var nextBirthday = birthDate.withYear(currentDate.year)
        
        // Si el cumpleaños de este año ya pasó, calcular el del próximo año
        if (nextBirthday.isBefore(currentDate) || nextBirthday.isEqual(currentDate)) {
            nextBirthday = nextBirthday.plusYears(1)
        }
        
        val daysUntilBirthday = ChronoUnit.DAYS.between(currentDate, nextBirthday)
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
        val nextBirthdayString = nextBirthday.format(formatter)
        
        binding.tvNextBirthday.text = getString(
            R.string.next_birthday_format,
            daysUntilBirthday,
            nextBirthdayString
        )
    }
    
    private fun getDayOfWeekInSpanish(dayOfWeek: DayOfWeek): String {
        return when (dayOfWeek) {
            DayOfWeek.MONDAY -> getString(R.string.monday)
            DayOfWeek.TUESDAY -> getString(R.string.tuesday)
            DayOfWeek.WEDNESDAY -> getString(R.string.wednesday)
            DayOfWeek.THURSDAY -> getString(R.string.thursday)
            DayOfWeek.FRIDAY -> getString(R.string.friday)
            DayOfWeek.SATURDAY -> getString(R.string.saturday)
            DayOfWeek.SUNDAY -> getString(R.string.sunday)
        }
    }
    
    private fun shareResult() {
        val shareText = getString(
            R.string.share_text,
            ageText,
            birthDateString,
            daysLived
        )
        
        val shareIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, shareText)
            type = "text/plain"
        }
        
        startActivity(Intent.createChooser(shareIntent, getString(R.string.share_title)))
    }
}
