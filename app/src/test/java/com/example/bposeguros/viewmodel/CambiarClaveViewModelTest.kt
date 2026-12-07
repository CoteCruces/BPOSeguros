package com.example.bposeguros.viewmodel

import android.app.Application
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class CambiarClaveViewModelTest {

    private lateinit var viewModel: CambiarClaveViewModel

    @Before
    fun preparar() {
        viewModel = CambiarClaveViewModel(Application())
    }

    @Test
    fun onActualCambia_guardaYBorraElError() {
        viewModel.onGuardar(idUsuario = 1L)          // provoca errores
        viewModel.onActualCambia("Clave#2025")

        assertEquals("Clave#2025", viewModel.uiState.value.actual)
        assertNull(viewModel.uiState.value.errorActual)
    }

    @Test
    fun onNuevaCambia_guardaYBorraElError() {
        viewModel.onGuardar(idUsuario = 1L)
        viewModel.onNuevaCambia("Clave#2026")

        assertEquals("Clave#2026", viewModel.uiState.value.nueva)
        assertNull(viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onRepetirCambia_guardaYBorraElError() {
        viewModel.onGuardar(idUsuario = 1L)
        viewModel.onRepetirCambia("Clave#2026")

        assertEquals("Clave#2026", viewModel.uiState.value.repetir)
        assertNull(viewModel.uiState.value.errorRepetir)
    }

    @Test
    fun onGuardar_conTodoVacio_muestraLosTresErrores() {
        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("Escribe tu contraseña actual", viewModel.uiState.value.errorActual)
        assertEquals("La contraseña es obligatoria", viewModel.uiState.value.errorNueva)
        assertEquals("Repite la nueva contraseña", viewModel.uiState.value.errorRepetir)
    }

    @Test
    fun onGuardar_sinClaveActual_pideLaActual() {
        viewModel.onNuevaCambia("Clave#2026")
        viewModel.onRepetirCambia("Clave#2026")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("Escribe tu contraseña actual", viewModel.uiState.value.errorActual)
        assertNull(viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onGuardar_conClaveMuyCorta_muestraError() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("Ab#1")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("Debe tener al menos 8 caracteres", viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onGuardar_conClaveSinMayuscula_muestraError() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("clave#2026")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("Debe incluir al menos una mayúscula", viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onGuardar_conClaveSinNumero_muestraError() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("Clave#abcd")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("Debe incluir al menos un número", viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onGuardar_conClaveSinCaracterEspecial_muestraError() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("Clave2026")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals(
            "Debe incluir al menos un carácter especial (por ejemplo @, # o !)",
            viewModel.uiState.value.errorNueva
        )
    }

    @Test
    fun onGuardar_conClaveIgualALaActual_muestraError() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("Clave#2025")

        viewModel.onGuardar(idUsuario = 1L)

        assertEquals("La nueva contraseña debe ser distinta a la actual", viewModel.uiState.value.errorNueva)
    }

    @Test
    fun onGuardar_conClavesDistintas_muestraQueNoCoinciden() {
        viewModel.onActualCambia("Clave#2025")
        viewModel.onNuevaCambia("Clave#2026")
        viewModel.onRepetirCambia("Otra#2026")

        viewModel.onGuardar(idUsuario = 1L)

        assertNull(viewModel.uiState.value.errorNueva)
        assertEquals("Las contraseñas no coinciden", viewModel.uiState.value.errorRepetir)
    }

    @Test
    fun onGuardar_conErrores_noMarcaGuardandoNiCambiada() {
        viewModel.onGuardar(idUsuario = 1L)

        assertFalse(viewModel.uiState.value.guardando)
        assertFalse(viewModel.uiState.value.cambiada)
    }
}
