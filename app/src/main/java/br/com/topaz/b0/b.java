package br.com.topaz.b0;

import com.google.firebase.analytics.FirebaseAnalytics;
import io.flutter.plugins.firebase.crashlytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private i a;
    private j b;
    private String c;
    private long d;
    private int e;

    public String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        i iVar = this.a;
        jSONObject.put(FirebaseAnalytics.Param.LOCATION, iVar != null ? iVar.a() : new JSONObject());
        j jVar = this.b;
        jSONObject.put("wifi", jVar != null ? jVar.a() : new JSONObject());
        jSONObject.put("data_option", this.e);
        jSONObject.put(Constants.TIMESTAMP, this.d);
        return jSONObject.toString();
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(j jVar) {
        this.b = jVar;
    }

    public void a(i iVar) {
        this.a = iVar;
    }

    public void a(long j) {
        this.d = j;
    }

    public void a(int i) {
        this.e = i;
    }

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        i iVar = this.a;
        jSONObject.put(FirebaseAnalytics.Param.LOCATION, iVar != null ? iVar.a() : new JSONObject());
        j jVar = this.b;
        jSONObject.put("wifi", jVar != null ? jVar.a() : new JSONObject());
        jSONObject.put("location_data", this.c);
        return jSONObject.toString();
    }
}
