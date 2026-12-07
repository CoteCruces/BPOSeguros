package com.example.bposeguros.viewmodel

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AdjuntarViewModelTest {

    private lateinit var viewModel: AdjuntarViewModel

    @Before
    fun preparar() {
        viewModel = AdjuntarViewModel(Application())
    }

    @Test
    fun alPartir_elEstadoEstaVacio() {
        val estado = viewModel.uiState.value

        assertEquals("", estado.numeroSiniestro)
        assertTrue(estado.opciones.isEmpty())
        assertNull(estado.opcionElegida)
        assertNull(estado.foto)
        assertNull(estado.documento)
        assertEquals("", estado.comentario)
        assertFalse(estado.guardado)
    }

    @Test
    fun onOpcionElegida_guardaLaPosicion() {
        viewModel.onOpcionElegida(2)

        assertEquals(2, viewModel.uiState.value.opcionElegida)
    }

    @Test
    fun onOpcionElegida_borraElErrorDeTipo() {
        viewModel.onGuardar()                        // provoca errorTipo
        viewModel.onOpcionElegida(0)

        assertNull(viewModel.uiState.value.errorTipo)
    }

    @Test
    fun onComentarioCambia_guardaElTexto() {
        viewModel.onComentarioCambia("Foto del parachoques")

        assertEquals("Foto del parachoques", viewModel.uiState.value.comentario)
    }

    @Test
    fun onComentarioCambia_conTextoLargo_loCortaEn300() {
        viewModel.onComentarioCambia("a".repeat(350))

        assertEquals(300, viewModel.uiState.value.comentario.length)
    }

    @Test
    fun onComentarioCambia_con300Exactos_noLoCorta() {
        viewModel.onComentarioCambia("a".repeat(300))

        assertEquals(300, viewModel.uiState.value.comentario.length)
    }

    @Test
    fun onMensajeMostrado_dejaElMensajeNulo() {
        viewModel.onMensajeMostrado()

        assertNull(viewModel.uiState.value.mensaje)
    }

    @Test
    fun onGuardar_sinDocumentoNiFoto_muestraLosErrores() {
        viewModel.onGuardar()

        assertEquals("Indica qué documento es", viewModel.uiState.value.errorTipo)
        assertEquals("Toma una foto o elige una imagen", viewModel.uiState.value.errorFoto)
    }

    @Test
    fun onGuardar_conErrores_noMarcaGuardado() {
        viewModel.onGuardar()

        assertFalse(viewModel.uiState.value.guardado)
    }

    @Test
    fun onGuardar_conOpcionElegidaPeroSinFoto_soloPideLaFoto() {
        viewModel.onOpcionElegida(0)

        viewModel.onGuardar()

        assertNull(viewModel.uiState.value.errorTipo)
        assertEquals("Toma una foto o elige una imagen", viewModel.uiState.value.errorFoto)
    }
}
