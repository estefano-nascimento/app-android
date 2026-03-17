package br.com.xpinc.finance.navigations.deeplinks.home;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\t\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/navigations/deeplinks/home/InvestmentAccountWithDigitalAccountDeeplink;", "", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;ZZ)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "Z", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentAccountWithDigitalAccountDeeplink {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public InvestmentAccountWithDigitalAccountDeeplink(String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.FlutterError = str;
        this.ColorUtilsCompanion = z;
        this.IsEnabledMessage = z2;
        StringBuilder sb = new StringBuilder("?is_coming_from_digital_account_home=");
        sb.append(z);
        this.ColorUtils = sb.toString();
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!this.IsEnabledMessage) {
            String str = this.FlutterError;
            String str2 = this.ColorUtils;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("://investment-account-home");
            sb.append(str2);
            return sb.toString();
        }
        String str3 = this.FlutterError;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append("://finance/investment-account?isInternalDeeplink=true");
        String string = sb2.toString();
        int i4 = ColorUtils + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        boolean z = this.ColorUtilsCompanion;
        boolean z2 = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("InvestmentAccountWithDigitalAccountDeeplink(FlutterError=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(z);
        sb.append(", IsEnabledMessage=");
        sb.append(z2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessageCompanion + 43;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.FlutterError.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i4 = ColorUtils + 85;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = ColorUtils + 33;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof InvestmentAccountWithDigitalAccountDeeplink)) {
            return false;
        }
        InvestmentAccountWithDigitalAccountDeeplink investmentAccountWithDigitalAccountDeeplink = (InvestmentAccountWithDigitalAccountDeeplink) p0;
        if (!Intrinsics.areEqual(this.FlutterError, investmentAccountWithDigitalAccountDeeplink.FlutterError)) {
            return false;
        }
        if (this.ColorUtilsCompanion == investmentAccountWithDigitalAccountDeeplink.ColorUtilsCompanion) {
            return this.IsEnabledMessage == investmentAccountWithDigitalAccountDeeplink.IsEnabledMessage;
        }
        int i4 = ToggleMessageCompanion + 107;
        ColorUtils = i4 % 128;
        return i4 % 2 != 0;
    }
}
