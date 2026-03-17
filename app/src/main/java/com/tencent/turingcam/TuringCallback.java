package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public interface TuringCallback {
    void onException(Throwable th);

    void onFinish(long j, byte[] bArr);

    void onFinishFrameCheck(long j, byte[] bArr);

    void onPreviewAvailable();

    void onPreviewDestroyed();
}
