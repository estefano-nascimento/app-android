package com.google.android.recaptcha.internal;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class zzhz extends zzid {
    private static final Class zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzhz() {
        super(null);
    }

    private static List zzf(Object obj, long j, int i) {
        AbstractList zzhwVar;
        List list = (List) zzkg.zzf(obj, j);
        if (list.isEmpty()) {
            List zzhwVar2 = list instanceof zzhx ? new zzhw(i) : ((list instanceof zzix) && (list instanceof zzhm)) ? ((zzhm) list).zzd(i) : new ArrayList(i);
            zzkg.zzs(obj, j, zzhwVar2);
            return zzhwVar2;
        }
        if (zza.isAssignableFrom(list.getClass())) {
            zzhwVar = new ArrayList(list.size() + i);
            zzhwVar.addAll(list);
            zzkg.zzs(obj, j, zzhwVar);
        } else {
            if (!(list instanceof zzkb)) {
                if (!(list instanceof zzix) || !(list instanceof zzhm)) {
                    return list;
                }
                zzhm zzhmVar = (zzhm) list;
                if (zzhmVar.zzc()) {
                    return list;
                }
                zzhm zzhmVarZzd = zzhmVar.zzd(list.size() + i);
                zzkg.zzs(obj, j, zzhmVarZzd);
                return zzhmVarZzd;
            }
            zzhwVar = new zzhw(list.size() + i);
            zzhwVar.addAll(zzhwVar.size(), (zzkb) list);
            zzkg.zzs(obj, j, zzhwVar);
        }
        return zzhwVar;
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final List zza(Object obj, long j) {
        return zzf(obj, j, 10);
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final void zzb(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zzkg.zzf(obj, j);
        if (list instanceof zzhx) {
            objUnmodifiableList = ((zzhx) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzix) && (list instanceof zzhm)) {
                zzhm zzhmVar = (zzhm) list;
                if (zzhmVar.zzc()) {
                    zzhmVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zzkg.zzs(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.recaptcha.internal.zzid
    final void zzc(Object obj, Object obj2, long j) {
        List list = (List) zzkg.zzf(obj2, j);
        List listZzf = zzf(obj, j, list.size());
        int size = listZzf.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            listZzf.addAll(list);
        }
        if (size > 0) {
            list = listZzf;
        }
        zzkg.zzs(obj, j, list);
    }

    /* synthetic */ zzhz(zzhy zzhyVar) {
        super(null);
    }
}
