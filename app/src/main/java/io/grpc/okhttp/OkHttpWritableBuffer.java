package io.grpc.okhttp;

import io.grpc.internal.WritableBuffer;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpWritableBuffer implements WritableBuffer {
    final Buffer ColorUtilsCompanion;
    private int IsEnabledMessage;
    private int IsEnabledMessageCompanion;

    OkHttpWritableBuffer(Buffer buffer, int i) {
        this.ColorUtilsCompanion = buffer;
        this.IsEnabledMessage = i;
    }

    @Override // io.grpc.internal.WritableBuffer
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        this.ColorUtilsCompanion.ColorUtils(bArr, i, i2);
        this.IsEnabledMessage -= i2;
        this.IsEnabledMessageCompanion += i2;
    }

    @Override // io.grpc.internal.WritableBuffer
    public final void FlutterError(byte b) {
        this.ColorUtilsCompanion.FlutterError((int) b);
        this.IsEnabledMessage--;
        this.IsEnabledMessageCompanion++;
    }

    @Override // io.grpc.internal.WritableBuffer
    public final int ColorUtils() {
        return this.IsEnabledMessage;
    }

    @Override // io.grpc.internal.WritableBuffer
    public final int IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
