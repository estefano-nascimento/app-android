package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhw extends zzet implements RandomAccess, zzhx {

    @Deprecated
    public static final zzhx zza;
    private static final zzhw zzb;
    private final List zzc;

    static {
        zzhw zzhwVar = new zzhw(false);
        zzb = zzhwVar;
        zza = zzhwVar;
    }

    public zzhw() {
        this(10);
    }

    private static String zzj(Object obj) {
        return obj instanceof String ? (String) obj : obj instanceof zzfi ? ((zzfi) obj).zzn(zzhn.zzb) : zzhn.zzd((byte[]) obj);
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i, Object obj) {
        zza();
        this.zzc.add(i, (String) obj);
        this.modCount++;
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        zza();
        if (collection instanceof zzhx) {
            collection = ((zzhx) collection).zzh();
        }
        boolean zAddAll = this.zzc.addAll(i, collection);
        this.modCount++;
        return zAddAll;
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        zza();
        this.zzc.clear();
        this.modCount++;
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object remove(int i) {
        zza();
        Object objRemove = this.zzc.remove(i);
        this.modCount++;
        return zzj(objRemove);
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractList, java.util.List
    public final /* synthetic */ Object set(int i, Object obj) {
        zza();
        return zzj(this.zzc.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc.size();
    }

    @Override // com.google.android.recaptcha.internal.zzhm
    public final /* synthetic */ zzhm zzd(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.zzc);
        return new zzhw(arrayList);
    }

    @Override // com.google.android.recaptcha.internal.zzhx
    public final zzhx zze() {
        return zzc() ? new zzkb(this) : this;
    }

    @Override // com.google.android.recaptcha.internal.zzhx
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
        if (obj instanceof zzfi) {
            zzfi zzfiVar = (zzfi) obj;
            String strZzn = zzfiVar.zzn(zzhn.zzb);
            if (zzfiVar.zzj()) {
                this.zzc.set(i, strZzn);
            }
            return strZzn;
        }
        byte[] bArr = (byte[]) obj;
        String strZzd = zzhn.zzd(bArr);
        if (zzkl.zze(bArr)) {
            this.zzc.set(i, strZzd);
        }
        return strZzd;
    }

    @Override // com.google.android.recaptcha.internal.zzhx
    public final List zzh() {
        return Collections.unmodifiableList(this.zzc);
    }

    @Override // com.google.android.recaptcha.internal.zzhx
    public final void zzi(zzfi zzfiVar) {
        zza();
        this.zzc.add(zzfiVar);
        this.modCount++;
    }

    public zzhw(int i) {
        ArrayList arrayList = new ArrayList(i);
        super(true);
        this.zzc = arrayList;
    }

    private zzhw(ArrayList arrayList) {
        super(true);
        this.zzc = arrayList;
    }

    private zzhw(boolean z) {
        super(false);
        this.zzc = Collections.emptyList();
    }

    @Override // com.google.android.recaptcha.internal.zzet, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
