package br.com.xpinc.stock.analysis.watchlist.list.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManager;
import br.com.xpinc.stock.analysis.watchlist.list.data.StockMarketManagerImp;
import br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.list.data.WatchlistRepositoryImp;
import br.com.xpinc.stock.analysis.watchlist.list.data.service.WatchlistService;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractor;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistInteractorImp;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000bH'¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0011\u0010\u0015J\u0017\u0010\u0005\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\u0016H'¢\u0006\u0004\b\u0005\u0010\u0018"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/di/WatchlistFragmentModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistAnalytics;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepositoryImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepositoryImp;)Lbr/com/xpinc/stock/analysis/watchlist/list/data/WatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractorImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "FlutterError", "(Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractorImp;)Lbr/com/xpinc/stock/analysis/watchlist/list/domain/WatchlistInteractor;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManagerImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManagerImp;)Lbr/com/xpinc/stock/analysis/watchlist/list/data/StockMarketManager;", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;", "Landroidx/lifecycle/ViewModel;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WatchlistFragmentModuleBuilder {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract StockMarketManager FlutterError(StockMarketManagerImp p0);

    @Binds
    public abstract WatchlistInteractor FlutterError(WatchlistInteractorImp p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(WatchlistViewModel p0);

    @Binds
    public abstract WatchlistAnalytics IsEnabledMessage(WatchlistAnalyticsImpl p0);

    @ContributesAndroidInjector
    public abstract WatchlistFragment IsEnabledMessage();

    @Binds
    public abstract WatchlistRepository IsEnabledMessageCompanion(WatchlistRepositoryImp p0);

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/di/WatchlistFragmentModuleBuilder$Companion;", "", "<init>", "()V", "Lio/reactivex/subjects/PublishSubject;", "", "FlutterError", "()Lio/reactivex/subjects/PublishSubject;", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/list/data/service/WatchlistService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "publisherViewPagerWatchlist")
        public final PublishSubject<Boolean> FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<Boolean> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = IsEnabledMessage + 11;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return publishSubjectIsEnabledMessage;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final WatchlistService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(WatchlistService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(WatchlistService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            WatchlistService watchlistService = (WatchlistService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return watchlistService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "publisherViewPagerWatchlist")
    public static final PublishSubject<Boolean> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.FlutterError();
        }
        companion.FlutterError();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final WatchlistService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WatchlistService watchlistServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistServiceColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 117;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
