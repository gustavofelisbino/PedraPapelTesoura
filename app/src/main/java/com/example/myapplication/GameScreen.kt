package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun GameScreen(viewModel: GameViewModel = viewModel()) {

    val escolhaAtual = viewModel.escolhaAtual
    val resultado    = viewModel.resultado
    val jogando      = viewModel.jogando

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF121212))
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = "Pedra, Papel e Tesoura",
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 16.dp)
        )

        Image(
            painter = painterResource(id = escolhaAtual.drawable),
            contentDescription = escolhaAtual.label,
            modifier = Modifier.size(200.dp)
        )

        Text(
            text = when {
                jogando          -> "Sorteando..."
                resultado != null -> resultado.label
                else             -> "Toque em Jogar"
            },
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (resultado != null && !jogando) Color.White else Color(0xFF9E9E9E),
            textAlign = TextAlign.Center
        )

        Button(
            onClick = { viewModel.jogar() },
            enabled = !jogando,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .padding(bottom = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1565C0),
                disabledContainerColor = Color(0xFF424242)
            )
        ) {
            Text(
                text = if (jogando) "Aguarde..." else "Jogar",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }
    }
}
