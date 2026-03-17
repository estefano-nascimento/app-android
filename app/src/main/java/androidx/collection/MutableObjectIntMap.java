package androidx.collection;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\u0006J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J%\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0006J \u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0007\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/collection/MutableObjectIntMap;", "K", "Landroidx/collection/ObjectIntMap;", "", "p0", "<init>", "(I)V", "IsEnabledMessageCompanion", "(I)I", "FlutterError", "(Ljava/lang/Object;)I", "", "ColorUtils", "p1", "p2", "(Ljava/lang/Object;II)I", "ColorUtilsCompanion", "IsEnabledMessage", "(Ljava/lang/Object;I)V", "Messages_gKt", "I"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableObjectIntMap<K> extends ObjectIntMap<K> {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    public /* synthetic */ MutableObjectIntMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableObjectIntMap(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        ColorUtils(ScatterMapKt.ColorUtils(i));
    }

    private final void ColorUtils(int p0) {
        int iMax = p0 > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(p0)) : 0;
        this.ColorUtils = iMax;
        FlutterError(iMax);
        this.ColorUtilsCompanion = new Object[iMax];
        this.IsEnabledMessage = new int[iMax];
    }

    private final void FlutterError(int p0) {
        long[] jArr;
        if (p0 == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((p0 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.IsEnabledMessageCompanion = jArr;
        long[] jArr2 = this.IsEnabledMessageCompanion;
        int i = p0 >> 3;
        long j = 255 << ((p0 & 7) << 3);
        jArr2[i] = (jArr2[i] & (~j)) | j;
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion(this.ColorUtils) - this.FlutterError;
    }

    public final void IsEnabledMessage(K p0, int p1) {
        int iFlutterError = FlutterError(p0);
        if (iFlutterError < 0) {
            iFlutterError = ~iFlutterError;
        }
        this.ColorUtilsCompanion[iFlutterError] = p0;
        this.IsEnabledMessage[iFlutterError] = p1;
    }

    public final int FlutterError(K p0, int p1, int p2) {
        int iFlutterError = FlutterError(p0);
        if (iFlutterError < 0) {
            iFlutterError = ~iFlutterError;
        } else {
            p2 = this.IsEnabledMessage[iFlutterError];
        }
        this.ColorUtilsCompanion[iFlutterError] = p0;
        this.IsEnabledMessage[iFlutterError] = p1;
        return p2;
    }

    public final void ColorUtilsCompanion(int p0) {
        this.FlutterError--;
        long[] jArr = this.IsEnabledMessageCompanion;
        int i = p0 >> 3;
        int i2 = (p0 & 7) << 3;
        jArr[i] = (jArr[i] & (~(255 << i2))) | (254 << i2);
        int i3 = this.ColorUtils;
        int i4 = ((p0 - 7) & i3) + (i3 & 7);
        int i5 = i4 >> 3;
        int i6 = (i4 & 7) << 3;
        jArr[i5] = (jArr[i5] & (~(255 << i6))) | (254 << i6);
        this.ColorUtilsCompanion[p0] = null;
    }

    private final int IsEnabledMessageCompanion(int p0) {
        int i = this.ColorUtils;
        int i2 = p0 & i;
        int i3 = 0;
        while (true) {
            long[] jArr = this.IsEnabledMessageCompanion;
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

    private final int FlutterError(K p0) {
        long j;
        long[] jArr;
        Object[] objArr;
        int i;
        long j2;
        int i2;
        int iHashCode;
        int iHashCode2 = (p0 != null ? p0.hashCode() : 0) * (-862048943);
        int i3 = iHashCode2 ^ (iHashCode2 << 16);
        int i4 = i3 >>> 7;
        int i5 = i3 & 127;
        int i6 = this.ColorUtils;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.IsEnabledMessageCompanion;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            int i12 = i4;
            for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (Intrinsics.areEqual(this.ColorUtilsCompanion[iNumberOfTrailingZeros], p0)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i12);
                long j7 = 128;
                long j8 = 255;
                if (this.IsEnabledMessageCompanion != 0 || ((this.IsEnabledMessageCompanion[iIsEnabledMessageCompanion >> 3] >> ((iIsEnabledMessageCompanion & 7) << 3)) & 255) == 254) {
                    j = j4;
                } else {
                    if (this.ColorUtils > 8) {
                        Long.compare(ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.FlutterError) * 32) ^ Long.MIN_VALUE, ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.ColorUtils) * 25) ^ Long.MIN_VALUE);
                    }
                    int iFlutterError = ScatterMapKt.FlutterError(this.ColorUtils);
                    long[] jArr3 = this.IsEnabledMessageCompanion;
                    Object[] objArr2 = this.ColorUtilsCompanion;
                    int[] iArr = this.IsEnabledMessage;
                    int i13 = this.ColorUtils;
                    ColorUtils(iFlutterError);
                    Object[] objArr3 = this.ColorUtilsCompanion;
                    int[] iArr2 = this.IsEnabledMessage;
                    int i14 = 0;
                    while (i14 < i13) {
                        if (((jArr3[i14 >> 3] >> ((i14 & 7) << 3)) & j8) < j7) {
                            Object obj = objArr2[i14];
                            if (obj != null) {
                                iHashCode = obj.hashCode();
                                i2 = -862048943;
                            } else {
                                i2 = -862048943;
                                iHashCode = 0;
                            }
                            int i15 = iHashCode * i2;
                            int i16 = i15 ^ (i15 << 16);
                            int iIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(i16 >>> 7);
                            long j9 = i16 & 127;
                            long[] jArr4 = this.IsEnabledMessageCompanion;
                            int i17 = iIsEnabledMessageCompanion2 >> 3;
                            int i18 = (iIsEnabledMessageCompanion2 & 7) << 3;
                            jArr = jArr3;
                            objArr = objArr2;
                            jArr4[i17] = (jArr4[i17] & (~(255 << i18))) | (j9 << i18);
                            int i19 = this.ColorUtils;
                            int i20 = ((iIsEnabledMessageCompanion2 - 7) & i19) + (i19 & 7);
                            int i21 = i20 >> 3;
                            int i22 = (i20 & 7) << 3;
                            i = i13;
                            j2 = j4;
                            jArr4[i21] = (j9 << i22) | (jArr4[i21] & (~(255 << i22)));
                            objArr3[iIsEnabledMessageCompanion2] = obj;
                            iArr2[iIsEnabledMessageCompanion2] = iArr[i14];
                        } else {
                            jArr = jArr3;
                            objArr = objArr2;
                            i = i13;
                            j2 = j4;
                        }
                        i14++;
                        jArr3 = jArr;
                        i13 = i;
                        objArr2 = objArr;
                        j4 = j2;
                        j7 = 128;
                        j8 = 255;
                    }
                    j = j4;
                    iIsEnabledMessageCompanion = IsEnabledMessageCompanion(i12);
                }
                this.FlutterError++;
                int i23 = iIsEnabledMessageCompanion >> 3;
                int i24 = (iIsEnabledMessageCompanion & 7) << 3;
                this.IsEnabledMessageCompanion -= ((this.IsEnabledMessageCompanion[i23] >> i24) & 255) != 128 ? 0 : 1;
                long[] jArr5 = this.IsEnabledMessageCompanion;
                jArr5[i23] = (j << i24) | (jArr5[i23] & (~(255 << i24)));
                int i25 = this.ColorUtils;
                int i26 = ((iIsEnabledMessageCompanion - 7) & i25) + (i25 & 7);
                int i27 = i26 >> 3;
                int i28 = (i26 & 7) << 3;
                jArr5[i27] = ((~(255 << i28)) & jArr5[i27]) | (j << i28);
                return ~iIsEnabledMessageCompanion;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i4 = i12;
            i5 = i11;
        }
    }

    public MutableObjectIntMap() {
        this(0, 1, null);
    }
}
