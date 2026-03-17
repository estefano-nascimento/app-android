package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class zzjf extends zzjp {
    zzjf(int i) {
        super(i, null);
    }

    @Override // com.google.android.recaptcha.internal.zzjp
    public final void zza() {
        if (!zzj()) {
            for (int i = 0; i < zzb(); i++) {
                ((zzgu) zzg(i).getKey()).zzg();
            }
            Iterator it = zzc().iterator();
            while (it.hasNext()) {
                ((zzgu) ((Map.Entry) it.next()).getKey()).zzg();
            }
        }
        super.zza();
    }
}
