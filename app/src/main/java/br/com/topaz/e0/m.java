package br.com.topaz.e0;

import br.com.topaz.heartbeat.data.PreferenceStorage;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private final PreferenceStorage a;
    private final n b;

    public l a() {
        try {
            l lVarY = this.a.y();
            if (System.currentTimeMillis() - lVarY.b() > this.b.a()) {
                return null;
            }
            return lVarY;
        } catch (Exception unused) {
            return null;
        }
    }

    public m(PreferenceStorage preferenceStorage, n nVar) {
        this.a = preferenceStorage;
        this.b = nVar;
    }
}
