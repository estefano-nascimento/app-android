package br.com.topaz.g0;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    private f a;

    public boolean a(c cVar) {
        if (this.a.r().isEmpty()) {
            return true;
        }
        for (d dVar : this.a.r()) {
            if (dVar.a() <= 0 || (cVar.d().size() > 0 && cVar.d().get(dVar.c()).intValue() >= dVar.a())) {
                return true;
            }
        }
        return false;
    }

    public e(f fVar) {
        this.a = fVar;
    }
}
