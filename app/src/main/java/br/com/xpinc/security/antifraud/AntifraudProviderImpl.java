package br.com.xpinc.security.antifraud;

import br.com.xpinc.antifraud.AntifraudConfig;
import br.com.xpinc.antifraud.AntifraudEnvironment;
import br.com.xpinc.antifraud.AntifraudSDK;
import br.com.xpinc.antifraud.common.log.AntifraudEvent;
import br.com.xpinc.antifraud.common.log.AntifraudLogger;
import br.com.xpinc.login.tokenlegacy.visualization.domain.OtpGenerator;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.platform.PlatformProvider;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 72\u00020\u0001:\u00017BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\u001f\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010\"J\u001f\u0010\u001c\u001a\u00020#2\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010$R\u0014\u0010'\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010(\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010%\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u001c\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010,R\u0014\u0010\u001f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00100\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010/R\u0014\u00101\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00103R\u0014\u0010*\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010-\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00106"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudProviderImpl;", "Lbr/com/xpinc/security/antifraud/AntifraudProvider;", "Lbr/com/xpinc/security/antifraud/AntifraudEnvironmentProvider;", "p0", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p1", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "p2", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p3", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p4", "Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;", "p5", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "p6", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p7", "Lokhttp3/Interceptor;", "p8", "Lbr/com/xpinc/platform/PlatformProvider;", "p9", "<init>", "(Lbr/com/xpinc/security/antifraud/AntifraudEnvironmentProvider;Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lokhttp3/Interceptor;Lbr/com/xpinc/platform/PlatformProvider;)V", "", "", "Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;", "Lbr/com/xpinc/antifraud/AntifraudSDK;", "FlutterError", "(ILjava/lang/String;Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;)Lbr/com/xpinc/antifraud/AntifraudSDK;", "Lbr/com/xpinc/antifraud/AntifraudConfig;", "IsEnabledMessageCompanion", "(ILjava/lang/String;Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;)Lbr/com/xpinc/antifraud/AntifraudConfig;", "Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "(Lbr/com/xpinc/security/antifraud/AntiFraudOtpLoadType;)Lbr/com/xpinc/antifraud/AntifraudEnvironment;", "Lbr/com/xpinc/antifraud/BiometryEnvironment;", "(ILjava/lang/String;)Lbr/com/xpinc/antifraud/BiometryEnvironment;", "ColorUtilsCompanion", "Lbr/com/xpinc/security/antifraud/AntifraudEnvironmentProvider;", "ColorUtils", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "WakelockPlusApi", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/OtpGenerator;", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "Lbr/com/xpinc/security/antifraud/FacialBiometricAnalytics;", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ToggleMessage", "Lokhttp3/Interceptor;", "Lbr/com/xpinc/platform/PlatformProvider;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AntifraudProviderImpl implements AntifraudProvider {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FacialBiometricAnalytics ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final AntifraudEnvironmentProvider ColorUtils;
    private final CustomerCache FlutterError;
    private final BearerProviderSession IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Analytics ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final UserSessionManager IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Interceptor WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final PlatformProvider Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final OtpGenerator ColorUtilsCompanion;
    private final RemoteConfig WakelockPlusApiCompanion;

    @Inject
    public AntifraudProviderImpl(AntifraudEnvironmentProvider antifraudEnvironmentProvider, BearerProviderSession bearerProviderSession, OtpGenerator otpGenerator, CustomerCache customerCache, UserSessionManager userSessionManager, FacialBiometricAnalytics facialBiometricAnalytics, RemoteConfig remoteConfig, Analytics analytics, Interceptor interceptor, PlatformProvider platformProvider) {
        Intrinsics.checkNotNullParameter(antifraudEnvironmentProvider, "");
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(otpGenerator, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        Intrinsics.checkNotNullParameter(facialBiometricAnalytics, "");
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(interceptor, "");
        Intrinsics.checkNotNullParameter(platformProvider, "");
        this.ColorUtils = antifraudEnvironmentProvider;
        this.IsEnabledMessage = bearerProviderSession;
        this.ColorUtilsCompanion = otpGenerator;
        this.FlutterError = customerCache;
        this.IsEnabledMessageCompanion = userSessionManager;
        this.ToggleMessageCompanion = facialBiometricAnalytics;
        this.WakelockPlusApiCompanion = remoteConfig;
        this.ToggleMessage = analytics;
        this.WakelockPlusApi = interceptor;
        this.Messages_gKt = platformProvider;
    }

    public static final /* synthetic */ OtpGenerator ColorUtils(AntifraudProviderImpl antifraudProviderImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        OtpGenerator otpGenerator = antifraudProviderImpl.ColorUtilsCompanion;
        if (i3 != 0) {
            int i4 = 23 / 0;
        }
        return otpGenerator;
    }

    public static final /* synthetic */ FacialBiometricAnalytics IsEnabledMessageCompanion(AntifraudProviderImpl antifraudProviderImpl) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricAnalytics facialBiometricAnalytics = antifraudProviderImpl.ToggleMessageCompanion;
        if (i3 == 0) {
            int i4 = 71 / 0;
        }
        return facialBiometricAnalytics;
    }

    @Override // br.com.xpinc.security.antifraud.AntifraudProvider
    public final AntifraudSDK FlutterError(int p0, String p1, AntiFraudOtpLoadType p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        AntifraudSDK antifraudSDKIsEnabledMessageCompanion = new AntifraudSDK.Builder(null, null, null, 7, null).IsEnabledMessageCompanion(IsEnabledMessageCompanion(22, p1, p2)).IsEnabledMessage(new AntifraudLogger() { // from class: br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideAntifraudSDK$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.antifraud.common.log.AntifraudLogger
            public final void logEvent(AntifraudEvent p02) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                AntifraudProviderImpl.IsEnabledMessageCompanion(this.ColorUtils).ColorUtilsCompanion(p02.IsEnabledMessageCompanion().name(), p02.ColorUtilsCompanion(), AntiFraudEventType.IsEnabledMessage);
                int i5 = IsEnabledMessageCompanion + 23;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        }).IsEnabledMessageCompanion();
        int i2 = ArtificialStackFrames + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return antifraudSDKIsEnabledMessageCompanion;
    }

    private final AntifraudConfig IsEnabledMessageCompanion(int p0, String p1, AntiFraudOtpLoadType p2) {
        int i = 2 % 2;
        AntifraudConfig antifraudConfig = new AntifraudConfig(IsEnabledMessageCompanion(p2), FlutterError(p0, p1));
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        return antifraudConfig;
    }

    private final AntifraudEnvironment IsEnabledMessageCompanion(AntiFraudOtpLoadType p0) {
        String account;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        String cpf = null;
        if (i2 % 2 == 0) {
            this.FlutterError.ColorUtils();
            cpf.hashCode();
            throw null;
        }
        Customer customerColorUtils = this.FlutterError.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = "";
        }
        Customer customerColorUtils2 = this.FlutterError.ColorUtils();
        if (customerColorUtils2 != null) {
            cpf = customerColorUtils2.getCpf();
            int i3 = ArtificialStackFrames + 65;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
        }
        AntifraudNetworkEnvironment antifraudNetworkEnvironmentIsEnabledMessage = this.ColorUtils.IsEnabledMessage();
        List listListOf = CollectionsKt.listOf(this.WakelockPlusApi);
        return new AntifraudEnvironment(antifraudNetworkEnvironmentIsEnabledMessage.IsEnabledMessage(), antifraudNetworkEnvironmentIsEnabledMessage.ColorUtilsCompanion(), antifraudNetworkEnvironmentIsEnabledMessage.IsEnabledMessageCompanion(), antifraudNetworkEnvironmentIsEnabledMessage.ColorUtils(), this.IsEnabledMessage, listListOf, new AntifraudProviderImpl$providesAntifraudEnvironment$1(p0, this, account), this.WakelockPlusApiCompanion, cpf == null ? account : cpf, this.Messages_gKt.getPartner());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final br.com.xpinc.antifraud.BiometryEnvironment FlutterError(int r22, java.lang.String r23) {
        /*
            r21 = this;
            r0 = r21
            r1 = 2
            int r2 = r1 % r1
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r0.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            r3 = 0
            java.lang.String r4 = ""
            if (r2 == 0) goto L26
            int r5 = br.com.xpinc.security.antifraud.AntifraudProviderImpl.ArtificialStackFrames
            int r5 = r5 + 15
            int r6 = r5 % 128
            br.com.xpinc.security.antifraud.AntifraudProviderImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
            int r5 = r5 % r1
            if (r5 == 0) goto L22
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L27
            goto L26
        L22:
            r2.getAccount()
            throw r3
        L26:
            r2 = r4
        L27:
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r5 = r0.FlutterError
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r5 = r5.ColorUtils()
            if (r5 == 0) goto L3c
            int r3 = br.com.xpinc.security.antifraud.AntifraudProviderImpl.ArtificialStackFrames
            int r3 = r3 + 115
            int r6 = r3 % 128
            br.com.xpinc.security.antifraud.AntifraudProviderImpl.WakelockPlusApiCompanionExternalSyntheticLambda0 = r6
            int r3 = r3 % r1
            java.lang.String r3 = r5.getCpf()
        L3c:
            br.com.xpinc.security.antifraud.AntifraudEnvironmentProvider r1 = r0.ColorUtils
            br.com.xpinc.security.antifraud.AntifraudNetworkEnvironment r1 = r1.IsEnabledMessage()
            okhttp3.Interceptor r5 = r0.WakelockPlusApi
            java.util.List r14 = kotlin.collections.CollectionsKt.listOf(r5)
            java.lang.String r5 = r1.IsEnabledMessage()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r5)
            java.lang.String r5 = "facialbiometrics/"
            r6.append(r5)
            java.lang.String r7 = r6.toString()
            java.lang.String r8 = r1.IsEnabledMessageCompanion()
            java.lang.String r9 = r1.ColorUtils()
            br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1 r1 = new br.com.xpinc.security.antifraud.AntifraudProviderImpl$provideBiometryEnvironment$1
            r1.<init>(r0, r2)
            br.com.xpinc.mobile.commons.session.id.data.UserSessionManager r5 = r0.IsEnabledMessageCompanion
            java.lang.String r13 = r5.ColorUtilsCompanion()
            if (r3 == 0) goto L75
            r17 = r3
            goto L77
        L75:
            r17 = r2
        L77:
            java.util.UUID r2 = java.util.UUID.randomUUID()
            java.lang.String r2 = r2.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            br.com.xpinc.mobile.commons.analytics.v4.Analytics r3 = r0.ToggleMessage
            r12 = r1
            br.com.xpinc.antifraud.OtpProvider r12 = (br.com.xpinc.antifraud.OtpProvider) r12
            br.com.xpinc.antifraud.BiometryEnvironment r1 = new br.com.xpinc.antifraud.BiometryEnvironment
            java.lang.String r11 = java.lang.String.valueOf(r22)
            r15 = 0
            r19 = 256(0x100, float:3.59E-43)
            r20 = 0
            r6 = r1
            r10 = r23
            r16 = r3
            r18 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.security.antifraud.AntifraudProviderImpl.FlutterError(int, java.lang.String):br.com.xpinc.antifraud.BiometryEnvironment");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/security/antifraud/AntifraudProviderImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanionExternalSyntheticLambda1 + 117;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
