package com.example.bposeguros.viewmodel

import android.app.Application
import com.example.bposeguros.model.DetalleUiState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class AseguradoViewModelTest {

    private lateinit var viewModel: AseguradoViewModel

    @Before
    fun preparar() {
        viewModel = AseguradoViewModel(Application())
    }

    @Test
    fun alPartir_noHayUltimosSiniestros() {
        assertTrue(viewModel.ultimos.value.isEmpty())
    }

    @Test
    fun alPartir_noHayResultadosDeBusqueda() {
        assertTrue(viewModel.resultados.value.isEmpty())
    }

    @Test
    fun alPartir_noHayAvisos() {
        assertTrue(viewModel.avisos.value.isEmpty())
    }

    @Test
    fun alPartir_elDetalleEstaVacio() {
        assertNull(viewModel.detalle.value.siniestro)
        assertEquals(DetalleUiState(), viewModel.detalle.value)
    }
}
