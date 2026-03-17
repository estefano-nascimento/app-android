package com.microsoft.signalr;

import io.reactivex.Completable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
abstract class WebSocketWrapper {
    public abstract Completable send(ByteBuffer byteBuffer);

    public abstract void setOnClose(WebSocketOnClosedCallback webSocketOnClosedCallback);

    public abstract void setOnReceive(OnReceiveCallBack onReceiveCallBack);

    public abstract Completable start();

    public abstract Completable stop();

    WebSocketWrapper() {
    }
}
