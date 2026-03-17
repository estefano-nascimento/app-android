package br.com.xpinc.widgets.tabbar.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.widgets.tabbar.data.TabBarAnalytics;
import br.com.xpinc.widgets.tabbar.data.TabBarAnalyticsImpl;
import br.com.xpinc.widgets.tabbar.data.local.TabBarLocalRepository;
import br.com.xpinc.widgets.tabbar.data.memory.TabBarMemoryRepository;
import br.com.xpinc.widgets.tabbar.data.model.TabBarList;
import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepository;
import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataRepositoryImpl;
import br.com.xpinc.widgets.tabbar.data.personaldata.PersonalDataService;
import br.com.xpinc.widgets.tabbar.data.remote.TabBarRemoteRepository;
import br.com.xpinc.widgets.tabbar.data.remote.TabBarService;
import br.com.xpinc.widgets.tabbar.decorator.TabBarDecorator;
import br.com.xpinc.widgets.tabbar.domain.TabBarInteractor;
import br.com.xpinc.widgets.tabbar.domain.TabBarInteractorImpl;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapper;
import br.com.xpinc.widgets.tabbar.domain.TabBarMapperImpl;
import br.com.xpinc.widgets.tabbar.presentation.TabBarViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import io.reactivex.Scheduler;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0013\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0015H'¢\u0006\u0004\b\u0013\u0010\u0017"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/di/TabBarFragmentModule;", "", "<init>", "()V", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractorImpl;", "p0", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractorImpl;)Lbr/com/xpinc/widgets/tabbar/domain/TabBarInteractor;", "Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/widgets/tabbar/presentation/TabBarViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapperImpl;", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;", "ColorUtils", "(Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapperImpl;)Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalyticsImpl;", "Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalyticsImpl;)Lbr/com/xpinc/widgets/tabbar/data/TabBarAnalytics;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepositoryImpl;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;", "(Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepositoryImpl;)Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TabBarFragmentModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract TabBarMapper ColorUtils(TabBarMapperImpl p0);

    @Binds
    public abstract TabBarInteractor ColorUtilsCompanion(TabBarInteractorImpl p0);

    @Binds
    public abstract TabBarAnalytics IsEnabledMessage(TabBarAnalyticsImpl p0);

    @Binds
    public abstract PersonalDataRepository IsEnabledMessage(PersonalDataRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(TabBarViewModel p0);

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJO\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/di/TabBarFragmentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;", "Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataService;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/widgets/tabbar/data/personaldata/PersonalDataService;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;", "p2", "Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;", "p3", "Lio/reactivex/Scheduler;", "p4", "p5", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p6", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p7", "Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;", "FlutterError", "(Lbr/com/xpinc/widgets/tabbar/data/remote/TabBarService;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/widgets/tabbar/domain/TabBarMapper;Lbr/com/xpinc/widgets/tabbar/data/model/TabBarList;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/reporter/IReporter;)Lbr/com/xpinc/widgets/tabbar/decorator/TabBarDecorator;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final TabBarService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 33;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(TabBarService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            TabBarService tabBarService = (TabBarService) objIsEnabledMessage;
            int i4 = IsEnabledMessage + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return tabBarService;
        }

        @Provides
        @JvmStatic
        public final PersonalDataService IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(PersonalDataService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(PersonalDataService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            PersonalDataService personalDataService = (PersonalDataService) objIsEnabledMessage2;
            int i3 = ColorUtils + 29;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return personalDataService;
        }

        @Provides
        @JvmStatic
        public final TabBarDecorator FlutterError(TabBarService p0, CustomerCache p1, TabBarMapper p2, TabBarList p3, Scheduler p4, Scheduler p5, RemoteConfig p6, IReporter p7) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            Intrinsics.checkNotNullParameter(p5, "");
            Intrinsics.checkNotNullParameter(p6, "");
            Intrinsics.checkNotNullParameter(p7, "");
            TabBarMemoryRepository tabBarMemoryRepository = new TabBarMemoryRepository(p3, new TabBarLocalRepository(new TabBarRemoteRepository(p0, p4, p6, p1), p1, p2, p5, p7), p7);
            int i2 = ColorUtils + 25;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                return tabBarMemoryRepository;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final TabBarDecorator ColorUtils(TabBarService tabBarService, CustomerCache customerCache, TabBarMapper tabBarMapper, TabBarList tabBarList, Scheduler scheduler, Scheduler scheduler2, RemoteConfig remoteConfig, IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TabBarDecorator tabBarDecoratorFlutterError = INSTANCE.FlutterError(tabBarService, customerCache, tabBarMapper, tabBarList, scheduler, scheduler2, remoteConfig, iReporter);
        int i4 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return tabBarDecoratorFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final TabBarService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TabBarService tabBarServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessageCompanion + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
        return tabBarServiceColorUtils;
    }

    @Provides
    @JvmStatic
    public static final PersonalDataService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.IsEnabledMessageCompanion(retrofit);
            obj.hashCode();
            throw null;
        }
        PersonalDataService personalDataServiceIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i3 = IsEnabledMessageCompanion + 21;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return personalDataServiceIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 119;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
