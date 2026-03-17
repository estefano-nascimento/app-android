package br.com.xpinc.stock.analysis.watchlist.create.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepository;
import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistRepositoryImpl;
import br.com.xpinc.stock.analysis.watchlist.create.data.CreateWatchlistService;
import br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalytics;
import br.com.xpinc.stock.analysis.watchlist.create.domain.CreateWatchlistAnalyticsImpl;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel;
import br.com.xpinc.stock.exchange.model.QuoteSearchItem;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/di/CreateWatchlistModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepositoryImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepositoryImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistRepository;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalyticsImpl;", "Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalyticsImpl;)Lbr/com/xpinc/stock/analysis/watchlist/create/domain/CreateWatchlistAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CreateWatchlistModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract CreateWatchlistAnalytics ColorUtilsCompanion(CreateWatchlistAnalyticsImpl p0);

    @Binds
    public abstract CreateWatchlistRepository IsEnabledMessage(CreateWatchlistRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(CreateWatchListViewModel p0);

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tH\u0007¢\u0006\u0004\b\u0007\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\tH\u0007¢\u0006\u0004\b\u000e\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/di/CreateWatchlistModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/analysis/watchlist/create/data/CreateWatchlistService;", "Lio/reactivex/subjects/PublishSubject;", "", "Lbr/com/xpinc/stock/exchange/model/QuoteSearchItem;", "()Lio/reactivex/subjects/PublishSubject;", "", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final CreateWatchlistService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(CreateWatchlistService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            CreateWatchlistService createWatchlistService = (CreateWatchlistService) objIsEnabledMessage;
            int i4 = ColorUtils + 123;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return createWatchlistService;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "PublisherSubjectList")
        @ActivityScope
        public final PublishSubject<List<QuoteSearchItem>> IsEnabledMessage() {
            PublishSubject<List<QuoteSearchItem>> publishSubjectIsEnabledMessage;
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
                Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
                int i3 = 1 / 0;
            } else {
                publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
                Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            }
            int i4 = ColorUtilsCompanion + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return publishSubjectIsEnabledMessage;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        @Named(IsEnabledMessage = "PublisherSearchTextChanged")
        @ActivityScope
        public final PublishSubject<String> FlutterError() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject<String> publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
            Intrinsics.checkNotNullExpressionValue(publishSubjectIsEnabledMessage, "");
            int i4 = ColorUtils + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return publishSubjectIsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "PublisherSubjectList")
    @ActivityScope
    public static final PublishSubject<List<QuoteSearchItem>> ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    @Named(IsEnabledMessage = "PublisherSearchTextChanged")
    @ActivityScope
    public static final PublishSubject<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject<String> publishSubjectFlutterError = INSTANCE.FlutterError();
        if (i3 == 0) {
            int i4 = 85 / 0;
        }
        return publishSubjectFlutterError;
    }

    @Provides
    @JvmStatic
    public static final CreateWatchlistService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        CreateWatchlistService createWatchlistServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = IsEnabledMessageCompanion + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return createWatchlistServiceIsEnabledMessage;
    }

    static {
        int i = ColorUtilsCompanion + 23;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
