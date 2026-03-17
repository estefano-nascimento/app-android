package br.com.topaz.e;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.AntiTamperWrapper;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class b extends br.com.topaz.d1.a {
    private final AntiTamperWrapper b;
    private final g0 c;
    private final OFDException d;
    private final Context e;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            a aVarC = this.c.l().c();
            if (aVarC.c()) {
                String str = this.e.getApplicationInfo().nativeLibraryDir;
                for (String str2 : aVarC.a()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(str);
                    sb.append("/");
                    sb.append(str2);
                    this.b.a(sb.toString(), aVarC.b());
                }
            }
        } catch (Exception e) {
            this.d.b(e, "236");
        }
    }

    public b(br.com.topaz.x.a aVar, Context context, AntiTamperWrapper antiTamperWrapper, g0 g0Var, OFDException oFDException) {
        super(aVar);
        this.b = antiTamperWrapper;
        this.c = g0Var;
        this.d = oFDException;
        this.e = context;
    }
}
