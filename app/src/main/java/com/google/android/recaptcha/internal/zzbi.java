package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbi {
    private final Map zza;
    private final Set zzb;
    private final Map zzc;

    public zzbi() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zza = linkedHashMap;
        this.zzb = new LinkedHashSet();
        this.zzc = linkedHashMap;
    }

    private final List zzi(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(zza((zznl) it.next()));
        }
        return arrayList;
    }

    public final Object zza(zznl zznlVar) throws zzs {
        int iZzN = zznlVar.zzN();
        if (iZzN == 0) {
            throw null;
        }
        switch (iZzN - 1) {
            case 0:
                return this.zza.get(Integer.valueOf(zznlVar.zzi()));
            case 1:
                return Boolean.valueOf(zznlVar.zzL());
            case 2:
                byte[] bArrZzo = zznlVar.zzH().zzo();
                if (bArrZzo.length == 1) {
                    return Byte.valueOf(bArrZzo[0]);
                }
                throw new zzs(4, 6, null);
            case 3:
                String strZzJ = zznlVar.zzJ();
                if (strZzJ.length() == 1) {
                    return Character.valueOf(strZzJ.charAt(0));
                }
                throw new zzs(4, 6, null);
            case 4:
                int iZzj = zznlVar.zzj();
                if (iZzj < -32768 || iZzj > 32767) {
                    throw new zzs(4, 6, null);
                }
                return Short.valueOf((short) iZzj);
            case 5:
                return Integer.valueOf(zznlVar.zzk());
            case 6:
            case 8:
                throw new zzs(4, 6, null);
            case 7:
                return Long.valueOf(zznlVar.zzG());
            case 9:
                return Float.valueOf(zznlVar.zzg());
            case 10:
                return Double.valueOf(zznlVar.zzf());
            case 11:
                return zznlVar.zzK();
            case 12:
                return null;
            default:
                throw new zzs(4, 5, null);
        }
    }

    public final Object zzb(int i) {
        return this.zza.remove(Integer.valueOf(i));
    }

    public final void zzd() {
        this.zza.clear();
    }

    public final void zze(int i, Object obj) {
        zzf(173, obj);
        this.zzb.add(173);
    }

    public final void zzf(int i, Object obj) {
        this.zza.put(Integer.valueOf(i), obj);
    }

    public final Class[] zzg(List list) {
        List listZzi = zzi(list);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listZzi, 10));
        Iterator it = listZzi.iterator();
        while (it.hasNext()) {
            arrayList.add(zzbg.zza(it.next()));
        }
        return (Class[]) arrayList.toArray(new Class[0]);
    }

    public final Object[] zzh(List list) {
        return zzi(list).toArray(new Object[0]);
    }

    public final Map zzc() {
        return this.zzc;
    }
}
