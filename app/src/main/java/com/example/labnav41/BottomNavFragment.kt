package com.example.labnav41

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.labnav41.databinding.FragmentBottomNavBinding

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"

/**
 * A simple [Fragment] subclass.
 * Use the [BottomNavFragment.newInstance] factory method to
 * create an instance of this fragment.
 */
class BottomNavFragment : Fragment() {
    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
// The host Activity tells us which page it is
        val host = requireActivity() as BottomNavHost
// 1. Highlight the item of the current page (before attaching the listener)
        binding.bottomNav.selectedItemId = host.selectedNavItem
// 2. Open another page when a different item is tapped
        binding.bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId != host.selectedNavItem) {
                val target = when (item.itemId) {
                    R.id.nav_profile -> ProfileActivity::class.java
                    R.id.nav_settings -> SettingsActivity::class.java
                    else -> MainActivity::class.java
                }
                startActivity(
                    Intent(requireContext(), target)
                        .addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
                )
                requireActivity().finish()
            }
            true
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}