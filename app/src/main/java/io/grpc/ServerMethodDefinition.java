package io.grpc;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerMethodDefinition<ReqT, RespT> {
    public final MethodDescriptor<ReqT, RespT> ColorUtilsCompanion;
    public final ServerCallHandler<ReqT, RespT> FlutterError;

    public ServerMethodDefinition(MethodDescriptor<ReqT, RespT> methodDescriptor, ServerCallHandler<ReqT, RespT> serverCallHandler) {
        this.ColorUtilsCompanion = methodDescriptor;
        this.FlutterError = serverCallHandler;
    }

    public static <ReqT, RespT> ServerMethodDefinition<ReqT, RespT> ColorUtilsCompanion(MethodDescriptor<ReqT, RespT> methodDescriptor, ServerCallHandler<ReqT, RespT> serverCallHandler) {
        return new ServerMethodDefinition<>(methodDescriptor, serverCallHandler);
    }
}
