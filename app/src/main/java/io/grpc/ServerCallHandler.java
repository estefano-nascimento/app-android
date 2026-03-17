package io.grpc;

import io.grpc.ServerCall;

/* JADX INFO: loaded from: classes10.dex */
public interface ServerCallHandler<RequestT, ResponseT> {
    ServerCall.Listener<RequestT> IsEnabledMessageCompanion(ServerCall<RequestT, ResponseT> serverCall, Metadata metadata);
}
