import kotlinx.coroutines.*
fun main()=runBlocking {
    try {
        val poezda = Array(3) { Poezd() }
        for (i in poezda.indices) {
            println("Введите данные для поезда №${i + 1}:")
            print("Номер поезда: ")
            poezda[i].nomer = readln().toInt()
            print("Пункт отправления: ")
            poezda[i].otpravlenie = readln().trim()
            if (poezda[i].otpravlenie.isEmpty()){
                println("Поле не может быть пустым")
                return@runBlocking
            }
            print("Пункт назначения: ")
            poezda[i].naznachenie = readln()
            if (poezda[i].naznachenie.isEmpty()){
                println("Поле не может быть пустым")
                return@runBlocking
            }
            print("Дата отправления: ")
            poezda[i].data = readln()
            if (poezda[i].data.isEmpty()){
                println("Поле не может быть пустым")
                return@runBlocking
            }
            print("Время отправления: ")
            poezda[i].vremya = readln().toInt()
            print("Время в пути: ")
            poezda[i].vremyaVPut = readln().toInt()

        }
        println("Полная информация о поездах:")
        for (poezd in poezda) {
            poezd.GetFullInfo()
        }
        println("Запуск функций с задержкой:")
        for (poezd in poezda) {
            poezd.PrintWithDelay()
        }
        print("Сколько раз запустить сопрограмму для каждого поезда: ")
        val n = readln().toInt()
        println("Запуск $n для каждого поезда:")
        val jobs = mutableListOf<Job>()
        for (poezd in poezda) {
            for (i in 1..n) {
                jobs.add(
                    GlobalScope.launch {
                        poezd.PrintInCoroutine(i)
                    }
                )
            }
        }
        jobs.joinAll()
    }
    catch (e: NumberFormatException) {
        println("Ошибка ввода данных. Попробуйте еще раз")
    }
}