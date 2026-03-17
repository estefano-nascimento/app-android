package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzar extends zzak implements Set {

    @CheckForNull
    private transient zzan zza;

    zzar() {
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(@CheckForNull Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    if (containsAll(set)) {
                        return true;
                    }
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzay.zza(this);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzak, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zzd */
    public abstract zzaz iterator();

    public final zzan zzf() {
        zzan zzanVar = this.zza;
        if (zzanVar != null) {
            return zzanVar;
        }
        zzan zzanVarZzg = zzg();
        this.zza = zzanVarZzg;
        return zzanVarZzg;
    }

    zzan zzg() {
        Object[] array = toArray();
        int i = zzan.zzd;
        return zzan.zzg(array, array.length);
    }
}
