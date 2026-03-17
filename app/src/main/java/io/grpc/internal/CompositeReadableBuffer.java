package io.grpc.internal;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.InvalidMarkException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class CompositeReadableBuffer extends AbstractReadableBuffer {
    int IsEnabledMessage;
    private final Deque<ReadableBuffer> Messages_gKt;
    private boolean WakelockPlusApi;
    private Deque<ReadableBuffer> WakelockPlusApiCompanion;
    private static final NoThrowReadOperation<Void> ToggleMessage = new NoThrowReadOperation<Void>() { // from class: io.grpc.internal.CompositeReadableBuffer.1
        @Override // io.grpc.internal.CompositeReadableBuffer.ReadOperation
        public final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, Object obj, int i2) {
            return readableBuffer.IsEnabledMessageCompanion();
        }
    };
    private static final NoThrowReadOperation<Void> ColorUtils = new NoThrowReadOperation<Void>() { // from class: io.grpc.internal.CompositeReadableBuffer.2
        @Override // io.grpc.internal.CompositeReadableBuffer.ReadOperation
        public final /* synthetic */ int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, Object obj, int i2) {
            readableBuffer.ColorUtilsCompanion(i);
            return 0;
        }
    };
    static final NoThrowReadOperation<byte[]> ColorUtilsCompanion = new NoThrowReadOperation<byte[]>() { // from class: io.grpc.internal.CompositeReadableBuffer.3
        @Override // io.grpc.internal.CompositeReadableBuffer.ReadOperation
        public final /* bridge */ /* synthetic */ int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, Object obj, int i2) {
            readableBuffer.IsEnabledMessageCompanion((byte[]) obj, i2, i);
            return i2 + i;
        }
    };
    private static final NoThrowReadOperation<ByteBuffer> IsEnabledMessageCompanion = new NoThrowReadOperation<ByteBuffer>() { // from class: io.grpc.internal.CompositeReadableBuffer.4
        @Override // io.grpc.internal.CompositeReadableBuffer.ReadOperation
        public final /* synthetic */ int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, Object obj, int i2) {
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + i);
            readableBuffer.ColorUtils(byteBuffer);
            byteBuffer.limit(iLimit);
            return 0;
        }
    };
    private static final ReadOperation<OutputStream> FlutterError = new ReadOperation<OutputStream>() { // from class: io.grpc.internal.CompositeReadableBuffer.5
        @Override // io.grpc.internal.CompositeReadableBuffer.ReadOperation
        public final /* synthetic */ int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, OutputStream outputStream, int i2) throws IOException {
            readableBuffer.FlutterError(outputStream, i);
            return 0;
        }
    };

    interface NoThrowReadOperation<T> extends ReadOperation<T> {
    }

    interface ReadOperation<T> {
        int IsEnabledMessageCompanion(ReadableBuffer readableBuffer, int i, T t, int i2) throws IOException;
    }

    private CompositeReadableBuffer(int i) {
        this.Messages_gKt = new ArrayDeque(i);
    }

    public CompositeReadableBuffer() {
        this.Messages_gKt = new ArrayDeque();
    }

    public final void FlutterError(ReadableBuffer readableBuffer) {
        boolean z = this.WakelockPlusApi && this.Messages_gKt.isEmpty();
        if (!(readableBuffer instanceof CompositeReadableBuffer)) {
            this.Messages_gKt.add(readableBuffer);
            this.IsEnabledMessage += readableBuffer.ColorUtilsCompanion();
        } else {
            CompositeReadableBuffer compositeReadableBuffer = (CompositeReadableBuffer) readableBuffer;
            while (!compositeReadableBuffer.Messages_gKt.isEmpty()) {
                this.Messages_gKt.add(compositeReadableBuffer.Messages_gKt.remove());
            }
            this.IsEnabledMessage += compositeReadableBuffer.IsEnabledMessage;
            compositeReadableBuffer.IsEnabledMessage = 0;
            compositeReadableBuffer.close();
        }
        if (z) {
            this.Messages_gKt.peek().IsEnabledMessage();
        }
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final int IsEnabledMessageCompanion() {
        return ColorUtils(ToggleMessage, 1, null, 0);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtilsCompanion(int i) {
        ColorUtils(ColorUtils, i, null, 0);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void IsEnabledMessageCompanion(byte[] bArr, int i, int i2) {
        ColorUtils(ColorUtilsCompanion, i2, bArr, i);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void ColorUtils(ByteBuffer byteBuffer) {
        ColorUtils(IsEnabledMessageCompanion, byteBuffer.remaining(), byteBuffer, 0);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final void FlutterError(OutputStream outputStream, int i) throws IOException {
        ColorUtilsCompanion(FlutterError, i, outputStream, 0);
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final ReadableBuffer IsEnabledMessageCompanion(int i) {
        ReadableBuffer readableBufferPoll;
        int i2;
        ReadableBuffer readableBufferIsEnabledMessageCompanion;
        if (i <= 0) {
            return ReadableBuffers.IsEnabledMessageCompanion();
        }
        if (ColorUtilsCompanion() >= i) {
            this.IsEnabledMessage -= i;
            ReadableBuffer readableBuffer = null;
            CompositeReadableBuffer compositeReadableBuffer = null;
            while (true) {
                ReadableBuffer readableBufferPeek = this.Messages_gKt.peek();
                int iColorUtilsCompanion = readableBufferPeek.ColorUtilsCompanion();
                if (iColorUtilsCompanion > i) {
                    readableBufferIsEnabledMessageCompanion = readableBufferPeek.IsEnabledMessageCompanion(i);
                    i2 = 0;
                } else {
                    if (this.WakelockPlusApi) {
                        readableBufferPoll = readableBufferPeek.IsEnabledMessageCompanion(iColorUtilsCompanion);
                        Messages_gKt();
                    } else {
                        readableBufferPoll = this.Messages_gKt.poll();
                    }
                    ReadableBuffer readableBuffer2 = readableBufferPoll;
                    i2 = i - iColorUtilsCompanion;
                    readableBufferIsEnabledMessageCompanion = readableBuffer2;
                }
                if (readableBuffer == null) {
                    readableBuffer = readableBufferIsEnabledMessageCompanion;
                } else {
                    if (compositeReadableBuffer == null) {
                        CompositeReadableBuffer compositeReadableBuffer2 = new CompositeReadableBuffer(i2 != 0 ? Math.min(this.Messages_gKt.size() + 2, 16) : 2);
                        compositeReadableBuffer2.FlutterError(readableBuffer);
                        readableBuffer = compositeReadableBuffer2;
                        compositeReadableBuffer = readableBuffer;
                    }
                    compositeReadableBuffer.FlutterError(readableBufferIsEnabledMessageCompanion);
                }
                if (i2 <= 0) {
                    return readableBuffer;
                }
                i = i2;
            }
        } else {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
    public final boolean FlutterError() {
        Iterator<ReadableBuffer> it = this.Messages_gKt.iterator();
        while (it.hasNext()) {
            if (!it.next().FlutterError()) {
                return false;
            }
        }
        return true;
    }

    @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
    public final void IsEnabledMessage() {
        if (this.WakelockPlusApiCompanion == null) {
            this.WakelockPlusApiCompanion = new ArrayDeque(Math.min(this.Messages_gKt.size(), 16));
        }
        while (!this.WakelockPlusApiCompanion.isEmpty()) {
            this.WakelockPlusApiCompanion.remove().close();
        }
        this.WakelockPlusApi = true;
        ReadableBuffer readableBufferPeek = this.Messages_gKt.peek();
        if (readableBufferPeek != null) {
            readableBufferPeek.IsEnabledMessage();
        }
    }

    @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer
    public final void ColorUtils() {
        if (!this.WakelockPlusApi) {
            throw new InvalidMarkException();
        }
        ReadableBuffer readableBufferPeek = this.Messages_gKt.peek();
        if (readableBufferPeek != null) {
            int iColorUtilsCompanion = readableBufferPeek.ColorUtilsCompanion();
            readableBufferPeek.ColorUtils();
            this.IsEnabledMessage += readableBufferPeek.ColorUtilsCompanion() - iColorUtilsCompanion;
        }
        while (true) {
            ReadableBuffer readableBufferPollLast = this.WakelockPlusApiCompanion.pollLast();
            if (readableBufferPollLast == null) {
                return;
            }
            readableBufferPollLast.ColorUtils();
            this.Messages_gKt.addFirst(readableBufferPollLast);
            this.IsEnabledMessage += readableBufferPollLast.ColorUtilsCompanion();
        }
    }

    @Override // io.grpc.internal.AbstractReadableBuffer, io.grpc.internal.ReadableBuffer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        while (!this.Messages_gKt.isEmpty()) {
            this.Messages_gKt.remove().close();
        }
        if (this.WakelockPlusApiCompanion != null) {
            while (!this.WakelockPlusApiCompanion.isEmpty()) {
                this.WakelockPlusApiCompanion.remove().close();
            }
        }
    }

    <T> int ColorUtils(NoThrowReadOperation<T> noThrowReadOperation, int i, T t, int i2) {
        try {
            return ColorUtilsCompanion(noThrowReadOperation, i, t, i2);
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    private void Messages_gKt() {
        if (this.WakelockPlusApi) {
            this.WakelockPlusApiCompanion.add(this.Messages_gKt.remove());
            ReadableBuffer readableBufferPeek = this.Messages_gKt.peek();
            if (readableBufferPeek != null) {
                readableBufferPeek.IsEnabledMessage();
                return;
            }
            return;
        }
        this.Messages_gKt.remove().close();
    }

    private <T> int ColorUtilsCompanion(ReadOperation<T> readOperation, int i, T t, int i2) throws IOException {
        if (ColorUtilsCompanion() >= i) {
            if (!this.Messages_gKt.isEmpty() && this.Messages_gKt.peek().ColorUtilsCompanion() == 0) {
                Messages_gKt();
            }
            while (i > 0 && !this.Messages_gKt.isEmpty()) {
                ReadableBuffer readableBufferPeek = this.Messages_gKt.peek();
                int iMin = Math.min(i, readableBufferPeek.ColorUtilsCompanion());
                i2 = readOperation.IsEnabledMessageCompanion(readableBufferPeek, iMin, t, i2);
                i -= iMin;
                this.IsEnabledMessage -= iMin;
                if (this.Messages_gKt.peek().ColorUtilsCompanion() == 0) {
                    Messages_gKt();
                }
            }
            if (i <= 0) {
                return i2;
            }
            throw new AssertionError("Failed executing read operation");
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // io.grpc.internal.ReadableBuffer
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }
}
