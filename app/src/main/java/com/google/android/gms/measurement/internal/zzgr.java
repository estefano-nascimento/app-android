package com.google.android.gms.measurement.internal;

import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzpw;
import com.google.android.gms.internal.measurement.zzqr;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
final class zzgr implements Callable {
    final /* synthetic */ zzaw zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzgw zzc;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() throws Exception {
        zzll zzllVar;
        zzh zzhVar;
        com.google.android.gms.internal.measurement.zzga zzgaVar;
        String str;
        Bundle bundle;
        com.google.android.gms.internal.measurement.zzgc zzgcVar;
        String str2;
        zzas zzasVarZzc;
        long j;
        byte[] bArr;
        zzlg zzlgVar;
        this.zzc.zza.zzA();
        zzio zzioVarZzr = this.zzc.zza.zzr();
        zzaw zzawVar = this.zza;
        String str3 = this.zzb;
        zzioVarZzr.zzg();
        zzge.zzO();
        Preconditions.checkNotNull(zzawVar);
        Preconditions.checkNotEmpty(str3);
        if (!zzioVarZzr.zzt.zzf().zzs(str3, zzeh.zzU)) {
            zzioVarZzr.zzt.zzaA().zzc().zzb("Generating ScionPayload disabled. packageName", str3);
            return new byte[0];
        }
        if (!"_iap".equals(zzawVar.zza) && !"_iapx".equals(zzawVar.zza)) {
            zzioVarZzr.zzt.zzaA().zzc().zzc("Generating a payload for this event is not available. package_name, event_name", str3, zzawVar.zza);
            return null;
        }
        com.google.android.gms.internal.measurement.zzga zzgaVarZza = com.google.android.gms.internal.measurement.zzgb.zza();
        zzioVarZzr.zzf.zzi().zzw();
        try {
            zzh zzhVarZzj = zzioVarZzr.zzf.zzi().zzj(str3);
            if (zzhVarZzj == null) {
                zzioVarZzr.zzt.zzaA().zzc().zzb("Log and bundle not available. package_name", str3);
                bArr = new byte[0];
                zzlgVar = zzioVarZzr.zzf;
            } else {
                if (zzhVarZzj.zzal()) {
                    com.google.android.gms.internal.measurement.zzgc zzgcVarZzu = com.google.android.gms.internal.measurement.zzgd.zzu();
                    zzgcVarZzu.zzad(1);
                    zzgcVarZzu.zzZ(EventMetricsAggregator.TECHNOLOGY_TYPE);
                    if (!TextUtils.isEmpty(zzhVarZzj.zzu())) {
                        zzgcVarZzu.zzD(zzhVarZzj.zzu());
                    }
                    if (!TextUtils.isEmpty(zzhVarZzj.zzw())) {
                        zzgcVarZzu.zzF((String) Preconditions.checkNotNull(zzhVarZzj.zzw()));
                    }
                    if (!TextUtils.isEmpty(zzhVarZzj.zzx())) {
                        zzgcVarZzu.zzG((String) Preconditions.checkNotNull(zzhVarZzj.zzx()));
                    }
                    if (zzhVarZzj.zzb() != -2147483648L) {
                        zzgcVarZzu.zzH((int) zzhVarZzj.zzb());
                    }
                    zzgcVarZzu.zzV(zzhVarZzj.zzm());
                    zzgcVarZzu.zzP(zzhVarZzj.zzk());
                    String strZzz = zzhVarZzj.zzz();
                    String strZzs = zzhVarZzj.zzs();
                    if (!TextUtils.isEmpty(strZzz)) {
                        zzgcVarZzu.zzU(strZzz);
                    } else if (!TextUtils.isEmpty(strZzs)) {
                        zzgcVarZzu.zzC(strZzs);
                    }
                    zzpw.zzc();
                    if (zzioVarZzr.zzt.zzf().zzs(null, zzeh.zzaE)) {
                        zzgcVarZzu.zzaj(zzhVarZzj.zzq());
                    }
                    zzai zzaiVarZzh = zzioVarZzr.zzf.zzh(str3);
                    zzgcVarZzu.zzM(zzhVarZzj.zzj());
                    if (zzioVarZzr.zzt.zzJ() && zzioVarZzr.zzt.zzf().zzt(zzgcVarZzu.zzaq()) && zzaiVarZzh.zzi(zzah.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        zzgcVarZzu.zzO(null);
                    }
                    zzgcVarZzu.zzL(zzaiVarZzh.zzh());
                    if (zzaiVarZzh.zzi(zzah.AD_STORAGE) && zzhVarZzj.zzak()) {
                        Pair pairZzd = zzioVarZzr.zzf.zzs().zzd(zzhVarZzj.zzu(), zzaiVarZzh);
                        if (zzhVarZzj.zzak() && !TextUtils.isEmpty((CharSequence) pairZzd.first)) {
                            try {
                                zzgcVarZzu.zzae(zzio.zza((String) pairZzd.first, Long.toString(zzawVar.zzd)));
                                if (pairZzd.second != null) {
                                    zzgcVarZzu.zzX(((Boolean) pairZzd.second).booleanValue());
                                }
                            } catch (SecurityException e) {
                                zzioVarZzr.zzt.zzaA().zzc().zzb("Resettable device id encryption failed", e.getMessage());
                                bArr = new byte[0];
                                zzlgVar = zzioVarZzr.zzf;
                            }
                        }
                    }
                    zzioVarZzr.zzt.zzg().zzv();
                    zzgcVarZzu.zzN(Build.MODEL);
                    zzioVarZzr.zzt.zzg().zzv();
                    zzgcVarZzu.zzY(Build.VERSION.RELEASE);
                    zzgcVarZzu.zzak((int) zzioVarZzr.zzt.zzg().zzb());
                    zzgcVarZzu.zzao(zzioVarZzr.zzt.zzg().zzc());
                    try {
                        if (zzaiVarZzh.zzi(zzah.ANALYTICS_STORAGE) && zzhVarZzj.zzv() != null) {
                            zzgcVarZzu.zzE(zzio.zza((String) Preconditions.checkNotNull(zzhVarZzj.zzv()), Long.toString(zzawVar.zzd)));
                        }
                        if (!TextUtils.isEmpty(zzhVarZzj.zzy())) {
                            zzgcVarZzu.zzT((String) Preconditions.checkNotNull(zzhVarZzj.zzy()));
                        }
                        String strZzu = zzhVarZzj.zzu();
                        List listZzu = zzioVarZzr.zzf.zzi().zzu(strZzu);
                        Iterator it = listZzu.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                zzllVar = null;
                                break;
                            }
                            zzllVar = (zzll) it.next();
                            if ("_lte".equals(zzllVar.zzc)) {
                                break;
                            }
                        }
                        if (zzllVar == null || zzllVar.zze == null) {
                            zzll zzllVar2 = new zzll(strZzu, TtmlNode.TEXT_EMPHASIS_AUTO, "_lte", zzioVarZzr.zzt.zzax().currentTimeMillis(), 0L);
                            listZzu.add(zzllVar2);
                            zzioVarZzr.zzf.zzi().zzL(zzllVar2);
                        }
                        zzli zzliVarZzu = zzioVarZzr.zzf.zzu();
                        zzliVarZzu.zzt.zzaA().zzj().zza("Checking account type status for ad personalization signals");
                        if (zzliVarZzu.zzt.zzg().zze()) {
                            String strZzu2 = zzhVarZzj.zzu();
                            Preconditions.checkNotNull(strZzu2);
                            if (zzhVarZzj.zzak() && zzliVarZzu.zzf.zzo().zzn(strZzu2)) {
                                zzliVarZzu.zzt.zzaA().zzc().zza("Turning off ad personalization due to account type");
                                Iterator it2 = listZzu.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    if ("_npa".equals(((zzll) it2.next()).zzc)) {
                                        it2.remove();
                                        break;
                                    }
                                }
                                listZzu.add(new zzll(strZzu2, TtmlNode.TEXT_EMPHASIS_AUTO, "_npa", zzliVarZzu.zzt.zzax().currentTimeMillis(), 1L));
                            }
                        }
                        com.google.android.gms.internal.measurement.zzgm[] zzgmVarArr = new com.google.android.gms.internal.measurement.zzgm[listZzu.size()];
                        for (int i = 0; i < listZzu.size(); i++) {
                            com.google.android.gms.internal.measurement.zzgl zzglVarZzd = com.google.android.gms.internal.measurement.zzgm.zzd();
                            zzglVarZzd.zzf(((zzll) listZzu.get(i)).zzc);
                            zzglVarZzd.zzg(((zzll) listZzu.get(i)).zzd);
                            zzioVarZzr.zzf.zzu().zzu(zzglVarZzd, ((zzll) listZzu.get(i)).zze);
                            zzgmVarArr[i] = (com.google.android.gms.internal.measurement.zzgm) zzglVarZzd.zzaD();
                        }
                        zzgcVarZzu.zzj(Arrays.asList(zzgmVarArr));
                        zzev zzevVarZzb = zzev.zzb(zzawVar);
                        zzioVarZzr.zzt.zzv().zzL(zzevVarZzb.zzd, zzioVarZzr.zzf.zzi().zzi(str3));
                        zzioVarZzr.zzt.zzv().zzN(zzevVarZzb, zzioVarZzr.zzt.zzf().zzd(str3));
                        Bundle bundle2 = zzevVarZzb.zzd;
                        bundle2.putLong("_c", 1L);
                        zzioVarZzr.zzt.zzaA().zzc().zza("Marking in-app purchase as real-time");
                        bundle2.putLong("_r", 1L);
                        bundle2.putString("_o", zzawVar.zzc);
                        if (zzioVarZzr.zzt.zzv().zzaf(zzgcVarZzu.zzaq())) {
                            zzioVarZzr.zzt.zzv().zzP(bundle2, "_dbg", 1L);
                            zzioVarZzr.zzt.zzv().zzP(bundle2, "_r", 1L);
                        }
                        zzas zzasVarZzn = zzioVarZzr.zzf.zzi().zzn(str3, zzawVar.zza);
                        if (zzasVarZzn == null) {
                            zzgcVar = zzgcVarZzu;
                            zzhVar = zzhVarZzj;
                            zzgaVar = zzgaVarZza;
                            str = str3;
                            bundle = bundle2;
                            str2 = null;
                            zzasVarZzc = new zzas(str3, zzawVar.zza, 0L, 0L, 0L, zzawVar.zzd, 0L, null, null, null, null);
                            j = 0;
                        } else {
                            zzhVar = zzhVarZzj;
                            zzgaVar = zzgaVarZza;
                            str = str3;
                            bundle = bundle2;
                            zzgcVar = zzgcVarZzu;
                            str2 = null;
                            long j2 = zzasVarZzn.zzf;
                            zzasVarZzc = zzasVarZzn.zzc(zzawVar.zzd);
                            j = j2;
                        }
                        zzioVarZzr.zzf.zzi().zzE(zzasVarZzc);
                        zzar zzarVar = new zzar(zzioVarZzr.zzt, zzawVar.zzc, str, zzawVar.zza, zzawVar.zzd, j, bundle);
                        com.google.android.gms.internal.measurement.zzfs zzfsVarZze = com.google.android.gms.internal.measurement.zzft.zze();
                        zzfsVarZze.zzm(zzarVar.zzd);
                        zzfsVarZze.zzi(zzarVar.zzb);
                        zzfsVarZze.zzl(zzarVar.zze);
                        zzat zzatVar = new zzat(zzarVar.zzf);
                        while (zzatVar.hasNext()) {
                            String next = zzatVar.next();
                            com.google.android.gms.internal.measurement.zzfw zzfwVarZze = com.google.android.gms.internal.measurement.zzfx.zze();
                            zzfwVarZze.zzj(next);
                            Object objZzf = zzarVar.zzf.zzf(next);
                            if (objZzf != null) {
                                zzioVarZzr.zzf.zzu().zzt(zzfwVarZze, objZzf);
                                zzfsVarZze.zze(zzfwVarZze);
                            }
                        }
                        com.google.android.gms.internal.measurement.zzgc zzgcVar2 = zzgcVar;
                        zzgcVar2.zzk(zzfsVarZze);
                        com.google.android.gms.internal.measurement.zzge zzgeVarZza = com.google.android.gms.internal.measurement.zzgg.zza();
                        com.google.android.gms.internal.measurement.zzfu zzfuVarZza = com.google.android.gms.internal.measurement.zzfv.zza();
                        zzfuVarZza.zza(zzasVarZzc.zzc);
                        zzfuVarZza.zzb(zzawVar.zza);
                        zzgeVarZza.zza(zzfuVarZza);
                        zzgcVar2.zzaa(zzgeVarZza);
                        zzgcVar2.zzf(zzioVarZzr.zzf.zzf().zza(zzhVar.zzu(), Collections.emptyList(), zzgcVar2.zzau(), Long.valueOf(zzfsVarZze.zzc()), Long.valueOf(zzfsVarZze.zzc())));
                        if (zzfsVarZze.zzq()) {
                            zzgcVar2.zzai(zzfsVarZze.zzc());
                            zzgcVar2.zzQ(zzfsVarZze.zzc());
                        }
                        long jZzn = zzhVar.zzn();
                        if (jZzn != 0) {
                            zzgcVar2.zzab(jZzn);
                        }
                        long jZzp = zzhVar.zzp();
                        if (jZzp != 0) {
                            zzgcVar2.zzac(jZzp);
                        } else if (jZzn != 0) {
                            zzgcVar2.zzac(jZzn);
                        }
                        String strZzC = zzhVar.zzC();
                        zzqr.zzc();
                        String str4 = str;
                        if (zzioVarZzr.zzt.zzf().zzs(str4, zzeh.zzao) && strZzC != null) {
                            zzgcVar2.zzah(strZzC);
                        }
                        zzhVar.zzF();
                        zzgcVar2.zzI((int) zzhVar.zzo());
                        zzioVarZzr.zzt.zzf().zzh();
                        zzgcVar2.zzam(77000L);
                        zzgcVar2.zzal(zzioVarZzr.zzt.zzax().currentTimeMillis());
                        Boolean bool = Boolean.TRUE;
                        zzgcVar2.zzag(true);
                        if (zzioVarZzr.zzt.zzf().zzs(str2, zzeh.zzas)) {
                            zzioVarZzr.zzf.zzC(zzgcVar2.zzaq(), zzgcVar2);
                        }
                        com.google.android.gms.internal.measurement.zzga zzgaVar2 = zzgaVar;
                        zzgaVar2.zza(zzgcVar2);
                        zzh zzhVar2 = zzhVar;
                        zzhVar2.zzac(zzgcVar2.zzd());
                        zzhVar2.zzaa(zzgcVar2.zzc());
                        zzioVarZzr.zzf.zzi().zzD(zzhVar2);
                        zzioVarZzr.zzf.zzi().zzC();
                        zzioVarZzr.zzf.zzi().zzx();
                        try {
                            return zzioVarZzr.zzf.zzu().zzy(((com.google.android.gms.internal.measurement.zzgb) zzgaVar2.zzaD()).zzbx());
                        } catch (IOException e2) {
                            zzioVarZzr.zzt.zzaA().zzd().zzc("Data loss. Failed to bundle and serialize. appId", zzeu.zzn(str4), e2);
                            return str2;
                        }
                    } catch (SecurityException e3) {
                        zzioVarZzr.zzt.zzaA().zzc().zzb("app instance id encryption failed", e3.getMessage());
                        byte[] bArr2 = new byte[0];
                        zzioVarZzr.zzf.zzi().zzx();
                        return bArr2;
                    }
                }
                zzioVarZzr.zzt.zzaA().zzc().zzb("Log and bundle disabled. package_name", str3);
                bArr = new byte[0];
                zzlgVar = zzioVarZzr.zzf;
            }
            zzlgVar.zzi().zzx();
            return bArr;
        } catch (Throwable th) {
            zzioVarZzr.zzf.zzi().zzx();
            throw th;
        }
    }

    zzgr(zzgw zzgwVar, zzaw zzawVar, String str) {
        this.zzc = zzgwVar;
        this.zza = zzawVar;
        this.zzb = str;
    }
}
