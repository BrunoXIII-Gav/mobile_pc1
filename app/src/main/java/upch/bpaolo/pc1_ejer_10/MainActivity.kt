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
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import upch.bpaolo.pc1_ejer_10.ui.theme.PC1_ejer_10Theme
import java.util.Date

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



            val dia: String = findViewById<EditText>(R.id.tvEntryDia).text.toString();
            val mes: String = findViewById<EditText>(R.id.tvEntryMes).text.toString();
            val anio: String = findViewById<EditText>(R.id.tvEntryAnio).text.toString();

            val anio_final = anio.toInt()

            if((anio_final%4==0 && anio_final%100!=0) || anio_final % 400==0  ) {
                findViewById<TextView>(R.id.tvOutputBisiesto).setText("es bisiesto y la fecha es $dia de $mes del $anio_final")
            }else{
                findViewById<TextView>(R.id.tvOutputBisiesto).setText("No es bisiesto y la fecha es $dia de $mes del $anio_final")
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