package androidx.biometric;

import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import android.security.keystore.KeyGenParameterSpec;
import androidx.biometric.BiometricPrompt;
import androidx.core.hardware.fingerprint.FingerprintManagerCompat;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes6.dex */
class CryptoObjectUtils {
    private CryptoObjectUtils() {
    }

    static BiometricPrompt.CryptoObject cx_(BiometricPrompt.CryptoObject cryptoObject) {
        PresentationSession presentationSessionCI_;
        IdentityCredential identityCredentialCG_;
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipherCC_ = Api28Impl.cC_(cryptoObject);
        if (cipherCC_ != null) {
            return new BiometricPrompt.CryptoObject(cipherCC_);
        }
        Signature signatureCE_ = Api28Impl.cE_(cryptoObject);
        if (signatureCE_ != null) {
            return new BiometricPrompt.CryptoObject(signatureCE_);
        }
        Mac macCD_ = Api28Impl.cD_(cryptoObject);
        if (macCD_ != null) {
            return new BiometricPrompt.CryptoObject(macCD_);
        }
        if (Build.VERSION.SDK_INT >= 30 && (identityCredentialCG_ = Api30Impl.cG_(cryptoObject)) != null) {
            return new BiometricPrompt.CryptoObject(identityCredentialCG_);
        }
        if (Build.VERSION.SDK_INT < 33 || (presentationSessionCI_ = Api33Impl.cI_(cryptoObject)) == null) {
            return null;
        }
        return new BiometricPrompt.CryptoObject(presentationSessionCI_);
    }

    static BiometricPrompt.CryptoObject IsEnabledMessage(FingerprintManagerCompat.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipherFlutterError = cryptoObject.FlutterError();
        if (cipherFlutterError != null) {
            return new BiometricPrompt.CryptoObject(cipherFlutterError);
        }
        Signature signatureColorUtils = cryptoObject.ColorUtils();
        if (signatureColorUtils != null) {
            return new BiometricPrompt.CryptoObject(signatureColorUtils);
        }
        Mac macIsEnabledMessageCompanion = cryptoObject.IsEnabledMessageCompanion();
        if (macIsEnabledMessageCompanion != null) {
            return new BiometricPrompt.CryptoObject(macIsEnabledMessageCompanion);
        }
        return null;
    }

    static BiometricPrompt.CryptoObject IsEnabledMessage() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builderFlutterError = Api23Impl.FlutterError("androidxBiometric", 3);
            Api23Impl.IsEnabledMessageCompanion(builderFlutterError);
            Api23Impl.FlutterError(builderFlutterError);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            Api23Impl.IsEnabledMessage(keyGenerator, Api23Impl.ColorUtils(builderFlutterError));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new BiometricPrompt.CryptoObject(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException unused) {
            return null;
        }
    }

    static class Api33Impl {
        private Api33Impl() {
        }

        static BiometricPrompt.CryptoObject cH_(PresentationSession presentationSession) {
            return new BiometricPrompt.CryptoObject(presentationSession);
        }

        static PresentationSession cI_(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getPresentationSession();
        }
    }

    static class Api30Impl {
        private Api30Impl() {
        }

        static BiometricPrompt.CryptoObject cF_(IdentityCredential identityCredential) {
            return new BiometricPrompt.CryptoObject(identityCredential);
        }

        static IdentityCredential cG_(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getIdentityCredential();
        }
    }

    static class Api28Impl {
        private Api28Impl() {
        }

        static BiometricPrompt.CryptoObject cA_(Cipher cipher) {
            return new BiometricPrompt.CryptoObject(cipher);
        }

        static BiometricPrompt.CryptoObject cz_(Signature signature) {
            return new BiometricPrompt.CryptoObject(signature);
        }

        static BiometricPrompt.CryptoObject cB_(Mac mac) {
            return new BiometricPrompt.CryptoObject(mac);
        }

        static Cipher cC_(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getCipher();
        }

        static Signature cE_(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getSignature();
        }

        static Mac cD_(BiometricPrompt.CryptoObject cryptoObject) {
            return cryptoObject.getMac();
        }
    }

    static class Api23Impl {
        private Api23Impl() {
        }

        static KeyGenParameterSpec.Builder FlutterError(String str, int i) {
            return new KeyGenParameterSpec.Builder(str, i);
        }

        static void IsEnabledMessageCompanion(KeyGenParameterSpec.Builder builder) {
            builder.setBlockModes("CBC");
        }

        static void FlutterError(KeyGenParameterSpec.Builder builder) {
            builder.setEncryptionPaddings("PKCS7Padding");
        }

        static KeyGenParameterSpec ColorUtils(KeyGenParameterSpec.Builder builder) {
            return builder.build();
        }

        static void IsEnabledMessage(KeyGenerator keyGenerator, KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
            keyGenerator.init(keyGenParameterSpec);
        }
    }

    static BiometricPrompt.CryptoObject cy_(BiometricPrompt.CryptoObject cryptoObject) {
        PresentationSession presentationSession;
        IdentityCredential identityCredential;
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipher = cryptoObject.ColorUtilsCompanion;
        if (cipher != null) {
            return Api28Impl.cA_(cipher);
        }
        Signature signature = cryptoObject.IsEnabledMessageCompanion;
        if (signature != null) {
            return Api28Impl.cz_(signature);
        }
        Mac mac = cryptoObject.FlutterError;
        if (mac != null) {
            return Api28Impl.cB_(mac);
        }
        if (Build.VERSION.SDK_INT >= 30 && (identityCredential = cryptoObject.ColorUtils) != null) {
            return Api30Impl.cF_(identityCredential);
        }
        if (Build.VERSION.SDK_INT < 33 || (presentationSession = cryptoObject.IsEnabledMessage) == null) {
            return null;
        }
        return Api33Impl.cH_(presentationSession);
    }

    static FingerprintManagerCompat.CryptoObject ColorUtilsCompanion(BiometricPrompt.CryptoObject cryptoObject) {
        if (cryptoObject == null) {
            return null;
        }
        Cipher cipher = cryptoObject.ColorUtilsCompanion;
        if (cipher != null) {
            return new FingerprintManagerCompat.CryptoObject(cipher);
        }
        Signature signature = cryptoObject.IsEnabledMessageCompanion;
        if (signature != null) {
            return new FingerprintManagerCompat.CryptoObject(signature);
        }
        Mac mac = cryptoObject.FlutterError;
        if (mac != null) {
            return new FingerprintManagerCompat.CryptoObject(mac);
        }
        if ((Build.VERSION.SDK_INT < 30 || cryptoObject.ColorUtils == null) && Build.VERSION.SDK_INT >= 33) {
            PresentationSession presentationSession = cryptoObject.IsEnabledMessage;
        }
        return null;
    }
}
