package com.hcaptcha.sdk;

import android.content.Context;
import android.os.Build;
import android.webkit.JavascriptInterface;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tencent.youtu.sdkkitframework.common.WeJson;
import dalvik.system.DexFile;
import java.io.IOException;
import java.io.Serializable;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes10.dex */
public class HCaptchaDebugInfo implements Serializable {
    private static String FlutterError;
    private final Context IsEnabledMessageCompanion;

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HCaptchaDebugInfo)) {
            return false;
        }
        Context context = this.IsEnabledMessageCompanion;
        Context context2 = ((HCaptchaDebugInfo) obj).IsEnabledMessageCompanion;
        return context != null ? context.equals(context2) : context2 == null;
    }

    @JavascriptInterface
    public String getDebugInfo() {
        String str = FlutterError;
        if (str != null) {
            return str;
        }
        synchronized (this) {
            String str2 = FlutterError;
            if (str2 != null) {
                return str2;
            }
            try {
                String packageName = this.IsEnabledMessageCompanion.getPackageName();
                String packageCodePath = this.IsEnabledMessageCompanion.getPackageCodePath();
                ArrayList arrayList = new ArrayList(512);
                Enumeration<String> enumerationEntries = new DexFile(packageCodePath).entries();
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
                MessageDigest messageDigest3 = MessageDigest.getInstance("MD5");
                while (enumerationEntries.hasMoreElements()) {
                    String strNextElement = enumerationEntries.nextElement();
                    if (strNextElement.startsWith("com.google.android.") || strNextElement.startsWith("android.")) {
                        messageDigest.update(strNextElement.getBytes("UTF-8"));
                    } else {
                        boolean zStartsWith = strNextElement.startsWith(packageName);
                        byte[] bytes = strNextElement.getBytes("UTF-8");
                        if (zStartsWith) {
                            messageDigest2.update(bytes);
                        } else {
                            messageDigest3.update(bytes);
                        }
                    }
                }
                StringBuilder sb = new StringBuilder("sys_");
                sb.append(String.format("%032x", new BigInteger(1, messageDigest.digest())));
                arrayList.add(sb.toString());
                StringBuilder sb2 = new StringBuilder("deps_");
                sb2.append(String.format("%032x", new BigInteger(1, messageDigest3.digest())));
                arrayList.add(sb2.toString());
                StringBuilder sb3 = new StringBuilder("app_");
                sb3.append(String.format("%032x", new BigInteger(1, messageDigest2.digest())));
                arrayList.add(sb3.toString());
                StringBuilder sb4 = new StringBuilder("aver_");
                sb4.append(Build.VERSION.RELEASE);
                arrayList.add(sb4.toString());
                StringBuilder sb5 = new StringBuilder("sdk_");
                sb5.append("1.3.0_8".replace('.', '_'));
                arrayList.add(sb5.toString());
                String strWriteValueAsString = new ObjectMapper().writeValueAsString(arrayList);
                FlutterError = strWriteValueAsString;
                return strWriteValueAsString;
            } catch (IOException | CloneNotSupportedException | NoSuchAlgorithmException unused) {
                return WeJson.EMPTY_ARR;
            }
        }
    }

    public int hashCode() {
        Context context = this.IsEnabledMessageCompanion;
        return (context == null ? 43 : context.hashCode()) + 59;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HCaptchaDebugInfo(context=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(")");
        return sb.toString();
    }

    public HCaptchaDebugInfo(Context context) {
        if (context == null) {
            throw new NullPointerException("context is marked non-null but is null");
        }
        this.IsEnabledMessageCompanion = context;
    }
}
