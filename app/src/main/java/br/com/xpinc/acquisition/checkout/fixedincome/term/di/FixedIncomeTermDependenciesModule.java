package br.com.xpinc.acquisition.checkout.fixedincome.term.di;

import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.term.data.FixedIncomeTermService;
import br.com.xpinc.acquisition.checkout.fixedincome.term.data.IFixedIncomeTermRepository;
import br.com.xpinc.acquisition.checkout.fixedincome.term.domain.FixedIncomeTermInteractor;
import br.com.xpinc.acquisition.checkout.fixedincome.term.domain.IFixedIncomeTermInteractor;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/di/FixedIncomeTermDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/FixedIncomeTermRepository;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/IFixedIncomeTermRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/FixedIncomeTermRepository;)Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/IFixedIncomeTermRepository;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/FixedIncomeTermInteractor;", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;", "FlutterError", "(Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/FixedIncomeTermInteractor;)Lbr/com/xpinc/acquisition/checkout/fixedincome/term/domain/IFixedIncomeTermInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class FixedIncomeTermDependenciesModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IFixedIncomeTermRepository ColorUtilsCompanion(FixedIncomeTermRepository p0);

    @Binds
    public abstract IFixedIncomeTermInteractor FlutterError(FixedIncomeTermInteractor p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/checkout/fixedincome/term/di/FixedIncomeTermDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/FixedIncomeTermService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/checkout/fixedincome/term/data/FixedIncomeTermService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final FixedIncomeTermService FlutterError(Retrofit p0) {
            FixedIncomeTermService fixedIncomeTermService;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 61;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(FixedIncomeTermService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                fixedIncomeTermService = (FixedIncomeTermService) objIsEnabledMessage;
                int i3 = 62 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(FixedIncomeTermService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                fixedIncomeTermService = (FixedIncomeTermService) objIsEnabledMessage2;
            }
            int i4 = ColorUtils + 81;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return fixedIncomeTermService;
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
    public static final FixedIncomeTermService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.FlutterError(retrofit);
            throw null;
        }
        FixedIncomeTermService fixedIncomeTermServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i3 = ColorUtils + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fixedIncomeTermServiceFlutterError;
    }

    static {
        int i = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 35 / 0;
        }
    }
}
