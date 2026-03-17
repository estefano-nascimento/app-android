package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.TrafficStats;
import com.dynatrace.android.callback.Callback;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzaz {
    public static final zzaz zza = new zzaz();
    private static Set zzb;
    private static Set zzc;
    private static Long zzd;
    private static int zze;

    public static final void zza(zzmi zzmiVar) {
        zzb = CollectionsKt.toSet(zzmiVar.zzf().zzi());
        zzc = CollectionsKt.toSet(zzmiVar.zzg().zzi());
    }

    private static final boolean zzd(String str, Set set) {
        Iterator it = StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null).iterator();
        String strConcat = "";
        while (it.hasNext()) {
            String strConcat2 = strConcat.concat(String.valueOf((String) it.next()));
            if (set.contains(strConcat2)) {
                return true;
            }
            strConcat = strConcat2.concat(".");
        }
        return false;
    }

    public static final boolean zzc(String str) {
        Set set = zzb;
        if (set == null || zzc == null) {
            if (zzd == null) {
                zzd = Long.valueOf(System.currentTimeMillis());
            }
            zze++;
            return true;
        }
        Intrinsics.checkNotNull(set, "");
        if (set.isEmpty()) {
            return true;
        }
        Set set2 = zzc;
        Intrinsics.checkNotNull(set2, "");
        if (zzd(str, set2)) {
            return false;
        }
        return zzd(str, set);
    }

    public static final Object zzb(String str, String str2, String str3, String str4, Context context, zzq zzqVar, Continuation continuation) {
        zzh zzhVar;
        String message;
        if (zzb != null && zzc != null) {
            return Unit.INSTANCE;
        }
        try {
            zzai.zzb(new zzaf(zzln.FETCH_ALLOWLIST, str3, str4, str4, null), str, new zzr());
            zzhVar = null;
            zzd = null;
            zze = 0;
            String strZzb = zzqVar.zzb();
            String strEncode = URLEncoder.encode(str, "UTF-8");
            String strEncode2 = URLEncoder.encode("18.2.1", "UTF-8");
            String strEncode3 = URLEncoder.encode(str2, "UTF-8");
            String strEncode4 = URLEncoder.encode(zzt.zzb(), "UTF-8");
            StringBuilder sb = new StringBuilder();
            sb.append(strZzb);
            sb.append("?k=");
            sb.append(strEncode);
            sb.append("&msv=");
            sb.append(strEncode2);
            sb.append("&mst=");
            sb.append(strEncode3);
            sb.append("&mov=");
            sb.append(strEncode4);
            URL url = new URL(sb.toString());
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            URLConnection uRLConnectionOpenConnection = url.openConnection();
            Callback.openConnection(uRLConnectionOpenConnection);
            Intrinsics.checkNotNull(uRLConnectionOpenConnection, "");
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) uRLConnectionOpenConnection;
            httpsURLConnection.setRequestMethod("GET");
            httpsURLConnection.setDoInput(true);
            httpsURLConnection.setRequestProperty("Accept", "application/x-protobuffer");
            httpsURLConnection.connect();
            try {
                if (Callback.getResponseCode(httpsURLConnection) == 200) {
                    zza(zzmi.zzj(Callback.getInputStream((HttpURLConnection) httpsURLConnection)));
                    zzai.zza(new zzaf(zzln.FETCH_ALLOWLIST, str3, str4, str4, null), zzd, zze);
                    zzai.zzc(new zzaf(zzln.FETCH_ALLOWLIST, str3, str4, str4, null), context, zzqVar);
                    message = null;
                } else {
                    zzh zzhVar2 = new zzh(zzf.zzk, new zzd(Callback.getResponseCode(httpsURLConnection)));
                    Boxing.boxInt(Callback.getResponseCode(httpsURLConnection));
                    message = null;
                    zzhVar = zzhVar2;
                }
            } catch (Exception e) {
                e = e;
                zzhVar = e instanceof MalformedURLException ? new zzh(zzf.zze, zzd.zzc) : e instanceof zzhp ? new zzh(zzf.zze, zzd.zzS) : e instanceof IOException ? new zzh(zzf.zze, zzd.zzR) : new zzh(zzf.zzb, zzd.zzb);
                message = e.getMessage();
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (zzhVar != null) {
            zzai.zzd(new zzaf(zzln.FETCH_ALLOWLIST, str3, str4, str4, null), String.valueOf(zzhVar.zzb().zza()), zzhVar.zza().zza(), context, zzqVar, message);
        }
        return Unit.INSTANCE;
    }

    private zzaz() {
    }
}
