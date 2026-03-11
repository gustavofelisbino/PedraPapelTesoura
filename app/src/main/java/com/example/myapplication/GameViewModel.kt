package com.example.myapplication

import android.app.Application
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class Escolha(val drawable: Int, val label: String) {
    PEDRA(R.drawable.pedra, "Pedra"),
    PAPEL(R.drawable.papel, "Papel"),
    TESOURA(R.drawable.tesoura, "Tesoura")
}

class GameViewModel(application: Application) : AndroidViewModel(application) {

    var escolhaAtual by mutableStateOf(Escolha.PEDRA)
    var resultado    by mutableStateOf<Escolha?>(null)
    var jogando      by mutableStateOf(false)

    fun jogar() {
        if (jogando) return

        viewModelScope.launch {
            jogando = true
            resultado = null

            val opcoes = Escolha.entries.toTypedArray()

            repeat(12) { i ->
                escolhaAtual = opcoes[i % opcoes.size]
                delay(150L)
            }

            val resultadoFinal = opcoes.random()
            escolhaAtual = resultadoFinal
            resultado    = resultadoFinal
            jogando      = false
        }
    }

    private fun tocarSom(resourceId: Int) {
        try {
            val mp = MediaPlayer.create(getApplication(), resourceId)
            mp?.apply {
                setOnCompletionListener { release() }
                start()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
