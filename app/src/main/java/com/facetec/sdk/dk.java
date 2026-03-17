package com.facetec.sdk;

import android.os.AsyncTask;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes4.dex */
public final class dk extends AsyncTask<Void, Void, Void> {
    private static Executor a;
    private static Executor b;
    private Runnable d = null;
    private final Runnable e;

    final dk d(Runnable runnable) {
        this.d = runnable;
        return this;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ Void doInBackground(Void[] voidArr) {
        this.e.run();
        return null;
    }

    @Override // android.os.AsyncTask
    protected final /* synthetic */ void onPostExecute(Void r1) {
        super.onPostExecute(r1);
        Runnable runnable = this.d;
        if (runnable != null) {
            runnable.run();
        }
    }

    private dk(Runnable runnable) {
        this.e = runnable;
    }

    private static Executor d() {
        Executor executor;
        synchronized (dk.class) {
            if (b == null) {
                b = Executors.newCachedThreadPool();
            }
            executor = b;
        }
        return executor;
    }

    private static Executor e() {
        Executor executor;
        synchronized (dk.class) {
            if (a == null) {
                a = Executors.newSingleThreadExecutor();
            }
            executor = a;
        }
        return executor;
    }

    static dk b(Runnable runnable) {
        dk dkVar = new dk(runnable);
        dkVar.executeOnExecutor(e(), new Void[0]);
        return dkVar;
    }

    public static dk e(Runnable runnable) {
        dk dkVar = new dk(runnable);
        dkVar.executeOnExecutor(d(), new Void[0]);
        return dkVar;
    }
}
