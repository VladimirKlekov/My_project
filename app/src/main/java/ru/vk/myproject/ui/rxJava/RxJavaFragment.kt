package ru.vk.myproject.ui.rxJava

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import dagger.hilt.android.AndroidEntryPoint
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.disposables.CompositeDisposable
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.vk.myproject.R
import ru.vk.myproject.databinding.FragmentRxJavaBinding
import java.util.concurrent.TimeUnit
import kotlin.time.Duration.Companion.milliseconds


@AndroidEntryPoint
class RxJavaFragment : Fragment() {
    private var _binding: FragmentRxJavaBinding? = null
    private val binding get() = _binding!!

    /** контейнер для всех потоков**/
    private val disposables = CompositeDisposable()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRxJavaBinding.inflate(inflater, container, false)
        binding.operatorLinearLayout.visibility = View.GONE
        /**создание потоков+операторы**/
        viewLifecycleOwner.lifecycleScope.launch {

            val listFunctions = listOf(
                { creatingStreamsJust() },
                { creatingStreamsFromIterable() },
                { creatingStreamsFromCallable() },
                { creatingStreamsCreate() },
                { creatingStreamsInterval() },
                { creatingStreamsTimer() },
                { creatingStreamsRange() },
                { creatingStreamsEmpty() },
                { creatingStreamsNever() },
                { creatingStreamsError() },
                { conversionOperatorMap() },
                { conversionOperatorFlatMap() },
                { conversionOperatorConcatMap() },
                { conversionOperatorSwitchMap() },
                { conversionOperatorScan() },
                { conversionOperatorBuffer() }
            )

            for (list in listFunctions) {
                list()
                delay(10000L.milliseconds)
            }

        }

        return binding.root
    }


    private fun creatingStreamsJust() {
        val stream = "Just — готовый набор значений (от 1 до 10)"
        binding.streamTextView.text = stream

        val just = Observable.just("Значение 1", "Значение 2", "Значение 3")
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(just)
    }

    private fun creatingStreamsFromIterable() {
        val stream = "fromIterable — поток из готового списка или коллекции"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val items = listOf(1, 2, 3)
        val iterable = Observable.fromIterable(items)
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(iterable)
    }

    private fun creatingStreamsFromCallable() {
        val stream = "fromCallable — ленивое выполнение функции (вызовется только при подписке)"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""
        val callable = Observable.fromCallable {
            //любые тяжелые вычисления
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(callable)
    }

    private fun creatingStreamsCreate() {
        val stream = "create — ручное управление отправкой событий"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val create = Observable.create { item ->
            item.onNext("Значение 1")
            item.onNext("Значение 2")
            item.onComplete()
        }
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })

        disposables.add(create)
    }

    private fun creatingStreamsInterval() {
        val stream =
            "interval — таймер, выдающий 0, 1, 2... каждую секунду (по умолчанию на Schedulers.computation)"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val interval = Observable.interval(1, TimeUnit.SECONDS)
            .take(5)
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(interval)
    }

    private fun creatingStreamsTimer() {
        val stream = "timer — одноразовая задержка (выдаст 0 через 2 секунды и завершится)"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val timer = Observable.timer(2, TimeUnit.SECONDS)
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(timer)
    }

    private fun creatingStreamsRange() {
        val stream = "range — последовательность чисел (начиная с 1, всего 5 штук: 1, 2, 3, 4, 5)"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val range = Observable.range(1, 5)
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete = "onComplete: поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(range)
    }

    private fun creatingStreamsEmpty() {
        val stream = "empty— служебный поток. Вернуть «ничего», когда условие не выполнилось" +
                " (например, пользователь не ввел текст для поиска), но цепочка должна штатно завершиться"
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""

        val empty = Observable.empty<String>()
            .subscribe(
                { onNext ->
                    val textOnNext = "Элемент onNext: $onNext\n"
                    binding.onNextTextView.append(textOnNext)
                },
                {
                    val error = "onError: $it"
                    binding.errorTextView.text = error
                },
                {
                    val onComplete =
                        "onComplete: Сразу вызывает onComplete() без единого onNext. поток завершен"
                    binding.onCompleteTextView.text = onComplete
                })
        disposables.add(empty)
    }

    private fun creatingStreamsNever() {
        val stream =
            "never— служебный поток. Не вызывает ничего (onNext, onComplete и onError не придут никогда)."
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""
        val never = Observable.never<String>()
            .subscribe({}, {}, {})

        disposables.add(never)
    }

    private fun creatingStreamsError() {
        val stream = "error— служебный поток. Сразу вызывает onError(e)."
        binding.streamTextView.text = stream
        binding.onNextTextView.text = ""
        val error = Observable.error<String>(IllegalStateException("Тестовая ошибка"))
            .subscribe({}, {}, {})

        disposables.add(error)
        binding.idAddressLinearLayout.visibility = View.GONE
        binding.operatorLinearLayout.visibility = View.VISIBLE
        disposables.clear()
    }

    private fun conversionOperatorMap() {
        val operator = "map — простое синхронное изменение каждого элемента (Int -> String)"
        binding.operatorTextView.text = operator

        val map = Observable.just(1, 2, 3)
            .map { number ->
                val element = " int item =  $number\n"
                binding.elementTextView.append(element)
                "изменил int в string-> $number\n"
            }
            .subscribe {
                val map = "Transform map: $it"
                binding.logTextView.append(map)
            }
        disposables.add(map)

    }

    private fun conversionOperatorFlatMap() {
        val operator =
            "flatMap — превращает каждый элемент в новый поток и запускает их параллельно (порядок не гарантирован)"
        binding.operatorTextView.text = operator
        binding.logTextView.text = ""

        val flatMap = Observable.just("Name A", "Name B", "Name C")
            .flatMap { user -> loadUserDetails(user) }
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { details ->
                binding.logTextView.append(details)
            }
        disposables.add(flatMap)
    }

    private fun loadUserDetails(name: String): Observable<String> {
        val randomDelay = (100..500).random().toLong()
        return Observable.just("Данные для $name (задержка ${randomDelay}мс)")
            .delay(randomDelay, TimeUnit.MILLISECONDS)
            .subscribeOn(Schedulers.io())
    }

    private fun conversionOperatorConcatMap() {
        val operator =
            " concatMap — как flatMap, но строго соблюдает очередь (ждет завершения предыдущего)"
        binding.operatorTextView.text = operator
        binding.logTextView.text = ""

        val contactMap = Observable.just("Очередь 1", "Очередь 1", "Очередь 3")
            .concatMap { step -> loadUserDetails(step) }
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { result ->
                binding.logTextView.append(result)
            }
        disposables.add(contactMap)
    }

    private fun conversionOperatorSwitchMap() {
        val operator =
            " switchMap — отменяет предыдущий поток, если пришел новый элемент (идеально для поиска)"
        binding.operatorTextView.text = operator
        binding.logTextView.text = ""
        val switchMap = Observable.interval(300, TimeUnit.MILLISECONDS)
            .take(3)
            .switchMap { query ->
                Observable.just("Результат поиска для $query").delay(500, TimeUnit.MILLISECONDS)
            }
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe { result -> binding.logTextView.append(result) }
        disposables.add(switchMap)
    }

    private fun conversionOperatorScan() {
        val operator =
            " scan — накапливает значение на каждом шаге и выдает промежуточные итоги"
        binding.operatorTextView.text = operator
        binding.logTextView.text = ""
        val scan = Observable.just(10, 20, 30)
            .scan { sum, item -> sum + item }
            .subscribe { currentSum ->
                val result = "Scan: $currentSum"
                binding.logTextView.append(result)
            }
        disposables.add(scan)
    }

    private fun conversionOperatorBuffer() {
        val operator =
            "buffer — собирает элементы в пачки (списки) указанного размера"
        binding.operatorTextView.text = operator
        binding.logTextView.text = ""
        val buffer = Observable.range(1, 7)
            .buffer(3)
            // Выведет списки:, [4, 5, 6], [7]
            .subscribe { batch ->
                val result = "Buffer: $batch"
                binding.logTextView.append(result)
            }
        disposables.add(buffer)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.exitButton.setOnClickListener {
            findNavController().navigate(R.id.action_rxJavaFragment_to_mainFragment)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        disposables.clear()
        _binding = null
    }
}