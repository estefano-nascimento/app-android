package br.com.topaz.o;

import com.appsamurai.storyly.exoplayer2.common.C;
import java.util.Calendar;

/* JADX INFO: loaded from: classes6.dex */
public class y {
    private String a;
    private String b;
    private String c;
    private long d = Calendar.getInstance().getTimeInMillis();

    public boolean equals(Object obj) {
        if (obj == null || !y.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        y yVar = (y) obj;
        return d().equals(yVar.d()) && b().equals(yVar.b()) && a().equals(yVar.a()) && Math.abs(c() - yVar.c()) <= C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS;
    }

    public String d() {
        return this.a.replaceAll(" ", "");
    }

    public long c() {
        return this.d;
    }

    public String b() {
        return this.b;
    }

    public String a() {
        return this.c;
    }

    public y(String str, String str2, String str3) {
        this.a = str == null ? "" : str;
        this.b = str2 == null ? "" : str2;
        this.c = str3 == null ? "" : str3;
    }
}
