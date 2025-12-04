package com.rasyit.posttest7_111

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.rasyit.posttest7_111.databinding.ItemBookBinding

class BookAdapter(private var list: List<Book>)
    : RecyclerView.Adapter<BookAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = list[position]
        holder.bind(book)

        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailActivity::class.java)

            intent.putExtra("title", book.title)
            intent.putExtra("originalTitle", book.originalTitle)
            intent.putExtra("releaseDate", book.releaseDate)
            intent.putExtra("description", book.description)
            intent.putExtra("pages", book.pages?.toString())
            intent.putExtra("cover", book.cover)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size

    inner class ViewHolder(val binding: ItemBookBinding)
        : RecyclerView.ViewHolder(binding.root) {

        fun bind(book: Book) {
            binding.txtItemTitle.text = book.title
            binding.txtItemRelease.text = book.releaseDate

            Glide.with(binding.root.context)
                .load(book.cover)
                .into(binding.imgItemCover)
        }
    }
}
