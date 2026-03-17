package br.com.topaz.h1;

import android.content.Context;
import br.com.topaz.heartbeat.websocket.WebSocketStructure;
import br.com.topaz.o.g0;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class d {
    private static final AtomicReference<a> b = new AtomicReference<>(new a());
    private final Context a;

    public String a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.appsamurai.storyly.util.ui.blur.c.c, str);
            jSONObject.put("s", str2);
            return jSONObject.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public String a() {
        String strA;
        try {
            a aVar = b.get();
            g0 g0VarA = aVar.a(this.a);
            WebSocketStructure webSocketStructureA = a(g0VarA);
            if (webSocketStructureA.h() && (strA = a(g0VarA, aVar)) != null && !strA.isEmpty()) {
                return a(webSocketStructureA.b(), strA);
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    private String a(g0 g0Var, c cVar) {
        try {
            return cVar.a(this.a, g0Var);
        } catch (Exception unused) {
            return "";
        }
    }

    private WebSocketStructure a(g0 g0Var) {
        try {
            return g0Var.l().q0();
        } catch (Exception unused) {
            return new WebSocketStructure();
        }
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
    }
}
