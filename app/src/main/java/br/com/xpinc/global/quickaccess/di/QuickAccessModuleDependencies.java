package br.com.xpinc.global.quickaccess.di;

import androidx.view.ViewModel;
import br.com.xpinc.global.quickaccess.data.QuickAccessAnalytics;
import br.com.xpinc.global.quickaccess.data.QuickAccessAnalyticsImpl;
import br.com.xpinc.global.quickaccess.data.QuickAccessRepository;
import br.com.xpinc.global.quickaccess.data.QuickAccessRepositoryImpl;
import br.com.xpinc.global.quickaccess.data.service.QuickAccessService;
import br.com.xpinc.global.quickaccess.presentation.QuickAccessViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/global/quickaccess/di/QuickAccessModuleDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalyticsImpl;", "p0", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "IsEnabledMessage", "(Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalyticsImpl;)Lbr/com/xpinc/global/quickaccess/data/QuickAccessAnalytics;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepositoryImpl;", "Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepositoryImpl;)Lbr/com/xpinc/global/quickaccess/data/QuickAccessRepository;", "Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/global/quickaccess/presentation/QuickAccessViewModel;)Landroidx/lifecycle/ViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class QuickAccessModuleDependencies {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Binds
    public abstract QuickAccessRepository ColorUtilsCompanion(QuickAccessRepositoryImpl p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(QuickAccessViewModel p0);

    @Binds
    public abstract QuickAccessAnalytics IsEnabledMessage(QuickAccessAnalyticsImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/global/quickaccess/di/QuickAccessModuleDependencies$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/global/quickaccess/data/service/QuickAccessService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final QuickAccessService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(QuickAccessService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            QuickAccessService quickAccessService = (QuickAccessService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return quickAccessService;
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
    public static final QuickAccessService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        QuickAccessService quickAccessServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return quickAccessServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 125;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
