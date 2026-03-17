package br.com.xpinc.treasury.scheduler.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerRepository;
import br.com.xpinc.treasury.scheduler.data.ITreasurySchedulerService;
import br.com.xpinc.treasury.scheduler.data.TreasurySchedulerRepository;
import br.com.xpinc.treasury.scheduler.domain.ITreasurySchedulerInteractor;
import br.com.xpinc.treasury.scheduler.domain.TreasurySchedulerInteractor;
import br.com.xpinc.treasury.scheduler.presentation.TreasurySchedulerViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/di/WLTreasurySchedulerDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessage", "(Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/treasury/scheduler/data/TreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "FlutterError", "(Lbr/com/xpinc/treasury/scheduler/data/TreasurySchedulerRepository;)Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/domain/TreasurySchedulerInteractor;", "Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "ColorUtils", "(Lbr/com/xpinc/treasury/scheduler/domain/TreasurySchedulerInteractor;)Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLTreasurySchedulerDependenciesModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ITreasurySchedulerInteractor ColorUtils(TreasurySchedulerInteractor p0);

    @Binds
    public abstract ITreasurySchedulerRepository FlutterError(TreasurySchedulerRepository p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessage(TreasurySchedulerViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/di/WLTreasurySchedulerDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITreasurySchedulerService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            ITreasurySchedulerService iTreasurySchedulerService = (ITreasurySchedulerService) p0.IsEnabledMessage(ITreasurySchedulerService.class);
            int i4 = FlutterError + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iTreasurySchedulerService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITreasurySchedulerService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            INSTANCE.ColorUtilsCompanion(retrofit);
            obj.hashCode();
            throw null;
        }
        ITreasurySchedulerService iTreasurySchedulerServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i3 = IsEnabledMessageCompanion + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            return iTreasurySchedulerServiceColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 87;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 21 / 0;
        }
    }
}
