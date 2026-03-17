package io.grpc.okhttp;

import io.grpc.internal.AbstractReadableBuffer;
import io.grpc.internal.ReadableBuffer;
import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;
import okio.Buffer;
import okio.Segment;
import okio.SegmentPool;
import okio.Util;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpReadableBuffer extends AbstractReadableBuffer {
    private final Buffer FlutterError;

    OkHttpReadableBuffer(Buffer buffer) {
        this.FlutterError = buffer;
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final int IsEnabledMessageCompanion() {
        try {
            return this.FlutterError.Messages_gKt() & 255;
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtilsCompanion(int i) {
        try {
            this.FlutterError.WakelockPlusApiCompanion(i);
        } catch (EOFException e) {
            throw new IndexOutOfBoundsException(e.getMessage());
        }
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            int iFlutterError = this.FlutterError.FlutterError(bArr, i, i2);
            if (iFlutterError == -1) {
                StringBuilder sb = new StringBuilder("EOF trying to read ");
                sb.append(i2);
                sb.append(" bytes");
                throw new IndexOutOfBoundsException(sb.toString());
            }
            i2 -= iFlutterError;
            i += iFlutterError;
        }
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtils(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void FlutterError(OutputStream outputStream, int i) throws IOException {
        Buffer buffer = this.FlutterError;
        long j = i;
        Intrinsics.checkNotNullParameter(outputStream, "");
        Util.IsEnabledMessageCompanion(buffer.size, 0L, j);
        Segment segment = buffer.head;
        while (j > 0) {
            Intrinsics.checkNotNull(segment);
            int iMin = (int) Math.min(j, segment.limit - segment.pos);
            outputStream.write(segment.data, segment.pos, iMin);
            segment.pos += iMin;
            long j2 = iMin;
            buffer.size -= j2;
            j -= j2;
            if (segment.pos == segment.limit) {
                Segment segmentIsEnabledMessage = segment.IsEnabledMessage();
                buffer.head = segmentIsEnabledMessage;
                SegmentPool.ColorUtilsCompanion(segment);
                segment = segmentIsEnabledMessage;
            }
        }
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final ReadableBuffer IsEnabledMessageCompanion(int i) {
        Buffer buffer = new Buffer();
        buffer.write(this.FlutterError, i);
        return new OkHttpReadableBuffer(buffer);
    }

    @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        Buffer buffer = this.FlutterError;
        buffer.WakelockPlusApiCompanion(buffer.size);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final int ColorUtilsCompanion() {
        return (int) this.FlutterError.size;
    }
}
