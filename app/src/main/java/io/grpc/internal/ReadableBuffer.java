package io.grpc.internal;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface ReadableBuffer extends Closeable {
    void ColorUtils();

    void ColorUtils(ByteBuffer byteBuffer);

    int ColorUtilsCompanion();

    void ColorUtilsCompanion(int i);

    void FlutterError(OutputStream outputStream, int i) throws IOException;

    boolean FlutterError();

    void IsEnabledMessage();

    int IsEnabledMessageCompanion();

    ReadableBuffer IsEnabledMessageCompanion(int i);

    void IsEnabledMessageCompanion(byte[] bArr, int i, int i2);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();
}
