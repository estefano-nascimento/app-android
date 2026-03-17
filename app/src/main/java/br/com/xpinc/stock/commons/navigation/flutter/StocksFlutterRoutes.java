package br.com.xpinc.stock.commons.navigation.flutter;

import java.net.URLEncoder;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\b\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\b\u001a\u00020\u00028\u0005X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\b\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "FlutterError", "Ljava/lang/String;", "ColorUtils", "()Ljava/lang/String;", "StocksTradingSettings", "StocksTrading", "StocksTradingOnboarding", "StocksSearchAssetToDetail", "StocksSearchAssetToTrading", "StocksPosition", "StocksWatchList", "StocksXPuzzleBuilder", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksPosition;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksSearchAssetToDetail;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksSearchAssetToTrading;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTrading;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTradingOnboarding;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTradingSettings;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksWatchList;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksXPuzzleBuilder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class StocksFlutterRoutes {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtils;

    private StocksFlutterRoutes(String str) {
        this.ColorUtils = str;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTradingSettings;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksTradingSettings extends StocksFlutterRoutes {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        public static final StocksTradingSettings INSTANCE = new StocksTradingSettings();
        private static int IsEnabledMessage = 1;

        private StocksTradingSettings() {
            super("/stocks/trading/settings", null);
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = super.ColorUtils();
            if (i3 == 0) {
                int i4 = 36 / 0;
            }
            return strColorUtils;
        }

        static {
            int i = FlutterError + 119;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTrading;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "p0", "", "p1", "p2", "IsEnabledMessageCompanion", "(ZLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksTrading extends StocksFlutterRoutes {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        public static final StocksTrading INSTANCE = new StocksTrading();
        private static int IsEnabledMessageCompanion;

        private StocksTrading() {
            super("/stocks/trading?needsDismissingNavigation=%1$s&symbol=%2$s&tradingType=%3$s", null);
        }

        public final String IsEnabledMessageCompanion(boolean p0, String p1, String p2) {
            int i = 2 % 2;
            int i2 = FlutterError + 115;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p1, "");
            String str = String.format(super.ColorUtils(), Arrays.copyOf(new Object[]{Boolean.valueOf(p0), p1, p2}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "");
            int i4 = IsEnabledMessageCompanion + 89;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        static {
            int i = ColorUtils + 39;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                int i2 = 94 / 0;
            }
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksTradingOnboarding;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "p0", "", "p1", "p2", "", "p3", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksTradingOnboarding extends StocksFlutterRoutes {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        public static final StocksTradingOnboarding INSTANCE = new StocksTradingOnboarding();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private StocksTradingOnboarding() {
            super("/stocks/trading/onboarding?needsDismissingNavigation=%1$s&symbol=%2$s&description=%3$s&minOrder=%4$s", null);
        }

        public final String IsEnabledMessageCompanion(String str, String str2, Double d) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 61;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            String str3 = String.format(super.ColorUtils(), Arrays.copyOf(new Object[]{Boolean.TRUE, str, str2, d}, 4));
            Intrinsics.checkNotNullExpressionValue(str3, "");
            int i4 = IsEnabledMessage + 117;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return str3;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksSearchAssetToDetail;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksSearchAssetToDetail extends StocksFlutterRoutes {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final StocksSearchAssetToDetail INSTANCE = new StocksSearchAssetToDetail();
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private StocksSearchAssetToDetail() {
            super("/stocks/search_page?type=detail", null);
        }

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = super.ColorUtils();
            int i4 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return strColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = FlutterError + 25;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksSearchAssetToTrading;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksSearchAssetToTrading extends StocksFlutterRoutes {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        public static final StocksSearchAssetToTrading INSTANCE = new StocksSearchAssetToTrading();

        private StocksSearchAssetToTrading() {
            super("/stocks/search_page?type=trading", null);
        }

        static {
            int i = ColorUtilsCompanion + 69;
            FlutterError = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksPosition;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "ColorUtilsCompanion", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksPosition extends StocksFlutterRoutes {
        private static int ColorUtils = 0;
        private static int FlutterError = 0;
        public static final StocksPosition INSTANCE = new StocksPosition();
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion = 1;

        private StocksPosition() {
            super("/stocks/position", null);
        }

        public final String ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 3;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = super.ColorUtils();
            int i4 = FlutterError + 9;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                return strColorUtils;
            }
            throw null;
        }

        static {
            int i = IsEnabledMessageCompanion + 15;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksWatchList;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "FlutterError", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksWatchList extends StocksFlutterRoutes {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        public static final StocksWatchList INSTANCE = new StocksWatchList();
        private static int IsEnabledMessage;
        private static int IsEnabledMessageCompanion;

        private StocksWatchList() {
            super("/stocks/watchlist", null);
        }

        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strColorUtils = super.ColorUtils();
            if (i3 == 0) {
                int i4 = 79 / 0;
            }
            return strColorUtils;
        }

        static {
            int i = FlutterError + 49;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes$StocksXPuzzleBuilder;", "Lbr/com/xpinc/stock/commons/navigation/flutter/StocksFlutterRoutes;", "<init>", "()V", "", "p0", "ColorUtilsCompanion", "(Ljava/lang/String;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class StocksXPuzzleBuilder extends StocksFlutterRoutes {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        public static final StocksXPuzzleBuilder INSTANCE = new StocksXPuzzleBuilder();
        private static int IsEnabledMessage;

        private StocksXPuzzleBuilder() {
            super("/stocks/xpuzzle_builder?path=%1$s", null);
        }

        public final String ColorUtilsCompanion(String p0) {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                str = String.format(super.ColorUtils(), Arrays.copyOf(new Object[]{URLEncoder.encode(p0, "UTF-8")}, 1));
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                str = String.format(super.ColorUtils(), Arrays.copyOf(new Object[]{URLEncoder.encode(p0, "UTF-8")}, 1));
            }
            Intrinsics.checkNotNullExpressionValue(str, "");
            int i3 = ColorUtils + 65;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return str;
        }

        static {
            int i = IsEnabledMessage + 25;
            ColorUtilsCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    protected final String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 45;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ColorUtils;
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public /* synthetic */ StocksFlutterRoutes(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }
}
