package ru.vk.myproject.ui.contentsprovider.file

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.MimeTypeMap
import android.widget.Toast
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import kotlinx.coroutines.launch
import me.zhanghai.android.fastscroll.FastScrollerBuilder
import ru.vk.myproject.R
import ru.vk.myproject.adapter.DownloadFileAdapter
import ru.vk.myproject.databinding.FragmentDownloadFileBinding
import ru.vk.myproject.dto.DownloadItem
import ru.vk.myproject.viewmodel.contentsprovider.file.DownloadFileViewModel
import java.io.File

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
        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_downloadFileFragment_to_contentProviderMenuFragment)
        }
    }

    private fun openFile(item: DownloadItem) {
        val context = requireContext()
        val safeUri: Uri = if (item.uri.scheme == "file") {

            val file = File(item.uri.path ?: return)
            FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
        } else {
            item.uri
        }

        val mimeType = resolveMimeType(safeUri, item.name, item.mimeType)

        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(safeUri, mimeType)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        val chooser = Intent.createChooser(intent, "Открыть с помощью")

        try {
            startActivity(chooser)
        } catch (e: ActivityNotFoundException) {
            e.printStackTrace()
            Toast.makeText(context, "Нет приложения для открытия этого файла", Toast.LENGTH_SHORT).show()
        }
    }




    private fun resolveMimeType(uri: Uri, fileName: String, initialMime: String?): String {
        // 1. Проверяем MIME-тип, который уже пришел из MediaStore
        if (!initialMime.isNullOrBlank() && initialMime != "application/octet-stream") {
            return initialMime
        }

        // 2. Спрашиваем у ContentResolver
        requireContext().contentResolver.getType(uri)?.let {
            if (it != "application/octet-stream") return it
        }

        // 3. Определяем по расширению файла
        val extension = fileName.trim().substringAfterLast('.', "").lowercase()
        return MimeTypeMap.getSingleton().getMimeTypeFromExtension(extension)
            ?: when (extension) {
                "apk" -> "application/vnd.android.package-archive"
                "rar" -> "application/x-rar-compressed"
                "7z" -> "application/x-7z-compressed"
                "docx" -> "application/vnd.openxmlformats-officedocument.wordprocessingml.document"
                "xlsx" -> "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                "mkv" -> "video/x-matroska"
                else -> "*/*"
            }
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}