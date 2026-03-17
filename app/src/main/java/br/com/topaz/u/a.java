package br.com.topaz.u;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.EmulatorDetectionWrapper;
import br.com.topaz.o.g0;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class a implements b {
    private static final AtomicBoolean e = new AtomicBoolean();
    private final g0 a;
    private final OFDException b;
    private final EmulatorDetectionWrapper c;
    private final PreferenceStorage d;

    @Override // br.com.topaz.u.b
    public List<String> a() {
        try {
            c cVarS = this.a.l().s();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jP = this.d.P();
            if (cVarS.c() && jCurrentTimeMillis - jP > cVarS.a()) {
                AtomicBoolean atomicBoolean = e;
                if (atomicBoolean.getAndSet(true)) {
                    return new ArrayList();
                }
                List<String> listA = this.c.a();
                this.d.a(System.currentTimeMillis());
                atomicBoolean.set(false);
                return listA.size() > cVarS.b() ? listA.subList(0, cVarS.b()) : listA;
            }
        } catch (Exception e2) {
            this.b.b(e2, "258");
        }
        return new ArrayList();
    }

    public a(g0 g0Var, EmulatorDetectionWrapper emulatorDetectionWrapper, OFDException oFDException, PreferenceStorage preferenceStorage) {
        this.a = g0Var;
        this.c = emulatorDetectionWrapper;
        this.b = oFDException;
        this.d = preferenceStorage;
    }
}
