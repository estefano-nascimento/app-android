package br.com.topaz.i;

/* JADX INFO: loaded from: classes2.dex */
public class q {
    private final br.com.topaz.f1.u a;
    private final s b;

    public v a(String str, int i) {
        for (v vVar : this.b.a()) {
            if (a(vVar, str, i)) {
                return vVar;
            }
        }
        return null;
    }

    private boolean a(v vVar, String str, int i) {
        int iC = vVar.c();
        return (i == iC || iC == 0) && this.a.a(vVar.b(), str);
    }

    public q(br.com.topaz.f1.u uVar, s sVar) {
        this.a = uVar;
        this.b = sVar;
    }
}
