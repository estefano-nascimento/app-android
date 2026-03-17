package br.com.xpinc.mobile.commons.preference.crypto;

import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.ProviderException;
import javax.crypto.KeyGenerator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/preference/crypto/MasterKeys;", "", "<init>", "()V", "Landroid/security/keystore/KeyGenParameterSpec;", "p0", "", "ColorUtilsCompanion", "(Landroid/security/keystore/KeyGenParameterSpec;)Ljava/lang/String;", "", "IsEnabledMessage", "(Landroid/security/keystore/KeyGenParameterSpec;)V", "FlutterError", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Z", "Ljava/lang/Object;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MasterKeys {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    public static final MasterKeys INSTANCE = new MasterKeys();
    private static final Object FlutterError = new Object();

    private MasterKeys() {
    }

    static {
        int i = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 52 / 0;
        }
    }

    public static String ColorUtilsCompanion(KeyGenParameterSpec p0) throws GeneralSecurityException, IOException {
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage(p0);
        synchronized (FlutterError) {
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

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (java.util.Arrays.equals(r1, r4) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (java.util.Arrays.equals(r5.getEncryptionPaddings(), new java.lang.String[]{"NoPadding"}) != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0071, code lost:
    
        if (r5.isUserAuthenticationRequired() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r5.getUserAuthenticationValidityDurationSeconds() <= 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0079, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0081, code lost:
    
        throw new java.lang.IllegalArgumentException("per-operation authentication is not supported (UserAuthenticationValidityDurationSeconds must be >0)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0083, code lost:
    
        r5 = java.util.Arrays.toString(r5.getEncryptionPaddings());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, "");
        r0 = new java.lang.StringBuilder("invalid padding mode, want NoPadding got ");
        r0.append(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a1, code lost:
    
        throw new java.lang.IllegalArgumentException(r0.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void IsEnabledMessage(android.security.keystore.KeyGenParameterSpec r5) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.preference.crypto.MasterKeys.IsEnabledMessage(android.security.keystore.KeyGenParameterSpec):void");
    }

    private static void FlutterError(KeyGenParameterSpec p0) throws GeneralSecurityException {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyGenerator, "");
            keyGenerator.init(p0);
            keyGenerator.generateKey();
            int i4 = ColorUtils + 117;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (ProviderException e) {
            throw new GeneralSecurityException(e.getMessage(), e);
        }
    }

    private static boolean IsEnabledMessageCompanion(String p0) throws GeneralSecurityException, IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            Intrinsics.checkNotNullExpressionValue(keyStore, "");
            keyStore.load(null);
            return keyStore.containsAlias(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
        Intrinsics.checkNotNullExpressionValue(keyStore2, "");
        keyStore2.load(null);
        keyStore2.containsAlias(p0);
        obj.hashCode();
        throw null;
    }
}
