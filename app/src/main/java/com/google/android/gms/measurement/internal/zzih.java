package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.zzqx;

/* JADX INFO: loaded from: classes5.dex */
final class zzih implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ Uri zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzii zze;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleZzs;
        zzii zziiVar = this.zze;
        boolean z = this.zza;
        Uri uri = this.zzb;
        String str = this.zzc;
        String str2 = this.zzd;
        zziiVar.zza.zzg();
        try {
            zzlo zzloVarZzv = zziiVar.zza.zzt.zzv();
            zzqx.zzc();
            boolean zZzs = zziiVar.zza.zzt.zzf().zzs(null, zzeh.zzav);
            if (TextUtils.isEmpty(str2)) {
                bundleZzs = null;
            } else {
                if (!str2.contains("gclid") && !str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_id") && !str2.contains("dclid") && !str2.contains("srsltid")) {
                    if (zZzs && str2.contains("sfmc_id")) {
                        zZzs = true;
                    }
                    zzloVarZzv.zzt.zzaA().zzc().zza("Activity created with data 'referrer' without required params");
                    bundleZzs = null;
                }
                bundleZzs = zzloVarZzv.zzs(Uri.parse("https://google.com/search?".concat(String.valueOf(str2))), zZzs);
                if (bundleZzs != null) {
                    bundleZzs.putString("_cis", "referrer");
                }
            }
            if (z) {
                zzlo zzloVarZzv2 = zziiVar.zza.zzt.zzv();
                zzqx.zzc();
                Bundle bundleZzs2 = zzloVarZzv2.zzs(uri, zziiVar.zza.zzt.zzf().zzs(null, zzeh.zzav));
                if (bundleZzs2 != null) {
                    bundleZzs2.putString("_cis", "intent");
                    if (!bundleZzs2.containsKey("gclid") && bundleZzs != null && bundleZzs.containsKey("gclid")) {
                        bundleZzs2.putString("_cer", String.format("gclid=%s", bundleZzs.getString("gclid")));
                    }
                    zziiVar.zza.zzG(str, "_cmp", bundleZzs2);
                    zziiVar.zza.zzb.zza(str, bundleZzs2);
                }
            }
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            zziiVar.zza.zzt.zzaA().zzc().zzb("Activity created with referrer", str2);
            if (zziiVar.zza.zzt.zzf().zzs(null, zzeh.zzaa)) {
                if (bundleZzs != null) {
                    zziiVar.zza.zzG(str, "_cmp", bundleZzs);
                    zziiVar.zza.zzb.zza(str, bundleZzs);
                } else {
                    zziiVar.zza.zzt.zzaA().zzc().zzb("Referrer does not contain valid parameters", str2);
                }
                zziiVar.zza.zzW(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", null, true);
                return;
            }
            if (!str2.contains("gclid") || (!str2.contains("utm_campaign") && !str2.contains("utm_source") && !str2.contains("utm_medium") && !str2.contains("utm_term") && !str2.contains("utm_content"))) {
                zziiVar.zza.zzt.zzaA().zzc().zza("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                zziiVar.zza.zzW(TtmlNode.TEXT_EMPHASIS_AUTO, "_ldl", str2, true);
            }
        } catch (RuntimeException e) {
            zziiVar.zza.zzt.zzaA().zzd().zzb("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }

    zzih(zzii zziiVar, boolean z, Uri uri, String str, String str2) {
        this.zze = zziiVar;
        this.zza = z;
        this.zzb = uri;
        this.zzc = str;
        this.zzd = str2;
    }
}
