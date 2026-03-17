package br.com.xpinc.mobile.commons.flutter.facade.antifraud.di;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.BiometryEnvironment;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.AntifraudLogger;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.Module;
import dagger.Provides;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b'\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntifraudModule;", "", "<init>", "()V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AntifraudModule {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ_\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/mobile/commons/flutter/facade/antifraud/di/AntifraudModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "selectedEnvironment", "", "provideOpenFinanceExperienceFacialEnvironmentApiKey", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;", "provideSSEBaseAnalysisURL", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "bearerProviderSession", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "otpGenerator", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "customerCache", "sseBaseURL", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "userSessionManager", "apikey", "Lokhttp3/Interceptor;", "plataformInterceptor", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "selectedFlavor", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "providesFlutterAntiFraudSDK", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Ljava/lang/String;Lokhttp3/Interceptor;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[PHI: r6
          0x003e: PHI (r6v5 int) = (r6v4 int), (r6v12 int) binds: [B:8:0x003c, B:5:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String provideOpenFinanceExperienceFacialEnvironmentApiKey(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.ColorUtils
                int r1 = r1 + 87
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 1
                java.lang.String r3 = "Mock"
                java.lang.String r4 = ""
                if (r1 == 0) goto L29
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
                br.com.xpinc.mobile.commons.environment.Environments r6 = r6.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r6 = r6.ToggleMessage()
                int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r1[r6]
                if (r6 == r2) goto L64
                goto L3e
            L29:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r4)
                br.com.xpinc.mobile.commons.environment.Environments r6 = r6.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r6 = r6.ToggleMessage()
                int[] r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r1[r6]
                if (r6 == r2) goto L64
            L3e:
                if (r6 == r0) goto L62
                int r1 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.ColorUtils
                int r2 = r1 + 71
                int r4 = r2 % 128
                br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion = r4
                int r2 = r2 % r0
                if (r2 == 0) goto L4e
                if (r6 == r0) goto L5f
                goto L51
            L4e:
                r2 = 3
                if (r6 == r2) goto L5f
            L51:
                int r1 = r1 + 21
                int r2 = r1 % 128
                br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r1 = 4
                if (r6 == r1) goto L5c
                goto L64
            L5c:
                java.lang.String r3 = "24b35ca6424b79362846db8e5e0a6705d8d993a0780b3f3a5746ed8df8772030"
                goto L64
            L5f:
                java.lang.String r3 = "b201b4b565b7071d1927acedc985414214f8e31efd8c5ae91ad7eea17d1bceb0"
                goto L64
            L62:
                java.lang.String r3 = "4d43cdacc5b7af7c0a6686827a35286da265ad8d2fe0b7fe2b43162147962e2f"
            L64:
                int r6 = br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion
                int r6 = r6 + 77
                int r1 = r6 % 128
                br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.ColorUtils = r1
                int r6 = r6 % r0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule.Companion.provideOpenFinanceExperienceFacialEnvironmentApiKey(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):java.lang.String");
        }

        @Provides
        @JvmStatic
        public final String provideSSEBaseAnalysisURL(SelectedEnvironment selectedEnvironment) {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(selectedEnvironment, "");
            if (WhenMappings.$EnumSwitchMapping$0[selectedEnvironment.IsEnabledMessageCompanion().ToggleMessage().ordinal()] == 4) {
                int i4 = ColorUtils + 11;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                int i6 = i4 % 2;
                str = "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/";
                int i7 = i5 + 77;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
            } else {
                str = "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/";
            }
            int i9 = IsEnabledMessageCompanion + 11;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                return str;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final AntifraudSDK providesFlutterAntiFraudSDK(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String sseBaseURL, UserSessionManager userSessionManager, String apikey, Interceptor plataformInterceptor, RemoteConfig remoteConfig, SelectedFlavor selectedFlavor) {
            String str;
            String account;
            int i = 2 % 2;
            String str2 = "";
            Intrinsics.checkNotNullParameter(selectedEnvironment, "");
            Intrinsics.checkNotNullParameter(bearerProviderSession, "");
            Intrinsics.checkNotNullParameter(otpGenerator, "");
            Intrinsics.checkNotNullParameter(customerCache, "");
            Intrinsics.checkNotNullParameter(sseBaseURL, "");
            Intrinsics.checkNotNullParameter(userSessionManager, "");
            Intrinsics.checkNotNullParameter(apikey, "");
            Intrinsics.checkNotNullParameter(plataformInterceptor, "");
            Intrinsics.checkNotNullParameter(remoteConfig, "");
            Intrinsics.checkNotNullParameter(selectedFlavor, "");
            Environments environmentsIsEnabledMessageCompanion = selectedEnvironment.IsEnabledMessageCompanion();
            Customer customerColorUtils = customerCache.ColorUtils();
            if (customerColorUtils != null && (account = customerColorUtils.getAccount()) != null) {
                str2 = account;
            }
            Customer customerColorUtils2 = customerCache.ColorUtils();
            String cpf = null;
            if (customerColorUtils2 != null) {
                int i2 = IsEnabledMessageCompanion + 49;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    customerColorUtils2.getCpf();
                    throw null;
                }
                cpf = customerColorUtils2.getCpf();
            }
            String str3 = cpf;
            String strColorUtils = selectedFlavor.IsEnabledMessage().ColorUtils();
            AntifraudSDK.Builder builder = new AntifraudSDK.Builder(null, null, null, 7, null);
            AntifraudEnvironment antifraudEnvironment = new AntifraudEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), sseBaseURL, apikey, environmentsIsEnabledMessageCompanion.Messages_gKt(), bearerProviderSession, CollectionsKt.listOf(plataformInterceptor), new AntifraudModule$Companion$providesFlutterAntiFraudSDK$1(otpGenerator, customerCache), remoteConfig, str3 == null ? str2 : str3, strColorUtils);
            String strIsEnabledMessage = environmentsIsEnabledMessageCompanion.IsEnabledMessage();
            StringBuilder sb = new StringBuilder();
            sb.append(strIsEnabledMessage);
            sb.append("facialbiometrics/");
            String string = sb.toString();
            String strMessages_gKt = environmentsIsEnabledMessageCompanion.Messages_gKt();
            List listListOf = CollectionsKt.listOf(plataformInterceptor);
            AntifraudModule$Companion$providesFlutterAntiFraudSDK$2 antifraudModule$Companion$providesFlutterAntiFraudSDK$2 = new AntifraudModule$Companion$providesFlutterAntiFraudSDK$2(otpGenerator, customerCache);
            String strColorUtilsCompanion = userSessionManager.ColorUtilsCompanion();
            if (str3 != null) {
                int i3 = IsEnabledMessageCompanion + 125;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                str = str3;
            } else {
                str = str2;
            }
            return builder.IsEnabledMessageCompanion(new AntifraudConfig(antifraudEnvironment, new BiometryEnvironment(string, apikey, strMessages_gKt, null, null, antifraudModule$Companion$providesFlutterAntiFraudSDK$2, strColorUtilsCompanion, listListOf, null, null, str, null, 2840, null))).IsEnabledMessage(new AntifraudLogger() { // from class: br.com.xpinc.mobile.commons.flutter.facade.antifraud.di.AntifraudModule$Companion$providesFlutterAntiFraudSDK$3
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // br.com.xpinc.antifraud.common.log.AntifraudLogger
                public final void logEvent(AntifraudEvent event) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 25;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(event, "");
                        event.IsEnabledMessageCompanion();
                        event.ColorUtilsCompanion();
                    } else {
                        Intrinsics.checkNotNullParameter(event, "");
                        event.IsEnabledMessageCompanion();
                        event.ColorUtilsCompanion();
                        throw null;
                    }
                }

                public final void analyticsEvent(AntifraudEvent event) {
                    int i5 = 2 % 2;
                    int i6 = FlutterError + 29;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(event, "");
                    event.IsEnabledMessageCompanion();
                    event.ColorUtilsCompanion();
                    int i8 = IsEnabledMessageCompanion + 113;
                    FlutterError = i8 % 128;
                    int i9 = i8 % 2;
                }
            }).IsEnabledMessageCompanion();
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            static {
                int[] iArr = new int[EnvironmentType.values().length];
                try {
                    iArr[EnvironmentType.FlutterError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 2;
                    int i = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 4;
                    int i3 = IsEnabledMessage + 119;
                    IsEnabledMessageCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    int i5 = 2 % 2;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final AntifraudSDK providesFlutterAntiFraudSDK(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, RemoteConfig remoteConfig, SelectedFlavor selectedFlavor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            INSTANCE.providesFlutterAntiFraudSDK(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, remoteConfig, selectedFlavor);
            throw null;
        }
        AntifraudSDK antifraudSDKProvidesFlutterAntiFraudSDK = INSTANCE.providesFlutterAntiFraudSDK(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, remoteConfig, selectedFlavor);
        int i3 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return antifraudSDKProvidesFlutterAntiFraudSDK;
        }
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String provideSSEBaseAnalysisURL(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strProvideSSEBaseAnalysisURL = INSTANCE.provideSSEBaseAnalysisURL(selectedEnvironment);
        int i4 = IsEnabledMessageCompanion + 27;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strProvideSSEBaseAnalysisURL;
    }

    @Provides
    @JvmStatic
    public static final String provideOpenFinanceExperienceFacialEnvironmentApiKey(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.provideOpenFinanceExperienceFacialEnvironmentApiKey(selectedEnvironment);
        }
        companion.provideOpenFinanceExperienceFacialEnvironmentApiKey(selectedEnvironment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 115;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
