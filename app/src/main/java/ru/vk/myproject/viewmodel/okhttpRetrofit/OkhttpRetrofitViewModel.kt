package ru.vk.myproject.viewmodel.okhttpRetrofit

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.vk.myproject.dto.OkHttpClientTest
import ru.vk.myproject.repository.okhttpRetrofit.OkhttpRetrofitRepositoryImpl
import javax.inject.Inject

@HiltViewModel
class OkhttpRetrofitViewModel @Inject constructor(private val repository: OkhttpRetrofitRepositoryImpl) :
    ViewModel() {

    private val _testData = MutableStateFlow<OkHttpClientTest?>(null)
    val testData: StateFlow<OkHttpClientTest?> = _testData.asStateFlow()

    private val _retrofitData = MutableStateFlow<String?>(null)
    val retrofitData: StateFlow<String?> = _retrofitData.asStateFlow()

    fun loadData() {
        viewModelScope.launch {
            repository.createOkHttpClient()
                .onSuccess { data -> _testData.value = data }
                .onFailure { error -> Log.e("ViewModel", "Ошибка OkHttpClientTest: ${error.message}") }
        }}

        fun loadDataRetrofit(){
            viewModelScope.launch {
                repository.createOkHttpClientRetrofit()
                    .onSuccess { data -> _retrofitData.value = data }
                    .onFailure { error -> Log.e("ViewModel", "Ошибка Retrofit: ${error.message}") }
            }
        }



}


