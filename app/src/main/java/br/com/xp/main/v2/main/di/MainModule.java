package br.com.xp.main.v2.main.di;

import androidx.appcompat.app.AppCompatActivity;
import androidx.view.ViewModel;
import br.com.xp.main.v2.main.data.MainAnalytics;
import br.com.xp.main.v2.main.data.MainAnalyticsImpl;
import br.com.xp.main.v2.main.domain.GlobalInvestmentsHomeNavigator;
import br.com.xp.main.v2.main.domain.GlobalInvestmentsHomeNavigatorImpl;
import br.com.xp.main.v2.main.domain.MainInteractor;
import br.com.xp.main.v2.main.domain.MainInteractorImp;
import br.com.xp.main.v2.main.presentation.MainActivity;
import br.com.xp.main.v2.main.presentation.MainUIModel;
import br.com.xp.main.v2.main.presentation.MainUIModelImp;
import br.com.xp.main.v2.main.presentation.MainViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.widgets.di.WidgetsAnalyticsKey;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserver;
import br.com.xpinc.widgets.tabbar.domain.TabBarListObserverImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u000b\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0013H'¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0015\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0017H'¢\u0006\u0004\b\u0015\u0010\u0019"}, d2 = {"Lbr/com/xp/main/v2/main/di/MainModule;", "", "<init>", "()V", "Lbr/com/xp/main/v2/main/presentation/MainViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xp/main/v2/main/presentation/MainViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserverImpl;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserverImpl;)Lbr/com/xpinc/widgets/tabbar/domain/TabBarListObserver;", "Lbr/com/xp/main/v2/main/domain/MainInteractorImp;", "Lbr/com/xp/main/v2/main/domain/MainInteractor;", "(Lbr/com/xp/main/v2/main/domain/MainInteractorImp;)Lbr/com/xp/main/v2/main/domain/MainInteractor;", "Lbr/com/xp/main/v2/main/presentation/MainUIModelImp;", "Lbr/com/xp/main/v2/main/presentation/MainUIModel;", "(Lbr/com/xp/main/v2/main/presentation/MainUIModelImp;)Lbr/com/xp/main/v2/main/presentation/MainUIModel;", "Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigatorImpl;", "Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;", "FlutterError", "(Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigatorImpl;)Lbr/com/xp/main/v2/main/domain/GlobalInvestmentsHomeNavigator;", "Lbr/com/xp/main/v2/main/data/MainAnalyticsImpl;", "Lbr/com/xp/main/v2/main/data/MainAnalytics;", "(Lbr/com/xp/main/v2/main/data/MainAnalyticsImpl;)Lbr/com/xp/main/v2/main/data/MainAnalytics;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class MainModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ViewModelKey
    @IntoMap
    @ActivityScope
    public abstract ViewModel ColorUtils(MainViewModel p0);

    @Binds
    public abstract MainInteractor ColorUtils(MainInteractorImp p0);

    @Binds
    public abstract MainAnalytics FlutterError(MainAnalyticsImpl p0);

    @Binds
    public abstract GlobalInvestmentsHomeNavigator FlutterError(GlobalInvestmentsHomeNavigatorImpl p0);

    @Binds
    public abstract MainUIModel IsEnabledMessageCompanion(MainUIModelImp p0);

    @Binds
    @ActivityScope
    public abstract TabBarListObserver IsEnabledMessageCompanion(TabBarListObserverImpl p0);

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/main/v2/main/di/MainModule$Companion;", "", "<init>", "()V", "Lbr/com/xp/main/v2/main/presentation/MainActivity;", "p0", "Landroidx/appcompat/app/AppCompatActivity;", "IsEnabledMessageCompanion", "(Lbr/com/xp/main/v2/main/presentation/MainActivity;)Landroidx/appcompat/app/AppCompatActivity;", "", "FlutterError", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AppCompatActivity IsEnabledMessageCompanion(MainActivity p0) {
            MainActivity mainActivity;
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                mainActivity = p0;
                int i3 = 64 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                mainActivity = p0;
            }
            int i4 = FlutterError + 101;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 15 / 0;
            }
            return mainActivity;
        }

        @Provides
        @JvmStatic
        @WidgetsAnalyticsKey
        public final String FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 59;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 65;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return "home_investimentos";
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @WidgetsAnalyticsKey
    public static final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = INSTANCE.FlutterError();
        int i4 = FlutterError + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    @Provides
    @JvmStatic
    public static final AppCompatActivity ColorUtils(MainActivity mainActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        AppCompatActivity appCompatActivityIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(mainActivity);
        int i4 = ColorUtils + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return appCompatActivityIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
