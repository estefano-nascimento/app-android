package br.com.xpinc.acquisition.checkout.fixedincome.confirmation.di;

import androidx.view.ViewModel;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.FixedIncomeConfirmationService;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.data.IFixedIncomeConfirmationRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.FixedIncomeConfirmationInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.domain.IFixedIncomeBuyConfirmationInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.confirmation.presentation.FixedIncomeConfirmationViewModel;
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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/di/WLFixedIncomeBuyConfirmationDependencies;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/presentation/FixedIncomeConfirmationViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeConfirmationInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/FixedIncomeConfirmationInteractor;)Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/domain/IFixedIncomeBuyConfirmationInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;", "FlutterError", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationRepository;)Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/IFixedIncomeConfirmationRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLFixedIncomeBuyConfirmationDependencies {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IFixedIncomeConfirmationRepository FlutterError(FixedIncomeConfirmationRepository p0);

    @Binds
    public abstract IFixedIncomeBuyConfirmationInteractor IsEnabledMessage(FixedIncomeConfirmationInteractor p0);

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel IsEnabledMessageCompanion(FixedIncomeConfirmationViewModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/di/WLFixedIncomeBuyConfirmationDependencies$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/checkout/fixedincome/confirmation/data/FixedIncomeConfirmationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FixedIncomeConfirmationService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(FixedIncomeConfirmationService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (FixedIncomeConfirmationService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(FixedIncomeConfirmationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            int i3 = 59 / 0;
            return (FixedIncomeConfirmationService) objIsEnabledMessage2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FixedIncomeConfirmationService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeConfirmationService fixedIncomeConfirmationServiceFlutterError = INSTANCE.FlutterError(retrofit);
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return fixedIncomeConfirmationServiceFlutterError;
    }

    static {
        int i = ColorUtilsCompanion + 23;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
