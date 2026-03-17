package br.com.xpinc.stock.trading.simpletrading.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.FragmentScope;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalytics;
import br.com.xpinc.stock.trading.simpletrading.domain.StockTradingSimpleTradeAnalyticsImpl;
import br.com.xpinc.stock.trading.simpletrading.presentation.model.StockTradingSimpleTradeUIModel;
import br.com.xpinc.stock.trading.simpletrading.presentation.view.StockTradingSimpleTradeFragment;
import br.com.xpinc.stock.trading.simpletrading.presentation.viewmodel.StockTradingSimpleTradeViewModel;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/di/StockTradingSimpleTradeFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/simpletrading/presentation/viewmodel/StockTradingSimpleTradeViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalyticsImpl;", "Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalyticsImpl;)Lbr/com/xpinc/stock/trading/simpletrading/domain/StockTradingSimpleTradeAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingSimpleTradeFragmentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @FragmentScope
    @Binds
    @ViewModelKey
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(StockTradingSimpleTradeViewModel p0);

    @FragmentScope
    @Binds
    public abstract StockTradingSimpleTradeAnalytics IsEnabledMessageCompanion(StockTradingSimpleTradeAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\t\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\t\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/trading/simpletrading/di/StockTradingSimpleTradeFragmentModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;", "p0", "", "FlutterError", "(Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;)D", "ColorUtils", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/simpletrading/presentation/view/StockTradingSimpleTradeFragment;)Ljava/lang/String;", "Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;", "()Lbr/com/xpinc/stock/trading/simpletrading/presentation/model/StockTradingSimpleTradeUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final double FlutterError(StockTradingSimpleTradeFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            double dIsEnabledMessage = FragmentExtensionsKt.IsEnabledMessage(p0, FirebaseAnalytics.Param.QUANTITY, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            int i4 = ColorUtils + 99;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return dIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final double ColorUtils(StockTradingSimpleTradeFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 75;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            double dIsEnabledMessage = FragmentExtensionsKt.IsEnabledMessage(p0, FirebaseAnalytics.Param.PRICE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            int i4 = ColorUtils + 53;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return dIsEnabledMessage;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final double ColorUtilsCompanion(StockTradingSimpleTradeFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            double dIsEnabledMessage = FragmentExtensionsKt.IsEnabledMessage(p0, "multiplier", FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            int i4 = FlutterError + 47;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return dIsEnabledMessage;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @FragmentScope
        public final String IsEnabledMessageCompanion(StockTradingSimpleTradeFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strFlutterError = FragmentExtensionsKt.FlutterError(p0, "stock_type");
            int i4 = FlutterError + 77;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return strFlutterError;
        }

        @Provides
        public final StockTradingSimpleTradeUIModel ColorUtils() {
            int i = 2 % 2;
            StockTradingSimpleTradeUIModel stockTradingSimpleTradeUIModel = new StockTradingSimpleTradeUIModel(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, 31, null);
            int i2 = FlutterError + 35;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return stockTradingSimpleTradeUIModel;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final String FlutterError(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingSimpleTradeFragment);
        int i4 = IsEnabledMessage + 45;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final double IsEnabledMessage(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        double dFlutterError;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            dFlutterError = INSTANCE.FlutterError(stockTradingSimpleTradeFragment);
            int i3 = 28 / 0;
        } else {
            dFlutterError = INSTANCE.FlutterError(stockTradingSimpleTradeFragment);
        }
        int i4 = IsEnabledMessage + 27;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return dFlutterError;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final double ColorUtils(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        double dColorUtils = INSTANCE.ColorUtils(stockTradingSimpleTradeFragment);
        int i4 = FlutterError + 121;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return dColorUtils;
    }

    @Provides
    @JvmStatic
    @FragmentScope
    public static final double IsEnabledMessageCompanion(StockTradingSimpleTradeFragment stockTradingSimpleTradeFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(stockTradingSimpleTradeFragment);
        }
        double dColorUtilsCompanion = companion.ColorUtilsCompanion(stockTradingSimpleTradeFragment);
        int i4 = 19 / 0;
        return dColorUtilsCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 121;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
