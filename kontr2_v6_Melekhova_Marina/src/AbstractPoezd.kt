import kotlinx.coroutines.delay
abstract class AbstractPoezd : IPoezd {
    abstract val nomer: Int
    abstract val otpravlenie: String
    abstract val naznachenie: String
    abstract val data: String
    abstract val vremya: Int
    abstract val vremyaVPut: Int

    override fun GetFullInfo(): String {
        return "Поезд №$nomer: $otpravlenie -> $naznachenie, отправление: $data в $vremya, время в пути: $vremyaVPut"
    }

    override fun GetShortInfo(): String {
        return "Поезд №$nomer, $otpravlenie -> $naznachenie"
    }
    //Задержка 2 секунды (осн прогр)
    fun PrintWithDelay(){
        println("Задержка 2 секунды...")
        Thread.sleep(2000)
        println("${GetFullInfo()}")
    }
    //Функция для сопрограммы
    suspend fun PrintInCoroutine(number: Int) {
        delay(1500L * number)
        println("[Сопрограмма #$number]: ${GetShortInfo()}")
    }
}