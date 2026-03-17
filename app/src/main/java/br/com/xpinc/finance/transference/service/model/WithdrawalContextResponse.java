package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "", "", "balance", "", "closestDate", "", "closestDateIsToday", "<init>", "(DLjava/lang/String;Z)V", "component1", "()D", "component2", "()Ljava/lang/String;", "component3", "()Z", "copy", "(DLjava/lang/String;Z)Lbr/com/xpinc/finance/transference/service/model/WithdrawalContextResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "D", "getBalance", "Ljava/lang/String;", "getClosestDate", "Z", "getClosestDateIsToday"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalContextResponse {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final double balance;
    private final String closestDate;
    private final boolean closestDateIsToday;

    public WithdrawalContextResponse(double d, String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.balance = d;
        this.closestDate = str;
        this.closestDateIsToday = z;
    }

    public final String toString() {
        int i = 2 % 2;
        double d = this.balance;
        String str = this.closestDate;
        boolean z = this.closestDateIsToday;
        StringBuilder sb = new StringBuilder("WithdrawalContextResponse(balance=");
        sb.append(d);
        sb.append(", closestDate=");
        sb.append(str);
        sb.append(", closestDateIsToday=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((UByte$$ExternalSyntheticBackport0.m(this.balance) * 31) + this.closestDate.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.closestDateIsToday);
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return iM;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getClosestDateIsToday() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.closestDateIsToday;
        }
        int i3 = 2 / 0;
        return this.closestDateIsToday;
    }

    public final String getClosestDate() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 49;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.closestDate;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final double getBalance() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        double d = this.balance;
        if (i4 != 0) {
            int i5 = 57 / 0;
        }
        int i6 = i3 + 99;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r9 instanceof br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r9 = (br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse) r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (java.lang.Double.compare(r8.balance, r9.balance) == 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r8.closestDate, r9.closestDate)) == true) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003a, code lost:
    
        if (r8.closestDateIsToday == r9.closestDateIsToday) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        r9 = br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.FlutterError + 111;
        br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.IsEnabledMessage = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
    
        if ((r9 % 2) != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        r9 = null;
        r9.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004e, code lost:
    
        r9 = br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.FlutterError + 45;
        br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.IsEnabledMessage = r9 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if ((r9 % 2) == 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r8 == r9) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.IsEnabledMessage
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 12
            int r1 = r1 / r3
            if (r8 != r9) goto L19
            goto L18
        L16:
            if (r8 != r9) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r9 instanceof br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse r9 = (br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse) r9
            double r4 = r8.balance
            double r6 = r9.balance
            int r1 = java.lang.Double.compare(r4, r6)
            if (r1 == 0) goto L2b
            return r3
        L2b:
            java.lang.String r1 = r8.closestDate
            java.lang.String r4 = r9.closestDate
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == r2) goto L4e
            boolean r1 = r8.closestDateIsToday
            boolean r9 = r9.closestDateIsToday
            if (r1 == r9) goto L4d
            int r9 = br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.FlutterError
            int r9 = r9 + 111
            int r1 = r9 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.IsEnabledMessage = r1
            int r9 = r9 % r0
            if (r9 != 0) goto L48
            return r3
        L48:
            r9 = 0
            r9.hashCode()
            throw r9
        L4d:
            return r2
        L4e:
            int r9 = br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.FlutterError
            int r9 = r9 + 45
            int r1 = r9 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.IsEnabledMessage = r1
            int r9 = r9 % r0
            if (r9 == 0) goto L5a
            return r2
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.WithdrawalContextResponse.equals(java.lang.Object):boolean");
    }

    public final WithdrawalContextResponse copy(double balance, String closestDate, boolean closestDateIsToday) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(closestDate, "");
        WithdrawalContextResponse withdrawalContextResponse = new WithdrawalContextResponse(balance, closestDate, closestDateIsToday);
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return withdrawalContextResponse;
        }
        throw null;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.closestDateIsToday;
        if (i3 != 0) {
            int i4 = 66 / 0;
        }
        return z;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.closestDate;
        int i4 = i3 + 57;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final double component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        double d = this.balance;
        int i4 = i2 + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return d;
        }
        throw null;
    }

    public static /* synthetic */ WithdrawalContextResponse copy$default(WithdrawalContextResponse withdrawalContextResponse, double d, String str, boolean z, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            d = withdrawalContextResponse.balance;
        }
        if ((i & 2) != 0) {
            str = withdrawalContextResponse.closestDate;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessage + 19;
            int i6 = i5 % 128;
            FlutterError = i6;
            if (i5 % 2 == 0) {
                boolean z2 = withdrawalContextResponse.closestDateIsToday;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            z = withdrawalContextResponse.closestDateIsToday;
            int i7 = i6 + 29;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return withdrawalContextResponse.copy(d, str, z);
    }
}
