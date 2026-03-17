package io.ktor.utils.io.internal;

import io.ktor.utils.io.charsets.UTFKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\u001a/\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a@\u0010\b\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0082\b¢\u0006\u0004\b\b\u0010\u000e\u001a+\u0010\u000f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0007\u001a@\u0010\u000f\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0082\b¢\u0006\u0004\b\u000f\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0011\u001a+\u0010\u0013\u001a\u00020\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0011"}, d2 = {"Ljava/nio/ByteBuffer;", "", "out", "", "offset", "length", "decodeASCII", "(Ljava/nio/ByteBuffer;[CII)I", "decodeASCII3_array", "Lkotlin/Function1;", "", "", "predicate", "", "(Ljava/nio/ByteBuffer;[CIILkotlin/jvm/functions/Function1;)J", "decodeASCII3_buffer", "decodeASCIILine", "(Ljava/nio/ByteBuffer;[CII)J", "decodeASCIILine_array", "decodeASCIILine_buffer"}, k = 2, mv = {1, 4, 1})
public final class StringsKt {
    public static /* synthetic */ int decodeASCII$default(ByteBuffer byteBuffer, char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return decodeASCII(byteBuffer, cArr, i, i2);
    }

    public static final int decodeASCII(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        if (byteBuffer.hasArray()) {
            return decodeASCII3_array(byteBuffer, cArr, i, i2);
        }
        return decodeASCII3_buffer(byteBuffer, cArr, i, i2);
    }

    public static /* synthetic */ long decodeASCIILine$default(ByteBuffer byteBuffer, char[] cArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = cArr.length;
        }
        return decodeASCIILine(byteBuffer, cArr, i, i2);
    }

    public static final long decodeASCIILine(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        Intrinsics.checkNotNullParameter(byteBuffer, "");
        Intrinsics.checkNotNullParameter(cArr, "");
        return byteBuffer.hasArray() ? decodeASCIILine_array(byteBuffer, cArr, i, i2) : decodeASCIILine_buffer(byteBuffer, cArr, i, i2);
    }

    private static final int decodeASCII3_array(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        int i3;
        int i4 = i2 + i;
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int iRemaining = byteBuffer.remaining() + iArrayOffset;
        if (i4 > cArr.length || iRemaining > bArrArray.length) {
            i3 = i;
        } else {
            i3 = i;
            while (iArrayOffset < iRemaining && i3 < i4) {
                byte b = bArrArray[iArrayOffset];
                if (b < 0) {
                    break;
                }
                cArr[i3] = (char) b;
                i3++;
                iArrayOffset++;
            }
            byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
        }
        return i3 - i;
    }

    private static final int decodeASCII3_buffer(ByteBuffer byteBuffer, char[] cArr, int i, int i2) {
        int i3;
        int i4 = i2 + i;
        boolean z = false;
        if (i4 <= cArr.length) {
            i3 = i;
            while (byteBuffer.hasRemaining()) {
                byte b = byteBuffer.get();
                if (b < 0 || i3 >= i4) {
                    z = true;
                    break;
                }
                cArr[i3] = (char) b;
                i3++;
            }
        } else {
            i3 = i;
        }
        if (z) {
            byteBuffer.position(byteBuffer.position() - 1);
        }
        return i3 - i;
    }

    private static final long decodeASCII3_array(ByteBuffer byteBuffer, char[] cArr, int i, int i2, Function1<? super Character, Boolean> function1) {
        int i3;
        int i4 = i2 + i;
        byte[] bArrArray = byteBuffer.array();
        Intrinsics.checkNotNull(bArrArray);
        int iArrayOffset = byteBuffer.arrayOffset() + byteBuffer.position();
        int iRemaining = byteBuffer.remaining() + iArrayOffset;
        if (i4 > cArr.length || iRemaining > bArrArray.length) {
            i3 = i;
        } else {
            i3 = i;
            while (iArrayOffset < iRemaining) {
                byte b = bArrArray[iArrayOffset];
                if (b < 0) {
                    break;
                }
                char c = (char) b;
                if (!function1.invoke(Character.valueOf(c)).booleanValue()) {
                    byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
                    return UTFKt.decodeUtf8Result(i3 - i, -1);
                }
                if (i3 >= i4) {
                    break;
                }
                cArr[i3] = c;
                i3++;
                iArrayOffset++;
            }
            byteBuffer.position(iArrayOffset - byteBuffer.arrayOffset());
        }
        return UTFKt.decodeUtf8Result(i3 - i, 0);
    }

    private static final long decodeASCII3_buffer(ByteBuffer byteBuffer, char[] cArr, int i, int i2, Function1<? super Character, Boolean> function1) {
        int i3;
        boolean z;
        boolean z2;
        int i4 = i2 + i;
        if (i4 <= cArr.length) {
            i3 = i;
            while (byteBuffer.hasRemaining()) {
                byte b = byteBuffer.get();
                if (b >= 0) {
                    char c = (char) b;
                    if (!function1.invoke(Character.valueOf(c)).booleanValue()) {
                        z = true;
                        break;
                    }
                    if (i3 < i4) {
                        cArr[i3] = c;
                        i3++;
                    }
                }
                z2 = false;
                z = true;
            }
        } else {
            i3 = i;
        }
        z = false;
        z2 = z;
        if (z) {
            byteBuffer.position(byteBuffer.position() - 1);
        }
        return UTFKt.decodeUtf8Result(i3 - i, z2 ? -1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x003e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final long decodeASCIILine_array(java.nio.ByteBuffer r11, char[] r12, int r13, int r14) {
        /*
            int r14 = r14 + r13
            byte[] r0 = r11.array()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r1 = r11.arrayOffset()
            int r2 = r11.position()
            int r1 = r1 + r2
            int r2 = r11.remaining()
            int r2 = r2 + r1
            int r3 = r12.length
            r4 = 13
            r5 = -1
            r6 = 0
            r7 = 1
            if (r14 > r3) goto L62
            int r3 = r0.length
            if (r2 > r3) goto L62
            r8 = r13
            r3 = r6
        L23:
            if (r1 >= r2) goto L58
            r9 = r0[r1]
            if (r9 >= 0) goto L2a
            goto L58
        L2a:
            char r9 = (char) r9
            if (r9 != r4) goto L2f
            r3 = r7
            goto L34
        L2f:
            r10 = 10
            if (r9 != r10) goto L36
            r3 = r6
        L34:
            r10 = r3
            goto L3c
        L36:
            r10 = r3
            if (r3 == 0) goto L3b
            r3 = r6
            goto L3c
        L3b:
            r3 = r7
        L3c:
            if (r3 != 0) goto L4c
            int r14 = r11.arrayOffset()
            int r1 = r1 - r14
            r11.position(r1)
            int r8 = r8 - r13
            long r13 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r8, r5)
            goto L69
        L4c:
            if (r8 < r14) goto L50
            r3 = r10
            goto L58
        L50:
            r12[r8] = r9
            int r8 = r8 + 1
            int r1 = r1 + 1
            r3 = r10
            goto L23
        L58:
            int r14 = r11.arrayOffset()
            int r1 = r1 - r14
            r11.position(r1)
            r10 = r3
            goto L64
        L62:
            r8 = r13
            r10 = r6
        L64:
            int r8 = r8 - r13
            long r13 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r8, r6)
        L69:
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r13
            int r0 = (int) r0
            r1 = 32
            if (r0 != r5) goto L93
            long r0 = r13 >> r1
            int r0 = (int) r0
            if (r10 == 0) goto L7f
            int r0 = r0 - r7
            long r11 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r0, r5)
            return r11
        L7f:
            int r1 = r11.position()
            int r1 = r1 + r7
            r11.position(r1)
            if (r0 <= 0) goto La7
            int r0 = r0 + r5
            char r11 = r12[r0]
            if (r11 != r4) goto La7
            long r11 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r0, r5)
            return r11
        L93:
            if (r10 == 0) goto La7
            long r12 = r13 >> r1
            int r12 = (int) r12
            int r13 = r11.position()
            int r13 = r13 - r7
            r11.position(r13)
            int r12 = r12 - r7
            r11 = 2
            long r11 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r12, r11)
            return r11
        La7:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.StringsKt.decodeASCIILine_array(java.nio.ByteBuffer, char[], int, int):long");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x003d, code lost:
    
        r5 = r4;
        r4 = r0;
        r0 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x002b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final long decodeASCIILine_buffer(java.nio.ByteBuffer r9, char[] r10, int r11, int r12) {
        /*
            int r12 = r12 + r11
            int r0 = r10.length
            r1 = 13
            r2 = 0
            r3 = 1
            if (r12 > r0) goto L41
            r4 = r11
            r0 = r2
        La:
            boolean r5 = r9.hasRemaining()
            if (r5 == 0) goto L3c
            byte r5 = r9.get()
            if (r5 >= 0) goto L17
            goto L37
        L17:
            char r5 = (char) r5
            if (r5 != r1) goto L1c
            r0 = r3
            goto L21
        L1c:
            r6 = 10
            if (r5 != r6) goto L23
            r0 = r2
        L21:
            r6 = r0
            goto L29
        L23:
            r6 = r0
            if (r0 == 0) goto L28
            r0 = r2
            goto L29
        L28:
            r0 = r3
        L29:
            if (r0 != 0) goto L2e
            r12 = r3
            r0 = r6
            goto L3d
        L2e:
            if (r4 >= r12) goto L36
            r10[r4] = r5
            int r4 = r4 + 1
            r0 = r6
            goto La
        L36:
            r0 = r6
        L37:
            r12 = r3
            r5 = r4
            r4 = r0
            r0 = r2
            goto L45
        L3c:
            r12 = r2
        L3d:
            r5 = r4
            r4 = r0
            r0 = r12
            goto L45
        L41:
            r5 = r11
            r12 = r2
            r0 = r12
            r4 = r0
        L45:
            if (r12 == 0) goto L4f
            int r12 = r9.position()
            int r12 = r12 - r3
            r9.position(r12)
        L4f:
            r12 = -1
            if (r0 == 0) goto L53
            r2 = r12
        L53:
            int r5 = r5 - r11
            long r5 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r5, r2)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r5
            int r11 = (int) r7
            r0 = 32
            if (r11 != r12) goto L8a
            long r7 = r5 >> r0
            int r11 = (int) r7
            if (r4 == 0) goto L76
            int r10 = r9.position()
            int r10 = r10 - r3
            r9.position(r10)
            int r11 = r11 - r3
            long r9 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r11, r12)
            return r9
        L76:
            int r0 = r9.position()
            int r0 = r0 + r3
            r9.position(r0)
            if (r11 <= 0) goto L9e
            int r11 = r11 + r12
            char r9 = r10[r11]
            if (r9 != r1) goto L9e
            long r9 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r11, r12)
            return r9
        L8a:
            if (r4 == 0) goto L9e
            long r10 = r5 >> r0
            int r10 = (int) r10
            int r11 = r9.position()
            int r11 = r11 - r3
            r9.position(r11)
            int r10 = r10 - r3
            r9 = 2
            long r9 = io.ktor.utils.io.charsets.UTFKt.decodeUtf8Result(r10, r9)
            return r9
        L9e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.internal.StringsKt.decodeASCIILine_buffer(java.nio.ByteBuffer, char[], int, int):long");
    }
}
