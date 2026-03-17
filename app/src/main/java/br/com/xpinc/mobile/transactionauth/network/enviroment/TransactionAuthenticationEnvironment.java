package br.com.xpinc.mobile.transactionauth.network.enviroment;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\n\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\u000b\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/transactionauth/network/enviroment/TransactionAuthenticationEnvironment;", "", "<init>", "()V", "Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/transactionauth/network/enviroment/BiometricEnviroment;", "ColorUtils", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionAuthenticationEnvironment {
    private static int ColorUtilsCompanion = 0;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion = 1;
    public static final TransactionAuthenticationEnvironment INSTANCE = new TransactionAuthenticationEnvironment();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private static final BiometricEnviroment ColorUtils = new BiometricEnviroment("https://api.xpi.com.br/facial-recognition-cs/v1/", "b1c43635748c48c69f021d2090ef004a", "https://www.certiface.com.br/");

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final BiometricEnviroment IsEnabledMessageCompanion = new BiometricEnviroment("https://api-hml.xpi.com.br/facial-recognition-cs/v1/", "a98773d24fde4fb9b0ce252f631a4ebe", "https://comercial.certiface.com.br:443");

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final BiometricEnviroment ColorUtilsCompanion = new BiometricEnviroment("https://api-dsv.xpi.com.br/facial-recognition-cs/v1/", "e5f05c3bed32497a8fce9056cf035bfd", "https://comercial.certiface.com.br:443");

    private TransactionAuthenticationEnvironment() {
    }

    static {
        int i = WakelockPlusApiCompanion + 55;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static BiometricEnviroment IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 59;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BiometricEnviroment biometricEnviroment = ColorUtils;
        int i4 = i2 + 119;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return biometricEnviroment;
    }

    public static BiometricEnviroment ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        BiometricEnviroment biometricEnviroment = IsEnabledMessageCompanion;
        int i5 = i3 + 35;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return biometricEnviroment;
    }

    public static BiometricEnviroment FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 79;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        BiometricEnviroment biometricEnviroment = ColorUtilsCompanion;
        int i5 = i2 + 51;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return biometricEnviroment;
    }
}
