package br.com.topaz.h;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    private br.com.topaz.p0.a a;

    /* JADX INFO: renamed from: br.com.topaz.h.a$a, reason: collision with other inner class name */
    class C0104a extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            a.this.a.a();
        }

        C0104a() {
        }
    }

    public void a() {
        new C0104a().start();
    }

    public a(br.com.topaz.p0.a aVar) {
        this.a = aVar;
    }
}
