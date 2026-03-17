package br.com.xpinc.trading.orderdetail.di;

import android.content.Intent;
import android.os.Parcelable;
import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.commons.extensions.ActivityExtensionsKt;
import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepository;
import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailRepositoryImpl;
import br.com.xpinc.trading.orderdetail.data.StockTradingOrderDetailService;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractor;
import br.com.xpinc.trading.orderdetail.domain.StockTradingOrderDetailInteractorImpl;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailActivity;
import br.com.xpinc.trading.orderdetail.presentation.StockTradingOrderDetailViewModel;
import br.com.xpinc.trading.orderdetail.presentation.model.StockTradingOrderDetailUIModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingDetailViewModel;
import br.com.xpinc.trading.orderdetail.presentation.viewmodel.StockTradingEditOrderViewModel;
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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\n\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\n\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/di/StockTradingOrderDetailModule;", "", "<init>", "()V", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingDetailViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;", "ColorUtils", "(Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/presentation/viewmodel/StockTradingEditOrderViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractorImpl;", "Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "(Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractorImpl;)Lbr/com/xpinc/trading/orderdetail/domain/StockTradingOrderDetailInteractor;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepositoryImpl;", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepositoryImpl;)Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockTradingOrderDetailModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(StockTradingOrderDetailViewModel p0);

    @Binds
    public abstract StockTradingOrderDetailInteractor ColorUtils(StockTradingOrderDetailInteractorImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(StockTradingEditOrderViewModel p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(StockTradingDetailViewModel p0);

    @Binds
    public abstract StockTradingOrderDetailRepository IsEnabledMessage(StockTradingOrderDetailRepositoryImpl p0);

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH\u0007¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/trading/orderdetail/di/StockTradingOrderDetailModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/trading/orderdetail/data/StockTradingOrderDetailService;", "Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;", "Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "(Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;)Lbr/com/xpinc/trading/orderdetail/presentation/model/StockTradingOrderDetailUIModel;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/trading/orderdetail/presentation/StockTradingOrderDetailActivity;)Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockTradingOrderDetailService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(StockTradingOrderDetailService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            StockTradingOrderDetailService stockTradingOrderDetailService = (StockTradingOrderDetailService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 84 / 0;
            }
            return stockTradingOrderDetailService;
        }

        @Provides
        @JvmStatic
        public final String ColorUtilsCompanion(StockTradingOrderDetailActivity p0) {
            String strIsEnabledMessageCompanion;
            int i = 2 % 2;
            int i2 = FlutterError + 103;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
                int i3 = 88 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                strIsEnabledMessageCompanion = ActivityExtensionsKt.IsEnabledMessageCompanion(p0, "QUOTE_NAME");
            }
            int i4 = IsEnabledMessage + 69;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return strIsEnabledMessageCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Provides
        @JvmStatic
        public final StockTradingOrderDetailUIModel FlutterError(StockTradingOrderDetailActivity p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 105;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = p0.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "");
            Parcelable parcelableExtra = intent.getParcelableExtra("ORDER_DETAIL_MODEL");
            Intrinsics.checkNotNull(parcelableExtra);
            StockTradingOrderDetailUIModel stockTradingOrderDetailUIModel = (StockTradingOrderDetailUIModel) parcelableExtra;
            int i4 = IsEnabledMessage + 45;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stockTradingOrderDetailUIModel;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(stockTradingOrderDetailActivity);
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockTradingOrderDetailUIModel FlutterError(StockTradingOrderDetailActivity stockTradingOrderDetailActivity) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.FlutterError(stockTradingOrderDetailActivity);
        }
        companion.FlutterError(stockTradingOrderDetailActivity);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final StockTradingOrderDetailService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockTradingOrderDetailService stockTradingOrderDetailServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 63 / 0;
        }
        return stockTradingOrderDetailServiceFlutterError;
    }

    static {
        int i = IsEnabledMessage + 81;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
