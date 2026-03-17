package br.com.topaz.k0;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class c implements o.c, b.a {
    private static Thread k;
    private Context a;
    private b b;
    private br.com.topaz.l0.a c;
    private m d;
    private br.com.topaz.l0.c e;
    private g0 f;
    private br.com.topaz.w0.d g;
    private d h;
    private OFDException i;
    private br.com.topaz.k0.a j;

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.b.c();
    }

    public boolean d() {
        try {
            br.com.topaz.o.g gVarL = this.f.l();
            boolean zX0 = gVarL.x0();
            if (!gVarL.w0()) {
                return false;
            }
            if (!zX0 || (zX0 && this.g.g())) {
                return a(this.a);
            }
            return false;
        } catch (IOException | JSONException e) {
            this.i.b(e, "027");
            return false;
        }
    }

    public void c(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            br.com.topaz.o.g gVarL = this.f.l();
            this.d = new m();
            List<String> listC = this.f.c();
            for (String str : list) {
                String strSubstring = str.substring(0, str.lastIndexOf("."));
                if (!gVarL.z0() || !listC.contains(strSubstring)) {
                    this.d.a(strSubstring, this.e.b(str));
                }
                this.e.e(str);
            }
            this.e.d();
            if (this.d.d()) {
                this.d.a("6", "UN");
                b(this.d);
            }
        } catch (Exception unused) {
        }
    }

    public void c() {
        a("PRO");
    }

    public void b(m mVar) {
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.b.b();
    }

    public boolean a(Context context) {
        return Build.VERSION.SDK_INT < 30 || ContextCompat.checkSelfPermission(context, "android.permission.QUERY_ALL_PACKAGES") == 0;
    }

    public boolean a() {
        return k.isAlive();
    }

    public void a(List<f> list, String str, br.com.topaz.o.g gVar) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.d = new m();
        for (f fVar : list) {
            String strG = fVar.g();
            br.com.topaz.l0.d dVarA = br.com.topaz.l0.d.a(fVar, this.i);
            dVarA.j("");
            if (gVar.Q().b() && (!gVar.Q().c() || (dVarA.f() != "1" && dVarA.f() != "2" && !Boolean.valueOf((String) dVarA.d()).booleanValue()))) {
                try {
                    Thread.sleep(gVar.Q().a());
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                dVarA.j(this.c.b(strG));
            }
            this.e.a(strG, dVarA);
            this.d.a(strG, dVarA);
        }
        this.e.d();
        this.d.a("6", str);
        b(this.d);
    }

    public void a(String str) {
        if (d()) {
            Thread thread = k;
            if (thread == null || !thread.isAlive()) {
                Thread thread2 = new Thread(new a(str));
                k = thread2;
                thread2.start();
            }
        }
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public List<f> a(List<f> list) {
        ArrayList arrayList = new ArrayList();
        for (f fVar : list) {
            String strG = fVar.g();
            fVar.a(this.h.a(strG));
            fVar.c(this.h.c(strG));
            fVar.g(this.h.d(strG));
            try {
                if (this.f.l().y0()) {
                    fVar.a(this.h.b(strG));
                }
            } catch (Exception unused) {
            }
            br.com.topaz.l0.c cVar = this.e;
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append(".");
            sb.append(this.j.b(fVar.i()));
            if (!cVar.a(sb.toString(), fVar.a(), fVar.f(), fVar.l())) {
                arrayList.add(fVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> b(List<f> list) {
        List<String> listA = this.e.a();
        for (f fVar : list) {
            String strG = fVar.g();
            br.com.topaz.l0.c cVar = this.e;
            StringBuilder sb = new StringBuilder();
            sb.append(strG);
            sb.append(".");
            sb.append(this.j.b(fVar.i()));
            if (cVar.d(sb.toString())) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(strG);
                sb2.append(".");
                sb2.append(this.j.b(fVar.i()));
                listA.remove(sb2.toString());
            }
        }
        return listA;
    }

    class a implements Runnable {
        final /* synthetic */ String a;

        @Override // java.lang.Runnable
        public void run() {
            try {
                c.this.e.c();
                br.com.topaz.o.g gVarL = c.this.f.l();
                List<f> listB = this.a.equals("PRO") ? c.this.c.b() : c.this.c.a();
                List<f> listA = c.this.a(listB);
                List<String> listB2 = c.this.b(listB);
                if (gVarL.K() <= 0) {
                    c.this.a(listA, this.a, gVarL);
                    c.this.c(listB2);
                    return;
                }
                int iK = gVarL.K();
                int size = listA.size();
                int i = size / iK;
                int i2 = iK;
                int i3 = 0;
                for (int i4 = 0; i4 < i + 1; i4++) {
                    List<f> listSubList = listA.subList(i3, i2 < size ? i2 : size);
                    i3 += iK;
                    i2 += iK;
                    c.this.a(listSubList, this.a, gVarL);
                }
                int size2 = listB2.size();
                int i5 = size2 / iK;
                int i6 = iK;
                int i7 = 0;
                for (int i8 = 0; i8 < i5 + 1; i8++) {
                    List<String> listSubList2 = listB2.subList(i7, i6 < size2 ? i6 : size2);
                    i7 += iK;
                    i6 += iK;
                    c.this.c(listSubList2);
                }
            } catch (Exception e) {
                c.this.i.b(e, "011");
            }
        }

        a(String str) {
            this.a = str;
        }
    }

    public c(Context context, b bVar, br.com.topaz.l0.a aVar, br.com.topaz.l0.c cVar, g0 g0Var, br.com.topaz.w0.d dVar, d dVar2, br.com.topaz.k0.a aVar2) {
        this.a = context;
        this.b = bVar;
        this.c = aVar;
        this.e = cVar;
        this.f = g0Var;
        this.g = dVar;
        this.h = dVar2;
        this.i = new OFDException(this.f);
        this.j = aVar2;
    }
}
