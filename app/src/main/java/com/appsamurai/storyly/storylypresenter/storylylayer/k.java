package com.appsamurai.storyly.storylypresenter.storylylayer;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Runnable {
    public final /* synthetic */ j a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.getPopupEditTextView().requestFocus();
    }

    public k(j jVar) {
        this.a = jVar;
    }
}
