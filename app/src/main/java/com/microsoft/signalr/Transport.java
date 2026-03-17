package com.microsoft.signalr;

import io.reactivex.Completable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
interface Transport {
    void onReceive(ByteBuffer byteBuffer);

    Completable send(ByteBuffer byteBuffer);

    void setOnClose(TransportOnClosedCallback transportOnClosedCallback);

    void setOnReceive(OnReceiveCallBack onReceiveCallBack);

    Completable start(String str);

    Completable stop();
}
