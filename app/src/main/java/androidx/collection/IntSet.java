package androidx.collection;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000e\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0016\u0082\u0001\u0001\u0018"}, d2 = {"Landroidx/collection/IntSet;", "", "<init>", "()V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessage", "FlutterError", "", "ColorUtilsCompanion", "[I", "", "[J", "IsEnabledMessageCompanion", "Landroidx/collection/MutableIntSet;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class IntSet {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int[] FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public long[] IsEnabledMessageCompanion;

    private IntSet() {
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion;
        this.FlutterError = IntSetKt.IsEnabledMessage();
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c7, code lost:
    
        if (((r2 & ((~r2) << 6)) & (-9187201950435737472L)) == 0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r25) {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.IntSet.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0081 A[PHI: r11
      0x0081: PHI (r11v2 int) = (r11v1 int), (r11v3 int) binds: [B:6:0x0044, B:20:0x007f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            r21 = this;
            r0 = r21
            java.lang.String r1 = "["
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            java.lang.String r2 = "]"
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.String r3 = ", "
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r4 = "..."
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            java.lang.String r5 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r5)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r1)
            int[] r1 = r0.FlutterError
            long[] r7 = r0.IsEnabledMessageCompanion
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L88
            r10 = 0
            r11 = 0
        L33:
            r12 = r7[r10]
            long r14 = ~r12
            r16 = 7
            long r14 = r14 << r16
            long r14 = r14 & r12
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r14 = r14 & r16
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L81
            int r14 = r10 - r8
            int r14 = ~r14
            int r14 = r14 >>> 31
            r15 = 8
            int r14 = 8 - r14
            r9 = 0
        L50:
            if (r9 >= r14) goto L7e
            r17 = 255(0xff, double:1.26E-321)
            long r17 = r12 & r17
            r19 = 128(0x80, double:6.3E-322)
            int r17 = (r17 > r19 ? 1 : (r17 == r19 ? 0 : -1))
            if (r17 >= 0) goto L76
            int r17 = r10 << 3
            int r17 = r17 + r9
            r15 = r1[r17]
            r0 = -1
            if (r11 != r0) goto L69
            r6.append(r4)
            goto L8b
        L69:
            if (r11 == 0) goto L6e
            r6.append(r3)
        L6e:
            r6.append(r15)
            int r11 = r11 + 1
            r0 = 8
            goto L77
        L76:
            r0 = r15
        L77:
            long r12 = r12 >> r0
            int r9 = r9 + 1
            r15 = r0
            r0 = r21
            goto L50
        L7e:
            r0 = r15
            if (r14 != r0) goto L88
        L81:
            if (r10 == r8) goto L88
            int r10 = r10 + 1
            r0 = r21
            goto L33
        L88:
            r6.append(r2)
        L8b:
            java.lang.String r0 = r6.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.IntSet.toString():java.lang.String");
    }

    public int hashCode() {
        int[] iArr = this.FlutterError;
        long[] jArr = this.IsEnabledMessageCompanion;
        int length = jArr.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int i3 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j) < 128) {
                            i3 += iArr[(i2 << 3) + i5];
                        }
                        j >>= 8;
                    }
                    if (i4 != 8) {
                        return i3;
                    }
                }
                if (i2 == length) {
                    i = i3;
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public /* synthetic */ IntSet(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
