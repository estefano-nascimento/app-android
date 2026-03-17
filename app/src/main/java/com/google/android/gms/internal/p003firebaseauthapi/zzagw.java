package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
public final class zzagw extends zzaeq implements RandomAccess, zzagx {

    @Deprecated
    public static final zzagx zza;
    private static final zzagw zzb;
    private final List zzc;

    static {
        zzagw zzagwVar = new zzagw(false);
        zzb = zzagwVar;
        zza = zzagwVar;
    }

    public zzagw() {
        this(10);
    }

    private static String zzj(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzaff ? ((zzaff) obj).zzo(zzagq.zzb) : zzagq.zzd((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        zza();
        this.zzc.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        zza();
        if (collection instanceof zzagx) {
            collection = ((zzagx) collection).zzh();
        }
        boolean zAddAll = this.zzc.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        this.modCount++;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zza();
        Object objRemove = this.zzc.remove(i);
        this.modCount++;
        return zzj(objRemove);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        zza();
        return zzj(this.zzc.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagp
    public final /* synthetic */ zzagp zzd(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.zzc);
        return new zzagw(arrayList);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final zzagx zze() {
        return zzc() ? new zzaix(this) : this;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final Object zzf(int i) {
        return this.zzc.get(i);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.zzc.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof zzaff) {
            zzaff zzaffVar = (zzaff) obj;
            String strZzo = zzaffVar.zzo(zzagq.zzb);
            if (zzaffVar.zzk()) {
                this.zzc.set(i, strZzo);
            }
            return strZzo;
        }
        byte[] bArr = (byte[]) obj;
        String strZzd = zzagq.zzd(bArr);
        if (zzajh.zze(bArr)) {
            this.zzc.set(i, strZzd);
        }
        return strZzd;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzagx
    public final void zzi(zzaff zzaffVar) {
        zza();
        this.zzc.add(zzaffVar);
        this.modCount++;
    }

    public zzagw(int i) {
        ArrayList arrayList = new ArrayList(i);
        super(true);
        this.zzc = arrayList;
    }

    private zzagw(ArrayList arrayList) {
        super(true);
        this.zzc = arrayList;
    }

    private zzagw(boolean z) {
        super(false);
        this.zzc = Collections.emptyList();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaeq, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
