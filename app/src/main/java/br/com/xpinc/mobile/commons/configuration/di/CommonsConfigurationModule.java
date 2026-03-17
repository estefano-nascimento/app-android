package br.com.xpinc.mobile.commons.configuration.di;

import br.com.xpinc.mobile.commons.configuration.data.ConfigRepository;
import br.com.xpinc.mobile.commons.configuration.data.ConfigurationRepositoryImpl;
import br.com.xpinc.mobile.commons.configuration.data.service.ConfigurationService;
import br.com.xpinc.mobile.commons.configuration.domain.ConfigurationInteractor;
import br.com.xpinc.mobile.commons.configuration.domain.ConfigurationInteractorImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/di/CommonsConfigurationModule;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/configuration/data/ConfigurationRepositoryImpl;", "p0", "Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/configuration/data/ConfigurationRepositoryImpl;)Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;", "Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractorImpl;", "Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractor;", "FlutterError", "(Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractorImpl;)Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsConfigurationModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ConfigRepository ColorUtilsCompanion(ConfigurationRepositoryImpl p0);

    @Binds
    public abstract ConfigurationInteractor FlutterError(ConfigurationInteractorImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/di/CommonsConfigurationModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;", "IsEnabledMessage", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/mobile/commons/configuration/data/service/ConfigurationService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ConfigurationService IsEnabledMessage(Retrofit p0) {
            ConfigurationService configurationService;
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 117;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ConfigurationService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                configurationService = (ConfigurationService) objIsEnabledMessage;
                int i3 = 21 / 0;
            } else {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage2 = p0.IsEnabledMessage(ConfigurationService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
                configurationService = (ConfigurationService) objIsEnabledMessage2;
            }
            int i4 = IsEnabledMessageCompanion + 51;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return configurationService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ConfigurationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConfigurationService configurationServiceIsEnabledMessage = INSTANCE.IsEnabledMessage(retrofit);
        int i4 = ColorUtils + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return configurationServiceIsEnabledMessage;
    }

    static {
        int i = IsEnabledMessageCompanion + 11;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 53 / 0;
        }
    }
}
