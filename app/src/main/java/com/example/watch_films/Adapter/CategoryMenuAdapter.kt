package com.example.watch_films.Adapter
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.watch_films.Data.Category
import com.example.watch_films.Interface.ChooseCayegoryInterface
import com.example.watch_films.MainActivity
import com.example.watch_films.R
import com.example.watch_films.SignInActivity

class CategoryMenuAdapter(val list: MutableList<Category>, val click: ChooseCayegoryInterface) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    class FilmViewHolder(item: View):RecyclerView.ViewHolder(item)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_category_menu, parent, false)
        return FilmViewHolder(view)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        holder.itemView.apply {
            val tvItemCategory = findViewById<TextView>(R.id.tvItemCategory)
            tvItemCategory.text = list[position].categoryName.toString()
            tvItemCategory.setOnClickListener {
                click.clickCategory(position)
            }
        }
    }

    override fun getItemCount(): Int = list.size
}