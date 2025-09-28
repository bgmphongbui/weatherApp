package com.example.weatherapp.view.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.weatherapp.R
import com.example.weatherapp.model.note.Note
import com.example.weatherapp.view.item.TakeNote

class TakeNoteCastAdapter(private val data: List<Note>) :
    RecyclerView.Adapter<TakeNoteCastAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title = view.findViewById<TextView>(R.id.tvTitle)
        val dateTime = view.findViewById<TextView>(R.id.tvDateTime)
        val content = view.findViewById<TextView>(R.id.tvContent)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.card_note, parent, false
        )
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = data[position]
        holder.title.text = item.title
        holder.dateTime.text = item.dateTime
        holder.content.text = item.content
    }

    override fun getItemCount(): Int = data.size
}