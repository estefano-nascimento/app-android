package br.com.topaz.x;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class c implements br.com.topaz.x.a {
    private static c b;
    private ExecutorService a = Executors.newFixedThreadPool(4);

    class a implements Runnable {
        final /* synthetic */ br.com.topaz.d1.b a;

        @Override // java.lang.Runnable
        public void run() {
            this.a.run();
        }

        a(br.com.topaz.d1.b bVar) {
            this.a = bVar;
        }
    }

    @Override // br.com.topaz.x.a
    public void a(br.com.topaz.d1.b bVar) {
        this.a.submit(new a(bVar));
    }

    public static br.com.topaz.x.a a() {
        if (b == null) {
            b = new c();
        }
        return b;
    }

    private c() {
    }
}
