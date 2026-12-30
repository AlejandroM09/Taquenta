package com.example.taquenta.modelo

enum class Seccion{
    TACOS, ANTOJOS,BEBIDAS
}

data class Producto(val nombre: String,val precio:Int,val seccion: Seccion)


