package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
final class zzagz extends zzahd {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzagz() {
        super(null);
    }

    private static List zzf(Object obj, long j, int i) {
        List list;
        List list2 = (List) zzajc.zzf(obj, j);
        if (list2.isEmpty()) {
            List zzagwVar = list2 instanceof zzagx ? new zzagw(i) : ((list2 instanceof zzahw) && (list2 instanceof zzagp)) ? ((zzagp) list2).zzd(i) : new ArrayList(i);
            zzajc.zzs(obj, j, zzagwVar);
            return zzagwVar;
        }
        if (zza.isAssignableFrom(list2.getClass())) {
            ArrayList arrayList = new ArrayList(list2.size() + i);
            arrayList.addAll(list2);
            zzajc.zzs(obj, j, arrayList);
            list = arrayList;
        } else {
            if (!(list2 instanceof zzaix)) {
                if (!(list2 instanceof zzahw) || !(list2 instanceof zzagp)) {
                    return list2;
                }
                zzagp zzagpVar = (zzagp) list2;
                if (zzagpVar.zzc()) {
                    return list2;
                }
                zzagp zzagpVarZzd = zzagpVar.zzd(list2.size() + i);
                zzajc.zzs(obj, j, zzagpVarZzd);
                return zzagpVarZzd;
            }
            zzagw zzagwVar2 = new zzagw(list2.size() + i);
            zzagwVar2.addAll(zzagwVar2.size(), (zzaix) list2);
            zzajc.zzs(obj, j, zzagwVar2);
            list = zzagwVar2;
        }
        return list;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final List zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzajc.zzf(obj, j);
        if (list instanceof zzagx) {
            objUnmodifiableList = ((zzagx) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzahw) && (list instanceof zzagp)) {
                zzagp zzagpVar = (zzagp) list;
                if (zzagpVar.zzc()) {
                    zzagpVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzajc.zzs(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzahd
    final void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzajc.zzf(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzajc.zzs(obj, j, list);
    }

    /* synthetic */ zzagz(zzagy zzagyVar) {
        super(null);
    }
}
