package androidx.collection;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableSet;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\b\u0010\u000fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\r\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0011\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Landroidx/collection/MutableScatterSet;", "E", "Landroidx/collection/ScatterSet;", "", "p0", "<init>", "(I)V", "", "IsEnabledMessage", "(Ljava/lang/Object;)Z", "", "FlutterError", "()V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)I", "(I)I", "ColorUtils", "ColorUtilsCompanion", "I", "MutableSetWrapper"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableScatterSet<E> extends ScatterSet<E> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private int IsEnabledMessage;

    public /* synthetic */ MutableScatterSet(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableScatterSet(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        ColorUtils(ScatterMapKt.ColorUtils(i));
    }

    private final void ColorUtils(int p0) {
        int iMax = p0 > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(p0)) : 0;
        this.FlutterError = iMax;
        IsEnabledMessageCompanion(iMax);
        this.IsEnabledMessage = new Object[iMax];
    }

    private final void IsEnabledMessageCompanion(int p0) {
        long[] jArr;
        if (p0 == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((p0 + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.ColorUtils = jArr;
        long[] jArr2 = this.ColorUtils;
        int i = p0 >> 3;
        long j = 255 << ((p0 & 7) << 3);
        jArr2[i] = (jArr2[i] & (~j)) | j;
        this.IsEnabledMessage = ScatterMapKt.IsEnabledMessageCompanion(this.FlutterError) - this.IsEnabledMessageCompanion;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0075, code lost:
    
        if (((((~r8) << 6) & r8) & (-9187201950435737472L)) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0077, code lost:
    
        r14 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean FlutterError(E r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r0
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            if (r1 == 0) goto Le
            int r4 = r19.hashCode()
            goto Lf
        Le:
            r4 = 0
        Lf:
            r5 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r4 = r4 * r5
            int r5 = r4 << 16
            r4 = r4 ^ r5
            int r5 = r2.FlutterError
            int r6 = r4 >>> 7
            r6 = r6 & r5
            r7 = 0
        L1c:
            long[] r8 = r2.ColorUtils
            int r9 = r6 >> 3
            r10 = r6 & 7
            int r10 = r10 << 3
            r11 = r8[r9]
            r13 = 1
            int r9 = r9 + r13
            r14 = r8[r9]
            int r8 = 64 - r10
            long r8 = r14 << r8
            long r14 = (long) r10
            long r14 = -r14
            r16 = 63
            long r14 = r14 >> r16
            long r8 = r8 & r14
            long r10 = r11 >>> r10
            long r8 = r8 | r10
            r10 = r4 & 127(0x7f, float:1.78E-43)
            long r10 = (long) r10
            r14 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r10 = r10 * r14
            long r10 = r10 ^ r8
            r16 = r4
            long r3 = ~r10
            long r10 = r10 - r14
            long r3 = r3 & r10
            r10 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r10
        L4d:
            r14 = 0
            int r17 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r17 == 0) goto L6c
            int r14 = java.lang.Long.numberOfTrailingZeros(r3)
            int r14 = r14 >> 3
            int r14 = r14 + r6
            r14 = r14 & r5
            java.lang.Object[] r15 = r2.IsEnabledMessage
            r15 = r15[r14]
            boolean r15 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r15 == 0) goto L66
            goto L78
        L66:
            r14 = 1
            long r14 = r3 - r14
            long r3 = r3 & r14
            goto L4d
        L6c:
            long r3 = ~r8
            r17 = 6
            long r3 = r3 << r17
            long r3 = r3 & r8
            long r3 = r3 & r10
            int r3 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r3 == 0) goto L83
            r14 = -1
        L78:
            if (r14 < 0) goto L7c
            r3 = r13
            goto L7d
        L7c:
            r3 = 0
        L7d:
            if (r3 == 0) goto L82
            r0.ColorUtilsCompanion(r14)
        L82:
            return r3
        L83:
            int r7 = r7 + 8
            int r6 = r6 + r7
            r6 = r6 & r5
            r4 = r16
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterSet.FlutterError(java.lang.Object):boolean");
    }

    public final void ColorUtilsCompanion(int p0) {
        this.IsEnabledMessageCompanion--;
        long[] jArr = this.ColorUtils;
        int i = p0 >> 3;
        int i2 = (p0 & 7) << 3;
        jArr[i] = (jArr[i] & (~(255 << i2))) | (254 << i2);
        int i3 = this.FlutterError;
        int i4 = ((p0 - 7) & i3) + (i3 & 7);
        int i5 = i4 >> 3;
        int i6 = (i4 & 7) << 3;
        jArr[i5] = (jArr[i5] & (~(255 << i6))) | (254 << i6);
        this.IsEnabledMessage[p0] = null;
    }

    public final void FlutterError() {
        this.IsEnabledMessageCompanion = 0;
        if (this.ColorUtils != ScatterMapKt.IsEnabledMessageCompanion) {
            ArraysKt.fill$default(this.ColorUtils, -9187201950435737472L, 0, 0, 6, (Object) null);
            long[] jArr = this.ColorUtils;
            int i = this.FlutterError;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr[i2] = (jArr[i2] & (~j)) | j;
        }
        ArraysKt.fill(this.IsEnabledMessage, (Object) null, 0, this.FlutterError);
        this.IsEnabledMessage = ScatterMapKt.IsEnabledMessageCompanion(this.FlutterError) - this.IsEnabledMessageCompanion;
    }

    private final int IsEnabledMessage(int p0) {
        int i = this.FlutterError;
        int i2 = p0 & i;
        int i3 = 0;
        while (true) {
            long[] jArr = this.ColorUtils;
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
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\f0\u0001R\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\t\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0007J\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0012\u0010\nJ\u001d\u0010\u0013\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\u0013\u0010\n"}, d2 = {"Landroidx/collection/MutableScatterSet$MutableSetWrapper;", "Landroidx/collection/ScatterSet$SetWrapper;", "Landroidx/collection/ScatterSet;", "", "p0", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", ProductAction.ACTION_REMOVE, "removeAll", "retainAll"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class MutableSetWrapper extends ScatterSet<E>.SetWrapper implements Set<E>, KMutableSet {
        final /* synthetic */ MutableScatterSet<E> ColorUtilsCompanion;

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public final boolean add(E p0) {
            return this.ColorUtilsCompanion.IsEnabledMessage(p0);
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public final boolean addAll(Collection<? extends E> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableScatterSet<E> mutableScatterSet = this.ColorUtilsCompanion;
            Collection<? extends E> collection = p0;
            Intrinsics.checkNotNullParameter(collection, "");
            int i = mutableScatterSet.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullParameter(collection, "");
            for (Object obj : collection) {
                mutableScatterSet.IsEnabledMessage[mutableScatterSet.IsEnabledMessageCompanion((E) obj)] = obj;
            }
            return i != mutableScatterSet.IsEnabledMessageCompanion;
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public final void clear() {
            this.ColorUtilsCompanion.FlutterError();
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection, java.lang.Iterable
        public final Iterator<E> iterator() {
            return new MutableScatterSet$MutableSetWrapper$iterator$1(this.ColorUtilsCompanion);
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public final boolean remove(Object p0) {
            return this.ColorUtilsCompanion.FlutterError(p0);
        }

        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        public final boolean retainAll(Collection<? extends Object> p0) {
            Intrinsics.checkNotNullParameter(p0, "");
            MutableScatterSet<E> mutableScatterSet = this.ColorUtilsCompanion;
            long[] jArr = mutableScatterSet.ColorUtils;
            int length = jArr.length - 2;
            boolean z = false;
            if (length >= 0) {
                int i = 0;
                boolean z2 = false;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                if (!p0.contains(mutableScatterSet.IsEnabledMessage[i4])) {
                                    mutableScatterSet.ColorUtilsCompanion(i4);
                                    z2 = true;
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            return z2;
                        }
                    }
                    if (i == length) {
                        z = z2;
                        break;
                    }
                    i++;
                }
            }
            return z;
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0091, code lost:
        
            if (((((~r4) << 6) & r4) & (-9187201950435737472L)) == 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
        
            r13 = -1;
         */
        @Override // androidx.collection.ScatterSet.SetWrapper, java.util.Set, java.util.Collection
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean removeAll(java.util.Collection<? extends java.lang.Object> r20) {
            /*
                r19 = this;
                r0 = r19
                java.lang.String r1 = ""
                r2 = r20
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r1)
                androidx.collection.MutableScatterSet<E> r1 = r0.ColorUtilsCompanion
                int r1 = r1.IsEnabledMessageCompanion
                java.util.Iterator r2 = r20.iterator()
            L11:
                boolean r3 = r2.hasNext()
                r4 = 1
                r5 = 0
                if (r3 == 0) goto La6
                java.lang.Object r3 = r2.next()
                androidx.collection.MutableScatterSet<E> r6 = r0.ColorUtilsCompanion
                r7 = r6
                androidx.collection.ScatterSet r7 = (androidx.collection.ScatterSet) r7
                if (r3 == 0) goto L29
                int r8 = r3.hashCode()
                goto L2a
            L29:
                r8 = r5
            L2a:
                r9 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
                int r8 = r8 * r9
                int r9 = r8 << 16
                r8 = r8 ^ r9
                int r9 = r7.FlutterError
                int r10 = r8 >>> 7
            L35:
                r10 = r10 & r9
                long[] r11 = r7.ColorUtils
                int r12 = r10 >> 3
                r13 = r10 & 7
                int r13 = r13 << 3
                r14 = r11[r12]
                int r12 = r12 + r4
                r16 = r11[r12]
                int r11 = 64 - r13
                long r11 = r16 << r11
                r16 = r5
                long r4 = (long) r13
                long r4 = -r4
                r17 = 63
                long r4 = r4 >> r17
                long r4 = r4 & r11
                long r11 = r14 >>> r13
                long r4 = r4 | r11
                r11 = r8 & 127(0x7f, float:1.78E-43)
                long r11 = (long) r11
                r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
                long r11 = r11 * r13
                long r11 = r11 ^ r4
                r15 = r1
                r17 = r2
                long r1 = ~r11
                long r11 = r11 - r13
                long r1 = r1 & r11
                r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r1 = r1 & r11
            L69:
                r13 = 0
                int r18 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
                if (r18 == 0) goto L88
                int r13 = java.lang.Long.numberOfTrailingZeros(r1)
                int r13 = r13 >> 3
                int r13 = r13 + r10
                r13 = r13 & r9
                java.lang.Object[] r14 = r7.IsEnabledMessage
                r14 = r14[r13]
                boolean r14 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r3)
                if (r14 == 0) goto L82
                goto L94
            L82:
                r13 = 1
                long r13 = r1 - r13
                long r1 = r1 & r13
                goto L69
            L88:
                long r1 = ~r4
                r18 = 6
                long r1 = r1 << r18
                long r1 = r1 & r4
                long r1 = r1 & r11
                int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
                if (r1 == 0) goto L9e
                r13 = -1
            L94:
                if (r13 < 0) goto L99
                r6.ColorUtilsCompanion(r13)
            L99:
                r1 = r15
                r2 = r17
                goto L11
            L9e:
                int r5 = r16 + 8
                int r10 = r10 + r5
                r1 = r15
                r2 = r17
                r4 = 1
                goto L35
            La6:
                r15 = r1
                androidx.collection.MutableScatterSet<E> r1 = r0.ColorUtilsCompanion
                int r1 = r1.IsEnabledMessageCompanion
                r2 = r15
                if (r2 == r1) goto Lb0
                r4 = 1
                goto Lb1
            Lb0:
                r4 = r5
            Lb1:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.collection.MutableScatterSet.MutableSetWrapper.removeAll(java.util.Collection):boolean");
        }
    }

    final int IsEnabledMessageCompanion(E p0) {
        long j;
        long[] jArr;
        Object[] objArr;
        long j2;
        int iHashCode = (p0 != null ? p0.hashCode() : 0) * (-862048943);
        int i = iHashCode ^ (iHashCode << 16);
        int i2 = i >>> 7;
        int i3 = i & 127;
        int i4 = this.FlutterError;
        int i5 = i2 & i4;
        int i6 = 0;
        while (true) {
            long[] jArr2 = this.ColorUtils;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr2[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr2[i7] >>> i8);
            long j4 = i3;
            int i9 = i3;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            int i10 = i2;
            for (long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L); j6 != 0; j6 &= j6 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j6) >> 3) + i5) & i4;
                if (Intrinsics.areEqual(this.IsEnabledMessage[iNumberOfTrailingZeros], p0)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((((~j3) << 6) & j3 & (-9187201950435737472L)) != 0) {
                int iIsEnabledMessage = IsEnabledMessage(i10);
                long j7 = 128;
                if (this.IsEnabledMessage != 0 || ((this.ColorUtils[iIsEnabledMessage >> 3] >> ((iIsEnabledMessage & 7) << 3)) & 255) == 254) {
                    j = j4;
                } else {
                    if (this.FlutterError > 8) {
                        Long.compare(ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.IsEnabledMessageCompanion) * 32) ^ Long.MIN_VALUE, ULong.m2050constructorimpl(ULong.m2050constructorimpl(this.FlutterError) * 25) ^ Long.MIN_VALUE);
                    }
                    int iFlutterError = ScatterMapKt.FlutterError(this.FlutterError);
                    long[] jArr3 = this.ColorUtils;
                    Object[] objArr2 = this.IsEnabledMessage;
                    int i11 = this.FlutterError;
                    ColorUtils(iFlutterError);
                    Object[] objArr3 = this.IsEnabledMessage;
                    int i12 = 0;
                    while (i12 < i11) {
                        if (((jArr3[i12 >> 3] >> ((i12 & 7) << 3)) & 255) < j7) {
                            Object obj = objArr2[i12];
                            int iHashCode2 = (obj != null ? obj.hashCode() : 0) * (-862048943);
                            int i13 = iHashCode2 ^ (iHashCode2 << 16);
                            int iIsEnabledMessage2 = IsEnabledMessage(i13 >>> 7);
                            long j8 = i13 & 127;
                            long[] jArr4 = this.ColorUtils;
                            int i14 = iIsEnabledMessage2 >> 3;
                            int i15 = (iIsEnabledMessage2 & 7) << 3;
                            jArr = jArr3;
                            objArr = objArr2;
                            jArr4[i14] = (jArr4[i14] & (~(255 << i15))) | (j8 << i15);
                            int i16 = this.FlutterError;
                            int i17 = ((iIsEnabledMessage2 - 7) & i16) + (i16 & 7);
                            int i18 = i17 >> 3;
                            int i19 = (i17 & 7) << 3;
                            j2 = j4;
                            jArr4[i18] = (j8 << i19) | ((~(255 << i19)) & jArr4[i18]);
                            objArr3[iIsEnabledMessage2] = obj;
                        } else {
                            jArr = jArr3;
                            objArr = objArr2;
                            j2 = j4;
                        }
                        i12++;
                        jArr3 = jArr;
                        j4 = j2;
                        objArr2 = objArr;
                        j7 = 128;
                    }
                    j = j4;
                    iIsEnabledMessage = IsEnabledMessage(i10);
                }
                this.IsEnabledMessageCompanion++;
                int i20 = iIsEnabledMessage >> 3;
                int i21 = (iIsEnabledMessage & 7) << 3;
                this.IsEnabledMessage -= ((this.ColorUtils[i20] >> i21) & 255) == 128 ? 1 : 0;
                long[] jArr5 = this.ColorUtils;
                jArr5[i20] = (j << i21) | (jArr5[i20] & (~(255 << i21)));
                int i22 = this.FlutterError;
                int i23 = ((iIsEnabledMessage - 7) & i22) + (i22 & 7);
                int i24 = i23 >> 3;
                int i25 = (i23 & 7) << 3;
                jArr5[i24] = ((~(255 << i25)) & jArr5[i24]) | (j << i25);
                return iIsEnabledMessage;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
            i2 = i10;
            i3 = i9;
        }
    }

    public final boolean IsEnabledMessage(E p0) {
        int i = this.IsEnabledMessageCompanion;
        this.IsEnabledMessage[IsEnabledMessageCompanion(p0)] = p0;
        return this.IsEnabledMessageCompanion != i;
    }

    public MutableScatterSet() {
        this(0, 1, null);
    }
}
