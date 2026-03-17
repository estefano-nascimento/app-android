package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class zzpa extends zzjv {
    private static final Set<String> zza = new HashSet(Arrays.asList("GET", "HEAD", "POST", "PUT"));
    private final zzha zzb;

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        HashMap map;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(zzqwVarArr.length == 1);
        Preconditions.checkArgument(zzqwVarArr[0] instanceof zzre);
        zzqw<?> zzqwVarZzb = zzqwVarArr[0].zzb("url");
        Preconditions.checkArgument(zzqwVarZzb instanceof zzrh);
        String strZzk = ((zzrh) zzqwVarZzb).zzk();
        zzqw<?> zzqwVarZzb2 = zzqwVarArr[0].zzb("method");
        if (zzqwVarZzb2 == zzra.zze) {
            zzqwVarZzb2 = new zzrh("GET");
        }
        Preconditions.checkArgument(zzqwVarZzb2 instanceof zzrh);
        String strZzk2 = ((zzrh) zzqwVarZzb2).zzk();
        Preconditions.checkArgument(zza.contains(strZzk2));
        zzqw<?> zzqwVarZzb3 = zzqwVarArr[0].zzb("uniqueId");
        Preconditions.checkArgument(zzqwVarZzb3 == zzra.zze || zzqwVarZzb3 == zzra.zzd || (zzqwVarZzb3 instanceof zzrh));
        String strZzk3 = (zzqwVarZzb3 == zzra.zze || zzqwVarZzb3 == zzra.zzd) ? null : ((zzrh) zzqwVarZzb3).zzk();
        zzqw<?> zzqwVarZzb4 = zzqwVarArr[0].zzb("headers");
        Preconditions.checkArgument(zzqwVarZzb4 == zzra.zze || (zzqwVarZzb4 instanceof zzre));
        HashMap map2 = new HashMap();
        if (zzqwVarZzb4 == zzra.zze) {
            map = null;
        } else {
            for (Map.Entry<String, zzqw<?>> entry : ((zzre) zzqwVarZzb4).zzi().entrySet()) {
                String key = entry.getKey();
                zzqw<?> value = entry.getValue();
                if (value instanceof zzrh) {
                    map2.put(key, ((zzrh) value).zzk());
                } else {
                    zzhl.zze(String.format("Ignore the non-string value of header key %s.", key));
                }
            }
            map = map2;
        }
        zzqw<?> zzqwVarZzb5 = zzqwVarArr[0].zzb("body");
        Preconditions.checkArgument(zzqwVarZzb5 == zzra.zze || (zzqwVarZzb5 instanceof zzrh));
        String strZzk4 = zzqwVarZzb5 != zzra.zze ? ((zzrh) zzqwVarZzb5).zzk() : null;
        if ((strZzk2.equals("GET") || strZzk2.equals("HEAD")) && strZzk4 != null) {
            zzhl.zze(String.format("Body of %s hit will be ignored: %s.", strZzk2, strZzk4));
        }
        this.zzb.zzb(strZzk, strZzk2, strZzk3, map, strZzk4);
        zzhl.zzd(String.format("QueueRequest:\n  url = %s,\n  method = %s,\n  uniqueId = %s,\n  headers = %s,\n  body = %s", strZzk, strZzk2, strZzk3, map, strZzk4));
        return zzra.zze;
    }

    public zzpa(zzha zzhaVar) {
        this.zzb = zzhaVar;
    }
}
