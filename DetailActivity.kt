package com.rasyit.posttest7_111

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.rasyit.posttest7_111.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Sesuai ID baru
        val toolbar = binding.toolbarDetail
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Book Detail"

        toolbar.setNavigationOnClickListener { finish() }

        val title = intent.getStringExtra("title")
        val originalTitle = intent.getStringExtra("originalTitle")
        val releaseDate = intent.getStringExtra("releaseDate")
        val description = intent.getStringExtra("description")
        val pages = intent.getStringExtra("pages")
        val cover = intent.getStringExtra("cover")

        binding.txtDetailTitleNew.text = title
        binding.txtDetailOriginalTitle.text = originalTitle
        binding.txtDetailReleaseNew.text = releaseDate
        binding.txtDetailDescription.text = description
        binding.txtDetailPagesNew.text = "Pages: $pages"

        Glide.with(this)
            .load(cover)
            .into(binding.imgDetailCover)
    }
}
