package br.com.xpinc.finance.digitalaccount.biometry.presentation.di;

import androidx.view.ViewModel;
import br.com.xpinc.finance.digitalaccount.biometry.data.BiometryRegistrationIncentiveRepository;
import br.com.xpinc.finance.digitalaccount.biometry.data.IBiometryRegistrationIncentiveRepository;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationIncentiveInteractor;
import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationIncentiveLogFactory;
import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor;
import br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveLogFactory;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveUIModel;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.IBiometryRegistrationIncentiveUIModel;
import br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationRequestHandler;
import br.com.xpinc.finance.digitalaccount.biometry.service.BiometryRegistrationService;
import br.com.xpinc.finance.digitalaccount.biometry.service.IBiometryRegistrationRequestHandler;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000b\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u0011H'¢\u0006\u0004\b\u000b\u0010\u0013J\u0017\u0010\u000f\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u000f\u0010\u0016"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/di/BiometryRegistrationIncentiveModule;", "", "<init>", "()V", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;", "p0", "Landroidx/lifecycle/ViewModel;", "ColorUtils", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveViewModel;)Landroidx/lifecycle/ViewModel;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveUIModel;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;", "FlutterError", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/BiometryRegistrationIncentiveUIModel;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/IBiometryRegistrationIncentiveUIModel;", "Lbr/com/xpinc/finance/digitalaccount/biometry/data/BiometryRegistrationIncentiveRepository;", "Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/digitalaccount/biometry/data/BiometryRegistrationIncentiveRepository;)Lbr/com/xpinc/finance/digitalaccount/biometry/data/IBiometryRegistrationIncentiveRepository;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveInteractor;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;", "(Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveInteractor;)Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveInteractor;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveLogFactory;", "Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;", "(Lbr/com/xpinc/finance/digitalaccount/biometry/domain/BiometryRegistrationIncentiveLogFactory;)Lbr/com/xpinc/finance/digitalaccount/biometry/domain/IBiometryRegistrationIncentiveLogFactory;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class BiometryRegistrationIncentiveModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @ViewModelKey
    @Binds
    @IntoMap
    public abstract ViewModel ColorUtils(BiometryRegistrationIncentiveViewModel p0);

    @Binds
    public abstract IBiometryRegistrationIncentiveRepository ColorUtilsCompanion(BiometryRegistrationIncentiveRepository p0);

    @Binds
    public abstract IBiometryRegistrationIncentiveLogFactory ColorUtilsCompanion(BiometryRegistrationIncentiveLogFactory p0);

    @Binds
    public abstract IBiometryRegistrationIncentiveInteractor FlutterError(BiometryRegistrationIncentiveInteractor p0);

    @Binds
    public abstract IBiometryRegistrationIncentiveUIModel FlutterError(BiometryRegistrationIncentiveUIModel p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/di/BiometryRegistrationIncentiveModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;", "IsEnabledMessageCompanion", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/finance/digitalaccount/biometry/service/IBiometryRegistrationRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IBiometryRegistrationRequestHandler IsEnabledMessageCompanion(Retrofit p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(BiometryRegistrationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            BiometryRegistrationRequestHandler biometryRegistrationRequestHandler = new BiometryRegistrationRequestHandler((BiometryRegistrationService) objIsEnabledMessage);
            int i2 = ColorUtilsCompanion + 89;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return biometryRegistrationRequestHandler;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final IBiometryRegistrationRequestHandler ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IBiometryRegistrationRequestHandler iBiometryRegistrationRequestHandlerIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(retrofit);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iBiometryRegistrationRequestHandlerIsEnabledMessageCompanion;
        }
        throw null;
    }

    static {
        int i = FlutterError + 93;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
