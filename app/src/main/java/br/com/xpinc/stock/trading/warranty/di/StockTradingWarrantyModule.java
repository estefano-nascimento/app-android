package br.com.xpinc.stock.trading.warranty.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepository;
import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyRepositoryImpl;
import br.com.xpinc.stock.trading.warranty.data.StockTradingWarrantyService;
import br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractor;
import br.com.xpinc.stock.trading.warranty.domain.StockTradingWarrantyInteractorImpl;
import br.com.xpinc.stock.trading.warranty.domain.model.Warranty;
import br.com.xpinc.stock.trading.warranty.presentation.viewmodel.StockTradingWarrantyViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/di/StockTradingWarrantyModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/trading/warranty/presentation/viewmodel/StockTradingWarrantyViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractorImpl;", "Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractorImpl;)Lbr/com/xpinc/stock/trading/warranty/domain/StockTradingWarrantyInteractor;", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepositoryImpl;", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepositoryImpl;)Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingWarrantyModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract StockTradingWarrantyRepository ColorUtilsCompanion(StockTradingWarrantyRepositoryImpl p0);

    @Binds
    public abstract StockTradingWarrantyInteractor FlutterError(StockTradingWarrantyInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(StockTradingWarrantyViewModel p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/trading/warranty/di/StockTradingWarrantyModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/trading/warranty/domain/model/Warranty;", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/trading/warranty/data/StockTradingWarrantyService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final Warranty ColorUtilsCompanion() {
            int i = 2 % 2;
            Warranty warranty = new Warranty(null, null, 3, null);
            int i2 = FlutterError + 5;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 15 / 0;
            }
            return warranty;
        }

        @Provides
        @JvmStatic
        public final StockTradingWarrantyService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 65;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingWarrantyService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockTradingWarrantyService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            StockTradingWarrantyService stockTradingWarrantyService = (StockTradingWarrantyService) objIsEnabledMessage2;
            int i3 = FlutterError + 39;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return stockTradingWarrantyService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockTradingWarrantyService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.IsEnabledMessageCompanion(retrofit);
        }
        companion.IsEnabledMessageCompanion(retrofit);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final Warranty ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Warranty warrantyColorUtilsCompanion = INSTANCE.ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return warrantyColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 55;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
