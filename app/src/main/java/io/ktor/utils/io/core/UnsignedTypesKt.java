package io.ktor.utils.io.core;

import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u001a3\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a3\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a3\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\u0013*\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u0016*\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u0019*\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u001c*\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a3\u0010#\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a3\u0010#\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010 \u001a\u00020\n2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a3\u0010#\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010 \u001a\u00020\r2\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a3\u0010#\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010 \u001a\u00020\u00102\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010-\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010*\u001a\u00020\u0013H\u0086\bø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u00100\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010*\u001a\u00020\u0016H\u0086\bø\u0001\u0000¢\u0006\u0004\b.\u0010/\u001a\u001f\u00103\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010*\u001a\u00020\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b1\u00102\u001a\u001f\u00106\u001a\u00020\u0006*\u00020\u001f2\u0006\u0010*\u001a\u00020\u001cH\u0086\bø\u0001\u0000¢\u0006\u0004\b4\u00105\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Lkotlin/UByteArray;", "dst", "", "offset", "length", "", "readFully-kDL3d6Y", "(Lio/ktor/utils/io/core/Input;[BII)V", "readFully", "Lkotlin/UIntArray;", "readFully-PIFet3Y", "(Lio/ktor/utils/io/core/Input;[III)V", "Lkotlin/ULongArray;", "readFully-r2sAqVg", "(Lio/ktor/utils/io/core/Input;[JII)V", "Lkotlin/UShortArray;", "readFully-Lv-FXd8", "(Lio/ktor/utils/io/core/Input;[SII)V", "Lkotlin/UByte;", "readUByte", "(Lio/ktor/utils/io/core/Input;)B", "Lkotlin/UInt;", "readUInt", "(Lio/ktor/utils/io/core/Input;)I", "Lkotlin/ULong;", "readULong", "(Lio/ktor/utils/io/core/Input;)J", "Lkotlin/UShort;", "readUShort", "(Lio/ktor/utils/io/core/Input;)S", "Lio/ktor/utils/io/core/Output;", "array", "writeFully-wDeirj4", "(Lio/ktor/utils/io/core/Output;[BII)V", "writeFully", "writeFully-kYjf2rc", "(Lio/ktor/utils/io/core/Output;[III)V", "writeFully-3GkuuDw", "(Lio/ktor/utils/io/core/Output;[JII)V", "writeFully-Hjr7jUQ", "(Lio/ktor/utils/io/core/Output;[SII)V", "v", "writeUByte-9EPp-TE", "(Lio/ktor/utils/io/core/Output;B)V", "writeUByte", "writeUInt-fzK-hLo", "(Lio/ktor/utils/io/core/Output;I)V", "writeUInt", "writeULong-O6EZHW0", "(Lio/ktor/utils/io/core/Output;J)V", "writeULong", "writeUShort-SLr1GAc", "(Lio/ktor/utils/io/core/Output;S)V", "writeUShort"}, k = 2, mv = {1, 4, 1})
public final class UnsignedTypesKt {
    public static final byte readUByte(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return UByte.m1890constructorimpl(input.readByte());
    }

    public static final short readUShort(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return UShort.m2157constructorimpl(InputPrimitivesKt.readShort(input));
    }

    public static final int readUInt(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return UInt.m1971constructorimpl(InputPrimitivesKt.readInt(input));
    }

    public static final long readULong(Input input) {
        Intrinsics.checkNotNullParameter(input, "");
        return ULong.m2050constructorimpl(InputPrimitivesKt.readLong(input));
    }

    /* JADX INFO: renamed from: readFully-kDL3d6Y$default, reason: not valid java name */
    public static /* synthetic */ void m1832readFullykDL3d6Y$default(Input input, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        InputArraysKt.readFully(input, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-kDL3d6Y, reason: not valid java name */
    public static final void m1831readFullykDL3d6Y(Input input, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        InputArraysKt.readFully(input, bArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-Lv-FXd8$default, reason: not valid java name */
    public static /* synthetic */ void m1828readFullyLvFXd8$default(Input input, short[] sArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        InputArraysKt.readFully(input, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-Lv-FXd8, reason: not valid java name */
    public static final void m1827readFullyLvFXd8(Input input, short[] sArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        InputArraysKt.readFully(input, sArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-PIFet3Y$default, reason: not valid java name */
    public static /* synthetic */ void m1830readFullyPIFet3Y$default(Input input, int[] iArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        InputArraysKt.readFully(input, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-PIFet3Y, reason: not valid java name */
    public static final void m1829readFullyPIFet3Y(Input input, int[] iArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        InputArraysKt.readFully(input, iArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-r2sAqVg$default, reason: not valid java name */
    public static /* synthetic */ void m1834readFullyr2sAqVg$default(Input input, long[] jArr, int i, int i2, int i3, Object obj) throws Throwable {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        InputArraysKt.readFully(input, jArr, i, i2);
    }

    /* JADX INFO: renamed from: readFully-r2sAqVg, reason: not valid java name */
    public static final void m1833readFullyr2sAqVg(Input input, long[] jArr, int i, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(input, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        InputArraysKt.readFully(input, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeUByte-9EPp-TE, reason: not valid java name */
    public static final void m1843writeUByte9EPpTE(Output output, byte b) {
        Intrinsics.checkNotNullParameter(output, "");
        output.writeByte(b);
    }

    /* JADX INFO: renamed from: writeUShort-SLr1GAc, reason: not valid java name */
    public static final void m1846writeUShortSLr1GAc(Output output, short s) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeShort(output, s);
    }

    /* JADX INFO: renamed from: writeUInt-fzK-hLo, reason: not valid java name */
    public static final void m1844writeUIntfzKhLo(Output output, int i) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeInt(output, i);
    }

    /* JADX INFO: renamed from: writeULong-O6EZHW0, reason: not valid java name */
    public static final void m1845writeULongO6EZHW0(Output output, long j) {
        Intrinsics.checkNotNullParameter(output, "");
        OutputPrimitivesKt.writeLong(output, j);
    }

    /* JADX INFO: renamed from: writeFully-wDeirj4$default, reason: not valid java name */
    public static /* synthetic */ void m1842writeFullywDeirj4$default(Output output, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UByteArray.m1953getSizeimpl(bArr) - i;
        }
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        OutputKt.writeFully(output, bArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-wDeirj4, reason: not valid java name */
    public static final void m1841writeFullywDeirj4(Output output, byte[] bArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(bArr, "");
        OutputKt.writeFully(output, bArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-Hjr7jUQ$default, reason: not valid java name */
    public static /* synthetic */ void m1838writeFullyHjr7jUQ$default(Output output, short[] sArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UShortArray.m2216getSizeimpl(sArr) - i;
        }
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        OutputKt.writeFully(output, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-Hjr7jUQ, reason: not valid java name */
    public static final void m1837writeFullyHjr7jUQ(Output output, short[] sArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(sArr, "");
        OutputKt.writeFully(output, sArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-kYjf2rc$default, reason: not valid java name */
    public static /* synthetic */ void m1840writeFullykYjf2rc$default(Output output, int[] iArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = UIntArray.m2032getSizeimpl(iArr) - i;
        }
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        OutputKt.writeFully(output, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-kYjf2rc, reason: not valid java name */
    public static final void m1839writeFullykYjf2rc(Output output, int[] iArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(iArr, "");
        OutputKt.writeFully(output, iArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-3GkuuDw$default, reason: not valid java name */
    public static /* synthetic */ void m1836writeFully3GkuuDw$default(Output output, long[] jArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = ULongArray.m2111getSizeimpl(jArr) - i;
        }
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        OutputKt.writeFully(output, jArr, i, i2);
    }

    /* JADX INFO: renamed from: writeFully-3GkuuDw, reason: not valid java name */
    public static final void m1835writeFully3GkuuDw(Output output, long[] jArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(output, "");
        Intrinsics.checkNotNullParameter(jArr, "");
        OutputKt.writeFully(output, jArr, i, i2);
    }
}
