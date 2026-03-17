package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001\u0016B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\t\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\u000fJ\u0019\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J \u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0086\u0002¢\u0006\u0004\b\r\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Landroidx/collection/MutableScatterMap;", "K", "V", "Landroidx/collection/ScatterMap;", "", "p0", "<init>", "(I)V", "", "ColorUtils", "()V", "FlutterError", "(I)I", "ColorUtilsCompanion", "(Ljava/lang/Object;)I", "(Ljava/lang/Object;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "(I)Ljava/lang/Object;", "p1", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Messages_gKt", "I", "MutableMapWrapper"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableScatterMap<K, V> extends ScatterMap<K, V> {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    public /* synthetic */ MutableScatterMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableScatterMap(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        ColorUtils(ScatterMapKt.ColorUtils(i));
    }

    private final void ColorUtils(int p0) {
        int iMax = p0 > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(p0)) : 0;
        this.ColorUtilsCompanion = iMax;
        ColorUtilsCompanion(iMax);
        this.IsEnabledMessage = new Object[iMax];
        this.IsEnabledMessageCompanion = new Object[iMax];
    }

    private final void ColorUtilsCompanion(int p0) {
        long[] jArr;
        if (p0 == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((p0 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.FlutterError = jArr;
        long[] jArr2 = this.FlutterError;
        int i = p0 >> 3;
        long j = 255 << ((p0 & 7) << 3);
        jArr2[i] = (jArr2[i] & (~j)) | j;
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion) - this.ColorUtils;
    }

    public final void ColorUtilsCompanion(K p0, V p1) {
        int iColorUtilsCompanion = ColorUtilsCompanion(p0);
        if (iColorUtilsCompanion < 0) {
            iColorUtilsCompanion = ~iColorUtilsCompanion;
        }
        this.IsEnabledMessage[iColorUtilsCompanion] = p0;
        this.IsEnabledMessageCompanion[iColorUtilsCompanion] = p1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x006c, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006e, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final V ColorUtils(K r15) {
        /*
            r14 = this;
            r0 = r14
            androidx.collection.ScatterMap r0 = (androidx.collection.ScatterMap) r0
            r1 = 0
            if (r15 == 0) goto Lb
            int r2 = r15.hashCode()
            goto Lc
        Lb:
            r2 = r1
        Lc:
            r3 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r2 = r2 * r3
            int r3 = r2 << 16
            r2 = r2 ^ r3
            int r3 = r0.ColorUtilsCompanion
            int r4 = r2 >>> 7
        L17:
            r4 = r4 & r3
            long[] r5 = r0.FlutterError
            int r6 = r4 >> 3
            r7 = r4 & 7
            int r7 = r7 << 3
            r8 = r5[r6]
            int r6 = r6 + 1
            r10 = r5[r6]
            int r5 = 64 - r7
            long r5 = r10 << r5
            long r10 = (long) r7
            long r10 = -r10
            r12 = 63
            long r10 = r10 >> r12
            long r5 = r5 & r10
            long r7 = r8 >>> r7
            long r5 = r5 | r7
            r7 = r2 & 127(0x7f, float:1.78E-43)
            long r7 = (long) r7
            r9 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r7 = r7 * r9
            long r7 = r7 ^ r5
            long r11 = ~r7
            long r7 = r7 - r9
            long r7 = r7 & r11
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
        L46:
            r11 = 0
            int r13 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r13 == 0) goto L65
            int r11 = java.lang.Long.numberOfTrailingZeros(r7)
            int r11 = r11 >> 3
            int r11 = r11 + r4
            r11 = r11 & r3
            java.lang.Object[] r12 = r0.IsEnabledMessage
            r12 = r12[r11]
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r15)
            if (r12 == 0) goto L5f
            goto L6f
        L5f:
            r11 = 1
            long r11 = r7 - r11
            long r7 = r7 & r11
            goto L46
        L65:
            long r7 = ~r5
            r13 = 6
            long r7 = r7 << r13
            long r5 = r5 & r7
            long r5 = r5 & r9
            int r5 = (r5 > r11 ? 1 : (r5 == r11 ? 0 : -1))
            if (r5 == 0) goto L78
            r11 = -1
        L6f:
            if (r11 < 0) goto L76
            java.lang.Object r15 = r14.IsEnabledMessageCompanion(r11)
            return r15
        L76:
            r15 = 0
            return r15
        L78:
            int r1 = r1 + 8
            int r4 = r4 + r1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterMap.ColorUtils(java.lang.Object):java.lang.Object");
    }

    public final V IsEnabledMessageCompanion(int p0) {
        this.ColorUtils--;
        long[] jArr = this.FlutterError;
        int i = p0 >> 3;
        int i2 = (p0 & 7) << 3;
        jArr[i] = (jArr[i] & (~(255 << i2))) | (254 << i2);
        int i3 = this.ColorUtilsCompanion;
        int i4 = ((p0 - 7) & i3) + (i3 & 7);
        int i5 = i4 >> 3;
        int i6 = (i4 & 7) << 3;
        jArr[i5] = (jArr[i5] & (~(255 << i6))) | (254 << i6);
        this.IsEnabledMessage[p0] = null;
        V v = (V) this.IsEnabledMessageCompanion[p0];
        this.IsEnabledMessageCompanion[p0] = null;
        return v;
    }

    public final void ColorUtils() {
        this.ColorUtils = 0;
        if (this.FlutterError != ScatterMapKt.IsEnabledMessageCompanion) {
            ArraysKt.fill$default(this.FlutterError, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr = this.FlutterError;
            int i = this.ColorUtilsCompanion;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr[i2] = (jArr[i2] & (~j)) | j;
        }
        ArraysKt.fill(this.IsEnabledMessageCompanion, (Object) null, 0, this.ColorUtilsCompanion);
        ArraysKt.fill(this.IsEnabledMessage, (Object) null, 0, this.ColorUtilsCompanion);
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion) - this.ColorUtils;
    }

    private final int FlutterError(int p0) {
        int i = this.ColorUtilsCompanion;
        int i2 = p0 & i;
        int i3 = 0;
        while (true) {
            long[] jArr = this.FlutterError;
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

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0010'\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00120\u0001R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\t\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0006\b\u0001\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR&\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00110\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00158WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/collection/MutableScatterMap$MutableMapWrapper;", "Landroidx/collection/ScatterMap$MapWrapper;", "Landroidx/collection/ScatterMap;", "", "", "clear", "()V", "p0", "p1", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "", "putAll", "(Ljava/util/Map;)V", ProductAction.ACTION_REMOVE, "(Ljava/lang/Object;)Ljava/lang/Object;", "", "", "IsEnabledMessage", "()Ljava/util/Set;", "FlutterError", "", "IsEnabledMessageCompanion", "()Ljava/util/Collection;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class MutableMapWrapper extends ScatterMap<K, V>.MapWrapper implements Map<K, V>, KMutableMap {
        final /* synthetic */ MutableScatterMap<K, V> ColorUtilsCompanion;

        @Override // androidx.collection.ScatterMap.MapWrapper
        public final Set<Map.Entry<K, V>> IsEnabledMessage() {
            return new MutableScatterMap$MutableMapWrapper$entries$1(this.ColorUtilsCompanion);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        public final Set<K> FlutterError() {
            return new MutableScatterMap$MutableMapWrapper$keys$1(this.ColorUtilsCompanion);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper
        public final Collection<V> IsEnabledMessageCompanion() {
            return new MutableScatterMap$MutableMapWrapper$values$1(this.ColorUtilsCompanion);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public final void clear() {
            this.ColorUtilsCompanion.ColorUtils();
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public final V remove(Object obj) {
            return this.ColorUtilsCompanion.ColorUtils(obj);
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public final void putAll(Map<? extends K, ? extends V> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            for (Map.Entry<? extends K, ? extends V> entry : p0.entrySet()) {
                put(entry.getKey(), entry.getValue());
            }
        }

        @Override // androidx.collection.ScatterMap.MapWrapper, java.util.Map
        public final V put(K p0, V p1) {
            MutableScatterMap<K, V> mutableScatterMap = this.ColorUtilsCompanion;
            int iColorUtilsCompanion = mutableScatterMap.ColorUtilsCompanion(p0);
            if (iColorUtilsCompanion < 0) {
                iColorUtilsCompanion = ~iColorUtilsCompanion;
            }
            V v = (V) mutableScatterMap.IsEnabledMessageCompanion[iColorUtilsCompanion];
            mutableScatterMap.IsEnabledMessage[iColorUtilsCompanion] = p0;
            mutableScatterMap.IsEnabledMessageCompanion[iColorUtilsCompanion] = p1;
            return v;
        }
    }

    public final int ColorUtilsCompanion(K p0) {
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
        int i6 = this.ColorUtilsCompanion;
        int i7 = i4 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr2 = this.FlutterError;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j3 = ((jArr2[i9 + 1] << (64 - i10)) & ((-i10) >> 63)) | (jArr2[i9] >>> i10);
            long j4 = i5;
            int i11 = i5;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            int i12 = i4;
            for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i7) & i6;
                if (Intrinsics.areEqual(this.IsEnabledMessage[iNumberOfTrailingZeros], p0)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iFlutterError = FlutterError(i12);
                long j7 = 128;
                long j8 = 255;
                if (this.IsEnabledMessageCompanion != 0 || ((this.FlutterError[iFlutterError >> 3] >> ((iFlutterError & 7) << 3)) & 255) == 254) {
                    j = j4;
                } else {
                    if (this.ColorUtilsCompanion > 8) {
                        Long.compare(ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.ColorUtils) * 32) ^ Long.MIN_VALUE, ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.ColorUtilsCompanion) * 25) ^ Long.MIN_VALUE);
                    }
                    int iFlutterError2 = ScatterMapKt.FlutterError(this.ColorUtilsCompanion);
                    long[] jArr3 = this.FlutterError;
                    Object[] objArr2 = this.IsEnabledMessage;
                    Object[] objArr3 = this.IsEnabledMessageCompanion;
                    int i13 = this.ColorUtilsCompanion;
                    ColorUtils(iFlutterError2);
                    Object[] objArr4 = this.IsEnabledMessage;
                    Object[] objArr5 = this.IsEnabledMessageCompanion;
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
                            int iFlutterError3 = FlutterError(i16 >>> 7);
                            long j9 = i16 & 127;
                            long[] jArr4 = this.FlutterError;
                            int i17 = iFlutterError3 >> 3;
                            int i18 = (iFlutterError3 & 7) << 3;
                            jArr = jArr3;
                            objArr = objArr2;
                            jArr4[i17] = (jArr4[i17] & (~(255 << i18))) | (j9 << i18);
                            int i19 = this.ColorUtilsCompanion;
                            int i20 = ((iFlutterError3 - 7) & i19) + (i19 & 7);
                            int i21 = i20 >> 3;
                            int i22 = (i20 & 7) << 3;
                            i = i13;
                            j2 = j4;
                            jArr4[i21] = (j9 << i22) | (jArr4[i21] & (~(255 << i22)));
                            objArr4[iFlutterError3] = obj;
                            objArr5[iFlutterError3] = objArr3[i14];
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
                    iFlutterError = FlutterError(i12);
                }
                this.ColorUtils++;
                int i23 = iFlutterError >> 3;
                int i24 = (iFlutterError & 7) << 3;
                this.IsEnabledMessageCompanion -= ((this.FlutterError[i23] >> i24) & 255) != 128 ? 0 : 1;
                long[] jArr5 = this.FlutterError;
                jArr5[i23] = (j << i24) | (jArr5[i23] & (~(255 << i24)));
                int i25 = this.ColorUtilsCompanion;
                int i26 = ((iFlutterError - 7) & i25) + (i25 & 7);
                int i27 = i26 >> 3;
                int i28 = (i26 & 7) << 3;
                jArr5[i27] = ((~(255 << i28)) & jArr5[i27]) | (j << i28);
                return ~iFlutterError;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i4 = i12;
            i5 = i11;
        }
    }

    public MutableScatterMap() {
        this(0, 1, null);
    }
}
