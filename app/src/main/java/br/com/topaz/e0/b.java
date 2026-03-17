package br.com.topaz.e0;

import br.com.topaz.heartbeat.data.PreferenceStorage;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final PreferenceStorage a;
    private final c b;

    public a a() {
        try {
            a aVarL = this.a.l();
            if (aVarL != null) {
                if (System.currentTimeMillis() - aVarL.b() > this.b.a()) {
                    return null;
                }
            }
            return aVarL;
        } catch (Exception unused) {
            return null;
        }
    }

    public b(PreferenceStorage preferenceStorage, c cVar) {
        this.a = preferenceStorage;
        this.b = cVar;
    }
}
