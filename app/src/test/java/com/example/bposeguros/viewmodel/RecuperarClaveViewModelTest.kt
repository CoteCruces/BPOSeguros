package com.example.bposeguros.viewmodel

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class RecuperarClaveViewModelTest {

    private lateinit var viewModel: RecuperarClaveViewModel

    @Before
    fun preparar() {
        viewModel = RecuperarClaveViewModel(Application())
    }

    @Test
    fun alPartir_elEstadoEstaVacio() {
        val estado = viewModel.uiState.value

        assertEquals("", estado.correo)
        assertNull(estado.errorCorreo)
        assertNull(estado.errorGeneral)
        assertFalse(estado.solicitudEnviada)
        assertFalse(estado.enviando)
    }

    @Test
    fun onCorreoCambia_guardaElCorreo() {
        viewModel.onCorreoCambia("camila@correo.cl")

        assertEquals("camila@correo.cl", viewModel.uiState.value.correo)
    }

    @Test
    fun onCorreoCambia_quitaLosEspacios() {
        viewModel.onCorreoCambia("  camila@correo.cl  ")

        assertEquals("camila@correo.cl", viewModel.uiState.value.correo)
    }

    @Test
    fun onCorreoCambia_borraElErrorAnterior() {
        viewModel.onEnviar()                         // provoca "El correo es obligatorio"
        viewModel.onCorreoCambia("c")

        assertNull(viewModel.uiState.value.errorCorreo)
    }

    @Test
    fun onEnviar_sinCorreo_muestraQueEsObligatorio() {
        viewModel.onEnviar()

        assertEquals("El correo es obligatorio", viewModel.uiState.value.errorCorreo)
    }

    @Test
    fun onEnviar_conCorreoMalEscrito_muestraError() {
        viewModel.onCorreoCambia("camila.correo.cl")

        viewModel.onEnviar()

        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            viewModel.uiState.value.errorCorreo
        )
    }

    @Test
    fun onEnviar_conCorreoSinDominio_muestraError() {
        viewModel.onCorreoCambia("camila@")

        viewModel.onEnviar()

        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            viewModel.uiState.value.errorCorreo
        )
    }

    @Test
    fun onEnviar_conCorreoInvalido_noMarcaEnviandoNiSolicitudEnviada() {
        viewModel.onCorreoCambia("camila.correo.cl")

        viewModel.onEnviar()

        assertFalse(viewModel.uiState.value.enviando)
        assertFalse(viewModel.uiState.value.solicitudEnviada)
    }
}
