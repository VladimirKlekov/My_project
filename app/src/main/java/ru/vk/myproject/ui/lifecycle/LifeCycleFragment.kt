package ru.vk.myproject.ui.lifecycle

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import ru.vk.myproject.classes.TestDefaultLifecycleObserver
import ru.vk.myproject.databinding.FragmentLifeCycleBinding
import kotlin.String
import kotlin.collections.arrayListOf
import kotlin.time.measureTime

class LifeCycleFragment : Fragment() {
    private var _binding: FragmentLifeCycleBinding? = null
    private val binding get() = _binding!!
    private lateinit var listDownloadFragment: ArrayList<String>

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = FragmentLifeCycleBinding.inflate(inflater, container, false)
        listDownloadFragment = arrayListOf()
        val testDefaultLifecycleObserver = TestDefaultLifecycleObserver(requireContext())
        viewLifecycleOwner.lifecycle.addObserver(testDefaultLifecycleObserver)

        val name = "LifeCycleFragment"
        binding.nameFragmentTextView.text = name


        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onCreateView Fragment -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadFragment.add(time)
        binding.descriptionTextView.text = listDownloadFragment.joinToString(separator = "\n")

        return binding.root
    }

    override fun onStart() {
        super.onStart()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onStart Fragment -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadFragment.add(time)
        binding.descriptionTextView.text = listDownloadFragment.joinToString(separator = "\n")
    }

    override fun onStop() {
        super.onStop()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onStop Fragment -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadFragment.add(time)
        binding.descriptionTextView.text = listDownloadFragment.joinToString(separator = "\n")
    }

    override fun onResume() {
        super.onResume()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onResume Fragment -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadFragment.add(time)
        binding.descriptionTextView.text = listDownloadFragment.joinToString(separator = "\n")
    }

    override fun onPause() {
        super.onPause()
        val duration = measureTime {
            Thread.sleep(250)
        }
        val time = "onPause Fragment -> Выполнено за: ${duration.inWholeMilliseconds} мс"
        listDownloadFragment.add(time)
        binding.descriptionTextView.text = listDownloadFragment.joinToString(separator = "\n")
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}