package com.example.bposeguros.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FechasTest {


    @Test
    fun hoy_tieneFormatoAnioMesDia() {
        assertTrue(Fechas.hoy().matches(Regex("\\d{4}-\\d{2}-\\d{2}")))
    }

    @Test
    fun ahora_tieneFormatoConHoraYMinutos() {
        assertTrue(Fechas.ahora().matches(Regex("\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}")))
    }

    @Test
    fun haceDias_conCero_esHoy() {
        assertEquals(Fechas.hoy(), Fechas.haceDias(0))
    }

    @Test
    fun haceDias_conUno_estaUnDiaAntesDeHoy() {
        assertEquals(1L, Fechas.diasEntre(Fechas.haceDias(1), Fechas.hoy()))
    }

    @Test
    fun haceAnios_conUno_restaUnAnio() {
        val anioActual = Fechas.hoy().take(4).toInt()

        assertEquals(anioActual - 1, Fechas.haceAnios(1).take(4).toInt())
    }


    @Test
    fun desdeTextoUsuario_convierteDiaMesAnioAAnioMesDia() {
        assertEquals("2026-12-25", Fechas.desdeTextoUsuario("25-12-2026"))
    }

    @Test
    fun desdeTextoUsuario_ignoraEspaciosDeLosExtremos() {
        assertEquals("2026-12-25", Fechas.desdeTextoUsuario("  25-12-2026 "))
    }

    @Test
    fun desdeTextoUsuario_conFechaInexistente_devuelveNull() {
        assertNull(Fechas.desdeTextoUsuario("31-02-2026"))
    }

    @Test
    fun desdeTextoUsuario_conTextoQueNoEsFecha_devuelveNull() {
        assertNull(Fechas.desdeTextoUsuario("hola"))
    }


    @Test
    fun paraMostrar_conNull_muestraGuion() {
        assertEquals("—", Fechas.paraMostrar(null))
    }

    @Test
    fun paraMostrar_conTextoVacio_muestraGuion() {
        assertEquals("—", Fechas.paraMostrar(""))
    }

    @Test
    fun paraMostrar_conSoloFecha_laDaVuelta() {
        assertEquals("25-12-2026", Fechas.paraMostrar("2026-12-25"))
    }

    @Test
    fun paraMostrar_conFechaYHora_dejaLaHora() {
        assertEquals("25-12-2026 14:30", Fechas.paraMostrar("2026-12-25 14:30"))
    }

    @Test
    fun paraMostrar_conFormatoRaro_devuelveElTextoOriginal() {
        assertEquals("hola", Fechas.paraMostrar("hola"))
    }

    @Test
    fun paraCampo_conTextoVacio_devuelveVacio() {
        assertEquals("", Fechas.paraCampo(""))
    }

    @Test
    fun paraCampo_conFecha_laDaVuelta() {
        assertEquals("25-12-2026", Fechas.paraCampo("2026-12-25"))
    }


    @Test
    fun diasEntre_dentroDelMismoMes_cuentaLosDias() {
        assertEquals(30L, Fechas.diasEntre("2026-01-01", "2026-01-31"))
    }

    @Test
    fun diasEntre_mismaFecha_esCero() {
        assertEquals(0L, Fechas.diasEntre("2026-05-10", "2026-05-10"))
    }

    @Test
    fun diasEntre_ignoraLaHoraDelTexto() {
        assertEquals(2L, Fechas.diasEntre("2026-05-10 08:00", "2026-05-12 23:59"))
    }


    @Test
    fun desdeMilisegundos_conCero_esElInicioDeLaEpoca() {
        assertEquals("1970-01-01", Fechas.desdeMilisegundos(0L))
    }

    @Test
    fun aMilisegundos_deUnDiaDespuesDeLaEpoca_esUnDiaEnMilisegundos() {
        assertEquals(86_400_000L, Fechas.aMilisegundos("1970-01-02"))
    }

    @Test
    fun aMilisegundos_conTextoInvalido_devuelveNull() {
        assertNull(Fechas.aMilisegundos("hola"))
    }

    @Test
    fun aMilisegundos_yDesdeMilisegundos_sonInversas() {
        val milisegundos = Fechas.aMilisegundos("2026-05-10")!!

        assertEquals("2026-05-10", Fechas.desdeMilisegundos(milisegundos))
    }


    @Test
    fun mesesEntre_incluyeLosDosMesesDeLosExtremos() {
        val meses = Fechas.mesesEntre("2026-01-15", "2026-03-20")

        assertEquals(3, meses.size)
        assertEquals(Fechas.aMilisegundos("2026-01-01"), meses.first())
        assertEquals(Fechas.aMilisegundos("2026-03-01"), meses.last())
    }

    @Test
    fun mesesEntre_dentroDelMismoMes_devuelveUnSoloMes() {
        assertEquals(1, Fechas.mesesEntre("2026-05-01", "2026-05-28").size)
    }

    @Test
    fun mesesEntre_conFechaInvalida_devuelveListaVacia() {
        assertTrue(Fechas.mesesEntre("hola", "2026-05-28").isEmpty())
    }

    @Test
    fun nombreMes_devuelveMesYAnioConMayuscula() {
        val marzo = Fechas.aMilisegundos("2026-03-01")!!

        assertEquals("Marzo 2026", Fechas.nombreMes(marzo))
    }

    @Test
    fun anioDe_devuelveElAnio() {
        assertEquals(2026, Fechas.anioDe(Fechas.aMilisegundos("2026-05-10")!!))
    }

    @Test
    fun numeroDeMes_devuelveElNumeroDelMes() {
        assertEquals(5, Fechas.numeroDeMes(Fechas.aMilisegundos("2026-05-10")!!))
    }

    @Test
    fun inicioDeMes_devuelveElPrimerDiaDelMes() {
        val mitadDeMes = Fechas.aMilisegundos("2026-05-10")!!

        assertEquals(Fechas.aMilisegundos("2026-05-01"), Fechas.inicioDeMes(mitadDeMes))
    }

    @Test
    fun nombreDelMes_devuelveElNombreConMayuscula() {
        assertEquals("Enero", Fechas.nombreDelMes(1))
        assertEquals("Diciembre", Fechas.nombreDelMes(12))
    }


    @Test
    fun rangoDelPeriodo_sinMes_cubreElAnioCompleto() {
        assertEquals("2026-01-01" to "2026-12-31", Fechas.rangoDelPeriodo(2026, null))
    }

    @Test
    fun rangoDelPeriodo_conMesDe31Dias_terminaElDia31() {
        assertEquals("2026-01-01" to "2026-01-31", Fechas.rangoDelPeriodo(2026, 1))
    }

    @Test
    fun rangoDelPeriodo_febreroNormal_terminaElDia28() {
        assertEquals("2026-02-01" to "2026-02-28", Fechas.rangoDelPeriodo(2026, 2))
    }

    @Test
    fun rangoDelPeriodo_febreroBisiesto_terminaElDia29() {
        assertEquals("2024-02-01" to "2024-02-29", Fechas.rangoDelPeriodo(2024, 2))
    }
}
