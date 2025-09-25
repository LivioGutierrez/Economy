package com.example.economy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.painterResource
import com.github.tehras.charts.bar.BarChart
import com.github.tehras.charts.bar.BarChartData
import com.github.tehras.charts.bar.renderer.label.SimpleValueDrawer
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale
import java.text.NumberFormat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}

@Composable
fun AppHeader (){
    Column (
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Gestión de Ingresos",
            modifier = Modifier.padding(top = 35.dp),
            textAlign = TextAlign.Center,
            fontSize = 32.sp,
        )
        Text(
            text = "Controla los ingresos de tu hogar",
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun SaveMonthButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxWidth(), // El Box ocupa todo el ancho
        contentAlignment = Alignment.Center // Centra el contenido
    ) {
        Row(
            // Usa Arrangement.spacedBy para controlar el espacio entre los botones
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Primer botón
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Transparent,
                    contentColor = Color.Black,
                ),
                modifier = Modifier
                    .border(width = 0.2.dp, color = Color.Black, shape = RoundedCornerShape(8.dp))
                    .height(25.dp)
                    .weight(1f), // Cada botón ocupa un espacio igual
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth() // Asegura que la fila interna ocupe el espacio del botón
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Calendario",
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp)) // Espacio pequeño entre el ícono y el texto
                    Text(
                        text = "Guardar Mes",
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp,
                        modifier = Modifier.offset(y = (-1).dp) // Ajuste fino para la alineación
                    )
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            // Segundo botón
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White,
                    contentColor = Color.Black,
                ),
                modifier = Modifier
                    .border(width = 0.2.dp, color = Color.Black,shape = RoundedCornerShape(8.dp))
                    .height(25.dp)
                    .weight(1f), // Cada botón ocupa un espacio igual
                contentPadding = PaddingValues(0.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth() // Asegura que la fila interna ocupe el espacio del botón
                ) {
                    Icon(
                        imageVector = Icons.Filled.Refresh,
                        contentDescription = "Refresco",
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp)) // Espacio pequeño entre el ícono y el texto
                    Text(
                        text = "Ver Histórico",
                        textAlign = TextAlign.Center,
                        fontSize = 12.sp,
                        modifier = Modifier.offset(y = (-1).dp) // Ajuste fino para la alineación
                    )
                }
            }
        }
    }
}

@Composable
fun MonthNavigation(
    currentMonth: String,
    onPreviouClick: () -> Unit,
    onNextClick: () -> Unit,
    onSaveClick: () -> Unit
){
    Box(
        modifier = Modifier
            .background(color = colorResource(id = R.color.fondo_box))
            .width(350.dp)
            .padding(15.dp)
    ){
        Column (
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Button(
                    onClick = onPreviouClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    )
                ) {
                    Text(text = "<")
                }
                Text(
                    text = currentMonth,
                    textAlign = TextAlign.Center,
                    fontSize = 20.sp
                )
                Button(
                    onClick = onNextClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.Black
                    )
                ) {
                    Text(text = ">")
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Mes Actual",
                textAlign = TextAlign.Center,
                fontSize = 12.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            SaveMonthButton (onClick = onSaveClick)
        }
    }
}

@Composable
//Grafico
fun Graphic(){
    Box(
        modifier = Modifier
            .background(color = colorResource(id = R.color.fondo_box))
            .border(width = 0.1.dp, color = Color.Black, shape = RoundedCornerShape(8.dp))
            .width(350.dp)
            .height(420.dp)
            .padding(15.dp)
    ){
        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Icon(
                modifier = Modifier.size(16.dp),
                painter = painterResource(id = R.drawable.ico_graphic),
                contentDescription = "Mi icono gráfico",
                tint = Color.Unspecified
            )
            Text(
                modifier = Modifier.padding(start = 5.dp),
                text = "Resumen Financiero",
                textAlign = TextAlign.Center

            )

        }
        Row (
            modifier = Modifier.padding(top = 20.dp)
        ){
            Text(
                text = "Comparación entre ingresos, gastos y facturas del mes"
            )
        }

        Column{
            Barras()
        }
    }
}

//Clase para generar datos ficticios en el grafico de barra
class Datos(
    var label: String,
    var value: Float
)

@Composable
fun Barras() {
    //Generando datos ficticios para mostrarlos en la barra
    val datos: List<Datos> = listOf(
        Datos("Ingresos", 9f),
        Datos("Gastos", 3f),
        Datos("Facturas", 5f)
    )

    val colores = listOf(
        Color(0xFF4CAF50), // verde
        Color(0xFFF44336), // rojo
        Color(0xFFF59E0B)  // azul
    )

    //Pasando datos a las barras
    var barras = ArrayList<BarChartData.Bar>()
    datos.mapIndexed { index, datos ->
        barras.add(
            BarChartData.Bar(
                label = datos.label,
                value = datos.value,
                color = colores[index % colores.size]
            )
        )
    }

    //Dibujando Grafico
    BarChart(
        barChartData = BarChartData(
            bars=barras
        ),
        modifier = Modifier
            .padding(top = 80.dp)
            .height(300.dp),
        labelDrawer = SimpleValueDrawer(
            drawLocation = SimpleValueDrawer.DrawLocation.XAxis
        )
    )
}

@Composable
//Ingresos y gastos
fun IncomeAndExpenses() {
    var ingresos:Float = 3000f // Se crea una variable momentanea

    val format = NumberFormat.getNumberInstance(Locale("es", "CL"))// Se declara el tipo de formateo
    val ingresosFormateados = format.format(ingresos.toInt())// Se convierte en Int para quitar el .0

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp)
            .background(Color.White),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        // Caja izquierda
        Column(
            modifier = Modifier
                .background(colorResource(id = R.color.fondo_box))
                .border(width = 0.1.dp, color = Color.Black, shape = RoundedCornerShape(8.dp))
                .padding(20.dp)
                .width(110.dp)
        ) {
            Row {
                Icon(
                    modifier = Modifier.size(16.dp),
                    painter = painterResource(id = R.drawable.ico_graphic),
                    contentDescription = "Mi icono gráfico",
                    tint = Color.Unspecified
                )
                Text(
                    text = " Ingresos"
                )
            }

            Box{
                Text(
                    fontSize = 20.sp,
                    text = ingresosFormateados

                )
            }

        }

        // Caja derecha
        Column(
            modifier = Modifier
                .background(colorResource(id = R.color.fondo_box))
                .border(width = 0.1.dp, color = Color.Black, shape = RoundedCornerShape(8.dp))
                .padding(20.dp)
                .width(110.dp)
        ) {
            Row {
                Text(
                    text = "$  "
                )
                Text(

                    text = "Gastos"
                )
            }
            Row{

                Text(
                    fontSize = 20.sp,
                    text = ingresosFormateados
                )
            }

        }
    }
}

@Composable
//Balance Neto del Mes
fun NetBalanceOfTheMonth (){
    Column(
        modifier = Modifier
            .background(colorResource(id = R.color.fondo_box))
            .padding(20.dp)
    ) {
        Text(
            text = "Balance Neto del Mes",
            Modifier.padding(start = 25.dp)
        )
        Text(
            text = "(Ingresos - Gastos - Facturas)",

        )
        Text(
            text = "$ 28.350",
            Modifier.padding(start = 65.dp, top = 10.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
fun App (){
    var currentDate by remember { mutableStateOf(LocalDate.now()) }

    val formatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale("es", "ES"))

    LazyColumn (
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        item {
            AppHeader()
            Spacer(modifier = Modifier.height(20.dp))
            MonthNavigation(
                currentMonth = currentDate.format(formatter),
                onPreviouClick = {
                    currentDate = currentDate.minusMonths(1)//Vuelve a la fecha anterior
                },
                onNextClick = {
                    currentDate = currentDate.plusMonths(1)//Hace que cambie la fecha a la sigueinte
                },
                onSaveClick = {
                    /* Logica para guardar el mes*/
                }

            )
            Spacer(modifier = Modifier.height(20.dp))
            //SaveMonthButton (onClick = {/* Logica para guardar el mes*/})
            Graphic()
            Spacer(modifier = Modifier.height(20.dp))
            IncomeAndExpenses()
            Spacer(modifier = Modifier.height(20.dp))
            NetBalanceOfTheMonth()
        }
    }
}