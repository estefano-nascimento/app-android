package br.com.xpinc.preferencecenter.categories.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepository;
import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesRepositoryImpl;
import br.com.xpinc.preferencecenter.categories.data.PreferenceCenterCategoriesService;
import br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractor;
import br.com.xpinc.preferencecenter.categories.domain.PreferenceCenterCategoriesInteractorImpl;
import br.com.xpinc.preferencecenter.categories.presentation.PreferenceCenterCategoriesViewModel;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/di/PreferenceCenterCategoriesModule;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/categories/presentation/PreferenceCenterCategoriesViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractorImpl;", "Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "(Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractorImpl;)Lbr/com/xpinc/preferencecenter/categories/domain/PreferenceCenterCategoriesInteractor;", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepositoryImpl;)Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class PreferenceCenterCategoriesModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(PreferenceCenterCategoriesViewModel p0);

    @Binds
    public abstract PreferenceCenterCategoriesInteractor FlutterError(PreferenceCenterCategoriesInteractorImpl p0);

    @Binds
    public abstract PreferenceCenterCategoriesRepository IsEnabledMessageCompanion(PreferenceCenterCategoriesRepositoryImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/di/PreferenceCenterCategoriesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/preferencecenter/categories/data/PreferenceCenterCategoriesService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final PreferenceCenterCategoriesService IsEnabledMessage(Retrofit p0) {
            PreferenceCenterCategoriesService preferenceCenterCategoriesService;
            int i = 2 % 2;
            int i2 = FlutterError + 5;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(PreferenceCenterCategoriesService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                preferenceCenterCategoriesService = (PreferenceCenterCategoriesService) objIsEnabledMessage;
                int i3 = 37 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(PreferenceCenterCategoriesService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                preferenceCenterCategoriesService = (PreferenceCenterCategoriesService) objIsEnabledMessage2;
            }
            int i4 = ColorUtils + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return preferenceCenterCategoriesService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final PreferenceCenterCategoriesService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterCategoriesService preferenceCenterCategoriesServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return preferenceCenterCategoriesServiceIsEnabledMessage;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtilsCompanion + 59;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
