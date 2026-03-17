package br.com.topaz.e0;

import br.com.topaz.heartbeat.data.PreferenceStorage;

/* JADX INFO: loaded from: classes2.dex */
public class h {
    private final PreferenceStorage a;
    private final j b;

    public g a() {
        try {
            g gVarJ = this.a.j();
            if (gVarJ != null) {
                if (System.currentTimeMillis() - gVarJ.a() > this.b.a()) {
                    return null;
                }
            }
            return gVarJ;
        } catch (Exception unused) {
            return null;
        }
    }

    public h(PreferenceStorage preferenceStorage, j jVar) {
        this.a = preferenceStorage;
        this.b = jVar;
    }
}
