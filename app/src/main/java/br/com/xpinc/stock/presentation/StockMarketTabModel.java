package br.com.xpinc.stock.presentation;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0012\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "", "", "p0", "Landroidx/fragment/app/Fragment;", "p1", "<init>", "(Ljava/lang/String;Landroidx/fragment/app/Fragment;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessageCompanion", "FlutterError", "Landroidx/fragment/app/Fragment;", "()Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockMarketTabModel {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;
    private final Fragment FlutterError;

    public StockMarketTabModel(String str, Fragment fragment) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(fragment, "");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = fragment;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        Fragment fragment = this.FlutterError;
        StringBuilder sb = new StringBuilder("StockMarketTabModel(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(fragment);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 56 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        return (i3 != 0 ? iHashCode >>> 10 : iHashCode * 31) + this.FlutterError.hashCode();
    }

    public final String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i2 + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final Fragment IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Fragment fragment = this.FlutterError;
        if (i3 == 0) {
            int i4 = 65 / 0;
        }
        return fragment;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof StockMarketTabModel)) {
            int i4 = i3 + 105;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        StockMarketTabModel stockMarketTabModel = (StockMarketTabModel) p0;
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, stockMarketTabModel.IsEnabledMessageCompanion)) {
            if (Intrinsics.areEqual(this.FlutterError, stockMarketTabModel.FlutterError)) {
                return true;
            }
            int i6 = ColorUtilsCompanion + 79;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 == 0;
        }
        int i7 = ColorUtilsCompanion;
        int i8 = i7 + 79;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        int i10 = i7 + 1;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }
}
