package com.example.watch_films.Interface

interface SliderInterface {
    fun watchMovies(position: Int)
    fun addFavoriteMovies(position: Int)
    fun removeFavoriteMovies(id: String)
    fun notifyAddOrRemove()
}