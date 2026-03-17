package com.google.android.recaptcha.internal;

import android.content.Context;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
public final class zzay implements zzas {
    public static final zzat zza = new zzat(null);
    private final zzbb zzb;
    private final CoroutineScope zzc;
    private final zzbj zzd;
    private final Map zze;
    private final Map zzf;
    private final zzcz zzg;

    public zzay(zzbb zzbbVar, CoroutineScope coroutineScope, Context context, zzn zznVar) {
        this.zzb = zzbbVar;
        this.zzc = coroutineScope;
        zzbj zzbjVar = new zzbj(zzbbVar, zznVar);
        this.zzd = zzbjVar;
        this.zze = zzbjVar.zzd().zzc();
        this.zzf = MapsKt.mapOf(TuplesKt.to(39, zzbs.zza), TuplesKt.to(34, zzck.zza), TuplesKt.to(35, zzcw.zza), TuplesKt.to(25, zzcb.zza), TuplesKt.to(37, zzcu.zza), TuplesKt.to(21, zzbk.zza), TuplesKt.to(22, zzct.zza), TuplesKt.to(23, zzcl.zza), TuplesKt.to(24, zzby.zza), TuplesKt.to(1, zzco.zza), TuplesKt.to(2, zzbr.zza), TuplesKt.to(38, zzcs.zza), TuplesKt.to(3, zzcc.zza), TuplesKt.to(4, zzcd.zza), TuplesKt.to(17, zzbx.zza), TuplesKt.to(32, zzbl.zza), TuplesKt.to(5, zzcf.zza), TuplesKt.to(31, zzbm.zza), TuplesKt.to(36, zzbn.zza), TuplesKt.to(16, zzbt.zza), TuplesKt.to(26, zzcp.zza), TuplesKt.to(6, zzce.zza), TuplesKt.to(27, zzcn.zza), TuplesKt.to(8, zzci.zza), TuplesKt.to(9, zzcj.zza), TuplesKt.to(10, zzcg.zza), TuplesKt.to(11, zzch.zza), TuplesKt.to(12, zzcq.zza), TuplesKt.to(13, zzcr.zza), TuplesKt.to(30, zzbo.zza), TuplesKt.to(15, zzbp.zza), TuplesKt.to(20, zzbq.zza), TuplesKt.to(7, zzcm.zza), TuplesKt.to(18, zzbv.zza), TuplesKt.to(19, zzbw.zza), TuplesKt.to(40, zzcv.zza));
        zzcz zzczVar = new zzcz();
        this.zzg = zzczVar;
        zzbjVar.zzg(3, context);
        zzbjVar.zzg(4, zzczVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final zzna zzg(String str, List list) throws zzs {
        if (str.length() == 0) {
            throw new zzs(3, 17, null);
        }
        try {
            zzcy zzcyVar = new zzcy((short) this.zzg.zza(CollectionsKt.toIntArray(list)), (short) 255);
            StringBuilder sb = new StringBuilder(str.length());
            for (int i = 0; i < str.length(); i++) {
                sb.append((char) UInt.m1971constructorimpl(UInt.m1971constructorimpl(str.charAt(i)) ^ UInt.m1971constructorimpl(zzcyVar.zza())));
            }
            return zzna.zzg(zzek.zzh().zzj(sb.toString()));
        } catch (Exception e) {
            throw new zzs(3, 18, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzh(List list, zzbh zzbhVar, Continuation continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new zzav(zzbhVar, list, this, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzi(Exception exc, zzbh zzbhVar, Continuation continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new zzaw(exc, zzbhVar, this, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(zznm zznmVar, zzbh zzbhVar) throws zzs {
        zzdt zzdtVarZzb = zzdt.zzb();
        int iZzb = zzbhVar.zzb();
        zzca zzcaVar = (zzca) this.zzf.get(Integer.valueOf(zznmVar.zzf()));
        if (zzcaVar == null) {
            throw new zzs(5, 2, null);
        }
        int iZzg = zznmVar.zzg();
        zznl[] zznlVarArr = (zznl[]) zznmVar.zzj().toArray(new zznl[0]);
        zzcaVar.zza(iZzg, zzbhVar, (zznl[]) Arrays.copyOf(zznlVarArr, zznlVarArr.length));
        if (iZzb == zzbhVar.zzb()) {
            zzbhVar.zzi(zzbhVar.zzb() + 1);
        }
        zzdtVarZzb.zzf();
        long jZza = zzdtVarZzb.zza(TimeUnit.MICROSECONDS);
        int iZzk = zznmVar.zzk();
        if (iZzk == 1) {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }
        zzj.zza(iZzk - 2, jZza);
        zznmVar.zzk();
        zznmVar.zzg();
        CollectionsKt.joinToString$default(zznmVar.zzj(), null, null, null, 0, null, new zzau(this), 31, null);
    }

    @Override // com.google.android.recaptcha.internal.zzas
    public final void zza(String str) {
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.zzc, null, null, new zzax(new zzbh(this.zzd), this, str, null), 3, null);
    }
}
