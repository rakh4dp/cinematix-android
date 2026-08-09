package com.app.cinematix.v1

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.app.cinematix.v1.databinding.FragmentMoviesBinding
import com.app.cinematix.v1.utils.DummyData

class MoviesFragment : Fragment() {

    private var _binding: FragmentMoviesBinding? = null
    private val binding get() = _binding!!
    private var movieType: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            movieType = it.getString("MOVIE_TYPE")
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupMovies(movieType)

        binding.ivBack.setOnClickListener {
            if (requireActivity() is MainActivity) {
                (requireActivity() as MainActivity).navigateToHome()
            }
        }
    }

    private fun setupMovies(type: String?) {
        binding.ivBack.visibility = View.VISIBLE
        binding.tvMoviesTitle.text = "MOVIES"
        
        val isComingSoon = type == "COMING_SOON"
        val selectedTabIndex = if (isComingSoon) 1 else 0
        val tab = binding.tabLayoutMovies.getTabAt(selectedTabIndex)
        tab?.select()

        loadMoviesForTab(selectedTabIndex)

        binding.tabLayoutMovies.addOnTabSelectedListener(object : com.google.android.material.tabs.TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: com.google.android.material.tabs.TabLayout.Tab?) {
                loadMoviesForTab(tab?.position ?: 0)
            }
            override fun onTabUnselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
            override fun onTabReselected(tab: com.google.android.material.tabs.TabLayout.Tab?) {}
        })
    }

    private fun loadMoviesForTab(position: Int) {
        val movies = if (position == 1) {
            DummyData.comingSoonMovies
        } else {
            DummyData.nowPlayingMovies
        }
        
        binding.rvAllMovies.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = AllMoviesAdapter(movies)
        }
    }

    fun setMovieType(type: String?) {
        movieType = type
        if (_binding != null) {
            setupMovies(type)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
