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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000f"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/di/TreasurySchedulerDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtilsCompanion", "(Lbr/com/xpinc/treasury/scheduler/presentation/TreasurySchedulerViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/treasury/scheduler/data/TreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/treasury/scheduler/data/TreasurySchedulerRepository;)Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerRepository;", "Lbr/com/xpinc/treasury/scheduler/domain/TreasurySchedulerInteractor;", "Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "(Lbr/com/xpinc/treasury/scheduler/domain/TreasurySchedulerInteractor;)Lbr/com/xpinc/treasury/scheduler/domain/ITreasurySchedulerInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class TreasurySchedulerDependenciesModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtilsCompanion(TreasurySchedulerViewModel p0);

    @Binds
    public abstract ITreasurySchedulerInteractor ColorUtilsCompanion(TreasurySchedulerInteractor p0);

    @Binds
    public abstract ITreasurySchedulerRepository IsEnabledMessageCompanion(TreasurySchedulerRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006*\u00020\u00060\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/scheduler/di/TreasurySchedulerDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;", "ColorUtilsCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/scheduler/data/ITreasurySchedulerService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITreasurySchedulerService ColorUtilsCompanion(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 51;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                return (ITreasurySchedulerService) p0.IsEnabledMessage(ITreasurySchedulerService.class);
            }
            Intrinsics.checkNotNullParameter(p0, "");
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ITreasurySchedulerService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ITreasurySchedulerService iTreasurySchedulerServiceColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(retrofit);
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iTreasurySchedulerServiceColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 39;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
