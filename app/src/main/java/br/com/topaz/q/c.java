package br.com.topaz.q;

/* JADX INFO: loaded from: classes2.dex */
public class c implements d {
    private br.com.topaz.c.a a;

    @Override // br.com.topaz.q.d
    public String a() {
        return this.a.a();
    }

    public c(br.com.topaz.c.a aVar) {
        if (aVar == null) {
            throw new IllegalArgumentException("'build' parameter can`t be null");
        }
        this.a = aVar;
    }
}
