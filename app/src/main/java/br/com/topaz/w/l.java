package br.com.topaz.w;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class l implements Serializable {
    private final List<String> a;

    public List<String> a() {
        return this.a;
    }

    public static l a(String str, List<String> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (str != null) {
            list.add(0, str);
        }
        return new l(list);
    }

    public static l a(Object obj) throws JSONException {
        ArrayList arrayList = new ArrayList(2);
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.getString(i));
            }
        } else {
            if (!(obj instanceof String)) {
                throw new JSONException("url object must be string or array");
            }
            arrayList.add((String) obj);
        }
        return new l(arrayList);
    }

    private l(List<String> list) {
        this.a = list;
    }
}
