package com.example.notesmvvmroom.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.lifecycle.Lifecycle
import androidx.navigation.findNavController
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.notesmvvmroom.MainActivity
import com.example.notesmvvmroom.R
import com.example.notesmvvmroom.adaptor.NoteAdapter
import com.example.notesmvvmroom.databinding.FragmentHomeBinding
import com.example.notesmvvmroom.model.Note
import com.example.notesmvvmroom.viewmodal.NoteViewModal

class HomeFragment : Fragment(R.layout.fragment_home), SearchView.OnQueryTextListener, MenuProvider {
    private var homeBinding: FragmentHomeBinding? = null
    private val binding get() = homeBinding!! // we only use this line to remove ? from var. because we know, this have to use only in oncreate so we dont need to check the null because we intialize in oncreate and destroy in ondestroy
    private lateinit var notesViewModal: NoteViewModal
    private lateinit var noteAdapter: NoteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        homeBinding = FragmentHomeBinding.inflate(
            inflater,
            container,
            false
        )  // we pass container ininflate() because frag manager use it to calculate dimensions in parent to display this frag
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuHost: MenuHost = requireActivity()//When you call getActivity() (or requireActivity()) inside a fragment, it returns the Activity instance that the fragment is currently attached to.menu host need this to run on that activity beca it belongs to activity
        menuHost.addMenuProvider(this, viewLifecycleOwner, Lifecycle.State.RESUMED)//Here: menuHost is your activity acting as the menu host. and viewLifecycleOwner define the life of menu oncreate -> on destroy ,then Lifecycle.State.RESUMED this define when to resume or show b/t oncreate - ondestroy  ususally activate in on Onresume()
//provider → usually your fragment, lifecycleOwner → controls when the menu is active, usually viewLifecycleOwner in a fragment.
        notesViewModal = (activity as MainActivity).noteViewModal //This line simply lets you access the Activity’s variables and functions from inside the Fragment.
        setupHomeRecyclerView()
        //Inside a Fragment, activity means the Activity that the fragment is currently attached to. so use = as  + the activity name which have to connect
        binding.addNoteFab.setOnClickListener {

            it.findNavController().navigate(R.id.action_homeFragment_to_addNoteFragment)
        }
    }

    private fun updateUI(note: List<Note>?) {
        if (note != null) {
            if (note.isNotEmpty()) {
                binding.emptyNotesImage.visibility = View.GONE
                binding.homeRecyclerView.visibility = View.VISIBLE
            } else {
                binding.emptyNotesImage.visibility = View.VISIBLE
                binding.homeRecyclerView.visibility = View.GONE
            }
        }
    }

    private fun setupHomeRecyclerView() {
        noteAdapter = NoteAdapter()
        binding.homeRecyclerView.apply {
            layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
            setHasFixedSize(true)
            adapter = noteAdapter

        }
        activity?.let {//Inside a Fragment, activity means the Activity that the Fragment is currently attached to (e.g. MainActivity).The ?. means it might be null > let { ... } means runs the code"Only run this code if my fragment is attached to its activity."
            //.observe(viewLifecycleOwner) = “Whenever the notes list changes, automatically run this block of code.”
            notesViewModal.getAllNotes().observe(viewLifecycleOwner) { note ->
                    noteAdapter.differ.submitList(note)//lambda { note -> ... } is triggered every time the data updates.
                    updateUI(note)
                }
        }
    }

    private fun searchNote (query: String?){
        val searchQuery = "$query"
        notesViewModal.searchNote(searchQuery).observe(this){list ->
            noteAdapter.differ.submitList(list)
        }
    }
    override fun onQueryTextSubmit(query: String?): Boolean {
       return false
    }

    override fun onQueryTextChange(newText: String?): Boolean {
      if (newText!=null){
          searchNote(newText)
      }
        return true
    }

    override fun onDestroy() {
        super.onDestroy()
    homeBinding=null
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menu.clear()//This line clears any previous menu items from other fragments.
        menuInflater.inflate(
            R.menu.home_menu,
            menu
        )// here is the menu object created by:inflater which is use below to find menu widget
        val menuSearch =
            menu.findItem(R.id.searchMenu).actionView as SearchView  // we write these code to attatch the search widget to the search icon
        menuSearch.isSubmitButtonEnabled =
            false//Useful if you want the search to update automatically while typing, instead of requiring the user to press “submit”.
        menuSearch.setOnQueryTextListener(this)

    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        return false
    }
}