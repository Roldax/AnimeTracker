package com.dam.animetracker

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.dam.animetracker.data.AppDatabase
import com.dam.animetracker.data.User
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociamos esta actividad a su interfaz visual (activity_register.xml)
        setContentView(R.layout.activity_register)

        // Buscamos los layouts para poder pintar los mensajes de error en rojo si hay fallos
        val firstNameLayout = findViewById<TextInputLayout>(R.id.firstNameLayout)
        val lastNameLayout = findViewById<TextInputLayout>(R.id.lastNameLayout)
        val birthYearLayout = findViewById<TextInputLayout>(R.id.birthYearLayout)
        val emailLayout = findViewById<TextInputLayout>(R.id.emailLayout)
        val usernameLayout = findViewById<TextInputLayout>(R.id.usernameLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordLayout)

        // Buscamos los campos de texto reales de donde extraeremos los valores escritos
        val firstNameEditText = findViewById<TextInputEditText>(R.id.firstNameEditText)
        val lastNameEditText = findViewById<TextInputEditText>(R.id.lastNameEditText)
        val birthYearEditText = findViewById<TextInputEditText>(R.id.birthYearEditText)
        val emailEditText = findViewById<TextInputEditText>(R.id.emailEditText)
        val usernameEditText = findViewById<TextInputEditText>(R.id.usernameEditText)
        val passwordEditText = findViewById<TextInputEditText>(R.id.passwordEditText)

        val submitRegisterButton = findViewById<Button>(R.id.submitRegisterButton)

        // Instanciamos el acceso a Room Database para insertar los nuevos usuarios
        val database = AppDatabase.getDatabase(this)
        val userDao = database.userDao()

        // Lógica al pulsar el botón de Registrarse
        submitRegisterButton.setOnClickListener {
            // Obtenemos todos los textos y limpiamos espacios de los extremos
            val firstName = firstNameEditText.text.toString().trim()
            val lastName = lastNameEditText.text.toString().trim()
            val birthYearStr = birthYearEditText.text.toString().trim()
            val email = emailEditText.text.toString().trim()
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // Reseteamos los errores anteriores antes de validar de nuevo
            firstNameLayout.error = null
            lastNameLayout.error = null
            birthYearLayout.error = null
            emailLayout.error = null
            usernameLayout.error = null
            passwordLayout.error = null

            var hasError = false

            // Comprobación de que no haya campos vacíos
            if (firstName.isEmpty()) { firstNameLayout.error = getString(R.string.error_empty_fields); hasError = true }
            if (lastName.isEmpty()) { lastNameLayout.error = getString(R.string.error_empty_fields); hasError = true }
            if (birthYearStr.isEmpty()) { birthYearLayout.error = getString(R.string.error_empty_fields); hasError = true }
            if (email.isEmpty()) { emailLayout.error = getString(R.string.error_empty_fields); hasError = true }
            if (username.isEmpty()) { usernameLayout.error = getString(R.string.error_empty_fields); hasError = true }
            if (password.isEmpty()) { passwordLayout.error = getString(R.string.error_empty_fields); hasError = true }

            // Comprobación de que el email tenga un formato correcto (ej: nombre@dominio.com)
            if (!hasError && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                emailLayout.error = "Correo electrónico inválido"
                hasError = true
            }
            
            // Intentamos convertir el año de nacimiento a número para asegurarnos de que no metan letras
            var birthYear = 0
            if (!hasError) {
                try {
                    birthYear = birthYearStr.toInt()
                } catch (e: Exception) {
                    birthYearLayout.error = "Año inválido"
                    hasError = true
                }
            }

            // Si hay algún error en las validaciones, paramos la ejecución aquí
            if (hasError) return@setOnClickListener

            // Usamos una corrutina para hacer las comprobaciones y escritura en la base de datos en segundo plano
            lifecycleScope.launch {
                // Buscamos si ya existe alguien con ese mismo username en la base de datos
                val existingUser = userDao.getUser(username)
                if (existingUser != null) {
                    // Si existe, le pintamos un error en el campo de username
                    usernameLayout.error = getString(R.string.error_user_exists)
                } else {
                    // Si no existe, creamos el nuevo objeto Usuario y lo insertamos en la tabla
                    val newUser = User(
                        firstName = firstName,
                        lastName = lastName,
                        birthYear = birthYear,
                        email = email,
                        username = username,
                        passwordHash = password
                    )
                    userDao.insertUser(newUser)
                    // Mostramos un mensaje flotante de éxito
                    Toast.makeText(this@RegisterActivity, getString(R.string.success_register), Toast.LENGTH_SHORT).show()
                    // Cerramos la actividad de registro para volver automáticamente a la pantalla de Login
                    finish()
                }
            }
        }
    }
}
