package br.com.topaz.e0;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    @SerializedName("1")
    private long a = 0;

    @SerializedName("2")
    private List<String> b = new ArrayList();

    public String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray((Collection) a());
        jSONObject.put("t", b());
        jSONObject.put("d", jSONArray);
        return jSONObject.toString();
    }

    public long b() {
        return this.a;
    }

    public void a(long j) {
        this.a = j;
    }

    public List<String> a() {
        return this.b;
    }

    public l a(String str) {
        l lVar = new l();
        try {
            JSONObject jSONObject = new JSONObject(str);
            lVar.a(jSONObject.optLong("t", 0L));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("d");
            if (jSONArrayOptJSONArray == null) {
                return lVar;
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                lVar.a().add(jSONArrayOptJSONArray.get(i).toString());
            }
            return lVar;
        } catch (Exception unused) {
            return new l();
        }
    }
}
