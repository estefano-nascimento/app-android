package br.com.xpinc.preferencecenter.preferencecenterworker.di;

import br.com.xpinc.mobile.commons.activitylifecycle.ActivityLifecycleListener;
import br.com.xpinc.mobile.commons.activitylifecycle.di.ActivityLifecycleKey;
import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupRepository;
import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupRepositoryImpl;
import br.com.xpinc.preferencecenter.preferencecenterworker.data.WarmupService;
import br.com.xpinc.preferencecenter.preferencecenterworker.presentation.WarmupWorker;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/di/WarmupModule;", "", "<init>", "()V", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/presentation/WarmupWorker;", "p0", "Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleListener;", "IsEnabledMessage", "(Lbr/com/xpinc/preferencecenter/preferencecenterworker/presentation/WarmupWorker;)Lbr/com/xpinc/mobile/commons/activitylifecycle/ActivityLifecycleListener;", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepositoryImpl;", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;", "FlutterError", "(Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepositoryImpl;)Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WarmupModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract WarmupRepository FlutterError(WarmupRepositoryImpl p0);

    @Binds
    @IntoMap
    @ActivityLifecycleKey
    public abstract ActivityLifecycleListener IsEnabledMessage(WarmupWorker p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/preferencecenter/preferencecenterworker/di/WarmupModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/preferencecenter/preferencecenterworker/data/WarmupService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final WarmupService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 75;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(WarmupService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(WarmupService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            WarmupService warmupService = (WarmupService) objIsEnabledMessage2;
            int i3 = IsEnabledMessage + 81;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return warmupService;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final WarmupService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        WarmupService warmupServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = FlutterError + 47;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return warmupServiceFlutterError;
    }

    static {
        int i = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
