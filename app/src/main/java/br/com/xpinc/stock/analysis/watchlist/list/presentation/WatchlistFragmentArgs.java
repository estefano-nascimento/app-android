package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import android.os.Bundle;
import androidx.view.NavArgs;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragmentArgs;", "Landroidx/navigation/NavArgs;", "", "p0", "<init>", "(Z)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Z", "IsEnabledMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WatchlistFragmentArgs implements NavArgs {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    public WatchlistFragmentArgs(boolean z) {
        this.IsEnabledMessage = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistFragmentArgs(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            z = i2 % 2 != 0;
            int i4 = i3 + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
        }
        this(z);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragmentArgs$Companion;", "", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragmentArgs;", "FlutterError", "(Landroid/os/Bundle;)Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragmentArgs;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @JvmStatic
        public static WatchlistFragmentArgs FlutterError(Bundle p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.setClassLoader(WatchlistFragmentArgs.class.getClassLoader());
            boolean z = true;
            if (!(!p0.containsKey("isBottomNavBarMode"))) {
                z = p0.getBoolean("isBottomNavBarMode");
                int i2 = IsEnabledMessage + 49;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
            }
            WatchlistFragmentArgs watchlistFragmentArgs = new WatchlistFragmentArgs(z);
            int i4 = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return watchlistFragmentArgs;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.IsEnabledMessage;
        StringBuilder sb = new StringBuilder("WatchlistFragmentArgs(IsEnabledMessage=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int i4 = ColorUtils + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iM;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 77;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if (this == p0) {
            int i6 = i2 + 49;
            ColorUtils = i6 % 128;
            return i6 % 2 == 0;
        }
        if (!(p0 instanceof WatchlistFragmentArgs)) {
            int i7 = i4 + 113;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (this.IsEnabledMessage == ((WatchlistFragmentArgs) p0).IsEnabledMessage) {
            return true;
        }
        int i9 = i2 + 75;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    @JvmStatic
    public static final WatchlistFragmentArgs fromBundle(Bundle bundle) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return Companion.FlutterError(bundle);
        }
        Companion.FlutterError(bundle);
        throw null;
    }

    public WatchlistFragmentArgs() {
        this(false, 1, null);
    }

    static {
        int i = FlutterError + 105;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            int i2 = 65 / 0;
        }
    }
}
