package ru.vk.myproject.application

import org.koin.dsl.module
import ru.vk.myproject.ui.koin.KoinRepository
import ru.vk.myproject.ui.koin.KoinService
import ru.vk.myproject.ui.koin.KoinViewModel
import org.koin.core.module.dsl.viewModel

val appModuleKoin = module{
    // single — создаст один экземпляр на всё время работы приложения (Singleton)
    single { KoinService() }

    // factory — будет создавать новый экземпляр при каждом запросе.
    // get() автоматически найдет зарегистрированный выше NetworkService
    factory { KoinRepository(get()) }

    // viewModel — специальный тип для Android ViewModel (учитывает жизненный цикл)
    viewModel { KoinViewModel(get()) }
}

