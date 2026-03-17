package br.com.topaz.b0;

import br.com.topaz.b0.h;

/* JADX INFO: loaded from: classes6.dex */
public class f {
    private final h a;

    public interface b {
        void a(String str);

        void onFailure(int i);
    }

    class a implements h.a {
        final /* synthetic */ b a;

        @Override // br.com.topaz.b0.h.a
        public void onFailure(int i) {
            this.a.onFailure(i);
        }

        @Override // br.com.topaz.b0.h.a
        public void a(String str) {
            this.a.a(str);
        }

        a(b bVar) {
            this.a = bVar;
        }
    }

    public void a(b bVar) {
        this.a.a(new a(bVar));
        this.a.a();
    }

    public f(h hVar) {
        this.a = hVar;
    }
}
