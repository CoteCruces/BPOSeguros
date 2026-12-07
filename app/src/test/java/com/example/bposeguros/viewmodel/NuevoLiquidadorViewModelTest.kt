package com.example.bposeguros.viewmodel

import android.app.Application
import com.example.bposeguros.model.Rol
import com.example.bposeguros.model.Usuario
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

class NuevoLiquidadorViewModelTest {

    private lateinit var viewModel: NuevoLiquidadorViewModel
    private val analista = Usuario(id = 14L, rolId = Rol.ID_ANALISTA)

    @Before
    fun preparar() {
        viewModel = NuevoLiquidadorViewModel(Application())
    }

    @Test
    fun alPartir_elFormularioEstaVacio() {
        val estado = viewModel.uiState.value

        assertEquals("", estado.rut)
        assertEquals("", estado.nombre)
        assertEquals("", estado.correo)
        assertNull(estado.equipoElegido)
        assertFalse(estado.liquidadorCreado)
    }

    @Test
    fun onRutCambia_guardaElRutYBorraElError() {
        viewModel.onCrear(analista)
        viewModel.onRutCambia("15.842.371-5")

        assertEquals("15.842.371-5", viewModel.uiState.value.rut)
        assertNull(viewModel.uiState.value.errorRut)
    }

    @Test
    fun onNombreCambia_guardaElNombreYBorraElError() {
        viewModel.onCrear(analista)
        viewModel.onNombreCambia("Paulina Fernández")

        assertEquals("Paulina Fernández", viewModel.uiState.value.nombre)
        assertNull(viewModel.uiState.value.errorNombre)
    }

    @Test
    fun onCorreoCambia_quitaLosEspacios() {
        viewModel.onCorreoCambia(" paulina@correo.cl ")

        assertEquals("paulina@correo.cl", viewModel.uiState.value.correo)
    }

    @Test
    fun onEquipoElegido_guardaLaPosicionYBorraElError() {
        viewModel.onCrear(analista)                  // provoca "Elige el equipo..."
        viewModel.onEquipoElegido(0)

        assertEquals(0, viewModel.uiState.value.equipoElegido)
        assertNull(viewModel.uiState.value.errorEquipo)
    }

    @Test
    fun onCrear_conFormularioVacio_muestraTodosLosErrores() {
        viewModel.onCrear(analista)

        assertEquals("El RUT es obligatorio", viewModel.uiState.value.errorRut)
        assertEquals("El nombre es obligatorio", viewModel.uiState.value.errorNombre)
        assertEquals("El correo es obligatorio", viewModel.uiState.value.errorCorreo)
        assertEquals("Elige el equipo del liquidador", viewModel.uiState.value.errorEquipo)
    }

    @Test
    fun onCrear_siNoEsAnalista_noHaceNada() {
        val asegurado = Usuario(id = 1L, rolId = Rol.ID_ASEGURADO)

        viewModel.onCrear(asegurado)

        assertNull(viewModel.uiState.value.errorRut)
    }

    @Test
    fun onCrear_conRutInvalido_muestraErrorEnElRut() {
        viewModel.onRutCambia("11.111.111-2")

        viewModel.onCrear(analista)

        assertEquals("El RUT no es válido. Revisa el dígito verificador", viewModel.uiState.value.errorRut)
    }

    @Test
    fun onCrear_conUnSoloNombre_pideNombreYApellido() {
        viewModel.onNombreCambia("Paulina")

        viewModel.onCrear(analista)

        assertEquals("Escribe nombre y apellido", viewModel.uiState.value.errorNombre)
    }

    @Test
    fun onCrear_conNumerosEnElNombre_muestraError() {
        viewModel.onNombreCambia("Paulina 123")

        viewModel.onCrear(analista)

        assertEquals("El nombre no puede tener números ni símbolos", viewModel.uiState.value.errorNombre)
    }

    @Test
    fun onCrear_conCorreoInvalido_muestraErrorEnElCorreo() {
        viewModel.onCorreoCambia("paulina.correo.cl")

        viewModel.onCrear(analista)

        assertEquals(
            "Ingresa un correo válido (ejemplo: usuario@dominio.com)",
            viewModel.uiState.value.errorCorreo
        )
    }

    @Test
    fun onCrear_sinEquipo_soloPideElegirEquipo() {
        viewModel.onRutCambia("15.842.371-5")
        viewModel.onNombreCambia("Paulina Fernández")
        viewModel.onCorreoCambia("paulina@correo.cl")

        viewModel.onCrear(analista)

        assertNull(viewModel.uiState.value.errorRut)
        assertNull(viewModel.uiState.value.errorNombre)
        assertNull(viewModel.uiState.value.errorCorreo)
        assertEquals("Elige el equipo del liquidador", viewModel.uiState.value.errorEquipo)
        assertFalse(viewModel.uiState.value.enviando)
    }

    @Test
    fun onLimpiar_devuelveElFormularioAlInicio() {
        viewModel.onNombreCambia("Paulina Fernández")
        viewModel.onEquipoElegido(1)

        viewModel.onLimpiar()

        assertEquals("", viewModel.uiState.value.nombre)
        assertNull(viewModel.uiState.value.equipoElegido)
    }
}
