package com.example.bposeguros.viewmodel

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class FormularioViewModelTest {

    private lateinit var viewModel: FormularioViewModel

    @Before
    fun preparar() {
        viewModel = FormularioViewModel(Application())
    }

    @Test
    fun alPartir_elFormularioEstaVacio() {
        val estado = viewModel.uiState.value

        assertEquals("", estado.rut)
        assertEquals("", estado.correo)
        assertNull(estado.errorRut)
        assertNull(estado.errorCorreo)
        assertFalse(estado.cuentaCreada)
        assertFalse(estado.enviando)
    }

    @Test
    fun onRutCambia_guardaElRutYBorraElError() {
        viewModel.onCrear(solicitanteId = 1L)        // provoca errores
        viewModel.onRutCambia("15.842.371-5")

        assertEquals("15.842.371-5", viewModel.uiState.value.rut)
        assertNull(viewModel.uiState.value.errorRut)
    }

    @Test
    fun onCorreoCambia_quitaLosEspacios() {
        viewModel.onCorreoCambia("  camila@correo.cl ")

        assertEquals("camila@correo.cl", viewModel.uiState.value.correo)
    }

    @Test
    fun onCorreoCambia_borraElErrorAnterior() {
        viewModel.onCrear(solicitanteId = 1L)
        viewModel.onCorreoCambia("camila@correo.cl")

        assertNull(viewModel.uiState.value.errorCorreo)
    }

    @Test
    fun onCrear_conTodoVacio_muestraLosDosErrores() {
        viewModel.onCrear(solicitanteId = 1L)

        assertEquals("El RUT es obligatorio", viewModel.uiState.value.errorRut)
        assertEquals("El correo es obligatorio", viewModel.uiState.value.errorCorreo)
    }

    @Test
    fun onCrear_conRutInvalido_soloMarcaElRut() {
        viewModel.onRutCambia("11.111.111-2")
        viewModel.onCorreoCambia("camila@correo.cl")

        viewModel.onCrear(solicitanteId = 1L)

        assertEquals("El RUT no es válido. Revisa el dígito verificador", viewModel.uiState.value.errorRut)
        assertNull(viewModel.uiState.value.errorCorreo)
    }

    @Test
    fun onCrear_conCorreoInvalido_soloMarcaElCorreo() {
        viewModel.onRutCambia("15.842.371-5")
        viewModel.onCorreoCambia("camila.correo.cl")

        viewModel.onCrear(solicitanteId = 1L)

        assertNull(viewModel.uiState.value.errorRut)
        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            viewModel.uiState.value.errorCorreo
        )
    }

    @Test
    fun onCrear_conErrores_noMarcaEnviandoNiCuentaCreada() {
        viewModel.onCrear(solicitanteId = 1L)

        assertFalse(viewModel.uiState.value.enviando)
        assertFalse(viewModel.uiState.value.cuentaCreada)
    }

    @Test
    fun onLimpiar_devuelveElFormularioAlInicio() {
        viewModel.onRutCambia("15.842.371-5")
        viewModel.onCorreoCambia("camila@correo.cl")

        viewModel.onLimpiar()

        assertEquals("", viewModel.uiState.value.rut)
        assertEquals("", viewModel.uiState.value.correo)
    }
}
