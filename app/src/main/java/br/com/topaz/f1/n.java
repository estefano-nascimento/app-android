package br.com.topaz.f1;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class n {
    private Thread c;
    private final Runnable d;
    private final ReentrantLock e = new ReentrantLock();
    private int a = 1000;
    private long b = System.currentTimeMillis() + 5000;

    public boolean d() {
        try {
            this.e.lock();
            Thread thread = this.c;
            if (thread != null && thread.isAlive()) {
                this.e.unlock();
                return false;
            }
            Thread thread2 = new Thread(new Runnable() { // from class: br.com.topaz.f1.n$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c();
                }
            });
            this.c = thread2;
            thread2.start();
            this.e.unlock();
            return true;
        } catch (Throwable th) {
            this.e.unlock();
            throw th;
        }
    }

    public int b() {
        return this.a;
    }

    public void a(long j) {
        this.b = j;
    }

    public void a(int i) {
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        while (a()) {
            this.d.run();
            try {
                Thread.sleep(b());
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    private boolean a() {
        Thread thread = this.c;
        return thread != null && thread.isAlive() && System.currentTimeMillis() < this.b;
    }

    public n(Runnable runnable) {
        this.d = runnable;
    }
}
