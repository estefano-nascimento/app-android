package br.com.topaz.heartbeat.nestedvirtualization;

import br.com.topaz.e0.f;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class b extends br.com.topaz.d1.a {
    private final g0 b;
    private final OFDException c;
    private f d;
    private final EmulatedCameraDetectorWrapper e;
    private final PreferenceStorage f;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            c();
            if (this.d.c()) {
                a aVarS0 = this.f.s0();
                if (jCurrentTimeMillis > aVarS0.c() + ((long) this.d.b())) {
                    aVarS0.a(this.e.a());
                    aVarS0.a(jCurrentTimeMillis);
                }
                aVarS0.b(jCurrentTimeMillis);
                this.f.a(aVarS0);
            }
        } catch (Exception e) {
            this.c.b(e, "292");
        }
    }

    private void c() {
        try {
            this.d = this.b.l().r();
        } catch (Exception unused) {
            this.d = new f();
        }
    }

    public b(br.com.topaz.x.a aVar, g0 g0Var, OFDException oFDException, PreferenceStorage preferenceStorage, EmulatedCameraDetectorWrapper emulatedCameraDetectorWrapper) {
        super(aVar);
        this.e = emulatedCameraDetectorWrapper;
        this.b = g0Var;
        this.c = oFDException;
        this.f = preferenceStorage;
    }
}
