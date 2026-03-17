package io.ktor.utils.io.core;

import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.UnsafeKt;
import kotlin.Metadata;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0090\u0001\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0013\n\u0002\b\u0003\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\n\n\u0002\b\u0005\u001aO\u0010\b\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0006H\u0082\b¢\u0006\u0004\b\b\u0010\t\u001aW\u0010\b\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0006H\u0082\b¢\u0006\u0004\b\b\u0010\f\u001aK\u0010\u0014\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u001d\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0006H\u0082\b¢\u0006\u0004\b\u0014\u0010\u0015\u001aK\u0010\u0014\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u001d\u0010\u0013\u001a\u0019\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0006H\u0082\b¢\u0006\u0004\b\u0014\u0010\u0017\u001a!\u0010\u0019\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00182\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0019\u0010\u001b\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001b\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001d\u001a!\u0010\u001f\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010!\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u001e¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010!\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u001e¢\u0006\u0004\b!\u0010#\u001a-\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010'\u001a-\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u00020(2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010)\u001a-\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010+\u001a-\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u00020,2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010-\u001a-\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u00020.2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010/\u001a0\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u0002002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b1\u0010+\u001a0\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u0002022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b3\u0010-\u001a0\u0010&\u001a\u00020\u0004*\u00020\r2\u0006\u0010%\u001a\u0002042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b5\u0010/\u001a-\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u00020$2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u00106\u001a-\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u00020(2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u00107\u001a-\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u00020*2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u00108\u001a-\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u00020,2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u00109\u001a-\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u00020.2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e¢\u0006\u0004\b&\u0010:\u001a0\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u0002002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b;\u00108\u001a0\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u0002022\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b<\u00109\u001a0\u0010&\u001a\u00020\u0004*\u00020\u00162\u0006\u0010%\u001a\u0002042\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b=\u0010:\u001a!\u0010>\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b>\u0010?\u001a\u0019\u0010@\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020\u000e¢\u0006\u0004\b@\u0010A\u001a\u0019\u0010@\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u000e¢\u0006\u0004\b@\u0010B\u001a!\u0010D\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020C2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bD\u0010E\u001a\u0019\u0010F\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020C¢\u0006\u0004\bF\u0010G\u001a\u0019\u0010F\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020C¢\u0006\u0004\bF\u0010H\u001a!\u0010J\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020I2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bJ\u0010K\u001a\u0019\u0010L\u001a\u00020\u0004*\u00020\r2\u0006\u0010\u0002\u001a\u00020I¢\u0006\u0004\bL\u0010M\u001a\u0019\u0010L\u001a\u00020\u0004*\u00020\u00162\u0006\u0010\u0002\u001a\u00020I¢\u0006\u0004\bL\u0010N\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"", "T", "value", "Lkotlin/Function1;", "", "write", "Lkotlin/ExtensionFunctionType;", "reverse", "writePrimitiveTemplate", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/utils/io/core/ByteOrder;", "byteOrder", "(Ljava/lang/Object;Lio/ktor/utils/io/core/ByteOrder;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lio/ktor/utils/io/core/Buffer;", "", "offset", "length", "componentSize", "Lkotlin/Function2;", "writeComponent", "writeArrayTemplate", "(Lio/ktor/utils/io/core/Buffer;IIILkotlin/jvm/functions/Function2;)V", "Lio/ktor/utils/io/core/Output;", "(Lio/ktor/utils/io/core/Output;IIILkotlin/jvm/functions/Function2;)V", "", "writeDouble", "(Lio/ktor/utils/io/core/Output;DLio/ktor/utils/io/core/ByteOrder;)V", "writeDoubleLittleEndian", "(Lio/ktor/utils/io/core/Buffer;D)V", "(Lio/ktor/utils/io/core/Output;D)V", "", "writeFloat", "(Lio/ktor/utils/io/core/Output;FLio/ktor/utils/io/core/ByteOrder;)V", "writeFloatLittleEndian", "(Lio/ktor/utils/io/core/Buffer;F)V", "(Lio/ktor/utils/io/core/Output;F)V", "", "source", "writeFullyLittleEndian", "(Lio/ktor/utils/io/core/Buffer;[DII)V", "", "(Lio/ktor/utils/io/core/Buffer;[FII)V", "", "(Lio/ktor/utils/io/core/Buffer;[III)V", "", "(Lio/ktor/utils/io/core/Buffer;[JII)V", "", "(Lio/ktor/utils/io/core/Buffer;[SII)V", "Lkotlin/UIntArray;", "writeFullyLittleEndian-uM_xt_c", "Lkotlin/ULongArray;", "writeFullyLittleEndian-eOostTs", "Lkotlin/UShortArray;", "writeFullyLittleEndian-d1ESLyo", "(Lio/ktor/utils/io/core/Output;[DII)V", "(Lio/ktor/utils/io/core/Output;[FII)V", "(Lio/ktor/utils/io/core/Output;[III)V", "(Lio/ktor/utils/io/core/Output;[JII)V", "(Lio/ktor/utils/io/core/Output;[SII)V", "writeFullyLittleEndian-kYjf2rc", "writeFullyLittleEndian-3GkuuDw", "writeFullyLittleEndian-Hjr7jUQ", "writeInt", "(Lio/ktor/utils/io/core/Output;ILio/ktor/utils/io/core/ByteOrder;)V", "writeIntLittleEndian", "(Lio/ktor/utils/io/core/Buffer;I)V", "(Lio/ktor/utils/io/core/Output;I)V", "", "writeLong", "(Lio/ktor/utils/io/core/Output;JLio/ktor/utils/io/core/ByteOrder;)V", "writeLongLittleEndian", "(Lio/ktor/utils/io/core/Buffer;J)V", "(Lio/ktor/utils/io/core/Output;J)V", "", "writeShort", "(Lio/ktor/utils/io/core/Output;SLio/ktor/utils/io/core/ByteOrder;)V", "writeShortLittleEndian", "(Lio/ktor/utils/io/core/Buffer;S)V", "(Lio/ktor/utils/io/core/Output;S)V"}, k = 2, mv = {1, 4, 1})
public final class OutputLittleEndianKt {
    /* JADX INFO: renamed from: writeFullyLittleEndian-Hjr7jUQ$default, reason: not valid java name */
    public static /* synthetic */ void m1818writeFullyLittleEndianHjr7jUQ$default(Output output, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1817writeFullyLittleEndianHjr7jUQ(output, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-Hjr7jUQ, reason: not valid java name */
    public static final void m1817writeFullyLittleEndianHjr7jUQ(Output output, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        writeFullyLittleEndian(output, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-d1ESLyo$default, reason: not valid java name */
    public static /* synthetic */ void m1820writeFullyLittleEndiand1ESLyo$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        m1819writeFullyLittleEndiand1ESLyo(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-d1ESLyo, reason: not valid java name */
    public static final void m1819writeFullyLittleEndiand1ESLyo(Buffer buffer, short[] sArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        writeFullyLittleEndian(buffer, sArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Output output, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        writeFullyLittleEndian(output, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-kYjf2rc$default, reason: not valid java name */
    public static /* synthetic */ void m1824writeFullyLittleEndiankYjf2rc$default(Output output, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1823writeFullyLittleEndiankYjf2rc(output, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-kYjf2rc, reason: not valid java name */
    public static final void m1823writeFullyLittleEndiankYjf2rc(Output output, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        writeFullyLittleEndian(output, iArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Output output, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        writeFullyLittleEndian(output, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-3GkuuDw$default, reason: not valid java name */
    public static /* synthetic */ void m1816writeFullyLittleEndian3GkuuDw$default(Output output, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1815writeFullyLittleEndian3GkuuDw(output, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-3GkuuDw, reason: not valid java name */
    public static final void m1815writeFullyLittleEndian3GkuuDw(Output output, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        writeFullyLittleEndian(output, jArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Output output, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        writeFullyLittleEndian(output, jArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Output output, float[] fArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        writeFullyLittleEndian(output, fArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Output output, double[] dArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        writeFullyLittleEndian(output, dArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Buffer buffer, short[] sArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = sArr.length - i;
        }
        writeFullyLittleEndian(buffer, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-uM_xt_c$default, reason: not valid java name */
    public static /* synthetic */ void m1826writeFullyLittleEndianuM_xt_c$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        m1825writeFullyLittleEndianuM_xt_c(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-uM_xt_c, reason: not valid java name */
    public static final void m1825writeFullyLittleEndianuM_xt_c(Buffer buffer, int[] iArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        writeFullyLittleEndian(buffer, iArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Buffer buffer, int[] iArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = iArr.length - i;
        }
        writeFullyLittleEndian(buffer, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-eOostTs$default, reason: not valid java name */
    public static /* synthetic */ void m1822writeFullyLittleEndianeOostTs$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        m1821writeFullyLittleEndianeOostTs(buffer, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFullyLittleEndian-eOostTs, reason: not valid java name */
    public static final void m1821writeFullyLittleEndianeOostTs(Buffer buffer, long[] jArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        writeFullyLittleEndian(buffer, jArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Buffer buffer, long[] jArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = jArr.length - i;
        }
        writeFullyLittleEndian(buffer, jArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Buffer buffer, float[] fArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = fArr.length - i;
        }
        writeFullyLittleEndian(buffer, fArr, i, i2);
    }

    public static /* synthetic */ void writeFullyLittleEndian$default(Buffer buffer, double[] dArr, int i, int i2, int i3, Object obj) throws InsufficientSpaceException {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = dArr.length - i;
        }
        writeFullyLittleEndian(buffer, dArr, i, i2);
    }

    private static final <T> void writePrimitiveTemplate(T t, Function1<? super T, Unit> function1, Function1<? super T, ? extends T> function12) {
        function1.invoke(function12.invoke(t));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    private static final <T> void writePrimitiveTemplate(T t, ByteOrder byteOrder, Function1<? super T, Unit> function1, Function1<? super T, ? extends T> function12) {
        ?? Invoke = t;
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            Invoke = function12.invoke(t);
        }
        function1.invoke((Object) Invoke);
    }

    public static final void writeShort(Output output, short s, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            s = Short.reverseBytes(s);
        }
        OutputPrimitivesKt.writeShort(output, s);
    }

    public static final void writeInt(Output output, int i, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            i = Integer.reverseBytes(i);
        }
        OutputPrimitivesKt.writeInt(output, i);
    }

    public static final void writeLong(Output output, long j, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            j = Long.reverseBytes(j);
        }
        OutputPrimitivesKt.writeLong(output, j);
    }

    public static final void writeFloat(Output output, float f, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            f = Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(f)));
        }
        OutputPrimitivesKt.writeFloat(output, f);
    }

    public static final void writeDouble(Output output, double d, ByteOrder byteOrder) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(byteOrder, "");
        if (WhenMappings.$EnumSwitchMapping$0[byteOrder.ordinal()] != 1) {
            d = Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(d)));
        }
        OutputPrimitivesKt.writeDouble(output, d);
    }

    public static final void writeShortLittleEndian(Output output, short s) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeShort(output, Short.reverseBytes(s));
    }

    public static final void writeIntLittleEndian(Output output, int i) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeInt(output, Integer.reverseBytes(i));
    }

    public static final void writeLongLittleEndian(Output output, long j) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeLong(output, Long.reverseBytes(j));
    }

    public static final void writeFloatLittleEndian(Output output, float f) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeFloat(output, Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(f))));
    }

    public static final void writeDoubleLittleEndian(Output output, double d) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeDouble(output, Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(d))));
    }

    public static final void writeShortLittleEndian(Buffer buffer, short s) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        BufferPrimitivesKt.writeShort(buffer, Short.reverseBytes(s));
    }

    public static final void writeIntLittleEndian(Buffer buffer, int i) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        BufferPrimitivesKt.writeInt(buffer, Integer.reverseBytes(i));
    }

    public static final void writeLongLittleEndian(Buffer buffer, long j) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        BufferPrimitivesKt.writeLong(buffer, Long.reverseBytes(j));
    }

    public static final void writeFloatLittleEndian(Buffer buffer, float f) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        BufferPrimitivesKt.writeFloat(buffer, Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(f))));
    }

    public static final void writeDoubleLittleEndian(Buffer buffer, double d) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        BufferPrimitivesKt.writeDouble(buffer, Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(d))));
    }

    public static final void writeFullyLittleEndian(Output output, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        int i3 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 2, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / 2, i3 - i) + i;
                int i4 = iMin - 1;
                if (i <= i4) {
                    while (true) {
                        BufferPrimitivesKt.writeShort(chunkBuffer, Short.reverseBytes(sArr[i]));
                        if (i == i4) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i5 = iMin < i3 ? 2 : 0;
                if (i5 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i5, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFullyLittleEndian(Output output, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        int i3 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 4, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / 4, i3 - i) + i;
                int i4 = iMin - 1;
                if (i <= i4) {
                    while (true) {
                        BufferPrimitivesKt.writeInt(chunkBuffer, Integer.reverseBytes(iArr[i]));
                        if (i == i4) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i5 = iMin < i3 ? 4 : 0;
                if (i5 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i5, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFullyLittleEndian(Output output, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        int i3 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 8, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / 8, i3 - i) + i;
                int i4 = iMin - 1;
                if (i <= i4) {
                    while (true) {
                        BufferPrimitivesKt.writeLong(chunkBuffer, Long.reverseBytes(jArr[i]));
                        if (i == i4) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i5 = iMin < i3 ? 8 : 0;
                if (i5 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i5, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFullyLittleEndian(Output output, float[] fArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        int i3 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 4, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / 4, i3 - i) + i;
                int i4 = iMin - 1;
                if (i <= i4) {
                    while (true) {
                        BufferPrimitivesKt.writeFloat(chunkBuffer, Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i]))));
                        if (i == i4) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i5 = iMin < i3 ? 4 : 0;
                if (i5 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i5, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFullyLittleEndian(Output output, double[] dArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        int i3 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, 8, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / 8, i3 - i) + i;
                int i4 = iMin - 1;
                if (i <= i4) {
                    while (true) {
                        BufferPrimitivesKt.writeDouble(chunkBuffer, Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i]))));
                        if (i == i4) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i5 = iMin < i3 ? 8 : 0;
                if (i5 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i5, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
            }
        }
    }

    public static final void writeFullyLittleEndian(Buffer buffer, short[] sArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / 2, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            BufferPrimitivesKt.writeShort(buffer, Short.reverseBytes(sArr[i]));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void writeFullyLittleEndian(Buffer buffer, int[] iArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / 4, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            BufferPrimitivesKt.writeInt(buffer, Integer.reverseBytes(iArr[i]));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void writeFullyLittleEndian(Buffer buffer, long[] jArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / 8, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            BufferPrimitivesKt.writeLong(buffer, Long.reverseBytes(jArr[i]));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void writeFullyLittleEndian(Buffer buffer, float[] fArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(fArr, "");
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / 4, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            BufferPrimitivesKt.writeFloat(buffer, Float.intBitsToFloat(Integer.reverseBytes(Float.floatToRawIntBits(fArr[i]))));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    public static final void writeFullyLittleEndian(Buffer buffer, double[] dArr, int i, int i2) throws InsufficientSpaceException {
        Intrinsics.checkNotNullParameter(buffer, "");
        Intrinsics.checkNotNullParameter(dArr, "");
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / 8, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            BufferPrimitivesKt.writeDouble(buffer, Double.longBitsToDouble(Long.reverseBytes(Double.doubleToRawLongBits(dArr[i]))));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    private static final void writeArrayTemplate(Output output, int i, int i2, int i3, Function2<? super Buffer, ? super Integer, Unit> function2) {
        int i4 = i2 + i;
        ChunkBuffer chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i3, (ChunkBuffer) null);
        while (true) {
            try {
                ChunkBuffer chunkBuffer = chunkBufferPrepareWriteHead;
                int iMin = Math.min((chunkBuffer.getLimit() - chunkBuffer.getWritePosition()) / i3, i4 - i) + i;
                int i5 = iMin - 1;
                if (i <= i5) {
                    while (true) {
                        function2.invoke(chunkBuffer, Integer.valueOf(i));
                        if (i == i5) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                int i6 = iMin < i4 ? i3 : 0;
                if (i6 <= 0) {
                    return;
                }
                chunkBufferPrepareWriteHead = UnsafeKt.prepareWriteHead(output, i6, chunkBufferPrepareWriteHead);
                i = iMin;
            } finally {
                InlineMarker.finallyStart(1);
                UnsafeKt.afterHeadWrite(output, chunkBufferPrepareWriteHead);
                InlineMarker.finallyEnd(1);
            }
        }
    }

    private static final void writeArrayTemplate(Buffer buffer, int i, int i2, int i3, Function2<? super Buffer, ? super Integer, Unit> function2) {
        int iMin = (Math.min((buffer.getLimit() - buffer.getWritePosition()) / i3, (i2 + i) - i) + i) - 1;
        if (i > iMin) {
            return;
        }
        while (true) {
            function2.invoke(buffer, Integer.valueOf(i));
            if (i == iMin) {
                return;
            } else {
                i++;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 4, 1})
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ByteOrder.values().length];
            $EnumSwitchMapping$0 = iArr;
            iArr[ByteOrder.BIG_ENDIAN.ordinal()] = 1;
        }
    }
}
