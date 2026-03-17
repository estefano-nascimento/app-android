package br.com.topaz.f;

import br.com.topaz.f1.u;
import com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private boolean a = false;
    private int b = ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO;
    private List<Integer> c = new ArrayList();
    private u d;

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !g.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            try {
                obj2 = field.get(this);
                obj3 = field.get(obj);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public boolean c() {
        return this.a;
    }

    public List<Integer> b() {
        return this.c;
    }

    public g a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean(this.d.a(9));
            this.b = a(jSONObject, this.d.a(10), ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO);
            this.c = a(jSONObject, this.d.a(11), new ArrayList<>());
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.b;
    }

    private List<Integer> a(JSONObject jSONObject, String str, ArrayList<Integer> arrayList) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(str);
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList2.add(Integer.valueOf(jSONArray.getInt(i)));
            }
            return arrayList2;
        } catch (JSONException unused) {
            return arrayList;
        }
    }

    private int a(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return i;
        }
    }

    public g(u uVar) {
        this.d = uVar;
    }
}
