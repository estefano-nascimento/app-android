package io.ktor.utils.io.core;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.DangerousInternalIoApi;
import io.ktor.utils.io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0013\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a1\u0010\b\u001a\u00060\u0006j\u0002`\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\b\u001a\u00060\u0006j\u0002`\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u000b\u001a#\u0010\u0011\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0013\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a,\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a,\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a#\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u001d2\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\u001e\u001a%\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u001f2\b\b\u0002\u0010\u0017\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001a\u0010 \u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020!2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010\"\u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020#2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010$\u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020%2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010&\u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020'2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010(\u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020)2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010*\u001a-\u0010\u001a\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0015\u001a\u00020+2\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0003¢\u0006\u0004\b\u001a\u0010,\u001aN\u00100\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032(\u0010/\u001a$\u0012\u0004\u0012\u00020\u001d\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b.\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b.\u0012\u0004\u0012\u00020\u00100-H\u0082\b¢\u0006\u0004\b0\u00101\u001aa\u00100\u001a\u00020\u0010*\u00020\u00002\u0006\u00102\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\f28\u0010/\u001a4\u0012\t\u0012\u00070\u0014¢\u0006\u0002\b.\u0012\t\u0012\u00070\f¢\u0006\u0002\b.\u0012\t\u0012\u00070\f¢\u0006\u0002\b.\u0012\t\u0012\u00070\f¢\u0006\u0002\b.\u0012\u0004\u0012\u00020\u001003H\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00104\u001aV\u00106\u001a\u00020\u0010*\u00020\u00002\u0006\u00105\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00032(\u0010/\u001a$\u0012\u0004\u0012\u00020\u001d\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b.\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b.\u0012\u0004\u0012\u00020\u00100-H\u0082\b¢\u0006\u0004\b6\u00107\u001a\u0019\u0010:\u001a\u00020\u0010*\u00020\u00002\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;\u001a+\u0010>\u001a\u00020\u0010*\u00020\u00002\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020=0<H\u0087\bø\u0001\u0001¢\u0006\u0004\b>\u0010?\u001a5\u0010A\u001a\u00020\u0010*\u00020\u00002\b\b\u0002\u0010@\u001a\u00020\u00032\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u00030<H\u0087\bø\u0001\u0001¢\u0006\u0004\bA\u0010B\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001"}, d2 = {"Lio/ktor/utils/io/core/Output;", "", "csq", "", "start", TtmlNode.END, "Ljava/lang/Appendable;", "Lkotlin/text/ColorUtilsCompanion;", "append", "(Lio/ktor/utils/io/core/Output;[CII)Ljava/lang/Appendable;", "", "(Lio/ktor/utils/io/core/Output;Ljava/lang/CharSequence;II)Ljava/lang/Appendable;", "", "times", "", "value", "", "fill", "(Lio/ktor/utils/io/core/Output;JB)V", "fillFallback", "Lio/ktor/utils/io/bits/Memory;", "src", "offset", "length", "writeFully-p0stHsI", "(Lio/ktor/utils/io/core/Output;Ljava/nio/ByteBuffer;II)V", "writeFully", "writeFully-sqKbz-I", "(Lio/ktor/utils/io/core/Output;Ljava/nio/ByteBuffer;JJ)V", "Lio/ktor/utils/io/core/Buffer;", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/Buffer;I)V", "Lio/ktor/utils/io/core/IoBuffer;", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/IoBuffer;I)V", "", "(Lio/ktor/utils/io/core/Output;[BII)V", "", "(Lio/ktor/utils/io/core/Output;[DII)V", "", "(Lio/ktor/utils/io/core/Output;[FII)V", "", "(Lio/ktor/utils/io/core/Output;[III)V", "", "(Lio/ktor/utils/io/core/Output;[JII)V", "", "(Lio/ktor/utils/io/core/Output;[SII)V", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "block", "writeFullyBytesTemplate", "(Lio/ktor/utils/io/core/Output;IILkotlin/jvm/functions/Function3;)V", "initialOffset", "Lkotlin/Function4;", "(Lio/ktor/utils/io/core/Output;JJLkotlin/jvm/functions/Function4;)V", "componentSize", "writeFullyTemplate", "(Lio/ktor/utils/io/core/Output;IIILkotlin/jvm/functions/Function3;)V", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "writePacket", "(Lio/ktor/utils/io/core/Output;Lio/ktor/utils/io/core/ByteReadPacket;)V", "Lkotlin/Function1;", "", "writeWhile", "(Lio/ktor/utils/io/core/Output;Lkotlin/jvm/functions/Function1;)V", "initialSize", "writeWhileSize", "(Lio/ktor/utils/io/core/Output;ILkotlin/jvm/functions/Function1;)V"}, k = 2, mv = {1, 4, 1})
public final class OutputKt {
    public static /* synthetic */ Appendable append$default(Output output, CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = charSequence.length();
        }
        return append(output, charSequence, i, i2);
    }

    public static final Appendable append(Output output, CharSequence charSequence, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(charSequence, "");
        Appendable appendableAppend = output.append(charSequence, i, i2);
        Intrinsics.checkNotNullExpressionValue(appendableAppend, "");
        return appendableAppend;
    }

    public static /* synthetic */ Appendable append$default(Output output, char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return append(output, cArr, i, i2);
    }

    public static final Appendable append(Output output, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        return output.append(cArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        writeFully(output, bArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        writeFully(output, sArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        writeFully(output, iArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        writeFully(output, jArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        writeFully(output, fArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        writeFully(output, dArr, i, i2);
    }

    public static /* synthetic */ void writeFully$default(Output output, IoBuffer ioBuffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            IoBuffer ioBuffer2 = ioBuffer;
            i = ioBuffer2.getWritePosition() - ioBuffer2.getReadPosition();
        }
        writeFully(output, ioBuffer, i);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility.")
    public static final /* synthetic */ void writeFully(Output output, IoBuffer ioBuffer, int i) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(ioBuffer, "");
        writeFully(output, (Buffer) ioBuffer, i);
    }

    /* JADX INFO: renamed from: writeFully-p0stHsI, reason: not valid java name */
    public static final void m1813writeFullyp0stHsI(Output output, ByteBuffer byteBuffer, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        m1814writeFullysqKbzI(output, byteBuffer, i, i2);
    }

    public static /* synthetic */ void fill$default(Output output, long j, byte b, int i, Object obj) {
        if ((i & 2) != 0) {
            b = 0;
        }
        fill(output, j, b);
    }

    public static final void fill(Output output, long j, byte b) {
        Intrinsics.checkNotNullParameter(output, "");
        if (!(output instanceof AbstractOutput)) {
            fillFallback(output, j, b);
            return;
        }
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        long j2 = 0;
        while (true) {
            try {
                int iMin = (int) Math.min(r4.getLimit() - r4.getWritePosition(), j - j2);
                BufferCompatibilityKt.fill((Buffer) chunkBufferPrepareWriteHead, iMin, b);
                j2 += (long) iMin;
                if (j2 >= j) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    private static final void fillFallback(Output output, long j, byte b) {
        for (long j2 = 0; j2 < j; j2++) {
            output.writeByte(b);
        }
    }

    @DangerousInternalIoApi
    public static final void writeWhile(Output output, Function1<? super Buffer, Boolean> function1) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (function1.invoke(chunkBufferPrepareWriteHead).booleanValue()) {
            try {
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    public static /* synthetic */ void writeWhileSize$default(Output output, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i, (ChunkBuffer) null);
        while (true) {
            try {
                int iIntValue = ((Number) function1.invoke(chunkBufferPrepareWriteHead)).intValue();
                if (iIntValue <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, iIntValue, chunkBufferPrepareWriteHead);
                }
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    @DangerousInternalIoApi
    public static final void writeWhileSize(Output output, int i, Function1<? super Buffer, Integer> function1) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(function1, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i, (ChunkBuffer) null);
        while (true) {
            try {
                int iIntValue = function1.invoke(chunkBufferPrepareWriteHead).intValue();
                if (iIntValue <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, iIntValue, chunkBufferPrepareWriteHead);
                }
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    public static final void writePacket(Output output, ByteReadPacket byteReadPacket) throws Throwable {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        if (output instanceof BytePacketBuilderBase) {
            ((BytePacketBuilderBase) output).writePacket(byteReadPacket);
            return;
        }
        ByteReadPacket byteReadPacket2 = byteReadPacket;
        boolean z = true;
        ChunkBuffer chunkBufferM1863prepareReadFirstHead = UnsafeKt.m1863prepareReadFirstHead((Input) byteReadPacket2, 1);
        if (chunkBufferM1863prepareReadFirstHead != null) {
            do {
                try {
                    writeFully$default(output, chunkBufferM1863prepareReadFirstHead, 0, 2, (Object) null);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    chunkBufferM1863prepareReadFirstHead = UnsafeKt.prepareReadNextHead(byteReadPacket2, chunkBufferM1863prepareReadFirstHead);
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                    if (z) {
                        UnsafeKt.completeReadHead(byteReadPacket2, chunkBufferM1863prepareReadFirstHead);
                    }
                    throw th;
                }
            } while (chunkBufferM1863prepareReadFirstHead != null);
        }
    }

    public static final void writeFully(Output output, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                if (i2 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 2, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, sArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                int i3 = i2 * 2;
                if (i3 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 4, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, iArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                int i3 = i2 * 4;
                if (i3 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 8, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, jArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                int i3 = i2 * 8;
                if (i3 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 4, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully((Buffer) chunkBuffer, fArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                int i3 = i2 * 4;
                if (i3 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 8, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully(chunkBuffer, dArr, i, iMin);
                i += iMin;
                i2 -= iMin;
                int i3 = i2 * 8;
                if (i3 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFully(Output output, Buffer buffer, int i) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(buffer, "");
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                BufferPrimitivesKt.writeFully(chunkBuffer, buffer, iMin);
                i -= iMin;
                if (i <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                }
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static /* synthetic */ void writeFully$default(Output output, Buffer buffer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = buffer.getWritePosition() - buffer.getReadPosition();
        }
        writeFully(output, buffer, i);
    }

    /* JADX INFO: renamed from: writeFully-sqKbz-I, reason: not valid java name */
    public static final void m1814writeFullysqKbzI(Output output, ByteBuffer byteBuffer, long j, long j2) throws Throwable {
        ChunkBuffer chunkBuffer;
        ChunkBuffer chunkBuffer2;
        long jMin;
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        long j3 = j;
        long j4 = j2;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                chunkBuffer2 = chunkBufferPrepareWriteHead;
                jMin = Math.min(j4, chunkBuffer2.getLimit() - chunkBuffer2.getWritePosition());
                chunkBuffer = chunkBufferPrepareWriteHead;
            } catch (Throwable th) {
                th = th;
                chunkBuffer = chunkBufferPrepareWriteHead;
            }
            try {
                Memory.m1595copyToiAfECsU(byteBuffer, chunkBuffer2.getMemory(), j3, jMin, chunkBuffer2.getWritePosition());
                chunkBuffer2.commitWritten((int) jMin);
                j3 += jMin;
                j4 -= jMin;
                if (j4 > 0) {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBuffer);
                } else {
                    UnsafeKt.afterHeadWrite(output, chunkBuffer);
                    return;
                }
            } catch (Throwable th2) {
                th = th2;
                UnsafeKt.afterHeadWrite(output, chunkBuffer);
                throw th;
            }
        }
    }

    private static final void writeFullyBytesTemplate(Output output, int i, int i2, Function3<? super Buffer, ? super Integer, ? super Integer, Unit> function3) {
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                function3.invoke(chunkBuffer, Integer.valueOf(i), Integer.valueOf(iMin));
                i += iMin;
                i2 -= iMin;
                if (i2 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                }
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    private static final void writeFullyBytesTemplate(Output output, long j, long j2, Function4<? super Memory, ? super Long, ? super Long, ? super Long, Unit> function4) {
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                long jMin = Math.min(j2, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                function4.invoke(Memory.m1592boximpl(chunkBuffer.getMemory()), Long.valueOf(chunkBuffer.getWritePosition()), Long.valueOf(j), Long.valueOf(jMin));
                chunkBuffer.commitWritten((int) jMin);
                j += jMin;
                j2 -= jMin;
                if (j2 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 1, chunkBufferPrepareWriteHead);
                }
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    private static final void writeFullyTemplate(Output output, int i, int i2, int i3, Function3<? super Buffer, ? super Integer, ? super Integer, Unit> function3) {
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min(i3, chunkBuffer.getLimit() - chunkBuffer.getWritePosition());
                function3.invoke(chunkBuffer, Integer.valueOf(i2), Integer.valueOf(iMin));
                i2 += iMin;
                i3 -= iMin;
                int i4 = i3 * i;
                if (i4 <= 0) {
                    return;
                } else {
                    chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i4, chunkBufferPrepareWriteHead);
                }
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }
}
