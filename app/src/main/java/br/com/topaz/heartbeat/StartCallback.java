package br.com.topaz.heartbeat;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class StartCallback {
    private static ReentrantLock lock = new ReentrantLock();
    private boolean alreadyReturned = false;

    public abstract void onFailure(int i);

    public abstract void onSuccess(int i);

    public final void innerOnSuccess(int i) {
        lock.lock();
        if (!this.alreadyReturned) {
            onSuccess(i);
            this.alreadyReturned = true;
        }
        lock.unlock();
    }

    public final void innerOnFailure(int i) {
        lock.lock();
        if (!this.alreadyReturned) {
            onFailure(i);
            this.alreadyReturned = true;
        }
        lock.unlock();
    }
}
