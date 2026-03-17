package br.com.xpinc.login.tokenlegacy.registration.dinamo.di;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.data.DinamoRegistrationRepositoryImpl;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractor;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationInteractorImpl;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.DinamoRegistrationRepository;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/di/DinamoRegistrationModule;", "", "<init>", "()V", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/DinamoRegistrationRepositoryImpl;", "p0", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "ColorUtils", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/data/DinamoRegistrationRepositoryImpl;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationRepository;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractorImpl;", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "FlutterError", "(Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractorImpl;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/DinamoRegistrationInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DinamoRegistrationModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract DinamoRegistrationRepository ColorUtils(DinamoRegistrationRepositoryImpl p0);

    @Binds
    public abstract DinamoRegistrationInteractor FlutterError(DinamoRegistrationInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/di/DinamoRegistrationModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/login/tokenlegacy/registration/dinamo/domain/service/DinamoRegistrationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final DinamoRegistrationService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(DinamoRegistrationService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            DinamoRegistrationService dinamoRegistrationService = (DinamoRegistrationService) objIsEnabledMessage;
            int i4 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return dinamoRegistrationService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final DinamoRegistrationService IsEnabledMessage(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils(retrofit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        DinamoRegistrationService dinamoRegistrationServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i3 = IsEnabledMessage + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return dinamoRegistrationServiceColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
