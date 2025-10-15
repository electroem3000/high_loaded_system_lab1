package highloaded.server

import highloaded.knock.DoorGrpc
import highloaded.knock.KnockReply
import highloaded.knock.KnockRequest
import io.grpc.Server
import io.grpc.ServerBuilder
import io.grpc.stub.StreamObserver

class DoorService : DoorGrpc.DoorImplBase() {
    override fun knock(request: KnockRequest, responseObserver: StreamObserver<KnockReply>) {
        val reply = if (request.text.trim().equals("Тук тук", ignoreCase = true)) "Кто там?" else "Не понял"
        responseObserver.onNext(KnockReply.newBuilder().setText(reply).build())
        responseObserver.onCompleted()
    }
}

fun main() {
    val port = 50051
    val server: Server = ServerBuilder.forPort(port).addService(DoorService()).build().start()
    println("Server started on $port")
    server.awaitTermination()
}
