package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.ObjectAnimator;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Runnable {
    public final /* synthetic */ ObjectAnimator a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.resume();
    }

    public y(ObjectAnimator objectAnimator) {
        this.a = objectAnimator;
    }
}
