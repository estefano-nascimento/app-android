package br.com.xpinc.flutter.secure_storage.crypto;

import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.ProviderException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bR\u0014\u0010\u0012\u001a\u00020\u00108\u0006X\u0086D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013"}, d2 = {"Lbr/com/xpinc/flutter/secure_storage/crypto/MasterKeys;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec;", "p0", "", "FlutterError", "(Landroid/security/keystore/KeyGenParameterSpec;)V", "", "ColorUtils", "(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String;", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Z", "IsEnabledMessage", "", "I", "ColorUtilsCompanion", "Ljava/lang/Object;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MasterKeys {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    public static final MasterKeys INSTANCE = new MasterKeys();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private static final int ColorUtilsCompanion = 256;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private static final Object IsEnabledMessage = new Object();

    private MasterKeys() {
    }

    static {
        int i = FlutterError + 69;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    public static String ColorUtils(KeyGenParameterSpec p0) throws GeneralSecurityException, IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0);
        synchronized (IsEnabledMessage) {
            String keystoreAlias = p0.getKeystoreAlias();
            Intrinsics.checkNotNullExpressionValue(keystoreAlias, "");
            if (!IsEnabledMessageCompanion(keystoreAlias)) {
                FlutterError(p0);
            }
            Unit unit = Unit.INSTANCE;
        }
        String keystoreAlias2 = p0.getKeystoreAlias();
        Intrinsics.checkNotNullExpressionValue(keystoreAlias2, "");
        return keystoreAlias2;
    }

    private static void IsEnabledMessage(KeyGenParameterSpec p0) {
        int i = 2 % 2;
        int keySize = p0.getKeySize();
        int i2 = ColorUtilsCompanion;
        if (keySize != i2) {
            int keySize2 = p0.getKeySize();
            StringBuilder sb = new StringBuilder("invalid key size, want ");
            sb.append(i2);
            sb.append(" bits got ");
            sb.append(keySize2);
            sb.append(" bits");
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = WakelockPlusApi + 123;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (!Arrays.equals(p0.getBlockModes(), new String[]{CodePackage.GCM})) {
            String string = Arrays.toString(p0.getBlockModes());
            Intrinsics.checkNotNullExpressionValue(string, "");
            StringBuilder sb2 = new StringBuilder("invalid block mode, want GCM got ");
            sb2.append(string);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (p0.getPurposes() != 3) {
            int purposes = p0.getPurposes();
            StringBuilder sb3 = new StringBuilder("invalid purposes mode, want PURPOSE_ENCRYPT | PURPOSE_DECRYPT got ");
            sb3.append(purposes);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i5 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        if (!Arrays.equals(p0.getEncryptionPaddings(), new String[]{"NoPadding"})) {
            String string2 = Arrays.toString(p0.getEncryptionPaddings());
            Intrinsics.checkNotNullExpressionValue(string2, "");
            StringBuilder sb4 = new StringBuilder("invalid padding mode, want NoPadding got ");
            sb4.append(string2);
            throw new IllegalArgumentException(sb4.toString());
        }
        int i7 = ToggleMessageCompanion + 57;
        WakelockPlusApi = i7 % 128;
        if (i7 % 2 != 0) {
            p0.isUserAuthenticationRequired();
            throw null;
        }
        if (p0.isUserAuthenticationRequired()) {
            if (p0.getUserAuthenticationValidityDurationSeconds() <= 0) {
                throw new IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
            }
        } else {
            int i8 = ToggleMessageCompanion + 61;
            WakelockPlusApi = i8 % 128;
            int i9 = i8 % 2;
        }
    }

    private static void FlutterError(KeyGenParameterSpec p0) throws GeneralSecurityException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        ToggleMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                Intrinsics.checkNotNullExpressionValue(keyGenerator, "");
                keyGenerator.init(p0);
                keyGenerator.generateKey();
                int i3 = ToggleMessageCompanion + 125;
                WakelockPlusApi = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            KeyGenerator keyGenerator2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyGenerator2, "");
            keyGenerator2.init(p0);
            keyGenerator2.generateKey();
            throw null;
        } catch (ProviderException e) {
            throw new GeneralSecurityException(e.getMessage(), e);
        }
    }

    private static boolean IsEnabledMessageCompanion(String p0) throws GeneralSecurityException, IOException {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 11;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyStore, "");
            keyStore.load(null);
            boolean zContainsAlias = keyStore.containsAlias(p0);
            int i3 = WakelockPlusApi + 67;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return zContainsAlias;
        }
        KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
        Intrinsics.checkNotNullExpressionValue(keyStore2, "");
        keyStore2.load(null);
        keyStore2.containsAlias(p0);
        throw null;
    }
}
