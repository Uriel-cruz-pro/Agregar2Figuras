package com.example.triangulo4a.Presentador

import com.example.triangulo4a.Contratos.ContratoCuadrado
import com.example.triangulo4a.Modelo.CuadradoModelo

class CuadradoPresenter(private val vista: ContratoCuadrado.Vista) : ContratoCuadrado.Presentador {
    private val modelo: ContratoCuadrado.Modelo = CuadradoModelo()
    override fun area(lado: Float) {
        val area = modelo.area(lado)
        vista.showArea(area)
    }
    override fun perimetro(lado: Float) {
        val perimetro = modelo.perimetro(lado)
        vista.showPerimetro(perimetro)

    }
}