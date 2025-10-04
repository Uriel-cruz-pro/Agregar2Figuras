package com.example.triangulo4a.Presentador
import com.example.triangulo4a.Contratos.ContratoRectangulo
import com.example.triangulo4a.Modelo.RectanguloModelo

class RectanguloPresenter(private val vista: ContratoRectangulo.Vista) : ContratoRectangulo.Presentador {
    private val modelo: ContratoRectangulo.Modelo = RectanguloModelo()

    override fun area(base: Float, altura: Float) {
        val area = modelo.area(base, altura)
        vista.showArea(area)

    }
    override fun perimetro(base: Float, altura: Float) {
        val perimetro = modelo.perimetro(base, altura)
        vista.showPerimetro(perimetro)

    }

}