package br.com.xpinc.stock.trading.tradinginformation.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.commons.extensions.FragmentExtensionsKt;
import br.com.xpinc.stock.trading.tradinginformation.presentation.view.StockTradingInformationFragment;
import br.com.xpinc.stock.trading.tradinginformation.presentation.viewmodel.StockTradingnformationViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/di/StockTradingInformationModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/trading/tradinginformation/presentation/viewmodel/StockTradingnformationViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingInformationModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StockTradingnformationViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/tradinginformation/di/StockTradingInformationModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/tradinginformation/presentation/view/StockTradingInformationFragment;", "p0", "", "IsEnabledMessage", "(Lbr/com/xpinc/stock/trading/tradinginformation/presentation/view/StockTradingInformationFragment;)D", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/tradinginformation/presentation/view/StockTradingInformationFragment;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final double IsEnabledMessage(StockTradingInformationFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            double dColorUtilsCompanion = FragmentExtensionsKt.ColorUtilsCompanion(p0, "QUANTITY");
            int i4 = IsEnabledMessage + 51;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return dColorUtilsCompanion;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(StockTradingInformationFragment p0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 1;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            String strFlutterError = FragmentExtensionsKt.FlutterError(p0, "SECURITY_TYPE_ACTION");
            int i4 = ColorUtils + 67;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return strFlutterError;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(stockTradingInformationFragment);
        }
        companion.ColorUtilsCompanion(stockTradingInformationFragment);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final double IsEnabledMessageCompanion(StockTradingInformationFragment stockTradingInformationFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        double dIsEnabledMessage = INSTANCE.IsEnabledMessage(stockTradingInformationFragment);
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 35 / 0;
        }
        return dIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
