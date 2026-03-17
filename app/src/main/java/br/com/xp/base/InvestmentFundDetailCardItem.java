package br.com.xp.base;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lbr/com/xp/base/InvestmentFundDetailCardItem;", "", "label", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "getValue", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "base_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentFundDetailCardItem {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String ColorUtils;
    private final String FlutterError;

    private InvestmentFundDetailCardItem(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.FlutterError = str;
        this.ColorUtils = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.FlutterError;
        String str2 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("InvestmentFundDetailCardItem(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.FlutterError.hashCode() >> 12) << this.ColorUtils.hashCode() : (this.FlutterError.hashCode() * 31) + this.ColorUtils.hashCode();
        int i3 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof InvestmentFundDetailCardItem)) {
            return false;
        }
        InvestmentFundDetailCardItem investmentFundDetailCardItem = (InvestmentFundDetailCardItem) other;
        if (!Intrinsics.areEqual(this.FlutterError, investmentFundDetailCardItem.FlutterError)) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, investmentFundDetailCardItem.ColorUtils)) {
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        int i5 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    private static InvestmentFundDetailCardItem IsEnabledMessageCompanion(String str, String str2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        InvestmentFundDetailCardItem investmentFundDetailCardItem = new InvestmentFundDetailCardItem(str, str2);
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return investmentFundDetailCardItem;
    }

    public static /* synthetic */ InvestmentFundDetailCardItem copy$default(InvestmentFundDetailCardItem investmentFundDetailCardItem, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            str = investmentFundDetailCardItem.FlutterError;
        }
        if ((i & 2) != 0) {
            str2 = investmentFundDetailCardItem.ColorUtils;
        }
        InvestmentFundDetailCardItem investmentFundDetailCardItemIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, str2);
        int i4 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return investmentFundDetailCardItemIsEnabledMessageCompanion;
    }
}
