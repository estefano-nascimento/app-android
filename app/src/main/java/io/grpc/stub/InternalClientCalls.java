package io.grpc.stub;

import io.grpc.stub.ClientCalls;

/* JADX INFO: loaded from: classes10.dex */
public final class InternalClientCalls {

    public enum StubType {
        BLOCKING(ClientCalls.StubType.BLOCKING),
        ASYNC(ClientCalls.StubType.ASYNC),
        FUTURE(ClientCalls.StubType.FUTURE);

        private final ClientCalls.StubType FlutterError;

        StubType(ClientCalls.StubType stubType) {
            this.FlutterError = stubType;
        }
    }
}
