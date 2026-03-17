package io.grpc.internal;

import com.google.common.base.MoreObjects;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingReadableBuffer implements ReadableBuffer {
    private final ReadableBuffer FlutterError;

    @Override // io.grpc.internal.ReadableBuffer
    public final int ColorUtilsCompanion() {
        return this.FlutterError.ColorUtilsCompanion();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final int IsEnabledMessageCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtilsCompanion(int i) {
        this.FlutterError.ColorUtilsCompanion(i);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        this.FlutterError.IsEnabledMessageCompanion(bArr, i, i2);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtils(ByteBuffer byteBuffer) {
        this.FlutterError.ColorUtils(byteBuffer);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void FlutterError(OutputStream outputStream, int i) throws IOException {
        this.FlutterError.FlutterError(outputStream, i);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final ReadableBuffer IsEnabledMessageCompanion(int i) {
        return this.FlutterError.IsEnabledMessageCompanion(i);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final boolean FlutterError() {
        return this.FlutterError.FlutterError();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void IsEnabledMessage() {
        this.FlutterError.IsEnabledMessage();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtils() {
        this.FlutterError.ColorUtils();
    }

    @Override // io.grpc.internal.ReadableBuffer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.FlutterError.close();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", this.FlutterError).toString();
    }
}
