package upch.bpaolo.pc1_ejer_10

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.intl.Locale
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import upch.bpaolo.pc1_ejer_10.ui.theme.PC1_ejer_10Theme
import java.text.SimpleDateFormat
import java.util.Calendar

class MainActivity : ComponentActivity() {
    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        findViewById<Button>(R.id.tvButton).setOnClickListener(){

            val calendario = Calendar.getInstance()

            val dia = calendario.get(Calendar.DAY_OF_MONTH)

            val mes = calendario.get(Calendar.MONTH) + 1
            val anioActual = calendario.get(Calendar.YEAR)


            val formato = SimpleDateFormat("dd/MM/yyyy")
            val fechaFormateada = formato.format(calendario.time)

            val textViewFecha: TextView = findViewById(R.id.tvFecha)
            textViewFecha.text = fechaFormateada


            if((anioActual % 4 == 0 && anioActual % 100 != 0) || (anioActual % 400 == 0) ) {
                findViewById<TextView>(R.id.tvOutputBisiesto).setText("es bisiesto y la fecha es $dia de $mes del $anioActual")
            }else{
                findViewById<TextView>(R.id.tvOutputBisiesto).setText("No es bisiesto y la fecha es $dia de $mes del $anioActual")
            }

            Toast.makeText(this, "Año bisiesto calculado", Toast.LENGTH_SHORT).show()
        };

    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    PC1_ejer_10Theme {
        Greeting("Android")
    }
}