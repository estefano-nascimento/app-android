package br.com.xpinc.stock.home.quickaccess.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.stock.home.quickaccess.data.QuickAccessRepository;
import br.com.xpinc.stock.home.quickaccess.data.QuickAccessRepositoryImpl;
import br.com.xpinc.stock.home.quickaccess.data.QuickAccessService;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalytics;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessAnalyticsImpl;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessInteractor;
import br.com.xpinc.stock.home.quickaccess.domain.QuickAccessInteractorImpl;
import br.com.xpinc.stock.home.quickaccess.presentation.view.QuickAccessFragment;
import br.com.xpinc.stock.home.quickaccess.presentation.viewmodel.QuickAccessViewModel;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0005\u0010\nJ\u0017\u0010\u0005\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u000bH'¢\u0006\u0004\b\u0005\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0012H'¢\u0006\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/di/QuickAccessModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/quickaccess/presentation/view/QuickAccessFragment;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalyticsImpl;", "p0", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;", "(Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalyticsImpl;)Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessAnalytics;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractorImpl;", "Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;", "(Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractorImpl;)Lbr/com/xpinc/stock/home/quickaccess/domain/QuickAccessInteractor;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepositoryImpl;", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;", "FlutterError", "(Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepositoryImpl;)Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessRepository;", "Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/home/quickaccess/presentation/viewmodel/QuickAccessViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class QuickAccessModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtilsCompanion(QuickAccessViewModel p0);

    @Binds
    public abstract QuickAccessRepository FlutterError(QuickAccessRepositoryImpl p0);

    @Binds
    public abstract QuickAccessAnalytics IsEnabledMessageCompanion(QuickAccessAnalyticsImpl p0);

    @Binds
    public abstract QuickAccessInteractor IsEnabledMessageCompanion(QuickAccessInteractorImpl p0);

    @ContributesAndroidInjector
    public abstract QuickAccessFragment IsEnabledMessageCompanion();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/home/quickaccess/di/QuickAccessModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/stock/home/quickaccess/data/QuickAccessService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final QuickAccessService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 27;
            FlutterError = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(QuickAccessService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(QuickAccessService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            QuickAccessService quickAccessService = (QuickAccessService) objIsEnabledMessage2;
            int i3 = FlutterError + 19;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return quickAccessService;
            }
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final QuickAccessService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 75 / 0;
        }
        return quickAccessServiceColorUtils;
    }

    static {
        int i = FlutterError + 31;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
