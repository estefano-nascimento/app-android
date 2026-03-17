package com.auth0.android.authentication.storage;

import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.util.Calendar;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes9.dex */
class CryptoUtil {
    private final String ColorUtils;
    private final Storage ColorUtilsCompanion;
    private final String FlutterError;
    private final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    private KeyStore.PrivateKeyEntry ColorUtils() throws CryptoException {
        KeyStore.PrivateKeyEntry privateKeyEntryFlutterError;
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            if (keyStore.containsAlias(this.FlutterError)) {
                KeyStore.PrivateKeyEntry privateKeyEntryFlutterError2 = FlutterError(keyStore, this.FlutterError);
                if (privateKeyEntryFlutterError2 != null) {
                    return privateKeyEntryFlutterError2;
                }
            } else if (keyStore.containsAlias(this.ColorUtils) && (privateKeyEntryFlutterError = FlutterError(keyStore, this.ColorUtils)) != null) {
                return privateKeyEntryFlutterError;
            }
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 25);
            KeyGenParameterSpec keyGenParameterSpecBuild = new KeyGenParameterSpec.Builder(this.ColorUtils, 3).setCertificateSubject(new X500Principal("CN=Auth0.Android,O=Auth0")).setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).setKeySize(2048).setEncryptionPaddings("PKCS1Padding").setBlockModes("ECB").build();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
            keyPairGenerator.initialize(keyGenParameterSpecBuild);
            keyPairGenerator.generateKeyPair();
            return FlutterError(keyStore, this.ColorUtils);
        } catch (IOException e) {
            e = e;
            try {
                KeyStore keyStore2 = KeyStore.getInstance("AndroidKeyStore");
                keyStore2.load(null);
                keyStore2.deleteEntry(this.ColorUtils);
            } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException unused) {
            }
            IsEnabledMessage();
            throw new CryptoException("The existing RSA key pair could not be recovered and has been deleted. This occasionally happens when the Lock Screen settings are changed. You can safely retry this operation.", e);
        } catch (InvalidAlgorithmParameterException e2) {
            e = e2;
            throw new IncompatibleDeviceException(e);
        } catch (KeyStoreException e3) {
            e = e3;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchProviderException e5) {
            e = e5;
            throw new IncompatibleDeviceException(e);
        } catch (ProviderException e6) {
            e = e6;
            throw new IncompatibleDeviceException(e);
        } catch (UnrecoverableEntryException e7) {
            e = e7;
            KeyStore keyStore22 = KeyStore.getInstance("AndroidKeyStore");
            keyStore22.load(null);
            keyStore22.deleteEntry(this.ColorUtils);
            IsEnabledMessage();
            throw new CryptoException("The existing RSA key pair could not be recovered and has been deleted. This occasionally happens when the Lock Screen settings are changed. You can safely retry this operation.", e);
        } catch (CertificateException e8) {
            e = e8;
            throw new IncompatibleDeviceException(e);
        }
    }

    private static KeyStore.PrivateKeyEntry FlutterError(KeyStore keyStore, String str) throws NoSuchAlgorithmException, KeyStoreException, UnrecoverableEntryException {
        if (Build.VERSION.SDK_INT < 28) {
            return (KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null);
        }
        PrivateKey privateKey = (PrivateKey) keyStore.getKey(str, null);
        if (privateKey == null) {
            return (KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null);
        }
        Certificate certificate = keyStore.getCertificate(str);
        if (certificate == null) {
            return null;
        }
        return new KeyStore.PrivateKeyEntry(privateKey, new Certificate[]{certificate});
    }

    private void IsEnabledMessage() {
        this.ColorUtilsCompanion.IsEnabledMessage(this.ColorUtils);
        this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage);
    }

    private byte[] FlutterError(byte[] bArr) throws CryptoException {
        try {
            PrivateKey privateKey = ColorUtils().getPrivateKey();
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, privateKey);
            return cipher.doFinal(bArr);
        } catch (IllegalArgumentException e) {
            e = e;
            IsEnabledMessage();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (InvalidKeyException e2) {
            e = e2;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException e4) {
            e = e4;
            IsEnabledMessage();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (IllegalBlockSizeException e5) {
            e = e5;
            IsEnabledMessage();
            throw new CryptoException("The RSA encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (NoSuchPaddingException e6) {
            e = e6;
            throw new IncompatibleDeviceException(e);
        }
    }

    private byte[] IsEnabledMessageCompanion(byte[] bArr) throws CryptoException {
        try {
            Certificate certificate = ColorUtils().getCertificate();
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, certificate);
            return cipher.doFinal(bArr);
        } catch (InvalidKeyException e) {
            e = e;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException e3) {
            e = e3;
            IsEnabledMessage();
            throw new CryptoException("The RSA decrypted input is invalid.", e);
        } catch (IllegalBlockSizeException e4) {
            e = e4;
            IsEnabledMessage();
            throw new CryptoException("The RSA decrypted input is invalid.", e);
        } catch (NoSuchPaddingException e5) {
            e = e5;
            throw new IncompatibleDeviceException(e);
        }
    }

    private byte[] IsEnabledMessageCompanion() throws CryptoException {
        byte[] bArrFlutterError;
        String strFlutterError = this.ColorUtilsCompanion.FlutterError(this.ColorUtils);
        if (TextUtils.isEmpty(strFlutterError)) {
            strFlutterError = this.ColorUtilsCompanion.FlutterError(this.FlutterError);
        }
        if (strFlutterError != null && (bArrFlutterError = FlutterError(Base64.decode(strFlutterError, 0))) != null && bArrFlutterError.length == 32) {
            return bArrFlutterError;
        }
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(256);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            this.ColorUtilsCompanion.ColorUtilsCompanion(this.ColorUtils, new String(Base64.encode(IsEnabledMessageCompanion(encoded), 0), StandardCharsets.UTF_8));
            return encoded;
        } catch (NoSuchAlgorithmException e) {
            throw new IncompatibleDeviceException(e);
        }
    }

    public final byte[] IsEnabledMessage(byte[] bArr) throws CryptoException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(IsEnabledMessageCompanion(), "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NOPADDING");
            String strFlutterError = this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessage);
            if (TextUtils.isEmpty(strFlutterError)) {
                strFlutterError = this.ColorUtilsCompanion.FlutterError(this.IsEnabledMessageCompanion);
                if (TextUtils.isEmpty(strFlutterError)) {
                    throw new CryptoException("The encryption keys changed recently. You need to re-encrypt something first.", null);
                }
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(Base64.decode(strFlutterError, 0)));
            return cipher.doFinal(bArr);
        } catch (InvalidAlgorithmParameterException e) {
            e = e;
            throw new IncompatibleDeviceException(e);
        } catch (InvalidKeyException e2) {
            e = e2;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException e4) {
            e = e4;
            throw new CryptoException("The AES encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (IllegalBlockSizeException e5) {
            e = e5;
            throw new CryptoException("The AES encrypted input is corrupted and cannot be recovered. Please discard it.", e);
        } catch (NoSuchPaddingException e6) {
            e = e6;
            throw new IncompatibleDeviceException(e);
        }
    }

    public final byte[] ColorUtils(byte[] bArr) throws CryptoException {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(IsEnabledMessageCompanion(), "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NOPADDING");
            cipher.init(1, secretKeySpec);
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            this.ColorUtilsCompanion.ColorUtilsCompanion(this.IsEnabledMessage, new String(Base64.encode(cipher.getIV(), 0), StandardCharsets.UTF_8));
            return bArrDoFinal;
        } catch (InvalidKeyException e) {
            e = e;
            throw new IncompatibleDeviceException(e);
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            throw new IncompatibleDeviceException(e);
        } catch (BadPaddingException e3) {
            e = e3;
            throw new CryptoException("The AES decrypted input is invalid.", e);
        } catch (IllegalBlockSizeException e4) {
            e = e4;
            throw new CryptoException("The AES decrypted input is invalid.", e);
        } catch (NoSuchPaddingException e5) {
            e = e5;
            throw new IncompatibleDeviceException(e);
        }
    }
}
