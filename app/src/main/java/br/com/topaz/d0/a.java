package br.com.topaz.d0;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String a = "";
    private String b = "";
    private String c = "";
    private String d = "";

    public String b() {
        return this.b;
    }

    public String a(String str) {
        String str2 = this.c;
        if (str2 == null || str2.isEmpty()) {
            return this.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(this.c);
        return sb.toString();
    }

    public String a() {
        return this.a;
    }

    public a a(JSONObject jSONObject) {
        this.a = jSONObject.getString("fn");
        this.b = jSONObject.getString("m");
        if (jSONObject.has(TtmlNode.TAG_P)) {
            this.c = jSONObject.getString(TtmlNode.TAG_P);
        }
        if (jSONObject.has("u")) {
            this.d = jSONObject.getString("u");
        }
        return this;
    }
}
