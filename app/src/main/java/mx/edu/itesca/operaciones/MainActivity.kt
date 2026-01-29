package mx.edu.itesca.operaciones

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val lado1 = findViewById<EditText>(R.id.etNum1)
        val lado2 = findViewById<EditText>(R.id.etNum2)
        val lado3 = findViewById<EditText>(R.id.etNum3)
        val tipo = findViewById<TextView>(R.id.tvTipo)
        val verificar = findViewById<Button>(R.id.btnRes)

        verificar.setOnClickListener {

            val A = lado1.text.toString().toDoubleOrNull()
            val B = lado2.text.toString().toDoubleOrNull()
            val C = lado3.text.toString().toDoubleOrNull()

            if (A == null || B == null || C == null) {
                tipo.text = "Ingrese valores válidos"
                return@setOnClickListener
            }

            tipo.text = triangulo(A, B, C)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}
fun triangulo(num1: Double, num2: Double, num3: Double): String {

    return if (num1 <= 0 || num2 <= 0 || num3 <= 0) {
        "No puede haber un lado 0 o negativo"

    } else if (num1 + num2 <= num3 ||
        num1 + num3 <= num2 ||
        num2 + num3 <= num1) {
        "No se puede formar un triángulo"

    } else if (num1 == num2 && num1 == num3) {
        "Triángulo Equilátero"

    } else if (num1 == num2 || num1 == num3 || num2 == num3) {
        "Triángulo Isósceles"

    } else {
        "Triángulo Escaleno"
    }
}
