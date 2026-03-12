package com.example.brazilapi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.brazilapi.ui.theme.BrazilAPITheme
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BrazilAPITheme {

                run(modifier = Modifier.fillMaxSize())
            }
        }
    }
}

data class Endereco(
    val street: String?,
    val neighborhood: String?,
    val city: String?,
    val state: String?
)

interface brasilApi {

    @GET("cep/v1/{cep}")
    suspend fun buscarEndereco(@Path("cep") valorDoCep: String): Endereco
}

val retroFit = Retrofit.Builder()
    .baseUrl("https://brasilapi.com.br/api/")
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val apiService = retroFit.create(brasilApi::class.java);


@Composable
fun run (modifier: Modifier = Modifier){

    val scope = rememberCoroutineScope()
    LaunchedEffect(Unit) {
        try{
            val resultado = apiService.buscarEndereco("01310100")
            println("Rua encontrada: ${resultado.street}")

        }catch(e: Exception){

            println("Algo deu errado ai amigão: ${e.message}")
        }
    }

    var endereco by remember {
        mutableStateOf("")
    }
    var resultado by remember {
        mutableStateOf("Digite um CEP")
    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center

    ) {

       TextField(value =endereco , onValueChange ={
           novoTexto -> endereco = novoTexto
       },
           label = {
               Text("CEP")
           })

        androidx.compose.material3.Button(onClick = {
            scope.launch {
                try {
                    resultado = "Buscando..."
                    val resposta = apiService.buscarEndereco(endereco)
                    resultado = "${resposta.street}, ${resposta.city} - ${resposta.state}"
                } catch (e: Exception) {
                    resultado = "Erro: CEP não encontrado ou fa\t89266-378lha na rede."
                }
            }
        }){
            Text("Buscar")
        }

        Text(text = resultado)
    }


}