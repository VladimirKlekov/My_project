package ru.vk.myproject.ui.maps

import android.os.Bundle
import android.preference.PreferenceManager
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import org.osmdroid.config.Configuration
import org.osmdroid.tileprovider.tilesource.TileSourceFactory
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker
import android.location.Address
import androidx.appcompat.widget.SearchView
import android.widget.Toast
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentOpenFreeMapBinding
import java.util.Locale
import kotlin.collections.isNotEmpty
import org.osmdroid.bonuspack.location.GeocoderNominatim


class OpenFreeMapFragment : Fragment() {
    private var _binding: FragmentOpenFreeMapBinding? = null
    private val binding get() = _binding!!
    private var mapView: MapView? = null
    private var searchMarker: Marker? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOpenFreeMapBinding.inflate(inflater, container, false)
        val ctx = requireContext().applicationContext

        Configuration.getInstance().load(ctx, PreferenceManager.getDefaultSharedPreferences(ctx))
        Configuration.getInstance().userAgentValue = requireContext().packageName



        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_openFreeMapFragment_to_mapsFragment)
        }
        binding.mapView.apply {
            setTileSource(TileSourceFactory.MAPNIK)
            setMultiTouchControls(true)


            controller.setZoom(18.0)
            val startPoint = GeoPoint(59.6076, 39.5731)
            controller.setCenter(startPoint)

            val marker = Marker(this)
            marker.position = startPoint
            marker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            marker.title = "Секретный остров"
            overlays.add(marker)


        }

        binding.searchButton.setOnClickListener {
            val query = binding.mapSearchEditText.text.toString().trim()
            if (query.isNotEmpty()) {
                searchLocation(query)
            }
        }
    }


    private fun searchLocation(query: String) {
        viewLifecycleOwner.lifecycleScope.launch(Dispatchers.IO) {
            try {
                val geocoder = GeocoderNominatim(Locale("ru"), requireContext().packageName)
                val results: List<Address> = geocoder.getFromLocationName(query, 5)

                withContext(Dispatchers.Main) {
                    if (results.isNotEmpty()) {
                        val address = results[0]
                        val point = GeoPoint(address.latitude, address.longitude)
                        moveToLocation(point, address.getAddressLine(0) ?: query)
                    } else {
                        Toast.makeText(requireContext(), "Ничего не найдено", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    Toast.makeText(
                        requireContext(),
                        "Ошибка поиска: ${e.message}",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    private fun moveToLocation(point: GeoPoint, title: String) {
        val map = mapView ?: return

        searchMarker?.let { map.overlays.remove(it) }

        val marker = Marker(map).apply {
            position = point
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            this.title = title
        }
        searchMarker = marker
        map.overlays.add(marker)
        marker.showInfoWindow()

        map.controller.animateTo(point)
        map.controller.setZoom(15.0)
        map.invalidate()
    }


    override fun onResume() {
        super.onResume()
        mapView?.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView?.onPause()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView?.onDetach()
        mapView = null
        _binding = null
    }
}