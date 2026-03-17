package br.com.xpinc.finance.transference.service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u001a\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/transference/service/model/WithdrawalBankOptionResponse;", "", "", "name", "", "code", "fullName", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "copy", "(Ljava/lang/String;ILjava/lang/String;)Lbr/com/xpinc/finance/transference/service/model/WithdrawalBankOptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getName", "I", "getCode", "getFullName"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawalBankOptionResponse {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final int code;
    private final String fullName;
    private final String name;

    public WithdrawalBankOptionResponse(String str, int i, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.name = str;
        this.code = i;
        this.fullName = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        int i2 = this.code;
        String str2 = this.fullName;
        StringBuilder sb = new StringBuilder("WithdrawalBankOptionResponse(name=");
        sb.append(str);
        sb.append(", code=");
        sb.append(i2);
        sb.append(", fullName=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.name.hashCode() * 31) + this.code) * 31) + this.fullName.hashCode();
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return iHashCode;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.name;
        }
        throw null;
    }

    public final String getFullName() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.fullName;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.code;
        int i5 = i3 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001d, code lost:
    
        r6 = (br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.name, r6.name) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0029, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        if (r5.code == r6.code) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0039, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.fullName, r6.fullName) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.IsEnabledMessage + 79;
        br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0045, code lost:
    
        r6 = br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.IsEnabledMessage + 71;
        br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.ColorUtils = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if ((r6 % 2) == 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        r6 = 66 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.ColorUtils
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L15
            int r1 = r3 / r3
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse
            if (r1 != 0) goto L1d
            return r3
        L1d:
            br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse r6 = (br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse) r6
            java.lang.String r1 = r5.name
            java.lang.String r4 = r6.name
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L2a
            return r3
        L2a:
            int r1 = r5.code
            int r4 = r6.code
            if (r1 == r4) goto L31
            return r3
        L31:
            java.lang.String r1 = r5.fullName
            java.lang.String r6 = r6.fullName
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L45
            int r6 = br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.IsEnabledMessage
            int r6 = r6 + 79
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L45:
            int r6 = br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.IsEnabledMessage
            int r6 = r6 + 71
            int r1 = r6 % 128
            br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.ColorUtils = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L53
            r6 = 66
            int r6 = r6 / r3
        L53:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.transference.service.model.WithdrawalBankOptionResponse.equals(java.lang.Object):boolean");
    }

    public final WithdrawalBankOptionResponse copy(String name, int code, String fullName) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(fullName, "");
        WithdrawalBankOptionResponse withdrawalBankOptionResponse = new WithdrawalBankOptionResponse(name, code, fullName);
        int i2 = IsEnabledMessage + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return withdrawalBankOptionResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.fullName;
        int i4 = i3 + 105;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.code;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 77;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ WithdrawalBankOptionResponse copy$default(WithdrawalBankOptionResponse withdrawalBankOptionResponse, String str, int i, String str2, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 27;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 == 0 ? (i2 & 1) != 0 : (i2 & 1) != 0) {
            int i6 = i5 + 95;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str3 = withdrawalBankOptionResponse.name;
                throw null;
            }
            str = withdrawalBankOptionResponse.name;
        }
        if ((i2 & 2) != 0) {
            i = withdrawalBankOptionResponse.code;
            int i7 = i5 + 35;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i2 & 4) != 0) {
            str2 = withdrawalBankOptionResponse.fullName;
        }
        return withdrawalBankOptionResponse.copy(str, i, str2);
    }
}
