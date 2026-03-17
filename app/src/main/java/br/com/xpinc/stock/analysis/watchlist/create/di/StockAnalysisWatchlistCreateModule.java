package br.com.xpinc.stock.analysis.watchlist.create.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepository;
import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlist.create.data.StockAnalysisWatchlistCreateService;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractor;
import br.com.xpinc.stock.analysis.watchlist.create.domain.StockAnalysisWatchlistCreateInteractorImpl;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistCreateNameFragment;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.StockAnalysisWatchlistSymbolSearchFragment;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.viewmodel.StockAnalysisWatchlistCreateViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u000fH'¢\u0006\u0004\b\r\u0010\u0011J\u0017\u0010\r\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\u0012H'¢\u0006\u0004\b\r\u0010\u0014J\u0017\u0010\b\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\u0015H'¢\u0006\u0004\b\b\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/di/StockAnalysisWatchlistCreateModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistCreateNameFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistCreateNameFragment;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistSymbolSearchFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/fragment/StockAnalysisWatchlistSymbolSearchFragment;", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/viewmodel/StockAnalysisWatchlistCreateViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractorImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractorImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepositoryImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalytics;", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/domain/StockAnalysisWatchlistCreateAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class StockAnalysisWatchlistCreateModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(StockAnalysisWatchlistCreateViewModel p0);

    @Binds
    public abstract StockAnalysisWatchlistCreateRepository ColorUtilsCompanion(StockAnalysisWatchlistCreateRepositoryImpl p0);

    @Binds
    public abstract StockAnalysisWatchlistCreateInteractor ColorUtilsCompanion(StockAnalysisWatchlistCreateInteractorImpl p0);

    @Binds
    public abstract StockAnalysisWatchlistCreateAnalytics IsEnabledMessage(StockAnalysisWatchlistCreateAnalyticsImpl p0);

    @ContributesAndroidInjector
    public abstract StockAnalysisWatchlistSymbolSearchFragment IsEnabledMessage();

    @ContributesAndroidInjector
    public abstract StockAnalysisWatchlistCreateNameFragment IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/di/StockAnalysisWatchlistCreateModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/StockAnalysisWatchlistCreateService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final StockAnalysisWatchlistCreateService IsEnabledMessageCompanion(Retrofit p0) {
            StockAnalysisWatchlistCreateService stockAnalysisWatchlistCreateService;
            int i = 2 % 2;
            int i2 = ColorUtils + 87;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(StockAnalysisWatchlistCreateService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                stockAnalysisWatchlistCreateService = (StockAnalysisWatchlistCreateService) objIsEnabledMessage;
                int i3 = 61 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(StockAnalysisWatchlistCreateService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                stockAnalysisWatchlistCreateService = (StockAnalysisWatchlistCreateService) objIsEnabledMessage2;
            }
            int i4 = IsEnabledMessage + 117;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return stockAnalysisWatchlistCreateService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final StockAnalysisWatchlistCreateService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessageCompanion(retrofit);
        }
        companion.IsEnabledMessageCompanion(retrofit);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
