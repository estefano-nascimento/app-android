package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbq implements zzca {
    public static final zzbq zza = new zzbq();

    private static final boolean zzb(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Boolean.valueOf(((zznl) it.next()).zzM()));
        }
        return !arrayList.contains(Boolean.FALSE);
    }

    @Override // com.google.android.recaptcha.internal.zzca
    public final void zza(int i, zzbh zzbhVar, zznl... zznlVarArr) throws zzs {
        if (!zzb(ArraysKt.toList(zznlVarArr))) {
            throw new zzs(4, 5, null);
        }
        for (zznl zznlVar : zznlVarArr) {
            zzbhVar.zze().zzb(zznlVar.zzi());
        }
    }

    private zzbq() {
    }
}
