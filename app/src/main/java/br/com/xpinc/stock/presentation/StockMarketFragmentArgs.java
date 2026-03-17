package br.com.xpinc.stock.presentation;

import android.os.Bundle;
import androidx.view.NavArgs;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0007HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0011"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketFragmentArgs;", "Landroidx/navigation/NavArgs;", "", "p0", "p1", "<init>", "(II)V", "", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class StockMarketFragmentArgs implements NavArgs {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    public StockMarketFragmentArgs(int i, int i2) {
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockMarketFragmentArgs(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 1) != 0) {
            int i4 = Messages_gKt;
            int i5 = i4 + 105;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = i4 + 31;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 4 % 4;
            } else {
                int i9 = 2 % 2;
            }
            i = 0;
        }
        this(i, (i3 & 2) != 0 ? 0 : i2);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/presentation/StockMarketFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Lbr/com/xpinc/stock/presentation/StockMarketFragmentArgs;", "ColorUtilsCompanion", "(Landroid/os/Bundle;)Lbr/com/xpinc/stock/presentation/StockMarketFragmentArgs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @JvmStatic
        public static StockMarketFragmentArgs ColorUtilsCompanion(Bundle p0) {
            int i;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 21;
            ColorUtils = i3 % 128;
            int i4 = 0;
            if (i3 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setClassLoader(StockMarketFragmentArgs.class.getClassLoader());
                i = 1;
                if (!(!p0.containsKey("tab_index"))) {
                    i4 = 1;
                    i = i4;
                    i4 = p0.getInt("tab_index");
                }
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                p0.setClassLoader(StockMarketFragmentArgs.class.getClassLoader());
                if (p0.containsKey("tab_index")) {
                    i = i4;
                    i4 = p0.getInt("tab_index");
                } else {
                    i = 0;
                }
            }
            if (p0.containsKey("index-marginloan")) {
                int i5 = ColorUtils + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                i = p0.getInt("index-marginloan");
            }
            return new StockMarketFragmentArgs(i4, i);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.IsEnabledMessage;
        int i3 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("StockMarketFragmentArgs(IsEnabledMessage=");
        sb.append(i2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = Messages_gKt + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.IsEnabledMessage;
        return (i3 != 0 ? i4 / 61 : i4 * 31) + this.ColorUtilsCompanion;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof StockMarketFragmentArgs)) {
            return false;
        }
        StockMarketFragmentArgs stockMarketFragmentArgs = (StockMarketFragmentArgs) p0;
        if (this.IsEnabledMessage != stockMarketFragmentArgs.IsEnabledMessage) {
            return false;
        }
        if (this.ColorUtilsCompanion == stockMarketFragmentArgs.ColorUtilsCompanion) {
            return true;
        }
        int i4 = i2 + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    @JvmStatic
    public static final StockMarketFragmentArgs fromBundle(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StockMarketFragmentArgs stockMarketFragmentArgsColorUtilsCompanion = Companion.ColorUtilsCompanion(bundle);
        int i4 = Messages_gKt + 5;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return stockMarketFragmentArgsColorUtilsCompanion;
        }
        throw null;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StockMarketFragmentArgs() {
        int i = 0;
        this(i, i, 3, null);
    }

    static {
        int i = IsEnabledMessage + 123;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
