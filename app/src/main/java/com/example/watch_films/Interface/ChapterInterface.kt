package com.example.watch_films.Interface

import com.example.watch_films.Data.ListMovieChapter

interface ChapterInterface {
    fun goiSukien (pos: Int, list: MutableList<ListMovieChapter>)
}