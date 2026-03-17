package br.com.xpinc.stock.home.footerlinks.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.footerlinks.data.FooterLinksRepository;
import br.com.xpinc.stock.home.footerlinks.data.FooterLinksRepositoryImpl;
import br.com.xpinc.stock.home.footerlinks.data.FooterLinksService;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksAnalytics;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksAnalyticsImpl;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksInteractor;
import br.com.xpinc.stock.home.footerlinks.domain.FooterLinksInteractorImpl;
import br.com.xpinc.stock.home.footerlinks.presentation.view.FooterLinksFragment;
import br.com.xpinc.stock.home.footerlinks.presentation.viewmodel.FooterLinksViewModel;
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
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\fH'¢\u0006\u0004\b\n\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u000fH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/di/FooterLinksModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment;", "ColorUtils", "()Lbr/com/xpinc/stock/home/footerlinks/presentation/view/FooterLinksFragment;", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalyticsImpl;)Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksAnalytics;", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractorImpl;", "Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;", "(Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractorImpl;)Lbr/com/xpinc/stock/home/footerlinks/domain/FooterLinksInteractor;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepositoryImpl;", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepositoryImpl;)Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksRepository;", "Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/home/footerlinks/presentation/viewmodel/FooterLinksViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FooterLinksModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ContributesAndroidInjector
    public abstract FooterLinksFragment ColorUtils();

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(FooterLinksViewModel p0);

    @Binds
    public abstract FooterLinksAnalytics IsEnabledMessage(FooterLinksAnalyticsImpl p0);

    @Binds
    public abstract FooterLinksInteractor IsEnabledMessage(FooterLinksInteractorImpl p0);

    @Binds
    public abstract FooterLinksRepository IsEnabledMessageCompanion(FooterLinksRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/footerlinks/di/FooterLinksModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/footerlinks/data/FooterLinksService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FooterLinksService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 103;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(FooterLinksService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            FooterLinksService footerLinksService = (FooterLinksService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 98 / 0;
            }
            return footerLinksService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FooterLinksService FlutterError(Retrofit retrofit) {
        FooterLinksService footerLinksServiceIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            footerLinksServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
            int i3 = 57 / 0;
        } else {
            footerLinksServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        }
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return footerLinksServiceIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 117;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
