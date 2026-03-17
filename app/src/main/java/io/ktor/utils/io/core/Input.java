package io.ktor.utils.io.core;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00060\u0001j\u0002`\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\b\u0010\tJ@\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u0006H&ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0017¢\u0006\u0004\b\u0012\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001b2\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u001cJ'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\u001eJ'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010 J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010\"J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010$J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010&J'\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0019\u0010(J\u000f\u0010*\u001a\u00020)H&¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0017¢\u0006\u0004\b0\u00101J\u001f\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00103J!\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001b2\b\b\u0002\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00104J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001d2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00105J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u001f2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00106J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020!2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00107J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020#2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00108J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020%2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u00109J'\u00102\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020'2\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0015H\u0017¢\u0006\u0004\b2\u0010:J\u000f\u0010;\u001a\u00020\u0015H\u0017¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0017¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0017¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0015H&¢\u0006\u0004\bB\u0010<R\"\u0010I\u001a\u00020C8'@'X§\u000e¢\u0006\u0012\u0012\u0004\bH\u0010\u0005\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\u0014\u0010M\u001a\u00020J8'X¦\u0004¢\u0006\u0006\u001a\u0004\bK\u0010L\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/FlutterError;", "", "close", "()V", "", "n", "discard", "(J)J", "Lio/ktor/utils/io/bits/Memory;", FirebaseAnalytics.Param.DESTINATION, "destinationOffset", "offset", "min", "max", "peekTo-1dgeIsk", "(Ljava/nio/ByteBuffer;JJJJ)J", "peekTo", "Lio/ktor/utils/io/core/IoBuffer;", "buffer", "", "(Lio/ktor/utils/io/core/IoBuffer;)I", "dst", "length", "readAvailable", "(Lio/ktor/utils/io/core/IoBuffer;I)I", "Ljava/nio/ByteBuffer;", "(Ljava/nio/ByteBuffer;I)I", "", "([BII)I", "", "([DII)I", "", "([FII)I", "", "([III)I", "", "([JII)I", "", "([SII)I", "", "readByte", "()B", "", "readDouble", "()D", "", "readFloat", "()F", "readFully", "(Lio/ktor/utils/io/core/IoBuffer;I)V", "(Ljava/nio/ByteBuffer;I)V", "([BII)V", "([DII)V", "([FII)V", "([III)V", "([JII)V", "([SII)V", "readInt", "()I", "readLong", "()J", "", "readShort", "()S", "tryPeek", "Lio/ktor/utils/io/core/ByteOrder;", "getByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "byteOrder", "", "getEndOfInput", "()Z", "endOfInput"}, k = 1, mv = {1, 4, 1})
public interface Input extends Closeable {
    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    long discard(long n);

    ByteOrder getByteOrder();

    boolean getEndOfInput();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int peekTo(IoBuffer buffer);

    /* JADX INFO: renamed from: peekTo-1dgeIsk */
    long mo1740peekTo1dgeIsk(ByteBuffer destination, long destinationOffset, long offset, long min, long max);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(IoBuffer dst, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(ByteBuffer dst, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(byte[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(double[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(float[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(int[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(long[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readAvailable(short[] dst, int offset, int length);

    byte readByte();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ double readDouble();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ float readFloat();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(IoBuffer dst, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(ByteBuffer dst, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(byte[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(double[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(float[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(int[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(long[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void readFully(short[] dst, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ int readInt();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ long readLong();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ short readShort();

    void setByteOrder(ByteOrder byteOrder);

    int tryPeek();

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        @Deprecated(level = DeprecationLevel.ERROR, message = "Not supported anymore. All operations are big endian by default. Use readXXXLittleEndian or readXXX then X.reverseByteOrder() instead.")
        public static /* synthetic */ void getByteOrder$annotations() {
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "");
            InputArraysKt.readFully(input, bArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, short[] sArr, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(sArr, "");
            InputArraysKt.readFully(input, sArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, int[] iArr, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(iArr, "");
            InputArraysKt.readFully(input, iArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, long[] jArr, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(jArr, "");
            InputArraysKt.readFully(input, jArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, float[] fArr, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(fArr, "");
            InputArraysKt.readFully(input, fArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, double[] dArr, int i, int i2) throws Throwable {
            Intrinsics.checkNotNullParameter(dArr, "");
            InputArraysKt.readFully(input, dArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, IoBuffer ioBuffer, int i) throws Throwable {
            Intrinsics.checkNotNullParameter(ioBuffer, "");
            InputArraysKt.readFully(input, ioBuffer, i);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "");
            return InputArraysKt.readAvailable(input, bArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, short[] sArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(sArr, "");
            return InputArraysKt.readAvailable(input, sArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, int[] iArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(iArr, "");
            return InputArraysKt.readAvailable(input, iArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, long[] jArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(jArr, "");
            return InputArraysKt.readAvailable(input, jArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, float[] fArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(fArr, "");
            return InputArraysKt.readAvailable(input, fArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, double[] dArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(dArr, "");
            return InputArraysKt.readAvailable(input, dArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, IoBuffer ioBuffer, int i) {
            Intrinsics.checkNotNullParameter(ioBuffer, "");
            return InputArraysKt.readAvailable(input, ioBuffer, i);
        }

        public static /* synthetic */ void readFully$default(Input input, ByteBuffer byteBuffer, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readFully");
            }
            if ((i2 & 2) != 0) {
                i = byteBuffer.remaining();
            }
            input.readFully(byteBuffer, i);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void readFully(Input input, ByteBuffer byteBuffer, int i) throws EOFException {
            Intrinsics.checkNotNullParameter(byteBuffer, "");
            InputArraysJvmKt.readFully(input, byteBuffer, i);
        }

        public static /* synthetic */ int readAvailable$default(Input input, ByteBuffer byteBuffer, int i, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readAvailable");
            }
            if ((i2 & 2) != 0) {
                i = byteBuffer.remaining();
            }
            return input.readAvailable(byteBuffer, i);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int readAvailable(Input input, ByteBuffer byteBuffer, int i) {
            Intrinsics.checkNotNullParameter(byteBuffer, "");
            return InputArraysJvmKt.readAvailable(input, byteBuffer, i);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ int peekTo(Input input, IoBuffer ioBuffer) {
            Intrinsics.checkNotNullParameter(ioBuffer, "");
            return InputPeekKt.peekTo$default(input, (Buffer) ioBuffer, 0, 0, 0, 14, (Object) null);
        }

        /* JADX INFO: renamed from: peekTo-1dgeIsk$default, reason: not valid java name */
        public static /* synthetic */ long m1784peekTo1dgeIsk$default(Input input, ByteBuffer byteBuffer, long j, long j2, long j3, long j4, int i, Object obj) {
            if (obj == null) {
                return input.mo1740peekTo1dgeIsk(byteBuffer, j, (i & 4) != 0 ? 0L : j2, (i & 8) != 0 ? 1L : j3, (i & 16) != 0 ? Long.MAX_VALUE : j4);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: peekTo");
        }
    }
}
