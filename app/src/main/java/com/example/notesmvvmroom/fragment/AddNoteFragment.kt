package com.example.notesmvvmroom.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import com.example.notesmvvmroom.MainActivity
import com.example.notesmvvmroom.R
import com.example.notesmvvmroom.databinding.FragmentAddNoteBinding
import com.example.notesmvvmroom.model.Note
import com.example.notesmvvmroom.viewmodal.NoteViewModal

class AddNoteFragment : Fragment(R.layout.fragment_add_note), MenuProvider{

private var addNoteBinding : FragmentAddNoteBinding? = null // set null by default.because assign in onreate
    private val binding get() = addNoteBinding!!  // !! it means must be note null if null then not assign

    private lateinit var notesViewModal: NoteViewModal
    private lateinit var addNoteView : View

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        addNoteBinding = FragmentAddNoteBinding.inflate(inflater,container,false) // we not use layout inflater because this oncreate fun whil get it in parameter so need to get it
        // in fragment if we have to inflate the view we must use this parameter in the inflate fun that may vary in activity and adapter inflate fun
        return binding.root  // you can also use addnoteBinding? instead of binding
        //when the frag manager give an action to set this fragment onmain screen this oncreate fun runs and return the root view of frag that should set on the main activity container
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost : MenuHost = requireActivity()
        menuHost.addMenuProvider(this,viewLifecycleOwner, Lifecycle.State.RESUMED)

        notesViewModal = (activity as MainActivity).noteViewModal
        addNoteView = view//view is the fragment’s root view, automatically created by onCreateView() and passed to onViewCreated(view, savedInstanceState).

    }

    private fun saveNote(view:View){  //we call these fun in onemenuitemselect which need a view
      val noteTitle = binding.addnotetitle.text.toString().trim()//.trim() Removes any extra spaces from the start and end of that string
        val noteDesc = binding.addnotedescription.text.toString().trim()

        if(noteTitle.isNotEmpty()){
            val note = Note(0,noteTitle,noteDesc)
            notesViewModal.addNote(note)

            Toast.makeText(addNoteView.context,"Note Saved" , Toast.LENGTH_SHORT).show()
            view.findNavController().popBackStack(R.id.homeFragment,false)
        } else{
            Toast.makeText(addNoteView.context,"please enter note title", Toast.LENGTH_SHORT).show()
        }

    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menu.clear()
        menuInflater.inflate(R.menu.menu_add_note,menu) //we use menu at the end because the inflate() give it to the Menu which is definr in fun parameter
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return when (menuItem.itemId){
            R.id.saveMenu -> {
                saveNote(addNoteView)
                true
            }
            else -> false
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        addNoteBinding = null
    }

}
