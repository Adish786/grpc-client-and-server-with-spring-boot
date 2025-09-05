package com.grpc.server;

import com.grpc.GreeterGrpc;
import com.grpc.HelloReply;
import com.grpc.HelloRequest;
import com.grpc.HelloResponse;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;


@GrpcService
public class GreeterService extends GreeterGrpc.GreeterImplBase {

  @Override
  public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
      String name = request.getName();
      String message = "Hello, " + name + "!";

      HelloReply response = HelloReply.newBuilder()
              .setMessage(message)
              .build();
      responseObserver.onNext(response);
      responseObserver.onCompleted();
  }
}
