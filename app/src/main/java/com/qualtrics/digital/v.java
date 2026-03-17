package com.qualtrics.digital;

import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
class v {
    private String a;
    private String b;
    private long c = a();

    v(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    private long a() {
        return Calendar.getInstance().getTimeInMillis();
    }

    void d() {
        try {
            w.a().a(this.a, this.b, a() - this.c);
        } catch (Exception e) {
            D.a().a(e);
        }
    }

    void c() {
        if (this.c < 0) {
            this.c = a();
        }
    }

    void b() {
        this.c = -1L;
    }
}
