package com.facetec.sdk;

import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
final class dg extends TimerTask {
    private final Runnable a;

    dg(Runnable runnable) {
        this.a = runnable;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.a.run();
    }
}
