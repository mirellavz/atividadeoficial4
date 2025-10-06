package br.unimes.tarefa4

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import br.unimes.tarefa4.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val userManager = UserManager()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val name = binding.etName.text.toString()
            val password = binding.etPassword.text.toString()

            val success = userManager.authenticateUser(name, password)

            if (success) {
                Toast.makeText(this, "Login bem-sucedido!", Toast.LENGTH_SHORT).show()
            } else {
                val exists = userManager.isUserExists(name)
                if (!exists) {
                    Toast.makeText(this, "Usuário não encontrado.", Toast.LENGTH_SHORT).show()
                } else {
                    val user = userManager.getUserByName(name)
                    if (user?.isBlocked == true) {
                        Toast.makeText(this, "Usuário bloqueado após 3 tentativas!", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "Senha incorreta!", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString()
            val password = binding.etPassword.text.toString()

            val success = userManager.registerUser(name, password)

            if (success) {
                Toast.makeText(this, "Usuário registrado com sucesso!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Usuário já existe!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
