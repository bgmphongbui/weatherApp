package com.example.weatherapp.view.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.view.menu.MenuView
import androidx.recyclerview.widget.RecyclerView
import com.example.weatherapp.R
import com.example.weatherapp.model.note.Note


class NoteAdapter(
    private val onDeleteClick: (Note) -> Unit, // callback cho sự kiện xóa
    private val onEditClick: (Note) -> Unit,
    private val onItemClick: (Note) -> Unit
) : RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private var notes: List<Note> = emptyList()

    inner class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val title: TextView = itemView.findViewById(R.id.tvTitle)
        val content: TextView = itemView.findViewById(R.id.tvContent)
        val dateTime: TextView = itemView.findViewById(R.id.tvDateTime)
        val btnDelete: ImageView = itemView.findViewById(R.id.btnDelNote)

        val btnEdit: ImageView = itemView.findViewById(R.id.btnEditNote)

        fun bind(note: Note) {
            title.text = note.title
            content.text = note.content
            dateTime.text = note.dateTime

            // Xử lý sự kiện
            btnDelete.setOnClickListener { onDeleteClick(note) }
            btnEdit.setOnClickListener { onEditClick(note) }
            itemView.setOnClickListener { onItemClick(note) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.card_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note = notes[position]
        holder.bind(note)
        holder.btnEdit.setOnClickListener {
            onEditClick(note)
        }
    }

    override fun getItemCount(): Int {
        return notes.size
    }

    @SuppressLint("NotifyDataSetChanged")
    fun setNotes(newNotes: List<Note>) {
        this.notes = newNotes
        notifyDataSetChanged()// có thể thay bằng DiffUtil để tối ưu hiệu suất
    }
}
