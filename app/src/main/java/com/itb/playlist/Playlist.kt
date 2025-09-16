package com.itb.playlist

class Playlist (val nombre :String = "Lista de canciones anonima") {
    var playlist = mutableListOf<Cancion>()

    fun anyadirCancion(cancion:Cancion){
        playlist.add(cancion)
    }
    fun mostrarListaCanciones(){
        print(" ---- PLaylist : $nombre \n")
        playlist.forEach { cancion ->  println(cancion.mostrarDetalle()) }
    }
}