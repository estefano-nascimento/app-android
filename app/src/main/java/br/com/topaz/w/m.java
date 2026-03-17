package br.com.topaz.w;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.w.c;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private String a;
    private OFDException b;

    public String a(c.a aVar) {
        List<String> listA = aVar.a();
        try {
            JSONObject jSONObject = new JSONObject(this.a);
            for (String str : listA) {
                if (str.contains(".")) {
                    a(str.split("\\."), jSONObject);
                }
            }
            return jSONObject.toString();
        } catch (Exception e) {
            this.b.b(e, "086");
            return this.a;
        }
    }

    private void a(String[] strArr, Object obj) throws JSONException {
        while (true) {
            if (strArr.length == 1) {
                a(strArr[0], obj);
                return;
            }
            obj = ((JSONObject) obj).get(strArr[0]);
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                for (int i = 0; i < jSONArray.length(); i++) {
                    a((String[]) Arrays.copyOfRange(strArr, 1, strArr.length), jSONArray.get(i));
                }
                return;
            }
            if (!(obj instanceof JSONObject)) {
                return;
            } else {
                strArr = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
            }
        }
    }

    private void a(String str, Object obj) {
        if (!(obj instanceof JSONArray)) {
            ((JSONObject) obj).remove(str);
            return;
        }
        JSONArray jSONArray = (JSONArray) obj;
        for (int i = 0; i < jSONArray.length(); i++) {
            jSONArray.getJSONObject(0).remove(str);
        }
    }

    public m(String str, OFDException oFDException) {
        this.a = str;
        this.b = oFDException;
    }
}
