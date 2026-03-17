package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.BiometryEnvironment;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.AntifraudLogger;
import br.com.xpinc.finance.logger.FinanceUILogger;
import br.com.xpinc.finance.logger.IFinanceUILogger;
import br.com.xpinc.finance.logger.model.BuildModelProvider;
import br.com.xpinc.finance.logger.model.IBuildModelProvider;
import br.com.xpinc.finance.logger.model.ITimestampProvider;
import br.com.xpinc.finance.logger.model.TimestampProvider;
import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommand;
import br.com.xpinc.financecomponenents.biometric.FinanceAntifraudCommandImpl;
import br.com.xpinc.financecomponenents.biometric.model.AntiFraudEventType;
import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0007\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\rH'¢\u0006\u0004\b\u0007\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0010H'¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u000b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0014H'¢\u0006\u0004\b\u000b\u0010\u0016"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/DigitalAccountBiometricModule;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommandImpl;", "p0", "Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommandImpl;)Lbr/com/xpinc/financecomponenents/biometric/FinanceAntifraudCommand;", "Lbr/com/xpinc/finance/logger/FinanceUILogger;", "Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/logger/FinanceUILogger;)Lbr/com/xpinc/finance/logger/IFinanceUILogger;", "Lbr/com/xpinc/financecomponenents/biometric/modules/FacialBiometricAnalytics;", "Lbr/com/xpinc/financecomponenents/biometric/modules/IFacialBiometricAnalytics;", "(Lbr/com/xpinc/financecomponenents/biometric/modules/FacialBiometricAnalytics;)Lbr/com/xpinc/financecomponenents/biometric/modules/IFacialBiometricAnalytics;", "Lbr/com/xpinc/finance/logger/model/BuildModelProvider;", "Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;", "ColorUtils", "(Lbr/com/xpinc/finance/logger/model/BuildModelProvider;)Lbr/com/xpinc/finance/logger/model/IBuildModelProvider;", "Lbr/com/xpinc/finance/logger/model/TimestampProvider;", "Lbr/com/xpinc/finance/logger/model/ITimestampProvider;", "(Lbr/com/xpinc/finance/logger/model/TimestampProvider;)Lbr/com/xpinc/finance/logger/model/ITimestampProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class DigitalAccountBiometricModule {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IBuildModelProvider ColorUtils(BuildModelProvider p0);

    @Binds
    public abstract FinanceAntifraudCommand FlutterError(FinanceAntifraudCommandImpl p0);

    @Binds
    public abstract IFacialBiometricAnalytics FlutterError(FacialBiometricAnalytics p0);

    @Binds
    public abstract IFinanceUILogger IsEnabledMessageCompanion(FinanceUILogger p0);

    @Binds
    public abstract ITimestampProvider IsEnabledMessageCompanion(TimestampProvider p0);

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJ_\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0007¢\u0006\u0004\b\u0007\u0010\u001e"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/modules/DigitalAccountBiometricModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "", "ColorUtils", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "ColorUtilsCompanion", "(Ljava/lang/String;)Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p2", "p3", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p4", "p5", "Lbr/com/xpinc/financecomponenents/biometric/modules/IFacialBiometricAnalytics;", "p6", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p7", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p8", "Lokhttp3/Interceptor;", "p9", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/financecomponenents/otp/OtpProvider;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Ljava/lang/String;Lbr/com/xpinc/financecomponenents/biometric/modules/IFacialBiometricAnalytics;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lokhttp3/Interceptor;)Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String ColorUtils(SelectedEnvironment p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 5;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i4 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion().ToggleMessage().ordinal()];
            String str = "Mock";
            if (i4 != 1) {
                if (i4 == 2) {
                    str = "4d43cdacc5b7af7c0a6686827a35286da265ad8d2fe0b7fe2b43162147962e2f";
                } else if (i4 == 3) {
                    str = "b201b4b565b7071d1927acedc985414214f8e31efd8c5ae91ad7eea17d1bceb0";
                } else if (i4 == 4) {
                    int i5 = IsEnabledMessageCompanion + 29;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    str = "24b35ca6424b79362846db8e5e0a6705d8d993a0780b3f3a5746ed8df8772030";
                }
            }
            int i7 = IsEnabledMessageCompanion + 123;
            FlutterError = i7 % 128;
            if (i7 % 2 != 0) {
                return str;
            }
            throw null;
        }

        @Provides
        @JvmStatic
        public final FacialBiometricConfig ColorUtilsCompanion(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricConfig facialBiometricConfig = new FacialBiometricConfig(p0, null, 2, null);
            int i2 = IsEnabledMessageCompanion + 79;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 94 / 0;
            }
            return facialBiometricConfig;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r5
          0x003c: PHI (r5v5 int) = (r5v4 int), (r5v16 int) binds: [B:8:0x003a, B:5:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 63
                int r2 = r1 % 128
                br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.FlutterError = r2
                int r1 = r1 % r0
                r2 = 1
                java.lang.String r3 = ""
                if (r1 != 0) goto L27
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
                int[] r1 = br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 == r2) goto L51
                goto L3c
            L27:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
                int[] r1 = br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 == r2) goto L51
            L3c:
                r1 = 4
                if (r5 == r1) goto L4e
                r1 = 5
                if (r5 == r1) goto L51
                int r5 = br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.IsEnabledMessageCompanion
                int r5 = r5 + 117
                int r1 = r5 % 128
                br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.FlutterError = r1
                int r5 = r5 % r0
                java.lang.String r5 = "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/"
                goto L53
            L4e:
                java.lang.String r5 = "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/"
                goto L53
            L51:
                java.lang.String r5 = "http://10.0.2.2:8080/"
            L53:
                int r1 = br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.FlutterError
                int r1 = r1 + 17
                int r2 = r1 % 128
                br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule.Companion.IsEnabledMessageCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):java.lang.String");
        }

        @Provides
        @JvmStatic
        public final AntifraudSDK ColorUtils(SelectedEnvironment p0, BearerProviderSession p1, OtpProvider p2, String p3, UserSessionManager p4, String p5, final IFacialBiometricAnalytics p6, RemoteConfig p7, Analytics p8, Interceptor p9) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            Intrinsics.checkNotNullParameter(p3, "");
            Intrinsics.checkNotNullParameter(p4, "");
            Intrinsics.checkNotNullParameter(p5, "");
            Intrinsics.checkNotNullParameter(p6, "");
            Intrinsics.checkNotNullParameter(p7, "");
            Intrinsics.checkNotNullParameter(p8, "");
            Intrinsics.checkNotNullParameter(p9, "");
            Environments environmentsIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            AntifraudSDK.Builder builder = new AntifraudSDK.Builder(null, null, null, 7, null);
            AntifraudEnvironment antifraudEnvironment = new AntifraudEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), p3, p5, environmentsIsEnabledMessageCompanion.Messages_gKt(), p1, CollectionsKt.listOf(p9), new DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$1(p2), p7, null, null, 768, null);
            String strIsEnabledMessage = environmentsIsEnabledMessageCompanion.IsEnabledMessage();
            StringBuilder sb = new StringBuilder();
            sb.append(strIsEnabledMessage);
            sb.append("/facialbiometrics/");
            AntifraudSDK antifraudSDKIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(new AntifraudConfig(antifraudEnvironment, new BiometryEnvironment(sb.toString(), p5, environmentsIsEnabledMessageCompanion.Messages_gKt(), null, null, new DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$2(p2), p4.ColorUtilsCompanion(), CollectionsKt.listOf(p9), null, p8, null, null, 3352, null))).IsEnabledMessage(new AntifraudLogger() { // from class: br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule$Companion$providesAntiFraudSDK$3
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // br.com.xpinc.antifraud.common.log.AntifraudLogger
                public final void logEvent(AntifraudEvent p02) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 17;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    Intrinsics.checkNotNullParameter(p02, "");
                    p6.FlutterError(p02.IsEnabledMessageCompanion().name(), p02.ColorUtilsCompanion(), AntiFraudEventType.LoggingEvent);
                    int i5 = IsEnabledMessage + 65;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 != 0) {
                        int i6 = 1 / 0;
                    }
                }
            }).IsEnabledMessageCompanion();
            int i2 = IsEnabledMessageCompanion + 65;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return antifraudSDKIsEnabledMessageCompanion;
            }
            throw null;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            static {
                int[] iArr = new int[EnvironmentType.values().length];
                try {
                    iArr[EnvironmentType.FlutterError.ordinal()] = 1;
                } catch (Exception e) {
                    throw e;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 2;
                    int i = FlutterError + 91;
                    ColorUtilsCompanion = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnvironmentType.IsEnabledMessageCompanion.ordinal()] = 5;
                    int i4 = FlutterError + 103;
                    ColorUtilsCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 2 / 5;
                    } else {
                        int i6 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused5) {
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
    public static final AntifraudSDK ColorUtilsCompanion(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpProvider otpProvider, String str, UserSessionManager userSessionManager, String str2, IFacialBiometricAnalytics iFacialBiometricAnalytics, RemoteConfig remoteConfig, Analytics analytics, Interceptor interceptor) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return INSTANCE.ColorUtils(selectedEnvironment, bearerProviderSession, otpProvider, str, userSessionManager, str2, iFacialBiometricAnalytics, remoteConfig, analytics, interceptor);
        }
        INSTANCE.ColorUtils(selectedEnvironment, bearerProviderSession, otpProvider, str, userSessionManager, str2, iFacialBiometricAnalytics, remoteConfig, analytics, interceptor);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(selectedEnvironment);
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final String ColorUtils(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = INSTANCE.ColorUtils(selectedEnvironment);
        if (i3 != 0) {
            int i4 = 43 / 0;
        }
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    public static final FacialBiometricConfig ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(str);
        int i4 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigColorUtilsCompanion;
    }

    static {
        int i = ColorUtils + 55;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
