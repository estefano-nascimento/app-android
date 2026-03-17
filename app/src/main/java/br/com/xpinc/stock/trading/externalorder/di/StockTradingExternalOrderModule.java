package br.com.xpinc.stock.trading.externalorder.di;

import android.content.Intent;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.trading.externalorder.presentation.model.StockTradingExternalOrderUIModel;
import br.com.xpinc.stock.trading.externalorder.presentation.view.StockTradingExternalOrderActivity;
import br.com.xpinc.stock.trading.externalorder.presentation.viewmodel.StockTradingExternalOrderViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/di/StockTradingExternalOrderModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/externalorder/presentation/viewmodel/StockTradingExternalOrderViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingExternalOrderModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel IsEnabledMessageCompanion(StockTradingExternalOrderViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/trading/externalorder/di/StockTradingExternalOrderModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity;", "p0", "Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/externalorder/presentation/view/StockTradingExternalOrderActivity;)Lbr/com/xpinc/stock/trading/externalorder/presentation/model/StockTradingExternalOrderUIModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingExternalOrderUIModel IsEnabledMessageCompanion(StockTradingExternalOrderActivity p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 39;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intent intent = p0.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "");
                Parcelable parcelableExtra = intent.getParcelableExtra("external_order");
                Intrinsics.checkNotNull(parcelableExtra);
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent2 = p0.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "");
            Parcelable parcelableExtra2 = intent2.getParcelableExtra("external_order");
            Intrinsics.checkNotNull(parcelableExtra2);
            StockTradingExternalOrderUIModel stockTradingExternalOrderUIModel = (StockTradingExternalOrderUIModel) parcelableExtra2;
            int i3 = IsEnabledMessage + 35;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                return stockTradingExternalOrderUIModel;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingExternalOrderUIModel FlutterError(StockTradingExternalOrderActivity stockTradingExternalOrderActivity) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        StockTradingExternalOrderUIModel stockTradingExternalOrderUIModelIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(stockTradingExternalOrderActivity);
        int i4 = IsEnabledMessage + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return stockTradingExternalOrderUIModelIsEnabledMessageCompanion;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
