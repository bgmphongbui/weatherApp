package com.example.weatherapp.view.fragment

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.View
import android.widget.ImageButton
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.weatherapp.R
import com.example.weatherapp.view.adapter.NoteAdapter
import com.example.weatherapp.viewmodel.NoteViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [ListNote.newInstance] factory method to
 * create an instance of this fragment.
 */
class NoteFragment : Fragment(R.layout.fragment_list_note) {

    private lateinit var noteViewModel: NoteViewModel
    private lateinit var adapter: NoteAdapter

    @SuppressLint("MissingInflatedId")
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
////        val popupAdd = inflater.inflate(R.layout.fragment_list_note, container, false)
////        val buttonAdd = popupAdd.findViewById<ImageButton>(R.id.btnAddNew)
////        buttonAdd.setOnClickListener {
////            Log.d("PhongLH15", "button add is clicked")
////            val dialog = AddNoteDialog()
////            dialog.show(childFragmentManager, "AddNoteDialog")
////        }
//        Log.d("PhongLH15","List Note Fragment onCreateView is here")
//        return inflater.inflate(R.layout.fragment_list_note, container, false)
//    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //View Model
        noteViewModel = ViewModelProvider(requireActivity())[NoteViewModel::class.java]

        //RecyclerView setup
        val recyclerView = view.findViewById<RecyclerView>(R.id.listNoteItem)
        //Button Add Note
        val buttonAdd = view.findViewById<ImageButton>(R.id.btnAddNew)
        buttonAdd.setOnClickListener {
            Log.d("PhongLH15", "button add is clicked")
            val dialog = AddNoteDialog()
            dialog.show(childFragmentManager, "AddNoteDialog")
        }

        recyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        adapter = NoteAdapter(
            onDeleteClick = { note -> noteViewModel.delete(note) },
            onEditClick = { note ->
                val dialog = EditNoteDialog(note) { updatedNote ->
                    noteViewModel.update(updatedNote)
                }
                dialog.show(childFragmentManager, "EditNoteDialog")
            },
            onItemClick = { selectedNote ->
                noteViewModel.selectNote(selectedNote)
                (parentFragment as? MainFragment)?.goToDailyJournalPage()

            }
        )
        recyclerView.adapter = adapter

        // Observe LiveData từ ViewModel
        noteViewModel.notes.observe(viewLifecycleOwner) { notes ->
            adapter.setNotes(notes)
        }
        Log.d("PhongLH15 log DB_PATH", context?.getDatabasePath("weather.db")!!.absolutePath)
    }

    override fun onResume() {
        super.onResume()
        Log.d("NoteFragment", "NoteFragment resumed!")
    }

}