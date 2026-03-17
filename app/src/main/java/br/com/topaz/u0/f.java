package br.com.topaz.u0;

import br.com.topaz.w.l;
import com.appsamurai.storyly.exoplayer2.core.DefaultLoadControl;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.tencent.could.huiyansdk.overseas.HuiYanResultSender;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f implements Serializable {
    private boolean a;
    private l b;
    private long c;
    private int d;
    private int e;
    private int f;

    public boolean f() {
        return this.a;
    }

    public l e() {
        return this.b;
    }

    public int d() {
        return this.e;
    }

    public void c(int i) {
        this.e = i;
    }

    public int c() {
        return this.d;
    }

    public void b(int i) {
        this.d = i;
    }

    public int b() {
        return this.f;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(l lVar) {
        this.b = lVar;
    }

    public void a(long j) {
        this.c = j;
    }

    public void a(int i) {
        this.f = i;
    }

    public f a(JSONObject jSONObject, String str, List<String> list) {
        try {
            a(jSONObject.getBoolean("e"));
            a(jSONObject.has("u") ? l.a(jSONObject.get("u")) : l.a(str, list));
            a(jSONObject.getLong(TtmlNode.TAG_P));
            b(jSONObject.getInt("ec"));
            c(jSONObject.getInt("ep"));
            a(jSONObject.getInt("b"));
        } catch (Exception unused) {
            a(false);
            a(0L);
            b(1);
            c(HuiYanResultSender.TIMEOUT_MS);
            a(DefaultLoadControl.DEFAULT_BUFFER_FOR_PLAYBACK_AFTER_REBUFFER_MS);
        }
        return this;
    }

    public long a() {
        return this.c;
    }
}
