package br.com.xpinc.finance.navigations.deeplinks.transference;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0011\u0010\u000f\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/transference/TransferenceBetweenMyAccountsDeeplink;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/String;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion", "Z", "ColorUtils", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferenceBetweenMyAccountsDeeplink {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public TransferenceBetweenMyAccountsDeeplink(String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
        this.ColorUtils = z;
        this.ColorUtilsCompanion = "?isInternalDeeplink=true";
        StringBuilder sb = new StringBuilder("&is_coming_from_digital_account_home=");
        sb.append(z);
        this.IsEnabledMessageCompanion = sb.toString();
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        String str2 = this.ColorUtilsCompanion;
        String str3 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://finance/do-withdrawal");
        sb.append(str2);
        sb.append(str3);
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 101;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        boolean z = this.ColorUtils;
        StringBuilder sb = new StringBuilder("TransferenceBetweenMyAccountsDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessage + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.IsEnabledMessage.hashCode() / 77) >>> UByte$$ExternalSyntheticBackport0.m(this.ColorUtils) : (this.IsEnabledMessage.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtils);
        int i3 = IsEnabledMessageCompanion + 39;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r7 instanceof br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink) != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        r1 = r1 + 113;
        br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002c, code lost:
    
        r7 = (br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0036, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.IsEnabledMessage, r7.IsEnabledMessage) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
    
        r7 = br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion + 27;
        br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r6.ColorUtils == r7.ColorUtils) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        r7 = br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion + 111;
        br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if ((r7 % 2) == 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0055, code lost:
    
        r7 = null;
        r7.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0059, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r6 == r7) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r3 = r3 + 29;
        br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r3 % 128;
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
            int r1 = br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage
            int r2 = r1 + 91
            int r3 = r2 % 128
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion = r3
            int r2 = r2 % r0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L16
            r2 = 57
            int r2 = r2 / r5
            if (r6 != r7) goto L20
            goto L18
        L16:
            if (r6 != r7) goto L20
        L18:
            int r3 = r3 + 29
            int r7 = r3 % 128
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r7
            int r3 = r3 % r0
            return r4
        L20:
            boolean r2 = r7 instanceof br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink
            if (r2 != 0) goto L2c
            int r1 = r1 + 113
            int r7 = r1 % 128
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion = r7
            int r1 = r1 % r0
            return r5
        L2c:
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink r7 = (br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink) r7
            java.lang.String r1 = r6.IsEnabledMessage
            java.lang.String r2 = r7.IsEnabledMessage
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L42
            int r7 = br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion
            int r7 = r7 + 27
            int r1 = r7 % 128
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r1
            int r7 = r7 % r0
            return r5
        L42:
            boolean r1 = r6.ColorUtils
            boolean r7 = r7.ColorUtils
            if (r1 == r7) goto L49
            return r5
        L49:
            int r7 = br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.IsEnabledMessageCompanion
            int r7 = r7 + 111
            int r1 = r7 % 128
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.ToggleMessage = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L55
            return r4
        L55:
            r7 = 0
            r7.hashCode()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceBetweenMyAccountsDeeplink.equals(java.lang.Object):boolean");
    }
}
