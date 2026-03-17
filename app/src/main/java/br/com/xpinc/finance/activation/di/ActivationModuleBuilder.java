package br.com.xpinc.finance.activation.di;

import br.com.xpinc.finance.activation.service.ActivationRequestHandler;
import br.com.xpinc.finance.activation.service.IActivationRequestHandler;
import br.com.xpinc.finance.activation.service.api.IActivationAccountService;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/di/ActivationModuleBuilder;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class ActivationModuleBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/finance/activation/di/ActivationModuleBuilder$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p1", "Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;", "ColorUtils", "(Lretrofit2/Retrofit;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)Lbr/com/xpinc/finance/activation/service/IActivationRequestHandler;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final IActivationRequestHandler ColorUtils(Retrofit p0, UserSessionManager p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(IActivationAccountService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            ActivationRequestHandler activationRequestHandler = new ActivationRequestHandler((IActivationAccountService) objIsEnabledMessage, p1);
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return activationRequestHandler;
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
    public static final IActivationRequestHandler IsEnabledMessageCompanion(Retrofit retrofit, UserSessionManager userSessionManager) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IActivationRequestHandler iActivationRequestHandlerColorUtils = INSTANCE.ColorUtils(retrofit, userSessionManager);
        int i4 = FlutterError + 69;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iActivationRequestHandlerColorUtils;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 53;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }
}
