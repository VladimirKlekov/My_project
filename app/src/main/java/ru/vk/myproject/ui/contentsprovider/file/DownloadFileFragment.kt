package ru.vk.myproject.ui.contentsprovider.file

import android.os.Build
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.RequiresApi
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import ru.vk.myproject.R
import ru.vk.myproject.adapter.ContactsAdapter
import ru.vk.myproject.adapter.DownloadFileAdapter
import ru.vk.myproject.databinding.FragmentDownloadFileBinding
import ru.vk.myproject.viewmodel.contentsprovider.file.DownloadFileViewModel

class DownloadFileFragment : Fragment() {
    private var _binding: FragmentDownloadFileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DownloadFileViewModel by viewModels()
    private lateinit var fileAdapter: DownloadFileAdapter


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDownloadFileBinding.inflate(inflater, container, false)

        FastScrollerBuilder(binding.contactsRecyclerView)
            .useMd2Style()
            .build()

        fileAdapter = DownloadFileAdapter(onFileClick = ::openFile)

        binding.contactsRecyclerView.adapter = fileAdapter
        viewLifecycleOwner.lifecycleScope.launch {
            fileAdapter.submitList(viewModel.getDownloads())
        }


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
    }

    private fun openFile(id: Long) {

    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}