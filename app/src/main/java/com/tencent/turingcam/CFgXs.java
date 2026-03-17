package com.tencent.turingcam;

import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes10.dex */
public class CFgXs {
    public static final String e = IJMwu.a(IJMwu.O0);
    public static final String f = IJMwu.a(IJMwu.P0);
    public static final String g = IJMwu.a(IJMwu.Q0);
    public static final String h = IJMwu.a(IJMwu.R0);
    public static final String i = IJMwu.a(IJMwu.S0);
    public long a;
    public int b;
    public String c;
    public ArrayList<String> d;

    public CFgXs(String str, String str2) {
        this.a = -1L;
        this.b = -1;
        this.c = "";
        this.d = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String str3 = i;
            if (!jSONObject.has(str3)) {
                this.a = jSONObject.optLong(f);
                this.b = jSONObject.optInt(h);
                this.c = jSONObject.optString(g);
                jSONObject.optString(e);
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str3);
            jSONArrayOptJSONArray.length();
            this.d = new ArrayList<>();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                this.d.add(jSONArrayOptJSONArray.getString(i2));
            }
            a((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(this.d.get(0).getBytes())));
            jSONObject.put(g, this.c);
            jSONObject.put(h, this.b);
            jSONObject.put(f, this.a);
        } catch (Exception unused) {
        }
    }

    public final void a(X509Certificate x509Certificate) {
        try {
            Stvdh.a(x509Certificate, this);
        } catch (Exception unused) {
        }
    }

    public CFgXs(Certificate[] certificateArr) {
        this.a = -1L;
        this.b = -1;
        this.c = "";
        this.d = null;
        if (certificateArr != null) {
            try {
                ArrayList<String> arrayList = new ArrayList<>();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < certificateArr.length; i2++) {
                    Certificate certificate = certificateArr[i2];
                    Base64.encodeToString(certificate.getEncoded(), 2);
                    String strA = Stvdh.a(certificate);
                    if (i2 == 0) {
                        a((X509Certificate) certificate);
                    }
                    jSONArray.put(strA);
                    arrayList.add(strA);
                }
                this.d = arrayList;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(i, jSONArray);
                jSONObject.put(g, this.c);
                jSONObject.put(h, this.b);
                jSONObject.put(f, this.a);
            } catch (Exception unused) {
            }
        }
    }
}
