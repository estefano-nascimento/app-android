package br.com.xpinc.stock.home.investment.presentation.view.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0014\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionOption;", "", "", "p0", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class InvestmentWatchlistSelectionOption {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    private InvestmentWatchlistSelectionOption(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.ColorUtils = str;
        this.ColorUtilsCompanion = str2;
        this.IsEnabledMessageCompanion = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ InvestmentWatchlistSelectionOption(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 31;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = i3 + 37;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i7 = 2 % 2;
            str3 = "";
        }
        this(str, str2, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        String str2 = this.ColorUtilsCompanion;
        String str3 = this.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("InvestmentWatchlistSelectionOption(ColorUtils=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.ColorUtils.hashCode() * 31) + this.ColorUtilsCompanion.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode();
        int i4 = FlutterError + 25;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtils() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.ColorUtilsCompanion;
            int i4 = 14 / 0;
        } else {
            str = this.ColorUtilsCompanion;
        }
        int i5 = i2 + 83;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return str;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int i5 = i3 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 62 / 0;
        }
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 23;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof InvestmentWatchlistSelectionOption)) {
            int i4 = IsEnabledMessage + 77;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        InvestmentWatchlistSelectionOption investmentWatchlistSelectionOption = (InvestmentWatchlistSelectionOption) p0;
        if (!Intrinsics.areEqual(this.ColorUtils, investmentWatchlistSelectionOption.ColorUtils)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, investmentWatchlistSelectionOption.ColorUtilsCompanion)) {
            int i6 = IsEnabledMessage + 5;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, investmentWatchlistSelectionOption.IsEnabledMessageCompanion)) {
            return true;
        }
        int i8 = IsEnabledMessage + 5;
        FlutterError = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }
}
