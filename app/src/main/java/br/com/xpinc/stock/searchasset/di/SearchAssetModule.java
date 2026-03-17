package br.com.xpinc.stock.searchasset.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.stock.searchasset.data.SearchAssetRepository;
import br.com.xpinc.stock.searchasset.data.SearchAssetRepositoryImpl;
import br.com.xpinc.stock.searchasset.data.SearchAssetService;
import br.com.xpinc.stock.searchasset.domain.SearchAssetAnalytics;
import br.com.xpinc.stock.searchasset.domain.SearchAssetAnalyticsImpl;
import br.com.xpinc.stock.searchasset.domain.SearchAssetInteractor;
import br.com.xpinc.stock.searchasset.domain.SearchAssetInteractorImpl;
import br.com.xpinc.stock.searchasset.presentation.SearchAssetViewModel;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/searchasset/di/SearchAssetModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/stock/searchasset/presentation/SearchAssetViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepositoryImpl;", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepositoryImpl;)Lbr/com/xpinc/stock/searchasset/data/SearchAssetRepository;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractorImpl;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractorImpl;)Lbr/com/xpinc/stock/searchasset/domain/SearchAssetInteractor;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalyticsImpl;", "Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalytics;", "ColorUtils", "(Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalyticsImpl;)Lbr/com/xpinc/stock/searchasset/domain/SearchAssetAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class SearchAssetModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract SearchAssetAnalytics ColorUtils(SearchAssetAnalyticsImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(SearchAssetViewModel p0);

    @Binds
    public abstract SearchAssetInteractor IsEnabledMessage(SearchAssetInteractorImpl p0);

    @Binds
    public abstract SearchAssetRepository IsEnabledMessageCompanion(SearchAssetRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/searchasset/di/SearchAssetModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/searchasset/data/SearchAssetService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/searchasset/data/SearchAssetService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final SearchAssetService IsEnabledMessage(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(SearchAssetService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            SearchAssetService searchAssetService = (SearchAssetService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return searchAssetService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final SearchAssetService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SearchAssetService searchAssetServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = IsEnabledMessageCompanion + 125;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return searchAssetServiceIsEnabledMessage;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 81;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
