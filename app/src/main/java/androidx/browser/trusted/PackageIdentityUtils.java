package androidx.browser.trusted;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.appsamurai.storyly.exoplayer2.common.C;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
class PackageIdentityUtils {

    interface SignaturesCompat {
        boolean ColorUtilsCompanion(String str, PackageManager packageManager, TokenContents tokenContents) throws PackageManager.NameNotFoundException, IOException;
    }

    private PackageIdentityUtils() {
    }

    static boolean IsEnabledMessageCompanion(String str, PackageManager packageManager, TokenContents tokenContents) {
        try {
            return (Build.VERSION.SDK_INT >= 28 ? new Api28Implementation() : new Pre28Implementation()).ColorUtilsCompanion(str, packageManager, tokenContents);
        } catch (PackageManager.NameNotFoundException | IOException unused) {
            return false;
        }
    }

    static class Api28Implementation implements SignaturesCompat {
        Api28Implementation() {
        }

        public List<byte[]> IsEnabledMessageCompanion(String str, PackageManager packageManager) throws PackageManager.NameNotFoundException {
            PackageInfo packageInfo = packageManager.getPackageInfo(str, C.BUFFER_FLAG_FIRST_SAMPLE);
            ArrayList arrayList = new ArrayList();
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                for (Signature signature : signingInfo.getApkContentsSigners()) {
                    arrayList.add(PackageIdentityUtils.FlutterError(signature));
                }
            } else {
                arrayList.add(PackageIdentityUtils.FlutterError(signingInfo.getSigningCertificateHistory()[0]));
            }
            return arrayList;
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean ColorUtilsCompanion(String str, PackageManager packageManager, TokenContents tokenContents) throws PackageManager.NameNotFoundException, IOException {
            List<byte[]> listIsEnabledMessageCompanion;
            tokenContents.IsEnabledMessageCompanion();
            String str2 = tokenContents.IsEnabledMessage;
            if (str2 != null) {
                if (!str2.equals(str) || (listIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, packageManager)) == null) {
                    return false;
                }
                if (listIsEnabledMessageCompanion.size() != 1) {
                    return tokenContents.equals(TokenContents.ColorUtils(str, listIsEnabledMessageCompanion));
                }
                tokenContents.IsEnabledMessageCompanion();
                List<byte[]> list = tokenContents.ColorUtils;
                if (list != null) {
                    return packageManager.hasSigningCertificate(str, Arrays.copyOf(list.get(0), tokenContents.ColorUtils.get(0).length), 1);
                }
                throw new IllegalStateException();
            }
            throw new IllegalStateException();
        }
    }

    static class Pre28Implementation implements SignaturesCompat {
        Pre28Implementation() {
        }

        @Override // androidx.browser.trusted.PackageIdentityUtils.SignaturesCompat
        public boolean ColorUtilsCompanion(String str, PackageManager packageManager, TokenContents tokenContents) throws PackageManager.NameNotFoundException, IOException {
            tokenContents.IsEnabledMessageCompanion();
            String str2 = tokenContents.IsEnabledMessage;
            if (str2 != null) {
                if (!str.equals(str2)) {
                    return false;
                }
                PackageInfo packageInfo = packageManager.getPackageInfo(str, 64);
                ArrayList arrayList = new ArrayList(packageInfo.signatures.length);
                Signature[] signatureArr = packageInfo.signatures;
                int length = signatureArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    byte[] bArrFlutterError = PackageIdentityUtils.FlutterError(signatureArr[i]);
                    if (bArrFlutterError == null) {
                        arrayList = null;
                        break;
                    }
                    arrayList.add(bArrFlutterError);
                    i++;
                }
                if (arrayList == null) {
                    return false;
                }
                return tokenContents.equals(TokenContents.ColorUtils(str, arrayList));
            }
            throw new IllegalStateException();
        }
    }

    static byte[] FlutterError(Signature signature) {
        try {
            return MessageDigest.getInstance("SHA256").digest(signature.toByteArray());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
