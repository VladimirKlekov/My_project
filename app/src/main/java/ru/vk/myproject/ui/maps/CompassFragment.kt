package ru.vk.myproject.ui.maps

import android.content.Context
import android.content.pm.ActivityInfo
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.view.animation.RotateAnimation
import androidx.navigation.fragment.findNavController
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentCompassBinding


class CompassFragment : Fragment(), SensorEventListener {
    private var _binding:FragmentCompassBinding? =null
    private val binding get() = _binding!!

    var manager: SensorManager? = null
    var current_degree: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View{
    _binding = FragmentCompassBinding.inflate(inflater, container, false)
        binding.degreeTextView.text = "0"

        manager = requireActivity().getSystemService(Context.SENSOR_SERVICE) as SensorManager


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_compassFragment_to_mapsFragment)
        }
    }


    override fun onResume() {
        super.onResume()
        manager?.registerListener(
            this,
            manager?.getDefaultSensor(Sensor.TYPE_ORIENTATION),
            SensorManager.SENSOR_DELAY_GAME
        )

    }

    override fun onPause() {
        super.onPause()
        manager?.unregisterListener(this)
    }

    override fun onAccuracyChanged(p0: Sensor?, p1: Int) {

    }

    override fun onSensorChanged(p0: SensorEvent?) {
        val degree: Int = p0?.values?.get(0)?.toInt()!!
        binding.degreeTextView.text = degree.toString()
        val rotationAnim = RotateAnimation(
            current_degree.toFloat(), (-degree).toFloat(), Animation.RELATIVE_TO_SELF,
            0.5f, Animation.RELATIVE_TO_SELF, 0.5f
        )
        rotationAnim.duration = 210
        rotationAnim.fillAfter = true
        current_degree = -degree
        binding.dinamicImageView.startAnimation(rotationAnim)

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
        requireActivity().requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR
    }
}