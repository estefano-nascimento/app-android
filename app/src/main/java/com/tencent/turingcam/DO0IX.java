package com.tencent.turingcam;

import android.hardware.Camera;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class DO0IX {
    public static final String a = cPR64.b("MtgFbiApIVD3jXJqCLt/bt5rkOw=");
    public static final String b = cPR64.b("+cCcc23pI7PKMKrSVgxsZsPbclBvL8nzPyVl/A==");
    public static final String c = cPR64.b("zJ+vMS29evWmRb1DSUyS4qT5+NHKl4KpLi9JENdY++M=");
    public static final String d = cPR64.b("F7V8SjDFWDGEHyhQJR/vmJ2PsYQvMxifBN46aQ==");
    public static final String e = cPR64.b("loortpg4288gBQkZu13SWTiWdIoZjskllRDZLQ==");
    public static final String f = cPR64.b("6DSRX7wn8gyuk+q/kxETe0VQRVj1BK8BZd0Lbw==");
    public static final String g = cPR64.b("u2xfuQx4IjM=");
    public static final String h = cPR64.b("Mnyu7C/RGC+JS0uIqev/3mXSPxY=");
    public static final String i = cPR64.b("Z86b4PLjU2vaBVXm");
    public static final String j = cPR64.b("E/elQq9Fz2/OYi4i");
    public static final String k = cPR64.b("CX8j6UeNDbaimerGJKcSkIzaGUY3pwfjnkV71g==");
    public static final /* synthetic */ int l = 0;

    public static class spXPg {
        public float a;
        public Camera b;
        public View g;
        public int c = 0;
        public int d = 0;
        public int e = 0;
        public int f = 0;
        public long h = 500;

        public spXPg a(Map<String, String> map) {
            if (map == null) {
                return this;
            }
            map.get(DO0IX.g);
            String str = map.get(DO0IX.a);
            if (str != null) {
                this.a = Float.parseFloat(str);
            }
            map.get(DO0IX.e);
            String str2 = map.get(DO0IX.d);
            if (str2 != null) {
                try {
                    this.d = Integer.parseInt(str2);
                } catch (Exception unused) {
                }
            }
            map.get(DO0IX.e);
            String str3 = map.get(DO0IX.f);
            if (str3 != null) {
                try {
                    Integer.parseInt(str3);
                } catch (Exception unused2) {
                }
            }
            String str4 = map.get(DO0IX.h);
            if (str4 != null) {
                try {
                    this.c = Integer.parseInt(str4);
                } catch (Exception unused3) {
                }
            }
            String str5 = map.get(DO0IX.c);
            if (str5 != null) {
                try {
                    this.e = Integer.parseInt(str5);
                } catch (Exception unused4) {
                }
            }
            String str6 = map.get(DO0IX.b);
            if (str6 != null) {
                try {
                    this.f = Integer.parseInt(str6);
                } catch (Exception unused5) {
                }
            }
            map.get(DO0IX.i);
            String str7 = map.get(DO0IX.j);
            if (str7 != null) {
                try {
                    Integer.parseInt(str7);
                } catch (Exception unused6) {
                }
            }
            String str8 = map.get(DO0IX.k);
            if (str8 != null) {
                try {
                    this.h = Long.parseLong(str8);
                } catch (Exception unused7) {
                }
            }
            return this;
        }

        public long d() {
            return this.h;
        }

        public int d(int i) {
            int i2 = this.e;
            return i2 > 0 ? i2 : i;
        }

        public int c(int i) {
            int i2 = this.d;
            return i2 > 0 ? i2 : i;
        }

        public float c() {
            return this.a;
        }

        public View b() {
            return this.g;
        }

        public int b(int i) {
            int i2 = this.f;
            return i2 > 0 ? i2 : i;
        }

        public spXPg a(View view) {
            this.g = view;
            return this;
        }

        public spXPg a(Camera camera) {
            this.b = camera;
            return this;
        }

        public Camera a() {
            return this.b;
        }

        public int a(int i) {
            int i2 = this.c;
            return i2 > 0 ? i2 : i;
        }
    }
}
