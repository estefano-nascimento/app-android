package br.com.xpinc.financecomponenents.biometric;

import br.com.xpinc.financecomponenents.otp.OtpProvider;
import br.com.xpinc.login.tokenlegacy.visualization.domain.model.CustomerOtp;
import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import br.com.xpinc.mobile.commons.session.auth.data.BearerProviderSession;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsConfig;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsEnvironment;
import br.com.xpinc.mobile.facialbiometrics.configuration.FacialBiometricsSDK;
import br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider;
import br.com.xpinc.mobile.facialbiometrics.configuration.models.OtpToken;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Lbr/com/xpinc/financecomponenents/biometric/FacialBiometrictSdkFactory;", "Lbr/com/xpinc/financecomponenents/biometric/IFacialBiometrictSdkFactory;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "p0", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "p1", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p2", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p3", "<init>", "(Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;Lbr/com/xpinc/financecomponenents/otp/OtpProvider;Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)V", "Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "ColorUtilsCompanion", "(Lbr/com/xpinc/financecomponenents/biometric/FacialBiometricConfig;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/FacialBiometricsSDK;", "Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;", "Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "FlutterError", "(Lbr/com/xpinc/login/tokenlegacy/visualization/domain/model/CustomerOtp;)Lbr/com/xpinc/mobile/facialbiometrics/configuration/models/OtpToken;", "Lbr/com/xpinc/mobile/commons/session/auth/data/BearerProviderSession;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/otp/OtpProvider;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacialBiometrictSdkFactory implements IFacialBiometrictSdkFactory {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UserSessionManager FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final BearerProviderSession IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OtpProvider IsEnabledMessage;

    @Inject
    public FacialBiometrictSdkFactory(BearerProviderSession bearerProviderSession, OtpProvider otpProvider, SelectedEnvironment selectedEnvironment, UserSessionManager userSessionManager) {
        Intrinsics.checkNotNullParameter(bearerProviderSession, "");
        Intrinsics.checkNotNullParameter(otpProvider, "");
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        this.IsEnabledMessageCompanion = bearerProviderSession;
        this.IsEnabledMessage = otpProvider;
        this.ColorUtilsCompanion = selectedEnvironment;
        this.FlutterError = userSessionManager;
    }

    public static final /* synthetic */ OtpProvider FlutterError(FacialBiometrictSdkFactory facialBiometrictSdkFactory) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 87;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        OtpProvider otpProvider = facialBiometrictSdkFactory.IsEnabledMessage;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 91;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return otpProvider;
    }

    public static final /* synthetic */ UserSessionManager IsEnabledMessage(FacialBiometrictSdkFactory facialBiometrictSdkFactory) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        UserSessionManager userSessionManager = facialBiometrictSdkFactory.FlutterError;
        if (i4 == 0) {
            int i5 = 77 / 0;
        }
        int i6 = i3 + 115;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return userSessionManager;
    }

    public static final /* synthetic */ OtpToken IsEnabledMessageCompanion(CustomerOtp customerOtp) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            FlutterError(customerOtp);
            throw null;
        }
        OtpToken otpTokenFlutterError = FlutterError(customerOtp);
        int i3 = ColorUtilsCompanion + 53;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return otpTokenFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.financecomponenents.biometric.IFacialBiometrictSdkFactory
    public final FacialBiometricsSDK ColorUtilsCompanion(FacialBiometricConfig p0) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FacialBiometricsSDK facialBiometricsSDK = FacialBiometricsSDK.FlutterError;
        String strIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessageCompanion().IsEnabledMessage();
        StringBuilder sb = new StringBuilder();
        sb.append(strIsEnabledMessage);
        sb.append("facialbiometrics/");
        String string = sb.toString();
        String strColorUtils = p0.ColorUtils();
        String strMessages_gKt = this.ColorUtilsCompanion.IsEnabledMessageCompanion().Messages_gKt();
        String strIsEnabledMessage2 = p0.IsEnabledMessage();
        if (strIsEnabledMessage2 == null) {
            int i2 = WakelockPlusApi;
            int i3 = i2 + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 51;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            str = "";
        } else {
            str = strIsEnabledMessage2;
        }
        return facialBiometricsSDK.ColorUtilsCompanion(new FacialBiometricsConfig(new FacialBiometricsEnvironment(string, strColorUtils, strMessages_gKt, str, new FingerPrintSessionProvider() { // from class: br.com.xpinc.financecomponenents.biometric.FacialBiometrictSdkFactory$create$2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.facialbiometrics.configuration.FingerPrintSessionProvider
            public final String ColorUtils() {
                int i6 = 2 % 2;
                int i7 = IsEnabledMessageCompanion + 3;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    FacialBiometrictSdkFactory.IsEnabledMessage(this.FlutterError).ColorUtilsCompanion();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                String strColorUtilsCompanion = FacialBiometrictSdkFactory.IsEnabledMessage(this.FlutterError).ColorUtilsCompanion();
                int i8 = ColorUtils + 89;
                IsEnabledMessageCompanion = i8 % 128;
                int i9 = i8 % 2;
                return strColorUtilsCompanion;
            }
        }, this.IsEnabledMessageCompanion, new FacialBiometrictSdkFactory$create$1(this), null, null, false, null, null, null, null, 16256, null)));
    }

    private static OtpToken FlutterError(CustomerOtp customerOtp) {
        int i = 2 % 2;
        OtpToken otpToken = new OtpToken(customerOtp.getExpirationTime(), customerOtp.getOtp());
        int i2 = ColorUtilsCompanion + 111;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return otpToken;
        }
        throw null;
    }
}
