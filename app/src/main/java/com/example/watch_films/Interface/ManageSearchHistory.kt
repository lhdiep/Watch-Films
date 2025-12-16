package com.example.watch_films.Interface

interface ManageSearchHistory {
    fun checkedItem(position: Int)
    fun unCheckedItem(position: Int)
    fun holdItem(position: Int)
}