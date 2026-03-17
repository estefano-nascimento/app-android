package br.com.xpinc.stock.tabbar;

import android.os.Bundle;
import androidx.view.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragmentArgs;", "Landroidx/navigation/NavArgs;", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "FlutterError", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockTabBarHostFragmentArgs implements NavArgs {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final String ColorUtils;

    public StockTabBarHostFragmentArgs(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTabBarHostFragmentArgs(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 31;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 31;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            str = "stocks_order_history";
        }
        this(str);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragmentArgs;", "ColorUtilsCompanion", "(Landroid/os/Bundle;)Lbr/com/xpinc/stock/tabbar/StockTabBarHostFragmentArgs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @JvmStatic
        public static StockTabBarHostFragmentArgs ColorUtilsCompanion(Bundle p0) {
            String string;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setClassLoader(StockTabBarHostFragmentArgs.class.getClassLoader());
            if (p0.containsKey("stockPage")) {
                string = p0.getString("stockPage");
                if (string == null) {
                    throw new IllegalArgumentException("Argument \"stockPage\" is marked as non-null but was passed a null value.");
                }
            } else {
                int i4 = ColorUtils + 17;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                string = "stocks_order_history";
            }
            return new StockTabBarHostFragmentArgs(string);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtils;
        StringBuilder sb = new StringBuilder("StockTabBarHostFragmentArgs(ColorUtils=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.hashCode();
            throw null;
        }
        int iHashCode = this.ColorUtils.hashCode();
        int i3 = FlutterError + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        String str = this.ColorUtils;
        int i4 = i2 + 61;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            int i2 = FlutterError + 101;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(p0 instanceof StockTabBarHostFragmentArgs) || !Intrinsics.areEqual(this.ColorUtils, ((StockTabBarHostFragmentArgs) p0).ColorUtils)) {
            return false;
        }
        int i4 = FlutterError + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return true;
    }

    @JvmStatic
    public static final StockTabBarHostFragmentArgs fromBundle(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTabBarHostFragmentArgs stockTabBarHostFragmentArgsColorUtilsCompanion = Companion.ColorUtilsCompanion(bundle);
        if (i3 != 0) {
            int i4 = 18 / 0;
        }
        return stockTabBarHostFragmentArgsColorUtilsCompanion;
    }

    public StockTabBarHostFragmentArgs() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    static {
        int i = ColorUtils + 77;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
