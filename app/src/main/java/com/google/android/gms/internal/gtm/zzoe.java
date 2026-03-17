package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoe extends zzjv {
    private static final void zzb(Set<Character> set, String str) {
        for (int i = 0; i < str.length(); i++) {
            set.add(Character.valueOf(str.charAt(i)));
        }
    }

    private static final String zzc(String str, int i, Set<Character> set) {
        if (i == 1) {
            try {
                return URLEncoder.encode(str, "UTF-8").replaceAll("\\+", "%20");
            } catch (UnsupportedEncodingException unused) {
                return str;
            }
        }
        if (i != 2) {
            return str;
        }
        String strReplace = str.replace("\\", "\\\\");
        Iterator<Character> it = set.iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            String strValueOf = String.valueOf(string);
            strReplace = strReplace.replace(string, strValueOf.length() != 0 ? "\\".concat(strValueOf) : new String("\\"));
        }
        return strReplace;
    }

    @Override // com.google.android.gms.internal.gtm.zzjv
    protected final zzqw<?> zza(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        boolean z = true;
        Preconditions.checkArgument(true);
        int length = zzqwVarArr.length;
        Preconditions.checkArgument(length > 0);
        zzqw<?> zzqwVar = zzqwVarArr[0];
        zzqw<?> zzqwVar2 = length > 1 ? zzqwVarArr[1] : zzra.zze;
        int i = 2;
        String strZzd = (length <= 2 || zzqwVarArr[2] == zzra.zze) ? "" : zzju.zzd(zzqwVarArr[2]);
        String strZzd2 = (length <= 3 || zzqwVarArr[3] == zzra.zze) ? "=" : zzju.zzd(zzqwVarArr[3]);
        HashSet hashSet = null;
        if (zzqwVar2 != zzra.zze) {
            Preconditions.checkArgument(zzqwVar2 instanceof zzrh);
            if ("url".equals(zzqwVar2.zzc())) {
                i = 1;
            } else {
                if (!"backslash".equals(zzqwVar2.zzc())) {
                    return new zzrh("");
                }
                hashSet = new HashSet();
                zzb(hashSet, strZzd);
                zzb(hashSet, strZzd2);
                hashSet.remove('\\');
            }
        } else {
            i = 0;
        }
        StringBuilder sb = new StringBuilder();
        if (zzqwVar instanceof zzrd) {
            for (zzqw<?> zzqwVar3 : ((zzrd) zzqwVar).zzk()) {
                if (!z) {
                    sb.append(strZzd);
                }
                sb.append(zzc(zzju.zzd(zzqwVar3), i, hashSet));
                z = false;
            }
        } else if (zzqwVar instanceof zzre) {
            Map<String, zzqw<?>> mapZzi = ((zzre) zzqwVar).zzi();
            for (String str : mapZzi.keySet()) {
                if (!z) {
                    sb.append(strZzd);
                }
                String strZzd3 = zzju.zzd(mapZzi.get(str));
                sb.append(zzc(str, i, hashSet));
                sb.append(strZzd2);
                sb.append(zzc(strZzd3, i, hashSet));
                z = false;
            }
        } else {
            sb.append(zzc(zzju.zzd(zzqwVar), i, hashSet));
        }
        return new zzrh(sb.toString());
    }
}
