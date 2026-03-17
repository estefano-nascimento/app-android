package io.ktor.utils.io.core;

import io.flutter.embedding.android.KeyboardMap;
import io.ktor.utils.io.bits.Memory;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000b\u001a\u0019\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010\u001a0\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\t2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00030\u0013H\u0082\b¢\u0006\u0004\b\u0017\u0010\u0018\u001a>\u0010\u001d\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\t2\u001d\u0010\u001c\u001a\u0019\u0012\u0004\u0012\u00020\u001a\u0012\t\u0012\u00070\t¢\u0006\u0002\b\u001b\u0012\u0004\u0012\u00020\u00030\u0019H\u0082\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010 \u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001f¢\u0006\u0004\b \u0010!\u001a\u001b\u0010\"\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010!\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Output;", "", "value", "", "writeDouble", "(Lio/ktor/utils/io/core/Output;D)V", "", "writeFloat", "(Lio/ktor/utils/io/core/Output;F)V", "", "writeInt", "(Lio/ktor/utils/io/core/Output;I)V", "writeIntByteByByte", "writeIntFallback", "", "writeLong", "(Lio/ktor/utils/io/core/Output;J)V", "writeLongFallback", "componentSize", "Lkotlin/Function1;", "Lio/ktor/utils/io/core/Buffer;", "writeOperation", "", "writePrimitiveFallbackTemplate", "(Lio/ktor/utils/io/core/Output;ILkotlin/jvm/functions/Function1;)Z", "Lkotlin/Function2;", "Lio/ktor/utils/io/bits/Memory;", "Lkotlin/ParameterName;", "block", "writePrimitiveTemplate", "(Lio/ktor/utils/io/core/Output;ILkotlin/jvm/functions/Function2;)Z", "", "writeShort", "(Lio/ktor/utils/io/core/Output;S)V", "writeShortFallback"}, k = 2, mv = {1, 4, 1})
public final class OutputPrimitivesKt {
    private static final void writeIntByteByByte(Output output, int i) {
        short s = (short) (i >>> 16);
        output.writeByte((byte) (s >>> 8));
        output.writeByte((byte) (s & 255));
        short s2 = (short) (i & 65535);
        output.writeByte((byte) (s2 >>> 8));
        output.writeByte((byte) (s2 & 255));
    }

    private static final boolean writePrimitiveTemplate(Output output, int i, Function2<? super Memory, ? super Integer, Unit> function2) {
        if (!(output instanceof AbstractOutput)) {
            return false;
        }
        AbstractOutput abstractOutput = (AbstractOutput) output;
        int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
        if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io <= i) {
            return false;
        }
        abstractOutput.setTailPosition$ktor_io(i + tailPosition$ktor_io);
        function2.invoke(Memory.m1592boximpl(abstractOutput.m1745getTailMemorySK3TCg8$ktor_io()), Integer.valueOf(tailPosition$ktor_io));
        return true;
    }

    private static final boolean writePrimitiveFallbackTemplate(Output output, int i, Function1<? super Buffer, Unit> function1) {
        if (!(output instanceof AbstractOutput)) {
            return false;
        }
        AbstractOutput abstractOutput = (AbstractOutput) output;
        function1.invoke(abstractOutput.prepareWriteHead(i));
        abstractOutput.afterHeadWrite();
        return true;
    }

    public static final void writeShort(Output output, short s) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
            if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io > 2) {
                abstractOutput.setTailPosition$ktor_io(tailPosition$ktor_io + 2);
                abstractOutput.m1745getTailMemorySK3TCg8$ktor_io().putShort(tailPosition$ktor_io, s);
                return;
            }
        }
        writeShortFallback(output, s);
    }

    private static final void writeShortFallback(Output output, short s) throws InsufficientSpaceException {
        if (!(output instanceof AbstractOutput)) {
            output.writeByte((byte) (s >>> 8));
            output.writeByte((byte) (s & 255));
        } else {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            BufferPrimitivesKt.writeShort(abstractOutput.prepareWriteHead(2), s);
            abstractOutput.afterHeadWrite();
        }
    }

    public static final void writeInt(Output output, int i) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
            if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io > 4) {
                abstractOutput.setTailPosition$ktor_io(tailPosition$ktor_io + 4);
                abstractOutput.m1745getTailMemorySK3TCg8$ktor_io().putInt(tailPosition$ktor_io, i);
                return;
            }
        }
        writeIntFallback(output, i);
    }

    private static final void writeIntFallback(Output output, int i) throws InsufficientSpaceException {
        if (!(output instanceof AbstractOutput)) {
            writeIntByteByByte(output, i);
            return;
        }
        AbstractOutput abstractOutput = (AbstractOutput) output;
        BufferPrimitivesKt.writeInt(abstractOutput.prepareWriteHead(4), i);
        abstractOutput.afterHeadWrite();
    }

    public static final void writeLong(Output output, long j) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
            if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io > 8) {
                abstractOutput.setTailPosition$ktor_io(tailPosition$ktor_io + 8);
                abstractOutput.m1745getTailMemorySK3TCg8$ktor_io().putLong(tailPosition$ktor_io, j);
                return;
            }
        }
        writeLongFallback(output, j);
    }

    private static final void writeLongFallback(Output output, long j) throws InsufficientSpaceException {
        if (!(output instanceof AbstractOutput)) {
            writeIntByteByByte(output, (int) (j >>> 32));
            writeIntByteByByte(output, (int) (j & KeyboardMap.kValueMask));
        } else {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            BufferPrimitivesKt.writeLong(abstractOutput.prepareWriteHead(8), j);
            abstractOutput.afterHeadWrite();
        }
    }

    public static final void writeFloat(Output output, float f) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
            if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io > 4) {
                abstractOutput.setTailPosition$ktor_io(tailPosition$ktor_io + 4);
                abstractOutput.m1745getTailMemorySK3TCg8$ktor_io().putFloat(tailPosition$ktor_io, f);
                return;
            }
        }
        writeIntFallback(output, Float.floatToRawIntBits(f));
    }

    public static final void writeDouble(Output output, double d) {
        Intrinsics.checkNotNullParameter(output, "");
        if (output instanceof AbstractOutput) {
            AbstractOutput abstractOutput = (AbstractOutput) output;
            int tailPosition$ktor_io = abstractOutput.getTailPosition$ktor_io();
            if (abstractOutput.getTailEndExclusive$ktor_io() - tailPosition$ktor_io > 8) {
                abstractOutput.setTailPosition$ktor_io(tailPosition$ktor_io + 8);
                abstractOutput.m1745getTailMemorySK3TCg8$ktor_io().putDouble(tailPosition$ktor_io, d);
                return;
            }
        }
        writeLongFallback(output, Double.doubleToRawLongBits(d));
    }
}
