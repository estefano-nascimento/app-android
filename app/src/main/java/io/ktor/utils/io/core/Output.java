package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import java.io.Closeable;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00060\u0001j\u0002`\u00022\u00060\u0003j\u0002`\u0004J+\u0010\n\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH&¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u0010\"J\u0017\u0010!\u001a\u00020\f2\u0006\u0010$\u001a\u00020#H\u0017¢\u0006\u0004\b!\u0010%J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020&2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u0010(J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020)2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u0010*J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u0010,J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020-2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u0010.J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020/2\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u00100J'\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u0002012\u0006\u0010'\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u0007H\u0017¢\u0006\u0004\b!\u00102J\u0017\u00103\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0007H\u0017¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u000fH\u0017¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\f2\u0006\u0010\u0012\u001a\u000207H\u0017¢\u0006\u0004\b8\u00109R\"\u0010@\u001a\u00020:8'@'X§\u000e¢\u0006\u0012\u0012\u0004\b?\u0010\u000e\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>"}, d2 = {"Lio/ktor/utils/io/core/Output;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/FlutterError;", "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "", "csq", "", "start", TtmlNode.END, "append", "([CII)Ljava/lang/Appendable;", "", "close", "()V", "", "n", "", "v", "fill", "(JB)V", "flush", "writeByte", "(B)V", "", "writeDouble", "(D)V", "", "writeFloat", "(F)V", "Lio/ktor/utils/io/core/IoBuffer;", "src", "length", "writeFully", "(Lio/ktor/utils/io/core/IoBuffer;I)V", "Ljava/nio/ByteBuffer;", "bb", "(Ljava/nio/ByteBuffer;)V", "", "offset", "([BII)V", "", "([DII)V", "", "([FII)V", "", "([III)V", "", "([JII)V", "", "([SII)V", "writeInt", "(I)V", "writeLong", "(J)V", "", "writeShort", "(S)V", "Lio/ktor/utils/io/core/ByteOrder;", "getByteOrder", "()Lio/ktor/utils/io/core/ByteOrder;", "setByteOrder", "(Lio/ktor/utils/io/core/ByteOrder;)V", "getByteOrder$annotations", "byteOrder"}, k = 1, mv = {1, 4, 1})
public interface Output extends Closeable, Appendable {
    Appendable append(char[] csq, int start, int end);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void fill(long n, byte v);

    void flush();

    ByteOrder getByteOrder();

    void setByteOrder(ByteOrder byteOrder);

    void writeByte(byte v);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeDouble(double v);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFloat(float v);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(IoBuffer src, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(ByteBuffer bb);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(byte[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(double[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(float[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(int[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(long[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeFully(short[] src, int offset, int length);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeInt(int v);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeLong(long v);

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    /* synthetic */ void writeShort(short v);

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public static final class DefaultImpls {
        @Deprecated(message = "Write with writeXXXLittleEndian or do X.reverseByteOrder() and then writeXXX instead.")
        public static /* synthetic */ void getByteOrder$annotations() {
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "");
            OutputKt.writeFully(output, bArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, short[] sArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(sArr, "");
            OutputKt.writeFully(output, sArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, int[] iArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(iArr, "");
            OutputKt.writeFully(output, iArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, long[] jArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(jArr, "");
            OutputKt.writeFully(output, jArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, float[] fArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(fArr, "");
            OutputKt.writeFully(output, fArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, double[] dArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(dArr, "");
            OutputKt.writeFully(output, dArr, i, i2);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, IoBuffer ioBuffer, int i) {
            Intrinsics.checkNotNullParameter(ioBuffer, "");
            OutputKt.writeFully(output, (Buffer) ioBuffer, i);
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
        public static /* synthetic */ void writeFully(Output output, ByteBuffer byteBuffer) {
            Intrinsics.checkNotNullParameter(byteBuffer, "");
            OutputArraysJVMKt.writeFully(output, byteBuffer);
        }
    }
}
