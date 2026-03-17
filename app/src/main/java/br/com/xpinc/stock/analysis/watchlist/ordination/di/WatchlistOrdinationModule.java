package br.com.xpinc.stock.analysis.watchlist.ordination.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepository;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationRepositoryImp;
import br.com.xpinc.stock.analysis.watchlist.ordination.data.WatchlistOrdinationService;
import br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalytics;
import br.com.xpinc.stock.analysis.watchlist.ordination.domain.WatchlistOrdinationAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/di/WatchlistOrdinationModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/WatchlistOrdinationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepositoryImp;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepositoryImp;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/domain/WatchlistOrdinationAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WatchlistOrdinationModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(WatchlistOrdinationViewModel p0);

    @Binds
    public abstract WatchlistOrdinationRepository FlutterError(WatchlistOrdinationRepositoryImp p0);

    @Binds
    public abstract WatchlistOrdinationAnalytics IsEnabledMessageCompanion(WatchlistOrdinationAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/ordination/di/WatchlistOrdinationModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/ordination/data/WatchlistOrdinationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final WatchlistOrdinationService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(WatchlistOrdinationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            WatchlistOrdinationService watchlistOrdinationService = (WatchlistOrdinationService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return watchlistOrdinationService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final WatchlistOrdinationService FlutterError(Retrofit retrofit) {
        WatchlistOrdinationService watchlistOrdinationServiceIsEnabledMessage;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            watchlistOrdinationServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
            int i3 = 20 / 0;
        } else {
            watchlistOrdinationServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        }
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistOrdinationServiceIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessage + 3;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
