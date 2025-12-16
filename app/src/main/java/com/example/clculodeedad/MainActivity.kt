package com.example.clculodeedad

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.clculodeedad.databinding.ActivityMainBinding
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.Calendar

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var selectedDate: LocalDate? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar clic en el EditText para abrir DatePicker
        binding.etBirthDate.setOnClickListener {
            showDatePicker()
        }
        
        binding.etBirthDate.isFocusable = false
        binding.etBirthDate.isClickable = true

        // Configurar el botón para calcular la edad
        binding.btnCalculate.setOnClickListener {
            val birthDateString = binding.etBirthDate.text.toString().trim()

            if (birthDateString.isEmpty()) {
                Toast.makeText(this, getString(R.string.error_empty_date), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validar el formato de la fecha
            if (isValidDate(birthDateString)) {
                // Crear el Intent para abrir SecondActivity
                val intent = Intent(this, SecondActivity::class.java)
                intent.putExtra("BIRTH_DATE", birthDateString)
                startActivity(intent)
            } else {
                Toast.makeText(
                    this,
                    getString(R.string.error_invalid_format),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    
    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(
            this,
            { _, selectedYear, selectedMonth, selectedDay ->
                // Formatear la fecha seleccionada
                val dateString = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
                binding.etBirthDate.setText(dateString)
                
                // Guardar la fecha seleccionada
                selectedDate = LocalDate.of(selectedYear, selectedMonth + 1, selectedDay)
            },
            year - 25, // Año predeterminado (25 años atrás)
            month,
            day
        )

        // Establecer fecha máxima (hoy)
        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
        
        // Establecer fecha mínima (120 años atrás)
        val minCalendar = Calendar.getInstance()
        minCalendar.add(Calendar.YEAR, -120)
        datePickerDialog.datePicker.minDate = minCalendar.timeInMillis
        
        datePickerDialog.show()
    }

    private fun isValidDate(dateString: String): Boolean {
        return try {
            val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
            val date = LocalDate.parse(dateString, formatter)
            
            // Verificar que la fecha no sea futura
            val currentDate = LocalDate.now()
            if (date.isAfter(currentDate)) {
                Toast.makeText(this, getString(R.string.error_future_date), Toast.LENGTH_SHORT).show()
                return false
            }
            
            true
        } catch (e: DateTimeParseException) {
            false
        }
    }
}
