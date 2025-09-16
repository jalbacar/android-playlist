package com.itb.playlist

data class Cancion(val nombre:String, val duracion: Double) {

    fun mostrarDetalle(): String {
        return " Titulo : ${nombre} Duracion: ${duracion}"
    }
}