package com.qualtrics.digital;

import java.io.File;
import retrofit2.Callback;

/* JADX INFO: loaded from: classes5.dex */
public class SDKUtils {
    private static SDKUtils h = null;
    static String i = "This zone has been deactivated";
    private String a;
    private String b;
    private File d;
    String e;
    private boolean c = false;
    D f = D.a();
    w g = w.a();

    SDKUtils() {
    }

    static SDKUtils b() {
        if (h == null) {
            h = new SDKUtils();
        }
        return h;
    }

    void a(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.e = str4;
        this.f.b(this.d);
        this.f.a(str, str2, this.e);
        this.g.a(this.e, str, str2, str3);
    }

    void b(Double d) {
        this.f.a(d);
    }

    void a(String str, Throwable th) {
        this.f.a(str, false, th);
    }

    void a(String str, Throwable th, boolean z) {
        this.f.a(str, z, th);
    }

    void a(String str, String str2, String str3) {
        this.f.d(str, str2, str3);
    }

    void a(Double d) {
        this.g.a(d.doubleValue());
    }

    void a(String str, int i2, Callback callback) {
        this.f.a(str, i2, callback);
    }

    void a(String str, int i2, String str2, Callback callback) {
        this.f.a(str, i2, str2, callback);
    }

    boolean a() {
        return this.c;
    }

    void a(boolean z) {
        this.c = z;
    }

    void a(File file) {
        this.d = file;
    }
}
