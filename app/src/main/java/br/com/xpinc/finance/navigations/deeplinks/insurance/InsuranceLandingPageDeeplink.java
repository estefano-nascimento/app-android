package br.com.xpinc.finance.navigations.deeplinks.insurance;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0011\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\r"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/insurance/InsuranceLandingPageDeeplink;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InsuranceLandingPageDeeplink {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    public InsuranceLandingPageDeeplink(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = str;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("://flutter/insurance/select_plan_simple?insuranceType=accountAndCard&shouldSkipLandingPage=true");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("InsuranceLandingPageDeeplink(IsEnabledMessage=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessage.hashCode();
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r5 instanceof br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r4.IsEnabledMessage, ((br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink) r5).IsEnabledMessage) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002a, code lost:
    
        r5 = br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.IsEnabledMessageCompanion + 117;
        br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.ColorUtilsCompanion = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r4 == r5) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.IsEnabledMessageCompanion
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            r1 = 89
            int r1 = r1 / r3
            if (r4 != r5) goto L19
            goto L18
        L16:
            if (r4 != r5) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r5 instanceof br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink r5 = (br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink) r5
            java.lang.String r1 = r4.IsEnabledMessage
            java.lang.String r5 = r5.IsEnabledMessage
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L34
            int r5 = br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.IsEnabledMessageCompanion
            int r5 = r5 + 117
            int r1 = r5 % 128
            br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.ColorUtilsCompanion = r1
            int r5 = r5 % r0
            return r3
        L34:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.navigations.deeplinks.insurance.InsuranceLandingPageDeeplink.equals(java.lang.Object):boolean");
    }
}
