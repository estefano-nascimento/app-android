package com.google.android.gms.internal.p003firebaseauthapi;

import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzaiu extends zzais {
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ int zza(Object obj) {
        return ((zzait) obj).zza();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ int zzb(Object obj) {
        return ((zzait) obj).zzb();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ Object zzc(Object obj) {
        zzagk zzagkVar = (zzagk) obj;
        zzait zzaitVar = zzagkVar.zzc;
        if (zzaitVar != zzait.zzc()) {
            return zzaitVar;
        }
        zzait zzaitVarZzf = zzait.zzf();
        zzagkVar.zzc = zzaitVarZzf;
        return zzaitVarZzf;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ Object zzd(Object obj) {
        return ((zzagk) obj).zzc;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ Object zze(Object obj, Object obj2) {
        if (zzait.zzc().equals(obj2)) {
            return obj;
        }
        if (zzait.zzc().equals(obj)) {
            return zzait.zze((zzait) obj, (zzait) obj2);
        }
        ((zzait) obj).zzd((zzait) obj2);
        return obj;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ Object zzg(Object obj) {
        ((zzait) obj).zzh();
        return obj;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzh(Object obj, int i, int i2) {
        ((zzait) obj).zzj((i << 3) | 5, Integer.valueOf(i2));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzi(Object obj, int i, long j) {
        ((zzait) obj).zzj((i << 3) | 1, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* bridge */ /* synthetic */ void zzj(Object obj, int i, Object obj2) {
        ((zzait) obj).zzj((i << 3) | 3, obj2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzk(Object obj, int i, zzaff zzaffVar) {
        ((zzait) obj).zzj((i << 3) | 2, zzaffVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzl(Object obj, int i, long j) {
        ((zzait) obj).zzj(i << 3, Long.valueOf(j));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final void zzm(Object obj) {
        ((zzagk) obj).zzc.zzh();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzn(Object obj, Object obj2) {
        ((zzagk) obj).zzc = (zzait) obj2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzo(Object obj, Object obj2) {
        ((zzagk) obj).zzc = (zzait) obj2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final boolean zzq(zzaia zzaiaVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ void zzr(Object obj, zzaft zzaftVar) throws IOException {
        ((zzait) obj).zzk(zzaftVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzais
    final /* synthetic */ Object zzf() {
        return zzait.zzf();
    }

    zzaiu() {
    }
}
