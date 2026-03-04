import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.InternalCoroutinesApi
import kotlinx.coroutines.async
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.channels.consumeEach
import kotlinx.coroutines.channels.produce
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.coroutines.cancellation.CancellationException



suspend fun main(): Unit = coroutineScope {

    val sharedFlow = MutableSharedFlow<Int>()

    launch {
        sharedFlow.collect {
            println("first: $it")
        }
    }

    delay(500)
    sharedFlow.emit(5)

    launch {
        sharedFlow.collect {
            println("second: $it")
        }
    }

    sharedFlow.emit(3)
    val stateFlow = MutableStateFlow(1)

    launch {
        stateFlow.collect {
            println(it)
        }
    }
    repeat(5){
    stateFlow.value = it
    //delay(1000)
    }
}


/*fun main() = runBlocking {

    /********************** CHANNEL **************************************/
    val fruitsArray = listOf("Apple", "Banana", "Orange", "Mango", "Pear", "Guava" )
/*
    fun produceFruits() = produce<String> {
        for (fruit in fruitsArray) {
            send(fruit)
            if (fruit == "Pear") {
                close()
            }
        }
    }

    val fruits = produceFruits()
    fruits.consumeEach {
        println("Received: $it")
    }
    println("Channel closed.")
*/
    /********************** FLOW *****************************************/
  /*  fun fruitsFlow(): Flow<String> = flow {
        for (fruit in fruitsArray) {
            emit(fruit)
            if (fruit == "Pear") {
                return@flow
            }
        }
    }
    fruitsFlow().collect { fruit ->
        println("Collected: $fruit")
    }
    println("Flow completed.")
*/

    val numbers = (1..100).toList()

    val evenFlow: Flow<Int> = flow {
        for (n in numbers) {
            if (n % 2 == 0) {
                emit(n)
                delay(1000)
            }
        }
    }

    evenFlow.take(10).collect { value ->
        println("Collected: $value")
    }



}




















/*
  runBlocking {

        val job = launch {
            for (i in 1..10) {
                delay(500)
                println("Launch: $i")
            }
        }

        val deferred = async {
            val results = mutableListOf<Int>()
            for (i in 1..10) {
                delay(300)
                results.add(i)
            }
            results
        }

        job.join()
        val asyncResult = deferred.await()
        println("Async: $asyncResult")
    }
/*******************************************/
    runBlocking {
        val deferred = async {
            factorial(10)
        }
        println(deferred.await())
    }
    /******************************/
    runBlocking {

        val job1 = launch {
            try {
                repeat(20) { i ->
                    delay(1000)
                    println("Job1: $i")
                }
            } catch (e: CancellationException) {
                println("Job1 was cancelled: ${e.message}")
            }
        }

/*
        val job2 = launch {
            try {
                repeat(20) { i ->
                    delay(1500)
                    println("Job2: $i")
                }
            } catch (e: CancellationException) {
                println("Job2 was cancelled: ${e.message}")
            }
        }
*/
        delay(10_000)

        println("Cancelling jobs")
        job1.join()
        job1.cancelAndJoin()
        //job2.cancel()
        println("Coroutines cancelled successfully")
    }

   runBlocking { arrSum(mutableListOf<Int>(1,2,3,4,5,6,7,8,9)) }

}
suspend fun factorial(num : Int) : Int {
    var cntr = 1
    repeat(num){
        delay(100 * num.toLong())
        cntr *= (it+1)
    }
    return cntr
}
suspend fun arrSum(array: List<Int>) : Int {
    var sum = 0
    runBlocking {
        val deferred = async {

            for (num in array) {
                delay(100)
                sum += num
            }
            sum
        }
        deferred.await()
    }
    return sum*/
*/