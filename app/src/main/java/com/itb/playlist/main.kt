package com.itb.playlist

fun main() {
    // crea la variable playList que representa eñ reproductor de musica
    val playlist = Playlist("Canciones fav")
    //val playlist = Playlist()


    // creacio de dos canciones con nombre y duracion
    val cancionAfterHours = Cancion("After hours", 4.0)
    val cancionFall4You = Cancion("Fall for you",4.30)


    // añadimos las canciones en la lista de reproduccion
    playlist.anyadirCancion(cancionAfterHours)
    playlist.anyadirCancion(cancionFall4You)


    // mostramos al usuario la informacion de las canciones de la lista
    playlist.mostrarListaCanciones()
}