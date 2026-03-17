package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.limits.model.LimitProductID;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToListLimitsNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;", "productID", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;)Lbr/com/xpinc/finance/navigations/model/limits/ToListLimitsNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/model/LimitProductID;", "getProductID"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToListLimitsNavDirection implements NavDirection {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final LimitProductID productID;

    public ToListLimitsNavDirection(LimitProductID limitProductID) {
        Intrinsics.checkNotNullParameter(limitProductID, "");
        this.productID = limitProductID;
    }

    public final String toString() {
        int i = 2 % 2;
        LimitProductID limitProductID = this.productID;
        StringBuilder sb = new StringBuilder("ToListLimitsNavDirection(productID=");
        sb.append(limitProductID);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.productID.hashCode();
        int i4 = FlutterError + 69;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final LimitProductID getProductID() {
        LimitProductID limitProductID;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            limitProductID = this.productID;
            int i4 = 50 / 0;
        } else {
            limitProductID = this.productID;
        }
        int i5 = i2 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return limitProductID;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r8 instanceof br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r3 = r3 + 95;
        br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.FlutterError = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        if ((r3 % 2) == 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r7.productID == ((br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection) r8).productID) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        r1 = r1 + 57;
        br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0037, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0038, code lost:
    
        r3 = r3 + 89;
        br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.FlutterError = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003f, code lost:
    
        if ((r3 % 2) == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r6.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r7 == r8) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        r6 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.FlutterError
            int r2 = r1 + 87
            int r3 = r2 % 128
            br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L15
            r2 = 1
            int r2 = r2 / r4
            if (r7 != r8) goto L18
            goto L17
        L15:
            if (r7 != r8) goto L18
        L17:
            return r5
        L18:
            boolean r2 = r8 instanceof br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection
            r6 = 0
            if (r2 != 0) goto L28
            int r3 = r3 + 95
            int r8 = r3 % 128
            br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.FlutterError = r8
            int r3 = r3 % r0
            if (r3 == 0) goto L27
            return r4
        L27:
            throw r6
        L28:
            br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection r8 = (br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection) r8
            br.com.xpinc.finance.navigations.model.limits.model.LimitProductID r2 = r7.productID
            br.com.xpinc.finance.navigations.model.limits.model.LimitProductID r8 = r8.productID
            if (r2 == r8) goto L38
            int r1 = r1 + 57
            int r8 = r1 % 128
            br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.IsEnabledMessageCompanion = r8
            int r1 = r1 % r0
            return r4
        L38:
            int r3 = r3 + 89
            int r8 = r3 % 128
            br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.FlutterError = r8
            int r3 = r3 % r0
            if (r3 == 0) goto L42
            return r5
        L42:
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.model.limits.ToListLimitsNavDirection.equals(java.lang.Object):boolean");
    }

    public final ToListLimitsNavDirection copy(LimitProductID productID) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(productID, "");
        ToListLimitsNavDirection toListLimitsNavDirection = new ToListLimitsNavDirection(productID);
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return toListLimitsNavDirection;
    }

    public final LimitProductID component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        LimitProductID limitProductID = this.productID;
        int i4 = i3 + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return limitProductID;
    }

    public static /* synthetic */ ToListLimitsNavDirection copy$default(ToListLimitsNavDirection toListLimitsNavDirection, LimitProductID limitProductID, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError + 119;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if ((i & 1) != 0) {
            limitProductID = toListLimitsNavDirection.productID;
        }
        ToListLimitsNavDirection toListLimitsNavDirectionCopy = toListLimitsNavDirection.copy(limitProductID);
        int i5 = IsEnabledMessageCompanion + 45;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 71 / 0;
        }
        return toListLimitsNavDirectionCopy;
    }
}
