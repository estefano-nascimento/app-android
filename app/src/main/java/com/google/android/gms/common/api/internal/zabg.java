package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes9.dex */
abstract class zabg {
    private final zabf zaa;

    protected abstract void zaa();

    public final void zab(zabi zabiVar) {
        zabiVar.zai.lock();
        try {
            if (zabiVar.zan == this.zaa) {
                zaa();
            }
        } finally {
            zabiVar.zai.unlock();
        }
    }

    protected zabg(zabf zabfVar) {
        this.zaa = zabfVar;
    }
}
