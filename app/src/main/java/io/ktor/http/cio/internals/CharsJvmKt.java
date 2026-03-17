package io.ktor.http.cio.internals;

import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u0000*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "value", "", "toHex", "(II)[B", "Ljava/nio/ByteBuffer;", "writeIntHex", "(Ljava/nio/ByteBuffer;I)I"}, k = 2, mv = {1, 4, 1})
public final class CharsJvmKt {
    public static final int writeIntHex(ByteBuffer byteBuffer, int i) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        if (i <= 0) {
            throw new IllegalArgumentException("Does only work for positive numbers".toString());
        }
        byte[] hexLetterTable = CharsKt.getHexLetterTable();
        int i2 = 0;
        for (int i3 = 0; i3 < 8; i3++) {
            int i4 = i & 15;
            i2 = i4 == 0 ? i2 + 1 : 0;
            i >>>= 4;
            byteBuffer.put(7 - i3, hexLetterTable[i4]);
        }
        return i2;
    }

    public static final byte[] toHex(int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("Does only work for positive numbers".toString());
        }
        byte[] hexLetterTable = CharsKt.getHexLetterTable();
        byte[] bArr = new byte[8];
        int i3 = 0;
        while (i3 < 8) {
            bArr[7 - i3] = hexLetterTable[i2 & 15];
            i3++;
            i2 >>>= 4;
        }
        return bArr;
    }
}
