package com.google.android.gms.internal.p003firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.zze;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzacx {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzadm zzf;
    private String zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private zze zzl;
    private List zzm;

    public zzacx() {
        this.zzf = new zzadm();
    }

    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze)) {
            return null;
        }
        return Uri.parse(this.zze);
    }

    public final zzacx zzi(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzg = str;
        return this;
    }

    public final zzacx zzk(List list) {
        Preconditions.checkNotNull(list);
        zzadm zzadmVar = new zzadm();
        this.zzf = zzadmVar;
        zzadmVar.zzc().addAll(list);
        return this;
    }

    public final List zzr() {
        return this.zzf.zzc();
    }

    public zzacx(String str, String str2, boolean z, String str3, String str4, zzadm zzadmVar, String str5, String str6, long j, long j2, boolean z2, zze zzeVar, List list) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = zzadm.zzb(zzadmVar);
        this.zzg = str5;
        this.zzh = str6;
        this.zzi = j;
        this.zzj = j2;
        this.zzk = false;
        this.zzl = null;
        this.zzm = list;
    }

    public final boolean zzt() {
        return this.zzk;
    }

    public final boolean zzs() {
        return this.zzc;
    }

    public final List zzq() {
        return this.zzm;
    }

    public final String zzp() {
        return this.zzh;
    }

    public final String zzo() {
        return this.zza;
    }

    public final String zzn() {
        return this.zzb;
    }

    public final String zzm() {
        return this.zzd;
    }

    public final zzadm zzl() {
        return this.zzf;
    }

    public final zzacx zzj(String str) {
        this.zze = str;
        return this;
    }

    public final zzacx zzh(boolean z) {
        this.zzk = z;
        return this;
    }

    public final zzacx zzg(String str) {
        this.zzb = str;
        return this;
    }

    public final zzacx zzf(String str) {
        this.zzd = str;
        return this;
    }

    public final zzacx zze(zze zzeVar) {
        this.zzl = zzeVar;
        return this;
    }

    public final zze zzd() {
        return this.zzl;
    }

    public final long zzb() {
        return this.zzj;
    }

    public final long zza() {
        return this.zzi;
    }
}
