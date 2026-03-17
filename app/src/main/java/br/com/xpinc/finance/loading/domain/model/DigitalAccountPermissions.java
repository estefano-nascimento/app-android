package br.com.xpinc.finance.loading.domain.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u0003\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u0004\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u0005\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u0006\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0007\u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/loading/domain/model/DigitalAccountPermissions;", "", "", "isPortabilityEnabled", "isOpenBankingEnabled", "isOpenFinanceDepositEnabled", "isNewStatementScreenAvailable", "isInsuranceAccountAndCardEnabled", "isVehicularDebitsEnabled", "<init>", "(ZZZZZZ)V", "component1", "()Z", "component2", "component3", "component4", "component5", "component6", "copy", "(ZZZZZZ)Lbr/com/xpinc/finance/loading/domain/model/DigitalAccountPermissions;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountPermissions {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final boolean isInsuranceAccountAndCardEnabled;
    private final boolean isNewStatementScreenAvailable;
    private final boolean isOpenBankingEnabled;
    private final boolean isOpenFinanceDepositEnabled;
    private final boolean isPortabilityEnabled;
    private final boolean isVehicularDebitsEnabled;

    public DigitalAccountPermissions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        this.isPortabilityEnabled = z;
        this.isOpenBankingEnabled = z2;
        this.isOpenFinanceDepositEnabled = z3;
        this.isNewStatementScreenAvailable = z4;
        this.isInsuranceAccountAndCardEnabled = z5;
        this.isVehicularDebitsEnabled = z6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DigitalAccountPermissions(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        boolean z7;
        boolean z8;
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessage + 37;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            z7 = false;
        } else {
            z7 = z4;
        }
        if ((i & 16) != 0) {
            int i4 = ColorUtils + 103;
            IsEnabledMessage = i4 % 128;
            z8 = i4 % 2 != 0;
        } else {
            z8 = z5;
        }
        this(z, z2, z3, z7, z8, (i & 32) != 0 ? false : z6);
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isPortabilityEnabled;
        boolean z2 = this.isOpenBankingEnabled;
        boolean z3 = this.isOpenFinanceDepositEnabled;
        boolean z4 = this.isNewStatementScreenAvailable;
        boolean z5 = this.isInsuranceAccountAndCardEnabled;
        boolean z6 = this.isVehicularDebitsEnabled;
        StringBuilder sb = new StringBuilder("DigitalAccountPermissions(isPortabilityEnabled=");
        sb.append(z);
        sb.append(", isOpenBankingEnabled=");
        sb.append(z2);
        sb.append(", isOpenFinanceDepositEnabled=");
        sb.append(z3);
        sb.append(", isNewStatementScreenAvailable=");
        sb.append(z4);
        sb.append(", isInsuranceAccountAndCardEnabled=");
        sb.append(z5);
        sb.append(", isVehicularDebitsEnabled=");
        sb.append(z6);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 11;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isVehicularDebitsEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isVehicularDebitsEnabled;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean isPortabilityEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isPortabilityEnabled;
        }
        throw null;
    }

    public final boolean isOpenFinanceDepositEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.isOpenFinanceDepositEnabled;
        int i4 = i2 + 73;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean isOpenBankingEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isOpenBankingEnabled;
        }
        throw null;
    }

    public final boolean isNewStatementScreenAvailable() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isNewStatementScreenAvailable;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean isInsuranceAccountAndCardEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.isInsuranceAccountAndCardEnabled;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = (((((((((UByte$$ExternalSyntheticBackport0.m(this.isPortabilityEnabled) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isOpenBankingEnabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isOpenFinanceDepositEnabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isNewStatementScreenAvailable)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isInsuranceAccountAndCardEnabled)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isVehicularDebitsEnabled);
        int i4 = ColorUtils + 107;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r7 = (br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r6.isPortabilityEnabled == r7.isPortabilityEnabled) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
    
        if (r6.isOpenBankingEnabled == r7.isOpenBankingEnabled) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0034, code lost:
    
        r1 = r1 + 37;
        br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.ColorUtils = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r6.isOpenFinanceDepositEnabled == r7.isOpenFinanceDepositEnabled) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        if (r6.isNewStatementScreenAvailable == r7.isNewStatementScreenAvailable) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        if (r6.isInsuranceAccountAndCardEnabled == r7.isInsuranceAccountAndCardEnabled) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0050, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0055, code lost:
    
        if (r6.isVehicularDebitsEnabled == r7.isVehicularDebitsEnabled) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0058, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 71;
        br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.IsEnabledMessage = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.IsEnabledMessage
            int r2 = r1 + 111
            int r3 = r2 % 128
            br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.ColorUtils = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L16
            r2 = 61
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 71
            int r7 = r3 % 128
            br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.IsEnabledMessage = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions
            if (r2 != 0) goto L25
            return r5
        L25:
            br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions r7 = (br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions) r7
            boolean r2 = r6.isPortabilityEnabled
            boolean r3 = r7.isPortabilityEnabled
            if (r2 == r3) goto L2e
            return r5
        L2e:
            boolean r2 = r6.isOpenBankingEnabled
            boolean r3 = r7.isOpenBankingEnabled
            if (r2 == r3) goto L3c
            int r1 = r1 + 37
            int r7 = r1 % 128
            br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.ColorUtils = r7
            int r1 = r1 % r0
            return r5
        L3c:
            boolean r0 = r6.isOpenFinanceDepositEnabled
            boolean r1 = r7.isOpenFinanceDepositEnabled
            if (r0 == r1) goto L43
            return r5
        L43:
            boolean r0 = r6.isNewStatementScreenAvailable
            boolean r1 = r7.isNewStatementScreenAvailable
            if (r0 == r1) goto L4a
            return r5
        L4a:
            boolean r0 = r6.isInsuranceAccountAndCardEnabled
            boolean r1 = r7.isInsuranceAccountAndCardEnabled
            if (r0 == r1) goto L51
            return r5
        L51:
            boolean r0 = r6.isVehicularDebitsEnabled
            boolean r7 = r7.isVehicularDebitsEnabled
            if (r0 == r7) goto L58
            return r5
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.loading.domain.model.DigitalAccountPermissions.equals(java.lang.Object):boolean");
    }

    public final DigitalAccountPermissions copy(boolean isPortabilityEnabled, boolean isOpenBankingEnabled, boolean isOpenFinanceDepositEnabled, boolean isNewStatementScreenAvailable, boolean isInsuranceAccountAndCardEnabled, boolean isVehicularDebitsEnabled) {
        int i = 2 % 2;
        DigitalAccountPermissions digitalAccountPermissions = new DigitalAccountPermissions(isPortabilityEnabled, isOpenBankingEnabled, isOpenFinanceDepositEnabled, isNewStatementScreenAvailable, isInsuranceAccountAndCardEnabled, isVehicularDebitsEnabled);
        int i2 = ColorUtils + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountPermissions;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 91;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isVehicularDebitsEnabled;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            z = this.isInsuranceAccountAndCardEnabled;
            int i4 = 98 / 0;
        } else {
            z = this.isInsuranceAccountAndCardEnabled;
        }
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isNewStatementScreenAvailable;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isOpenFinanceDepositEnabled;
        int i4 = i2 + 81;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.isOpenBankingEnabled;
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return z;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.isPortabilityEnabled;
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ DigitalAccountPermissions copy$default(DigitalAccountPermissions digitalAccountPermissions, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 75;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                z = digitalAccountPermissions.isPortabilityEnabled;
                int i4 = 82 / 0;
            } else {
                z = digitalAccountPermissions.isPortabilityEnabled;
            }
        }
        boolean z7 = z;
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 75;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            z2 = digitalAccountPermissions.isOpenBankingEnabled;
        }
        boolean z8 = z2;
        if ((i & 4) != 0) {
            z3 = digitalAccountPermissions.isOpenFinanceDepositEnabled;
        }
        boolean z9 = z3;
        if ((i & 8) != 0) {
            z4 = digitalAccountPermissions.isNewStatementScreenAvailable;
        }
        boolean z10 = z4;
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 55;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                boolean z11 = digitalAccountPermissions.isInsuranceAccountAndCardEnabled;
                throw null;
            }
            z5 = digitalAccountPermissions.isInsuranceAccountAndCardEnabled;
        }
        boolean z12 = z5;
        if ((i & 32) != 0) {
            z6 = digitalAccountPermissions.isVehicularDebitsEnabled;
        }
        DigitalAccountPermissions digitalAccountPermissionsCopy = digitalAccountPermissions.copy(z7, z8, z9, z10, z12, z6);
        int i8 = IsEnabledMessage + 55;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return digitalAccountPermissionsCopy;
        }
        throw null;
    }
}
