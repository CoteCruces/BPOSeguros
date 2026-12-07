package com.example.bposeguros.viewmodel

import android.app.Application
import com.example.bposeguros.model.LiquidadorResumen
import com.example.bposeguros.model.Rol
import com.example.bposeguros.model.Usuario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class LiquidadoresViewModelTest {

    private lateinit var viewModel: LiquidadoresViewModel

    private val liquidador = LiquidadorResumen(
        id = 9L, nombre = "Paulina Fernández", codigo = "LIQ-01",
        equipo = "Vehículos", activo = true, casosAbiertos = 2
    )
    private val analista = Usuario(id = 14L, rolId = Rol.ID_ANALISTA)

    @Before
    fun preparar() {
        viewModel = LiquidadoresViewModel(Application())
    }

    @Test
    fun alPartir_muestraTresYNoEstaCargando() {
        val estado = viewModel.uiState.value

        assertTrue(estado.liquidadores.isEmpty())
        assertEquals("", estado.busqueda)
        assertEquals(3, estado.visibles)
        assertFalse(estado.cargando)
        assertNull(estado.error)
    }

    @Test
    fun onVerMas_muestraTresMas() {
        viewModel.onVerMas()

        assertEquals(6, viewModel.uiState.value.visibles)
    }

    @Test
    fun onVerMas_dosVeces_muestraNueve() {
        viewModel.onVerMas()
        viewModel.onVerMas()

        assertEquals(9, viewModel.uiState.value.visibles)
    }

    @Test
    fun onPedirCambio_guardaAlLiquidadorPendiente() {
        viewModel.onPedirCambio(liquidador)

        assertEquals(liquidador, viewModel.uiState.value.pendienteDeCambio)
    }

    @Test
    fun onContinuarCambio_marcaQueEstaConfirmando() {
        viewModel.onContinuarCambio()

        assertTrue(viewModel.uiState.value.confirmandoCambio)
    }

    @Test
    fun onCancelarCambio_limpiaElPendienteYLaConfirmacion() {
        viewModel.onPedirCambio(liquidador)
        viewModel.onContinuarCambio()

        viewModel.onCancelarCambio()

        assertNull(viewModel.uiState.value.pendienteDeCambio)
        assertFalse(viewModel.uiState.value.confirmandoCambio)
    }

    @Test
    fun onCerrarCasos_dejaSinLiquidadorConCasos() {
        viewModel.onCerrarCasos()

        assertNull(viewModel.uiState.value.liquidadorConCasos)
    }

    @Test
    fun onMensajeMostrado_dejaElMensajeNulo() {
        viewModel.onMensajeMostrado()

        assertNull(viewModel.uiState.value.mensaje)
    }

    @Test
    fun onConfirmarCambio_sinPendiente_noHaceNada() {
        viewModel.onConfirmarCambio(analista)

        assertFalse(viewModel.uiState.value.cargando)
        assertNull(viewModel.uiState.value.mensaje)
    }

    @Test
    fun onConfirmarCambio_siNoEsAnalista_dejaElPendienteIntacto() {
        val asegurado = Usuario(id = 1L, rolId = Rol.ID_ASEGURADO)
        viewModel.onPedirCambio(liquidador)

        viewModel.onConfirmarCambio(asegurado)

        assertEquals(liquidador, viewModel.uiState.value.pendienteDeCambio)
        assertFalse(viewModel.uiState.value.cargando)
    }
}
