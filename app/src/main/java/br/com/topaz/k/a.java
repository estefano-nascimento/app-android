package br.com.topaz.k;

import br.com.topaz.f1.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private boolean g;
    private List<b> h = new ArrayList();
    private u i;

    public class b {
        private int a;
        private String b;
        private int c;
        private int d;

        public boolean equals(Object obj) {
            b bVar = (b) obj;
            return this.a == bVar.a && this.b.equals(bVar.b) && this.c == bVar.c && this.d == bVar.d;
        }

        public int c() {
            return this.c;
        }

        public int b() {
            return this.d;
        }

        public String a() {
            return this.b;
        }

        b(int i, String str, int i2, int i3) {
            this.a = i;
            this.b = str;
            this.c = i2;
            this.d = i3;
        }
    }

    public boolean b() {
        return this.g;
    }

    class c implements Comparator<b> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b bVar, b bVar2) {
            if (bVar.d != bVar2.d) {
                return bVar.d >= bVar2.d ? 1 : -1;
            }
            if (bVar.a == bVar2.a) {
                return 0;
            }
            return bVar.a >= bVar2.a ? 1 : -1;
        }

        private c() {
        }
    }

    public boolean a(List<b> list) {
        if (this.h.size() != list.size()) {
            return false;
        }
        for (int i = 0; i < this.h.size(); i++) {
            if (!this.h.get(i).equals(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public List<b> a() {
        return this.h;
    }

    public a a(JSONObject jSONObject) {
        try {
            this.g = jSONObject.getBoolean(this.a);
            JSONArray jSONArray = jSONObject.getJSONArray(this.b);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                this.h.add(new b(jSONObject2.getInt(this.c), jSONObject2.getString(this.d), jSONObject2.getInt(this.e), jSONObject2.getInt(this.f)));
            }
            Collections.sort(this.h, new c());
            return this;
        } catch (JSONException unused) {
            return new a(this.i);
        }
    }

    public a(u uVar) {
        this.a = uVar.a(61);
        this.b = uVar.a(62);
        this.c = uVar.a(63);
        this.d = uVar.a(64);
        this.e = uVar.a(65);
        this.f = uVar.a(66);
        this.i = uVar;
    }
}
