package br.com.xpinc.stock.commons.antifraud.di;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.BiometryEnvironment;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.AntifraudLogger;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.environment.EnvironmentType;
import br.com.xpinc.mobile.commons.environment.Environments;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor;
import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractorImpl;
import dagger.Binds;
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
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/commons/antifraud/di/AntifraudModule;", "", "<init>", "()V", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractorImpl;", "p0", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractorImpl;)Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AntifraudModule {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract AntifraudInteractor ColorUtilsCompanion(AntifraudInteractorImpl p0);

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJW\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/stock/commons/antifraud/di/AntifraudModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "p4", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p5", "p6", "Lokhttp3/Interceptor;", "p7", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p8", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Ljava/lang/String;Lokhttp3/Interceptor;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;)Lbr/com/xpinc/antifraud/AntifraudSDK;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x003e A[PHI: r6
          0x003e: PHI (r6v5 int) = (r6v4 int), (r6v13 int) binds: [B:8:0x003c, B:5:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = "Mock"
                java.lang.String r3 = ""
                if (r1 == 0) goto L28
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                br.com.xpinc.mobile.commons.environment.Environments r6 = r6.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r6 = r6.ToggleMessage()
                int[] r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r1[r6]
                if (r6 == 0) goto L5f
                goto L3e
            L28:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                br.com.xpinc.mobile.commons.environment.Environments r6 = r6.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r6 = r6.ToggleMessage()
                int[] r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r6 = r6.ordinal()
                r6 = r1[r6]
                r1 = 1
                if (r6 == r1) goto L5f
            L3e:
                int r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion
                int r3 = r1 + 97
                int r4 = r3 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils = r4
                int r3 = r3 % r0
                if (r6 == r0) goto L5d
                r3 = 3
                if (r6 == r3) goto L5a
                int r1 = r1 + 69
                int r3 = r1 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils = r3
                int r1 = r1 % r0
                r1 = 4
                if (r6 == r1) goto L57
                goto L5f
            L57:
                java.lang.String r2 = "24b35ca6424b79362846db8e5e0a6705d8d993a0780b3f3a5746ed8df8772030"
                goto L5f
            L5a:
                java.lang.String r2 = "b201b4b565b7071d1927acedc985414214f8e31efd8c5ae91ad7eea17d1bceb0"
                goto L5f
            L5d:
                java.lang.String r2 = "4d43cdacc5b7af7c0a6686827a35286da265ad8d2fe0b7fe2b43162147962e2f"
            L5f:
                int r6 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion
                int r6 = r6 + 77
                int r1 = r6 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils = r1
                int r6 = r6 % r0
                if (r6 != 0) goto L6b
                return r2
            L6b:
                r6 = 0
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtilsCompanion(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):java.lang.String");
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0048, code lost:
        
            return "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/";
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
        
            return "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/";
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x0023, code lost:
        
            if (br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0[r4.IsEnabledMessageCompanion().ToggleMessage().ordinal()] == 2) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
        
            if (br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0[r4.IsEnabledMessageCompanion().ToggleMessage().ordinal()] == 4) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
        
            r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils + 41;
            br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion = r1 % 128;
            r1 = r1 % 2;
         */
        @dagger.Provides
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.String ColorUtils(br.com.xpinc.mobile.commons.environment.SelectedEnvironment r4) {
            /*
                r3 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion
                int r1 = r1 + 101
                int r2 = r1 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils = r2
                int r1 = r1 % r0
                java.lang.String r2 = ""
                if (r1 == 0) goto L26
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                br.com.xpinc.mobile.commons.environment.Environments r4 = r4.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r4 = r4.ToggleMessage()
                int[] r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r4 = r4.ordinal()
                r4 = r1[r4]
                if (r4 != r0) goto L48
                goto L3c
            L26:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
                br.com.xpinc.mobile.commons.environment.Environments r4 = r4.IsEnabledMessageCompanion()
                br.com.xpinc.mobile.commons.environment.EnvironmentType r4 = r4.ToggleMessage()
                int[] r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.WhenMappings.$EnumSwitchMapping$0
                int r4 = r4.ordinal()
                r4 = r1[r4]
                r1 = 4
                if (r4 != r1) goto L48
            L3c:
                java.lang.String r4 = "https://antifraud-orchestratormfa-sse-prd.xpi.com.br/"
                int r1 = br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils
                int r1 = r1 + 41
                int r2 = r1 % 128
                br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.IsEnabledMessageCompanion = r2
                int r1 = r1 % r0
                goto L4a
            L48:
                java.lang.String r4 = "https://antifraud-orchestratormfa-sse-hml.xpi.com.br/"
            L4a:
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule.Companion.ColorUtils(br.com.xpinc.mobile.commons.environment.SelectedEnvironment):java.lang.String");
        }

        @Provides
        @JvmStatic
        public final AntifraudSDK IsEnabledMessageCompanion(SelectedEnvironment p0, BearerProviderSession p1, OtpGenerator p2, CustomerCache p3, String p4, UserSessionManager p5, String p6, Interceptor p7, Analytics p8) {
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
            AntifraudEnvironment antifraudEnvironment = new AntifraudEnvironment(environmentsIsEnabledMessageCompanion.IsEnabledMessage(), p4, p6, environmentsIsEnabledMessageCompanion.Messages_gKt(), p1, CollectionsKt.listOf(p7), new AntifraudModule$Companion$providesAntiFraudSDK$1(p2, p3), null, null, null, 896, null);
            String strIsEnabledMessage = environmentsIsEnabledMessageCompanion.IsEnabledMessage();
            StringBuilder sb = new StringBuilder();
            sb.append(strIsEnabledMessage);
            sb.append("facialbiometrics/");
            String string = sb.toString();
            String strMessages_gKt = environmentsIsEnabledMessageCompanion.Messages_gKt();
            List listListOf = CollectionsKt.listOf(p7);
            AntifraudSDK antifraudSDKIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(new AntifraudConfig(antifraudEnvironment, new BiometryEnvironment(string, p6, strMessages_gKt, null, null, new AntifraudModule$Companion$providesAntiFraudSDK$2(p2, p3), p5.ColorUtilsCompanion(), listListOf, null, p8, null, null, 3352, null))).IsEnabledMessage(new AntifraudLogger() { // from class: br.com.xpinc.stock.commons.antifraud.di.AntifraudModule$Companion$providesAntiFraudSDK$3
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // br.com.xpinc.antifraud.common.log.AntifraudLogger
                public final void logEvent(AntifraudEvent p02) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 11;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 == 0) {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p02.IsEnabledMessageCompanion();
                        p02.ColorUtilsCompanion();
                    } else {
                        Intrinsics.checkNotNullParameter(p02, "");
                        p02.IsEnabledMessageCompanion();
                        p02.ColorUtilsCompanion();
                        int i4 = 74 / 0;
                    }
                }
            }).IsEnabledMessageCompanion();
            int i2 = IsEnabledMessageCompanion + 115;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 9 / 0;
            }
            return antifraudSDKIsEnabledMessageCompanion;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            private static int FlutterError = 0;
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
                    int i = IsEnabledMessageCompanion + 57;
                    FlutterError = i % 128;
                    int i2 = i % 2;
                    int i3 = 2 % 2;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnvironmentType.ColorUtils.ordinal()] = 4;
                    int i4 = FlutterError + 21;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        int i5 = 2 % 2;
                    }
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
    public static final AntifraudSDK FlutterError(SelectedEnvironment selectedEnvironment, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, String str, UserSessionManager userSessionManager, String str2, Interceptor interceptor, Analytics analytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return INSTANCE.IsEnabledMessageCompanion(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics);
        }
        INSTANCE.IsEnabledMessageCompanion(selectedEnvironment, bearerProviderSession, otpGenerator, customerCache, str, userSessionManager, str2, interceptor, analytics);
        throw null;
    }

    @Provides
    @JvmStatic
    public static final String FlutterError(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = INSTANCE.ColorUtils(selectedEnvironment);
        int i4 = IsEnabledMessageCompanion + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    @Provides
    @JvmStatic
    public static final String IsEnabledMessage(SelectedEnvironment selectedEnvironment) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtilsCompanion(selectedEnvironment);
            throw null;
        }
        String strColorUtilsCompanion = INSTANCE.ColorUtilsCompanion(selectedEnvironment);
        int i3 = FlutterError + 109;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return strColorUtilsCompanion;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 83;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            int i2 = 94 / 0;
        }
    }
}
