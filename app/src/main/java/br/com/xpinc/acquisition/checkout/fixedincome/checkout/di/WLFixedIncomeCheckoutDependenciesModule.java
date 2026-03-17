package br.com.xpinc.acquisition.checkout.fixedincome.checkout.di;

import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.FixedIncomeCheckoutService;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.data.IFixedIncomeCheckoutRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.FixedIncomeCheckoutInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.checkout.domain.IFixedIncomeCheckoutInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/di/WLFixedIncomeCheckoutDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/IFixedIncomeCheckoutRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutRepository;)Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/IFixedIncomeCheckoutRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeCheckoutInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/FixedIncomeCheckoutInteractor;)Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/domain/IFixedIncomeCheckoutInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLFixedIncomeCheckoutDependenciesModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IFixedIncomeCheckoutRepository ColorUtilsCompanion(FixedIncomeCheckoutRepository p0);

    @Binds
    public abstract IFixedIncomeCheckoutInteractor IsEnabledMessageCompanion(FixedIncomeCheckoutInteractor p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/di/WLFixedIncomeCheckoutDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/checkout/fixedincome/checkout/data/FixedIncomeCheckoutService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FixedIncomeCheckoutService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(FixedIncomeCheckoutService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            FixedIncomeCheckoutService fixedIncomeCheckoutService = (FixedIncomeCheckoutService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 39;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return fixedIncomeCheckoutService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final FixedIncomeCheckoutService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FixedIncomeCheckoutService fixedIncomeCheckoutServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = ColorUtilsCompanion + 85;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return fixedIncomeCheckoutServiceFlutterError;
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
