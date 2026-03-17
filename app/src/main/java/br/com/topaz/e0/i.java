package br.com.topaz.e0;

import android.content.Context;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class i extends br.com.topaz.d1.a {
    private final Context b;
    private final j c;
    private final PreferenceStorage d;
    private final u e;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (this.c.c()) {
                g gVarJ = this.d.j();
                if (System.currentTimeMillis() - gVarJ.a() < this.c.b()) {
                    return;
                }
                gVarJ.a(!Pattern.compile(String.format(this.e.a(208), this.b.getPackageName())).matcher(this.b.getFilesDir().getAbsolutePath()).find());
                gVarJ.a(System.currentTimeMillis());
                this.d.a(gVarJ);
            }
        } catch (Exception unused) {
        }
    }

    public i(br.com.topaz.x.a aVar, Context context, j jVar, PreferenceStorage preferenceStorage, u uVar) {
        super(aVar);
        this.b = context;
        this.c = jVar;
        this.d = preferenceStorage;
        this.e = uVar;
    }
}
