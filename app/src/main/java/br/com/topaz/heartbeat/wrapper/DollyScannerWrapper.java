package br.com.topaz.heartbeat.wrapper;

import br.com.topaz.s.k;

/* JADX INFO: loaded from: classes2.dex */
public class DollyScannerWrapper implements k {
    public static int a;

    private static native synchronized String function692(String str, String str2, int i, int i2, int i3);

    class a implements k.a {
        private String a;

        @Override // br.com.topaz.s.k.a
        public String b() {
            String str = this.a;
            if (str == null || str.length() <= 0) {
                return null;
            }
            return this.a;
        }

        @Override // br.com.topaz.s.k.a
        public boolean a() {
            String str = this.a;
            return str != null && str.length() >= 0;
        }

        public a(String str) {
            this.a = str;
        }
    }

    @Override // br.com.topaz.s.k
    public k.a a(String str, String str2, int i, int i2, int i3) {
        return new a(function692(str, str2, i, i2, i3));
    }
}
