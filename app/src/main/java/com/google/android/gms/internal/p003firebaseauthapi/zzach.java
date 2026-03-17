package com.google.android.gms.internal.p003firebaseauthapi;

import androidx.collection.ArrayMap;
import com.dynatrace.android.agent.Global;
import com.google.firebase.FirebaseApp;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zzach {
    private static final Map zza = new ArrayMap();
    private static final Map zzb = new ArrayMap();

    public static String zza(String str) {
        zzacf zzacfVar;
        Map map = zza;
        synchronized (map) {
            zzacfVar = (zzacf) map.get(str);
        }
        if (zzacfVar != null) {
            return zzh(zzacfVar.zzb(), zzacfVar.zza(), zzacfVar.zzb().contains(Global.COLON)).concat("emulator/auth/handler");
        }
        throw new IllegalStateException("Tried to get the emulator widget endpoint, but no emulator endpoint overrides found.");
    }

    public static String zzb(String str) {
        zzacf zzacfVar;
        Map map = zza;
        synchronized (map) {
            zzacfVar = (zzacf) map.get(str);
        }
        return (zzacfVar != null ? "".concat(zzh(zzacfVar.zzb(), zzacfVar.zza(), zzacfVar.zzb().contains(Global.COLON))) : "https://").concat("www.googleapis.com/identitytoolkit/v3/relyingparty");
    }

    public static String zzc(String str) {
        zzacf zzacfVar;
        Map map = zza;
        synchronized (map) {
            zzacfVar = (zzacf) map.get(str);
        }
        return (zzacfVar != null ? "".concat(zzh(zzacfVar.zzb(), zzacfVar.zza(), zzacfVar.zzb().contains(Global.COLON))) : "https://").concat("identitytoolkit.googleapis.com/v2");
    }

    public static String zzd(String str) {
        zzacf zzacfVar;
        Map map = zza;
        synchronized (map) {
            zzacfVar = (zzacf) map.get(str);
        }
        return (zzacfVar != null ? "".concat(zzh(zzacfVar.zzb(), zzacfVar.zza(), zzacfVar.zzb().contains(Global.COLON))) : "https://").concat("securetoken.googleapis.com/v1");
    }

    public static void zze(String str, zzacg zzacgVar) {
        Map map = zzb;
        synchronized (map) {
            if (map.containsKey(str)) {
                ((List) map.get(str)).add(new WeakReference(zzacgVar));
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new WeakReference(zzacgVar));
                map.put(str, arrayList);
            }
        }
    }

    public static void zzf(FirebaseApp firebaseApp, String str, int i) {
        String apiKey = firebaseApp.getOptions().getApiKey();
        Map map = zza;
        synchronized (map) {
            map.put(apiKey, new zzacf(str, i));
        }
        Map map2 = zzb;
        synchronized (map2) {
            if (map2.containsKey(apiKey)) {
                Iterator it = ((List) map2.get(apiKey)).iterator();
                boolean z = false;
                while (it.hasNext()) {
                    zzacg zzacgVar = (zzacg) ((WeakReference) it.next()).get();
                    if (zzacgVar != null) {
                        zzacgVar.zzj();
                        z = true;
                    }
                }
                if (!z) {
                    zza.remove(apiKey);
                }
            }
        }
    }

    public static boolean zzg(FirebaseApp firebaseApp) {
        return zza.containsKey(firebaseApp.getOptions().getApiKey());
    }

    private static String zzh(String str, int i, boolean z) {
        if (z) {
            return "http://[" + str + "]:" + i + "/";
        }
        return "http://" + str + Global.COLON + i + "/";
    }
}
