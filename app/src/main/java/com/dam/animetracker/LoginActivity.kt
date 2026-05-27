package com.dam.animetracker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.dam.animetracker.data.AppDatabase
import com.dam.animetracker.data.User
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asociamos este código con la interfaz visual correspondiente (activity_login.xml)
        setContentView(R.layout.activity_login)

        // Buscamos los elementos de la interfaz por su ID para poder usarlos en el código
        val usernameLayout = findViewById<TextInputLayout>(R.id.usernameInputLayout)
        val passwordLayout = findViewById<TextInputLayout>(R.id.passwordInputLayout)
        val usernameEditText = findViewById<TextInputEditText>(R.id.usernameEditText)
        val passwordEditText = findViewById<TextInputEditText>(R.id.passwordEditText)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val registerButton = findViewById<Button>(R.id.registerButton)

        // Obtenemos la instancia de la base de datos Room para poder hacer consultas
        val database = AppDatabase.getDatabase(this)
        val userDao = database.userDao()

        // Lógica de lo que pasa cuando el usuario hace clic en el botón de entrar
        loginButton.setOnClickListener {
            // Obtenemos los textos de los campos y les quitamos los espacios en blanco sobrantes
            val username = usernameEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // Limpiamos los mensajes de error anteriores antes de comprobar de nuevo
            usernameLayout.error = null
            passwordLayout.error = null

            // Validación simple: comprobar que no se hayan dejado los campos vacíos
            if (username.isEmpty() || password.isEmpty()) {
                if (username.isEmpty()) usernameLayout.error = getString(R.string.error_empty_fields)
                if (password.isEmpty()) passwordLayout.error = getString(R.string.error_empty_fields)
                return@setOnClickListener
            }

            // Lanzamos una corrutina en el hilo de vida de la actividad (lifecycleScope)
            // porque acceder a la base de datos es una operación de red/disco que no puede bloquear la pantalla
            lifecycleScope.launch {
                // Buscamos al usuario en la tabla 'users'
                val user = userDao.getUser(username)
                
                // Comprobamos si el usuario existe y si la contraseña coincide
                if (user != null && user.passwordHash == password) {
                    // Guardamos la sesión del usuario en SharedPreferences para saber quién ha entrado en el resto de pantallas
                    val sharedPref = getSharedPreferences("AnimeTrackerPrefs", android.content.Context.MODE_PRIVATE)
                    with (sharedPref.edit()) {
                        putString("LOGGED_IN_USER", username)
                        putInt("LOGGED_IN_USER_ID", user.id)
                        apply()
                    }

                    // Navegamos hacia la pantalla principal (MainActivity)
                    val intent = Intent(this@LoginActivity, MainActivity::class.java)
                    startActivity(intent)
                    // Cerramos la pantalla de login para que si el usuario da al botón "atrás" en el móvil, no vuelva a aparecer el login
                    finish()
                } else {
                    // Si los datos están mal, mostramos un error en pantalla
                    usernameLayout.error = getString(R.string.error_invalid_credentials)
                }
            }
        }

        // Si el usuario no tiene cuenta, al pulsar registrar le mandamos a la pantalla de registro
        registerButton.setOnClickListener {
            val intent = Intent(this@LoginActivity, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
