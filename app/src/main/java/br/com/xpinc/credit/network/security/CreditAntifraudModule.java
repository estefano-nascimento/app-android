package br.com.xpinc.credit.network.security;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.BiometryEnvironment;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.di.ActivityScope;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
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

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/credit/network/security/CreditAntifraudModule;", "", "<init>", "()V", "Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCaseImpl;", "p0", "Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCase;", "ColorUtils", "(Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCaseImpl;)Lbr/com/xpinc/credit/network/security/CreditAntifraudUseCase;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CreditAntifraudModule {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    @ActivityScope
    public abstract CreditAntifraudUseCase ColorUtils(CreditAntifraudUseCaseImpl p0);

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\bJW\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/credit/network/security/CreditAntifraudModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;", "Lbr/com/xpinc/credit/network/security/FacialBiometricConfig;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/credit/network/security/FacialBiometricConfig;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "p4", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p5", "p6", "Lokhttp3/Interceptor;", "p7", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p8", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "IsEnabledMessage", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Ljava/lang/String;Lokhttp3/Interceptor;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final String IsEnabledMessageCompanion(SelectedEnvironment p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            int i2 = WhenMappings.$EnumSwitchMapping$0[p0.IsEnabledMessageCompanion().ToggleMessage().ordinal()];
            if (i2 == 1) {
                return "Mock";
            }
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 5;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            if (i4 % 2 == 0 ? i2 == 2 : i2 == 5) {
                int i6 = i3 + 65;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                return "4d43cdacc5b7af7c0a6686827a35286da265ad8d2fe0b7fe2b43162147962e2f";
            }
            if (i2 != 3) {
                return i2 != 4 ? "Mock" : "24b35ca6424b79362846db8e5e0a6705d8d993a0780b3f3a5746ed8df8772030";
            }
            int i8 = i5 + 89;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 4 % 4;
            }
            return "b201b4b565b7071d1927acedc985414214f8e31efd8c5ae91ad7eea17d1bceb0";
        }

        @Provides
        @JvmStatic
        public final FacialBiometricConfig FlutterError(String p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            FacialBiometricConfig facialBiometricConfig = new FacialBiometricConfig(p0, null, 2, null);
            int i2 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 44 / 0;
            }
            return facialBiometricConfig;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
        
            return "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/";
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        
            return "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/";
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0024, code lost:
        
            if (br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0[r5.IsEnabledMessageCompanion().ToggleMessage().ordinal()] == 4) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
        
            if (br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0[r5.IsEnabledMessageCompanion().ToggleMessage().ordinal()] == 4) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
        
            r5 = br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.IsEnabledMessageCompanion + 35;
            br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.ColorUtilsCompanion = r5 % 128;
            r5 = r5 % 2;
         */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String ColorUtils(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r5) {
            /*
                r4 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.ColorUtilsCompanion
                int r1 = r1 + 25
                int r2 = r1 % 128
                br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                r2 = 4
                java.lang.String r3 = ""
                if (r1 != 0) goto L27
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
                int[] r1 = br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 != r2) goto L48
                goto L3c
            L27:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
                br.com.xpinc.mobile.commons.environment.Environments r5 = r5.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r5 = r5.ToggleMessage()
                int[] r1 = br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r5 = r5.ordinal()
                r5 = r1[r5]
                if (r5 != r2) goto L48
            L3c:
                int r5 = br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.IsEnabledMessageCompanion
                int r5 = r5 + 35
                int r1 = r5 % 128
                br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.ColorUtilsCompanion = r1
                int r5 = r5 % r0
                java.lang.String r5 = "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/"
                goto L4a
            L48:
                java.lang.String r5 = "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/"
            L4a:
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.credit.network.security.CreditAntifraudModule.Companion.ColorUtils(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):java.lang.String");
        }

        @Provides
        @JvmStatic
        public final AntifraudSDK IsEnabledMessage(SelectedEnvironment p0, BearerProviderSession p1, OtpGenerator p2, CustomerCache p3, String p4, UserSessionManager p5, String p6, Interceptor p7, Analytics p8) {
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
            Environments environmentsIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            AntifraudSDK.Builder builder = new AntifraudSDK.Builder(null, null, null, 7, null);
            AntifraudEnvironment antifraudEnvironment = new AntifraudEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), p4, p6, environmentsIsEnabledMessageCompanion.Messages_gKt(), p1, CollectionsKt.listOf(p7), new CreditAntifraudModule$Companion$providesAntiFraudSDK$1(p2, p3), null, null, null, 896, null);
            String strIsEnabledMessage = environmentsIsEnabledMessageCompanion.IsEnabledMessage();
            StringBuilder sb = new StringBuilder();
            sb.append(strIsEnabledMessage);
            sb.append("/facialbiometrics/");
            AntifraudSDK antifraudSDKIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(new AntifraudConfig(antifraudEnvironment, new BiometryEnvironment(sb.toString(), p6, p0.IsEnabledMessageCompanion().Messages_gKt(), null, null, new CreditAntifraudModule$Companion$providesAntiFraudSDK$2(p2, p3), p5.ColorUtilsCompanion(), CollectionsKt.listOf(p7), null, p8, null, null, 3352, null))).IsEnabledMessageCompanion();
            int i2 = ColorUtilsCompanion + 21;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 4 / 0;
            }
            return antifraudSDKIsEnabledMessageCompanion;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            static {
                int[] iArr = new int[EnvironmentType.values().length];
                try {
                    iArr[EnvironmentType.FlutterError.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnvironmentType.IsEnabledMessage.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnvironmentType.ColorUtilsCompanion.ordinal()] = 3;
                    int i = IsEnabledMessageCompanion + 43;
                    ColorUtils = i % 128;
                    if (i % 2 == 0) {
                        int i2 = 2 % 2;
                    }
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
                int i3 = ColorUtils + 11;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final AntifraudSDK ColorUtilsCompanion(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        AntifraudSDK antifraudSDKIsEnabledMessage = INSTANCE.IsEnabledMessage(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics);
        int i4 = IsEnabledMessage + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return antifraudSDKIsEnabledMessage;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessageCompanion(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils(selectedEnvironment);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strColorUtils = INSTANCE.ColorUtils(selectedEnvironment);
        int i3 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = INSTANCE.IsEnabledMessageCompanion(selectedEnvironment);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    @Provides
    @JvmStatic
    public static final FacialBiometricConfig FlutterError(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigFlutterError = INSTANCE.FlutterError(str);
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricConfigFlutterError;
        }
        throw null;
    }

    static {
        int i = ColorUtils + 99;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
