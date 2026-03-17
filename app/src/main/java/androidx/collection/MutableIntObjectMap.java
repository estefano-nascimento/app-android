package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\u0006J \u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\f\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\rR\u0016\u0010\u000b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/collection/MutableIntObjectMap;", "V", "Landroidx/collection/IntObjectMap;", "", "p0", "<init>", "(I)V", "FlutterError", "(I)I", "", "IsEnabledMessage", "ColorUtils", "p1", "(ILjava/lang/Object;)V", "WakelockPlusApi", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableIntObjectMap<V> extends IntObjectMap<V> {

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int ColorUtils;

    public /* synthetic */ MutableIntObjectMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableIntObjectMap(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        ColorUtils(ScatterMapKt.ColorUtils(i));
    }

    private final void ColorUtils(int p0) {
        int iMax = p0 > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(p0)) : 0;
        this.FlutterError = iMax;
        IsEnabledMessage(iMax);
        this.IsEnabledMessageCompanion = new int[iMax];
        this.ColorUtils = new Object[iMax];
    }

    private final void IsEnabledMessage(int p0) {
        long[] jArr;
        if (p0 == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((p0 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.ColorUtilsCompanion = jArr;
        long[] jArr2 = this.ColorUtilsCompanion;
        int i = p0 >> 3;
        long j = 255 << ((p0 & 7) << 3);
        jArr2[i] = (jArr2[i] & (~j)) | j;
        this.ColorUtils = ScatterMapKt.IsEnabledMessageCompanion(this.FlutterError) - this.IsEnabledMessage;
    }

    private final int FlutterError(int p0) {
        int i = this.FlutterError;
        int i2 = p0 & i;
        int i3 = 0;
        while (true) {
            long[] jArr = this.ColorUtilsCompanion;
            int i4 = i2 >> 3;
            int i5 = (i2 & 7) << 3;
            long j = ((jArr[i4 + 1] << (64 - i5)) & ((-i5) >> 63)) | (jArr[i4] >>> i5);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i2 + (Long.numberOfTrailingZeros(j2) >> 3)) & i;
            }
            i3 += 8;
            i2 = (i2 + i3) & i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x006f, code lost:
    
        if (((((~r7) << 6) & r7) & (-9187201950435737472L)) == 0) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0071, code lost:
    
        r2 = r0.FlutterError(r4);
        r6 = 128;
        r11 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x007b, code lost:
    
        if (r0.ColorUtils != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x008d, code lost:
    
        if (((r0.ColorUtilsCompanion[r2 >> 3] >> ((r2 & 7) << 3)) & 255) != 254) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0093, code lost:
    
        if (r0.FlutterError <= 8) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0095, code lost:
    
        r0 = java.lang.Long.compare(kotlin.ULong.m2050constructorimpl(kotlin.ULong.m2050constructorimpl(r0.IsEnabledMessage) * 32) ^ Long.MIN_VALUE, kotlin.ULong.m2050constructorimpl(kotlin.ULong.m2050constructorimpl(r0.FlutterError) * 25) ^ Long.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00b5, code lost:
    
        r2 = androidx.collection.ScatterMapKt.FlutterError(r0.FlutterError);
        r3 = r0.ColorUtilsCompanion;
        r5 = r0.IsEnabledMessageCompanion;
        r8 = r0.ColorUtils;
        r14 = r0.FlutterError;
        r0.ColorUtils(r2);
        r2 = r0.IsEnabledMessageCompanion;
        r15 = r0.ColorUtils;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00cb, code lost:
    
        if (r13 >= r14) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00db, code lost:
    
        if (((r3[r13 >> 3] >> ((r13 & 7) << 3)) & r11) >= r6) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00dd, code lost:
    
        r16 = r5[r13];
        r18 = r16 * (-862048943);
        r18 = r18 ^ (r18 << 16);
        r6 = r0.FlutterError(r18 >>> 7);
        r11 = r18 & 127;
        r7 = r0.ColorUtilsCompanion;
        r18 = r6 >> 3;
        r24 = (r6 & 7) << 3;
        r27 = r9;
        r7[r18] = (r7[r18] & (~(255 << r24))) | (r11 << r24);
        r9 = r0.FlutterError;
        r10 = ((r6 - 7) & r9) + (r9 & 7);
        r9 = r10 >> 3;
        r10 = (r10 & 7) << 3;
        r7[r9] = ((~(255 << r10)) & r7[r9]) | (r11 << r10);
        r2[r6] = r16;
        r15[r6] = r8[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x012d, code lost:
    
        r27 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0132, code lost:
    
        r13 = r13 + 1;
        r0 = r29;
        r9 = r27;
        r6 = 128;
        r11 = 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x013f, code lost:
    
        r27 = r9;
        r14 = r0.FlutterError(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0147, code lost:
    
        r27 = r9;
        r14 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x014a, code lost:
    
        r2 = 1;
        r0.IsEnabledMessage++;
        r1 = r0.ColorUtils;
        r4 = r14 >> 3;
        r3 = (r14 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0164, code lost:
    
        if (((r0.ColorUtilsCompanion[r4] >> r3) & 255) != 128) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0167, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0168, code lost:
    
        r0.ColorUtils = r1 - r2;
        r1 = r0.ColorUtilsCompanion;
        r1[r4] = (r27 << r3) | (r1[r4] & (~(255 << r3)));
        r2 = r0.FlutterError;
        r3 = ((r14 - 7) & r2) + (r2 & 7);
        r2 = r3 >> 3;
        r3 = (r3 & 7) << 3;
        r1[r2] = ((~(255 << r3)) & r1[r2]) | (r27 << r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtils(int r30, V r31) {
        /*
            Method dump skipped, instruction units count: 427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableIntObjectMap.ColorUtils(int, java.lang.Object):void");
    }

    public MutableIntObjectMap() {
        this(0, 1, null);
    }
}
