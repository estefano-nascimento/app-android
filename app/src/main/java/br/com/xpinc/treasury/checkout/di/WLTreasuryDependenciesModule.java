package br.com.xpinc.treasury.checkout.di;

import br.com.xpinc.treasury.checkout.data.ITreasuryCheckoutRepository;
import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutRepository;
import br.com.xpinc.treasury.checkout.data.TreasuryCheckoutService;
import br.com.xpinc.treasury.checkout.domain.ITreasuryCheckoutInteractor;
import br.com.xpinc.treasury.checkout.domain.TreasuryCheckoutInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/treasury/checkout/di/WLTreasuryDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutRepository;", "p0", "Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;", "FlutterError", "(Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutRepository;)Lbr/com/xpinc/treasury/checkout/data/ITreasuryCheckoutRepository;", "Lbr/com/xpinc/treasury/checkout/domain/TreasuryCheckoutInteractor;", "Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/treasury/checkout/domain/TreasuryCheckoutInteractor;)Lbr/com/xpinc/treasury/checkout/domain/ITreasuryCheckoutInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class WLTreasuryDependenciesModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract ITreasuryCheckoutRepository FlutterError(TreasuryCheckoutRepository p0);

    @Binds
    public abstract ITreasuryCheckoutInteractor IsEnabledMessageCompanion(TreasuryCheckoutInteractor p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/treasury/checkout/di/WLTreasuryDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/treasury/checkout/data/TreasuryCheckoutService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final TreasuryCheckoutService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(TreasuryCheckoutService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            TreasuryCheckoutService treasuryCheckoutService = (TreasuryCheckoutService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 43;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return treasuryCheckoutService;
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
    public static final TreasuryCheckoutService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        TreasuryCheckoutService treasuryCheckoutServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i4 = IsEnabledMessage + 51;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return treasuryCheckoutServiceColorUtils;
    }

    static {
        int i = ColorUtilsCompanion + 121;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
