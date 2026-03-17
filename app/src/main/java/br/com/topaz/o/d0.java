package br.com.topaz.o;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class d0 {

    @SerializedName("1")
    private Long a;

    @SerializedName("2")
    private Long b;

    @SerializedName("3")
    private Long c;

    @SerializedName("4")
    private Long d;

    @SerializedName("5")
    private Long e;

    @SerializedName("6")
    private Long f;

    @SerializedName("7")
    private Long g;
    private transient boolean h;

    public boolean a() {
        return this.h;
    }

    public d0(PreferenceStorage preferenceStorage) {
        this.h = true;
        long jC = preferenceStorage.C();
        long jN = preferenceStorage.N();
        long jF = preferenceStorage.F();
        long jW = preferenceStorage.w();
        long jR = preferenceStorage.r();
        long jS = preferenceStorage.S();
        long jO = preferenceStorage.o();
        if (jC > 0) {
            this.a = Long.valueOf(jC);
            this.h = false;
        }
        if (jN > 0) {
            this.b = Long.valueOf(jN);
            this.h = false;
        }
        if (jF > 0) {
            this.c = Long.valueOf(jF);
            this.h = false;
        }
        if (jW > 0) {
            this.d = Long.valueOf(jW);
            this.h = false;
        }
        if (jR > 0) {
            this.e = Long.valueOf(jR);
            this.h = false;
        }
        if (jS > 0) {
            this.f = Long.valueOf(jS);
            this.h = false;
        }
        if (jO > 0) {
            this.g = Long.valueOf(jO);
            this.h = false;
        }
    }
}
