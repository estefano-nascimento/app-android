package io.grpc;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientInterceptor {
    <ReqT, RespT> ClientCall<ReqT, RespT> ColorUtilsCompanion(MethodDescriptor<ReqT, RespT> methodDescriptor, CallOptions callOptions, Channel channel);
}
