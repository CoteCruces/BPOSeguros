package com.example.bposeguros.viewmodel

import android.app.Application
import com.example.bposeguros.model.AsignacionUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AnalistaViewModelTest {

    private lateinit var viewModel: AnalistaViewModel

    @Before
    fun preparar() {
        viewModel = AnalistaViewModel(Application())
    }

    @Test
    fun alPartir_noHayCasosNiMensajes() {
        val estado = viewModel.uiState.value

        assertTrue(estado.pendientes.isEmpty())
        assertTrue(estado.porReasignar.isEmpty())
        assertNull(estado.casoElegido)
        assertNull(estado.casoAReasignar)
        assertNull(estado.mensaje)
        assertFalse(estado.cargandoCandidatos)
    }

    @Test
    fun onCerrarDialogo_dejaSinCasoElegidoNiCandidatos() {
        viewModel.onCerrarDialogo()

        assertNull(viewModel.uiState.value.casoElegido)
        assertTrue(viewModel.uiState.value.candidatos.isEmpty())
    }

    @Test
    fun onCerrarReasignar_dejaSinCasoAReasignarNiError() {
        viewModel.onCerrarReasignar()

        assertNull(viewModel.uiState.value.casoAReasignar)
        assertTrue(viewModel.uiState.value.candidatosReasignar.isEmpty())
        assertNull(viewModel.uiState.value.errorReasignar)
    }

    @Test
    fun onMensajeMostrado_dejaElMensajeNulo() {
        viewModel.onMensajeMostrado()

        assertNull(viewModel.uiState.value.mensaje)
    }

    @Test
    fun limpiar_devuelveElEstadoInicial() {
        viewModel.limpiar()

        assertEquals(AsignacionUiState(), viewModel.uiState.value)
    }
}
