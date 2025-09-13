package com.example.guide_app.utils

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.guide_app.R
import com.example.guide_app.entities.Place

class PlaceAdapter(private val placeList: List<Place>) : RecyclerView.Adapter<PlaceAdapter.PlaceViewHolder>() {

    class PlaceViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titleText: TextView = itemView.findViewById(R.id.place_name)
        val descriptionText: TextView = itemView.findViewById(R.id.place_description)
        val ratingText: TextView = itemView.findViewById(R.id.place_rating)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaceViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_place, parent, false)
        return PlaceViewHolder(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: PlaceViewHolder, position: Int) {
        val place = placeList[position]
        holder.titleText.text = place.title
        holder.descriptionText.text = place.description
        holder.ratingText.text = "★ ${place.averageRating}"
    }

    override fun getItemCount(): Int = placeList.size
}
