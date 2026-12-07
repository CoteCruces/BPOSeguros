package com.example.bposeguros.viewmodel

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LoginViewModelTest {

    private lateinit var viewModel: LoginViewModel

    @Before
    fun preparar() {
        viewModel = LoginViewModel(Application())
    }

    @Test
    fun alPartir_elFormularioEstaVacio() {
        val estado = viewModel.uiState.value

        assertEquals("", estado.rut)
        assertEquals("", estado.clave)
        assertNull(estado.errorRut)
        assertNull(estado.errorClave)
        assertFalse(estado.claveVisible)
        assertFalse(estado.ingresando)
    }

    @Test
    fun onRutCambia_guardaElRutYBorraElError() {
        viewModel.onIngresar {}                      // provoca el error con todo vacío
        viewModel.onRutCambia("15.842.371-5")

        assertEquals("15.842.371-5", viewModel.uiState.value.rut)
        assertNull(viewModel.uiState.value.errorRut)
    }

    @Test
    fun onClaveCambia_guardaLaClaveYBorraElError() {
        viewModel.onIngresar {}
        viewModel.onClaveCambia("Clave#2026")

        assertEquals("Clave#2026", viewModel.uiState.value.clave)
        assertNull(viewModel.uiState.value.errorClave)
    }

    @Test
    fun onAlternarVisibilidad_muestraLaContrasena() {
        assertFalse(viewModel.uiState.value.claveVisible)

        viewModel.onAlternarVisibilidad()

        assertTrue(viewModel.uiState.value.claveVisible)
    }

    @Test
    fun onAlternarVisibilidad_dosVeces_laVuelveAOcultar() {
        viewModel.onAlternarVisibilidad()
        viewModel.onAlternarVisibilidad()

        assertFalse(viewModel.uiState.value.claveVisible)
    }

    @Test
    fun onIngresar_conFormularioVacio_muestraLosDosErrores() {
        viewModel.onIngresar {}

        assertEquals("El RUT es obligatorio", viewModel.uiState.value.errorRut)
        assertEquals("Escribe tu contraseña", viewModel.uiState.value.errorClave)
    }

    @Test
    fun onIngresar_conRutInvalido_muestraErrorEnElRut() {
        viewModel.onRutCambia("11.111.111-2")
        viewModel.onClaveCambia("Clave#2026")

        viewModel.onIngresar {}

        assertEquals("El RUT no es válido. Revisa el dígito verificador", viewModel.uiState.value.errorRut)
    }

    @Test
    fun onIngresar_conRutConLetras_muestraErrorEnElRut() {
        viewModel.onRutCambia("ABCDEFGH-1")
        viewModel.onClaveCambia("Clave#2026")

        viewModel.onIngresar {}

        assertEquals("El RUT no es válido. Revisa el dígito verificador", viewModel.uiState.value.errorRut)
    }

    @Test
    fun onIngresar_conRutMuyCorto_muestraErrorEnElRut() {
        viewModel.onRutCambia("1-9")
        viewModel.onClaveCambia("Clave#2026")

        viewModel.onIngresar {}

        assertEquals("El RUT no es válido. Revisa el dígito verificador", viewModel.uiState.value.errorRut)
    }

    @Test
    fun onIngresar_sinClave_pideLaContrasena() {
        viewModel.onRutCambia("15.842.371-5")

        viewModel.onIngresar {}

        assertNull(viewModel.uiState.value.errorRut)
        assertEquals("Escribe tu contraseña", viewModel.uiState.value.errorClave)
    }

    @Test
    fun onIngresar_conRutValidoSinPuntosNiGuion_noMarcaErrorEnElRut() {
        viewModel.onRutCambia("158423715")

        viewModel.onIngresar {}

        assertNull(viewModel.uiState.value.errorRut)
    }

    @Test
    fun onIngresar_conErrores_noMarcaIngresando() {
        viewModel.onIngresar {}

        assertFalse(viewModel.uiState.value.ingresando)
    }
}
