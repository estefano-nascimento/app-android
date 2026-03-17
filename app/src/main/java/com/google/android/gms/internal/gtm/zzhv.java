package com.google.android.gms.internal.gtm;

import android.os.RemoteException;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzhv implements zzne {
    final /* synthetic */ zzhz zza;

    @Override // com.google.android.gms.internal.gtm.zzne
    public final Object zza(String str, Map<String, Object> map) {
        try {
            this.zza.zze.zzc(str, map);
            return null;
        } catch (RemoteException e) {
            String strValueOf = String.valueOf(e.getMessage());
            zzhl.zza(strValueOf.length() != 0 ? "Error calling customEvaluator proxy:".concat(strValueOf) : new String("Error calling customEvaluator proxy:"));
            return null;
        }
    }

    /* synthetic */ zzhv(zzhz zzhzVar, zzhu zzhuVar) {
        this.zza = zzhzVar;
    }
}
