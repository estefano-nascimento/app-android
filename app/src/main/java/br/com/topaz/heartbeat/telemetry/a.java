package br.com.topaz.heartbeat.telemetry;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    @SerializedName("d")
    private long a;

    @SerializedName("bs")
    private long b;

    @SerializedName("hs")
    private long c;

    @SerializedName("rt")
    private long d;

    @SerializedName("rsc")
    private int e;

    @SerializedName("up")
    private HashMap<String, Object> f;

    @SerializedName("t")
    private String g;

    @SerializedName("n")
    private String h;

    @SerializedName("e")
    public HashMap<String, Object> i;

    public void d(long j) {
        this.d = j;
    }

    public void c(long j) {
        this.c = j;
    }

    public void b(HashMap<String, Object> map) {
        this.f = map;
    }

    public void b(String str) {
        this.g = str;
    }

    public void b(long j) {
        this.a = j;
    }

    public void a(HashMap<String, Object> map) {
        this.i = map;
    }

    public void a(String str) {
        this.h = str;
    }

    public void a(long j) {
        this.b = j;
    }

    public void a(int i) {
        this.e = i;
    }
}
