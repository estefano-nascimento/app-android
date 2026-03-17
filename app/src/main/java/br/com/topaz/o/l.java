package br.com.topaz.o;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class l implements Serializable {

    @SerializedName("1")
    private HashMap<String, String> a;

    @SerializedName("2")
    private List<String> b;

    @SerializedName("3")
    private String c;

    public List<String> c() {
        return this.b;
    }

    public HashMap<String, String> b() {
        return this.a;
    }

    public void a(HashMap<String, String> map) {
        this.a = map;
    }

    public String a() {
        return this.c;
    }

    public l(String str, List<String> list, HashMap<String, String> map) {
        this.c = str;
        this.b = list;
        this.a = map;
    }
}
