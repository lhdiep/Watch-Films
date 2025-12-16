package com.example.watch_films.Adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.watch_films.Data.Film
import com.example.watch_films.FilmListCategoryFragment
import com.example.watch_films.Fragment.CommentFragment

class ViewPagerAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle, val nameCategory: String, val list: ArrayList<Film>, val movieId: String, val userId: String) : FragmentStateAdapter(fragmentManager, lifecycle){
    override fun getItemCount(): Int {
        return 2
    }

    override fun createFragment(position: Int): Fragment {
        return when(position) {
            // cái này để hiển thị tab theo Fragment
            0 -> FilmListCategoryFragment(nameCategory, list, userId)
            else -> CommentFragment(movieId, userId.toString())
        }
    }
}