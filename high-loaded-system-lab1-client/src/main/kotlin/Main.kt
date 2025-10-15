package highloaded.client

import highloaded.knock.DoorGrpc
import highloaded.knock.KnockRequest
import io.grpc.ManagedChannelBuilder

fun main() {
    val channel = ManagedChannelBuilder.forAddress("localhost", 50051).usePlaintext().build()
    val stub = DoorGrpc.newBlockingStub(channel)
    while (true) {
        val response = stub.knock(KnockRequest.newBuilder().setText("Тук тук").build())
        println("Ответ сервера: ${response.text}")
        Thread.sleep(2000)
    }
    channel.shutdownNow()
}
