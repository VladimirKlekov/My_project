package ru.vk.myproject.classes

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner

class TestDefaultLifecycleObserver(private val context: Context): DefaultLifecycleObserver {

    override fun onStart(owner: LifecycleOwner) {
        super.onStart(owner)
        Toast.makeText(context, "TestDefaultLifecycleObserver -> onStart", Toast.LENGTH_SHORT).show()
    }

    override fun onStop(owner: LifecycleOwner) {
        super.onStop(owner)
        Toast.makeText(context, "TestDefaultLifecycleObserver -> onStop", Toast.LENGTH_SHORT).show()
    }

    override fun onResume(owner: LifecycleOwner) {
        super.onResume(owner)
        Toast.makeText(context, "TestDefaultLifecycleObserver -> onResume", Toast.LENGTH_SHORT).show()
    }

    override fun onPause(owner: LifecycleOwner) {
        super.onPause(owner)
        Toast.makeText(context, "TestDefaultLifecycleObserver -> onPause", Toast.LENGTH_SHORT).show()
    }

    override fun onDestroy(owner: LifecycleOwner) {
        super.onDestroy(owner)
        Toast.makeText(context, "TestDefaultLifecycleObserver -> onDestroy", Toast.LENGTH_SHORT).show()
    }
}