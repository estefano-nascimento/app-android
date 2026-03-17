package br.com.topaz.f0;

import android.content.Context;
import android.os.Build;
import br.com.topaz.f0.c;
import br.com.topaz.g1.a;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.c0;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.o.y;
import br.com.topaz.o.z;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class b implements a.InterfaceC0103a, b.a, o.c, c.a {
    private Context a;
    private br.com.topaz.x.a b;
    private g0 c;
    private e d;
    private br.com.topaz.d.e e;
    private c f;
    private PreferenceStorage g;

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.e.c();
    }

    @Override // br.com.topaz.f0.c.a
    public void b(m mVar) {
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.e.b();
    }

    @Override // br.com.topaz.g1.a.InterfaceC0103a
    public void a(List<c0> list, y yVar) {
        try {
            g gVarL = this.c.l();
            long jB = gVarL.L().b();
            z zVarB = this.g.b(yVar);
            if (zVarB == null || jB <= 0 || zVarB.b() + jB <= yVar.c()) {
                this.g.a(yVar);
                for (c0 c0Var : list) {
                    if (c0Var.b() > 0) {
                        Thread.sleep(c0Var.b());
                    }
                    if (c0Var.a() == 0) {
                        return;
                    }
                    if (c0Var.a() == 1 && ((gVarL.v0() && a()) || gVarL.L().d())) {
                        this.f.a(this);
                        this.f.run();
                        return;
                    }
                    if (c0Var.a() == 2) {
                        m mVar = new m();
                        mVar.a("6", CoreConstants.Wrapper.Type.NONE);
                        HashMap map = new HashMap();
                        map.put("i", c0Var.c());
                        map.put("ttr", yVar.d());
                        map.put("txr", yVar.b());
                        mVar.a("7", map);
                        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
                        bVarA.a(this);
                        bVarA.a();
                        return;
                    }
                }
            }
        } catch (IOException | InterruptedException | JSONException e) {
            e.printStackTrace();
        }
    }

    public void a(y yVar) {
        br.com.topaz.g1.a aVar = new br.com.topaz.g1.a(this.b, this.c, yVar, this.d);
        aVar.a(this);
        aVar.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    private boolean a() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public b(Context context, br.com.topaz.x.a aVar, g0 g0Var, e eVar, br.com.topaz.d.e eVar2, c cVar, PreferenceStorage preferenceStorage) {
        this.a = context;
        this.b = aVar;
        this.c = g0Var;
        this.d = eVar;
        this.e = eVar2;
        this.f = cVar;
        this.g = preferenceStorage;
    }
}
