package br.com.xpinc.treasury.confirmation.di;

import androidx.view.ViewModel;
import br.com.xpinc.mobile.commons.base.ViewModelKey;
import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationRepository;
import br.com.xpinc.treasury.confirmation.data.ITreasuryConfirmationService;
import br.com.xpinc.treasury.confirmation.data.TreasuryConfirmationRepository;
import br.com.xpinc.treasury.confirmation.domain.ITreasuryConfirmationInteractor;
import br.com.xpinc.treasury.confirmation.domain.TreasuryConfirmationInteractor;
import br.com.xpinc.treasury.confirmation.presentation.TreasuryConfirmationViewModel;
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
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u0007\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u0007\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\fH'¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/di/WLTreasuryConfirmationDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "FlutterError", "(Lbr/com/xpinc/treasury/confirmation/presentation/TreasuryConfirmationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/treasury/confirmation/domain/TreasuryConfirmationInteractor;", "Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;", "(Lbr/com/xpinc/treasury/confirmation/domain/TreasuryConfirmationInteractor;)Lbr/com/xpinc/treasury/confirmation/domain/ITreasuryConfirmationInteractor;", "Lbr/com/xpinc/treasury/confirmation/data/TreasuryConfirmationRepository;", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/treasury/confirmation/data/TreasuryConfirmationRepository;)Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLTreasuryConfirmationDependencies {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel FlutterError(TreasuryConfirmationViewModel p0);

    @Binds
    public abstract ITreasuryConfirmationInteractor FlutterError(TreasuryConfirmationInteractor p0);

    @Binds
    public abstract ITreasuryConfirmationRepository IsEnabledMessageCompanion(TreasuryConfirmationRepository p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/confirmation/di/WLTreasuryConfirmationDependencies$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/confirmation/data/ITreasuryConfirmationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ITreasuryConfirmationService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(ITreasuryConfirmationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ITreasuryConfirmationService iTreasuryConfirmationService = (ITreasuryConfirmationService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 79;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                return iTreasuryConfirmationService;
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
    public static final ITreasuryConfirmationService FlutterError(Retrofit retrofit) {
        ITreasuryConfirmationService iTreasuryConfirmationServiceFlutterError;
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            iTreasuryConfirmationServiceFlutterError = INSTANCE.FlutterError(retrofit);
            int i3 = 53 / 0;
        } else {
            iTreasuryConfirmationServiceFlutterError = INSTANCE.FlutterError(retrofit);
        }
        int i4 = IsEnabledMessage + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return iTreasuryConfirmationServiceFlutterError;
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
