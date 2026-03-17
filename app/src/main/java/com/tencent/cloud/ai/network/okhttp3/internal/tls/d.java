package com.tencent.cloud.ai.network.okhttp3.internal.tls;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes10.dex */
public final class d implements HostnameVerifier {
    public static final d IsEnabledMessage = new d();

    public static List<String> ColorUtils(X509Certificate x509Certificate) {
        List<String> listIsEnabledMessage = IsEnabledMessage(x509Certificate, 7);
        List<String> listIsEnabledMessage2 = IsEnabledMessage(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listIsEnabledMessage.size() + listIsEnabledMessage2.size());
        arrayList.addAll(listIsEnabledMessage);
        arrayList.addAll(listIsEnabledMessage2);
        return arrayList;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return ColorUtilsCompanion(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    private static List<String> IsEnabledMessage(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    public static boolean ColorUtilsCompanion(String str, X509Certificate x509Certificate) {
        String string;
        int length;
        if (com.tencent.cloud.ai.network.okhttp3.internal.c.WakelockPlusApiCompanionExternalSyntheticLambda0.matcher(str).matches()) {
            List<String> listIsEnabledMessage = IsEnabledMessage(x509Certificate, 7);
            int size = listIsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                if (!str.equalsIgnoreCase(listIsEnabledMessage.get(i))) {
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        for (String string2 : IsEnabledMessage(x509Certificate, 2)) {
            if (lowerCase != null && lowerCase.length() != 0 && !lowerCase.startsWith(".") && !lowerCase.endsWith("..") && string2 != null && string2.length() != 0 && !string2.startsWith(".") && !string2.endsWith("..")) {
                if (lowerCase.endsWith(".")) {
                    string = lowerCase;
                } else {
                    StringBuilder sb = new StringBuilder();
                    sb.append(lowerCase);
                    sb.append('.');
                    string = sb.toString();
                }
                if (!string2.endsWith(".")) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(string2);
                    sb2.append('.');
                    string2 = sb2.toString();
                }
                String lowerCase2 = string2.toLowerCase(Locale.US);
                if (!lowerCase2.contains("*")) {
                    if (string.equals(lowerCase2)) {
                    }
                } else if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(42, 1) == -1 && string.length() >= lowerCase2.length() && !"*.".equals(lowerCase2)) {
                    String strSubstring = lowerCase2.substring(1);
                    if (!string.endsWith(strSubstring) || ((length = string.length() - strSubstring.length()) > 0 && string.lastIndexOf(46, length - 1) != -1)) {
                    }
                }
            }
        }
        return false;
        return true;
    }
}
