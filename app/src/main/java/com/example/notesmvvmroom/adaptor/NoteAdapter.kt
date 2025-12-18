package com.example.notesmvvmroom.adaptor

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.navigation.findNavController
import androidx.recyclerview.widget.AsyncListDiffer
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.notesmvvmroom.databinding.NoteLayoutBinding
import com.example.notesmvvmroom.fragment.HomeFragmentDirections
import com.example.notesmvvmroom.model.Note


class NoteAdapter: RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
val binding = NoteLayoutBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return NoteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val currentNote = differ.currentList[position]              // AsyncListDiffer provide the updated and latest data
        holder.itemBinding.notetitle.text = currentNote.noteTitle   //set the data from currentNote
        holder.itemBinding.notedisc.text = currentNote.noteDesc

        holder.itemView.setOnClickListener {
            val direction = HomeFragmentDirections.actionHomeFragmentToEditNoteFragment(currentNote)
            it.findNavController().navigate(direction)
        }
    }

    override fun getItemCount(): Int {
         return differ.currentList.size  //get item count is used to check how many element present in list so that the recycler can calculate how many times he has to call onbind and viewholder fun
    }

    class NoteViewHolder(val itemBinding: NoteLayoutBinding): RecyclerView.ViewHolder(itemBinding.root)

        private val differCallback = object : DiffUtil.ItemCallback<Note>(){   //“I want a callback for DiffUtil that will compare items of type Note.”
            override fun areItemsTheSame(oldItem: Note, newItem: Note): Boolean {
                return oldItem.id==newItem.id&&oldItem.noteDesc==newItem.noteDesc&&oldItem.noteTitle==newItem.noteTitle
            }

            override fun areContentsTheSame(oldItem: Note, newItem: Note): Boolean {
                return oldItem==newItem

            }
        }
        val differ = AsyncListDiffer(this,differCallback)


}