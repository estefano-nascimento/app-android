package io.grpc;

import io.grpc.ServerInterceptors;

/* JADX INFO: loaded from: classes10.dex */
public final class InternalServerInterceptors {
    public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> IsEnabledMessage(ServerInterceptor serverInterceptor, ServerCallHandler<ReqT, RespT> serverCallHandler) {
        return ServerInterceptors.InterceptCallHandler.FlutterError(serverInterceptor, serverCallHandler);
    }

    private InternalServerInterceptors() {
    }
}
