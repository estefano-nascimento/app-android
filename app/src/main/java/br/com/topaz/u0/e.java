package br.com.topaz.u0;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class e {

    @SerializedName("1")
    private HashMap<String, d> a = new HashMap<>();

    public void a(String str) {
        d dVarB = b(str.substring(0, 3));
        if (dVarB == null) {
            return;
        }
        dVarB.a(str.substring(3));
    }

    public HashMap<String, d> a() {
        return this.a;
    }

    private d b(String str) {
        if (this.a.containsKey(str)) {
            return this.a.get(str);
        }
        d dVarA = g.a(str);
        this.a.put(str, dVarA);
        return dVarA;
    }
}
