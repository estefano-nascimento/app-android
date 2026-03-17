package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes4.dex */
final class zabo implements Runnable {
    final /* synthetic */ zabp zaa;

    @Override // java.lang.Runnable
    public final void run() {
        zabq zabqVar = this.zaa.zaa;
        zabqVar.zac.disconnect(String.valueOf(zabqVar.zac.getClass().getName()).concat(" disconnecting because it was signed out."));
    }

    zabo(zabp zabpVar) {
        this.zaa = zabpVar;
    }
}
