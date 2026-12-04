package ru.vk.myproject.ui

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.GravityCompat
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.navigation.NavigationView
import dagger.hilt.android.AndroidEntryPoint
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentMainBinding
import ru.vk.myproject.ui.lifecycle.LifeCycleActivity

@AndroidEntryPoint
class MainFragment : Fragment(), NavigationView.OnNavigationItemSelectedListener {
    private var _binding: FragmentMainBinding? = null
    private val binding
        get() = _binding!!
    private lateinit var drawerLayout: DrawerLayout
    private lateinit var navigationView: NavigationView


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        forNavigationMenu()

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.containerTopAppBar.navigationViewOpenMenuButton.setOnClickListener {
            drawerLayout.openDrawer(GravityCompat.START)
        }

        binding.containerTopAppBar.exitAppButton.setOnClickListener{
            activity?.finishAffinity()
            System.exit(0)
        }
    }

    private fun forNavigationMenu() {
        navigationView = requireActivity().findViewById(R.id.navigationView)
        navigationView.setNavigationItemSelectedListener(this)
        drawerLayout = requireActivity().findViewById(R.id.appDrawerLayout)

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }


    override fun onNavigationItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {
            R.id.contentProviderItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_contentProviderMenuFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.broadcastReceiveItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_broadcastReceiveFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }
            R.id.coroutinesItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_coroutinesFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.serverItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_serverFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.okhttpRetrofitItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_okhttpRetrofitFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.koinItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_koinFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.rxJavaItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_rxJavaFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.serviceItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_serviceFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.lifeCycleItemMenu -> {
                val intent = Intent(requireContext(), LifeCycleActivity::class.java)
                startActivity(intent)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.mapItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_mapsFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            R.id.settingsItemMenu -> {
                findNavController().navigate(R.id.action_mainFragment_to_settingsFragment)
                drawerLayout.closeDrawer(GravityCompat.START)
                return true
            }

            else -> return false
        }
    }
}