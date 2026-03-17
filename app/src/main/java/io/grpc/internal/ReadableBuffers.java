package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.Detachable;
import io.grpc.HasByteBuffer;
import io.grpc.KnownLength;
import io.ktor.http.auth.HttpAuthHeader;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes5.dex */
public final class ReadableBuffers {
    private static final ReadableBuffer IsEnabledMessage = new ByteArrayWrapper(new byte[0]);

    /* JADX INFO: renamed from: io.grpc.internal.ReadableBuffers$1, reason: invalid class name */
    class AnonymousClass1 extends ForwardingReadableBuffer {
        @Override // io.grpc.internal.ForwardingReadableBuffer, io.grpc.internal.ReadableBuffer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    public static ReadableBuffer ColorUtils(byte[] bArr, int i, int i2) {
        return new ByteArrayWrapper(bArr, i, i2);
    }

    public static String ColorUtils(ReadableBuffer readableBuffer, Charset charset) {
        Preconditions.checkNotNull(charset, HttpAuthHeader.Parameters.Charset);
        Preconditions.checkNotNull(readableBuffer, "buffer");
        int iColorUtilsCompanion = readableBuffer.ColorUtilsCompanion();
        byte[] bArr = new byte[iColorUtilsCompanion];
        readableBuffer.IsEnabledMessageCompanion(bArr, 0, iColorUtilsCompanion);
        return new String(bArr, charset);
    }

    public static InputStream IsEnabledMessageCompanion(ReadableBuffer readableBuffer) {
        return new BufferInputStream(readableBuffer);
    }

    static class ByteArrayWrapper extends AbstractReadableBuffer {
        int ColorUtilsCompanion;
        final byte[] FlutterError;
        final int IsEnabledMessage;
        int IsEnabledMessageCompanion;

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final boolean FlutterError() {
            return true;
        }

        ByteArrayWrapper(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        ByteArrayWrapper(byte[] bArr, int i, int i2) {
            this.ColorUtilsCompanion = -1;
            Preconditions.checkArgument(i >= 0, "offset must be >= 0");
            Preconditions.checkArgument(i2 >= 0, "length must be >= 0");
            int i3 = i2 + i;
            Preconditions.checkArgument(i3 <= bArr.length, "offset + length exceeds array boundary");
            this.FlutterError = (byte[]) Preconditions.checkNotNull(bArr, "bytes");
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = i3;
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
            System.arraycopy(this.FlutterError, this.IsEnabledMessageCompanion, bArr, i, i2);
            this.IsEnabledMessageCompanion += i2;
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void ColorUtils(ByteBuffer byteBuffer) {
            Preconditions.checkNotNull(byteBuffer, "dest");
            int iRemaining = byteBuffer.remaining();
            if (ColorUtilsCompanion() >= iRemaining) {
                byteBuffer.put(this.FlutterError, this.IsEnabledMessageCompanion, iRemaining);
                this.IsEnabledMessageCompanion += iRemaining;
                return;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final void ColorUtils() {
            int i = this.ColorUtilsCompanion;
            if (i == -1) {
                throw new InvalidMarkException();
            }
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final /* synthetic */ ReadableBuffer IsEnabledMessageCompanion(int i) {
            if (ColorUtilsCompanion() >= i) {
                int i2 = this.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion = i2 + i;
                return new ByteArrayWrapper(this.FlutterError, i2, i);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void FlutterError(OutputStream outputStream, int i) throws IOException {
            if (ColorUtilsCompanion() >= i) {
                outputStream.write(this.FlutterError, this.IsEnabledMessageCompanion, i);
                this.IsEnabledMessageCompanion += i;
                return;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final int IsEnabledMessageCompanion() {
            if (ColorUtilsCompanion() > 0) {
                byte[] bArr = this.FlutterError;
                int i = this.IsEnabledMessageCompanion;
                this.IsEnabledMessageCompanion = i + 1;
                return bArr[i] & 255;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void ColorUtilsCompanion(int i) {
            if (ColorUtilsCompanion() >= i) {
                this.IsEnabledMessageCompanion += i;
                return;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final int ColorUtilsCompanion() {
            return this.IsEnabledMessage - this.IsEnabledMessageCompanion;
        }

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final void IsEnabledMessage() {
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class ByteReadableBufferWrapper extends AbstractReadableBuffer {
        final ByteBuffer ColorUtils;

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final boolean FlutterError() {
            return true;
        }

        private ByteReadableBufferWrapper(ByteBuffer byteBuffer) {
            this.ColorUtils = (ByteBuffer) Preconditions.checkNotNull(byteBuffer, "bytes");
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final int ColorUtilsCompanion() {
            return this.ColorUtils.remaining();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void ColorUtils(ByteBuffer byteBuffer) {
            Preconditions.checkNotNull(byteBuffer, "dest");
            int iRemaining = byteBuffer.remaining();
            if (ColorUtilsCompanion() >= iRemaining) {
                int iLimit = this.ColorUtils.limit();
                ByteBuffer byteBuffer2 = this.ColorUtils;
                byteBuffer2.limit(byteBuffer2.position() + iRemaining);
                byteBuffer.put(this.ColorUtils);
                this.ColorUtils.limit(iLimit);
                return;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final void IsEnabledMessage() {
            this.ColorUtils.mark();
        }

        @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
        public final void ColorUtils() {
            this.ColorUtils.reset();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final /* synthetic */ ReadableBuffer IsEnabledMessageCompanion(int i) {
            if (ColorUtilsCompanion() >= i) {
                ByteBuffer byteBufferDuplicate = this.ColorUtils.duplicate();
                byteBufferDuplicate.limit(this.ColorUtils.position() + i);
                ByteBuffer byteBuffer = this.ColorUtils;
                byteBuffer.position(byteBuffer.position() + i);
                return new ByteReadableBufferWrapper(byteBufferDuplicate);
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void FlutterError(OutputStream outputStream, int i) throws IOException {
            if (ColorUtilsCompanion() < i) {
                throw new IndexOutOfBoundsException();
            }
            if (this.ColorUtils.hasArray()) {
                outputStream.write(this.ColorUtils.array(), this.ColorUtils.arrayOffset() + this.ColorUtils.position(), i);
                ByteBuffer byteBuffer = this.ColorUtils;
                byteBuffer.position(byteBuffer.position() + i);
            } else {
                byte[] bArr = new byte[i];
                this.ColorUtils.get(bArr);
                outputStream.write(bArr);
            }
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
            if (ColorUtilsCompanion() >= i2) {
                this.ColorUtils.get(bArr, i, i2);
                return;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final int IsEnabledMessageCompanion() {
            if (ColorUtilsCompanion() > 0) {
                return this.ColorUtils.get() & 255;
            }
            throw new IndexOutOfBoundsException();
        }

        @Override // io.grpc.internal.ReadableBuffer
        public final void ColorUtilsCompanion(int i) {
            if (ColorUtilsCompanion() >= i) {
                ByteBuffer byteBuffer = this.ColorUtils;
                byteBuffer.position(byteBuffer.position() + i);
                return;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    static final class BufferInputStream extends InputStream implements KnownLength, HasByteBuffer, Detachable {
        private ReadableBuffer ColorUtils;

        public BufferInputStream(ReadableBuffer readableBuffer) {
            this.ColorUtils = (ReadableBuffer) Preconditions.checkNotNull(readableBuffer, "buffer");
        }

        @Override // java.io.InputStream
        public final int available() throws IOException {
            return this.ColorUtils.ColorUtilsCompanion();
        }

        @Override // java.io.InputStream
        public final int read() {
            if (this.ColorUtils.ColorUtilsCompanion() == 0) {
                return -1;
            }
            return this.ColorUtils.IsEnabledMessageCompanion();
        }

        @Override // java.io.InputStream
        public final int read(byte[] bArr, int i, int i2) throws IOException {
            if (this.ColorUtils.ColorUtilsCompanion() == 0) {
                return -1;
            }
            int iMin = Math.min(this.ColorUtils.ColorUtilsCompanion(), i2);
            this.ColorUtils.IsEnabledMessageCompanion(bArr, i, iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public final long skip(long j) throws IOException {
            int iMin = (int) Math.min(this.ColorUtils.ColorUtilsCompanion(), j);
            this.ColorUtils.ColorUtilsCompanion(iMin);
            return iMin;
        }

        @Override // java.io.InputStream
        public final void mark(int i) {
            this.ColorUtils.IsEnabledMessage();
        }

        @Override // java.io.InputStream
        public final void reset() throws IOException {
            this.ColorUtils.ColorUtils();
        }

        @Override // java.io.InputStream
        public final boolean markSupported() {
            return this.ColorUtils.FlutterError();
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            this.ColorUtils.close();
        }
    }

    private ReadableBuffers() {
    }

    public static ReadableBuffer IsEnabledMessageCompanion() {
        return IsEnabledMessage;
    }
}
