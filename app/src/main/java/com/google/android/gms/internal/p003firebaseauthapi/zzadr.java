package com.google.android.gms.internal.p003firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.samsung.android.sdk.samsungpay.v2.card.IdvVerifyInfo;

/* JADX INFO: loaded from: classes9.dex */
public final class zzadr implements zzaat {
    private String zza;
    private String zzb;
    private String zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private final zzadz zzg = new zzadz(null);
    private final zzadz zzh = new zzadz(null);
    private String zzi;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzaat
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String zza() throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p003firebaseauthapi.zzadr.zza():java.lang.String");
    }

    public final zzadr zzb(String str) {
        Preconditions.checkNotEmpty(str);
        this.zzh.zza().add(str);
        return this;
    }

    public final zzadr zzc(String str) {
        if (str == null) {
            this.zzg.zza().add("DISPLAY_NAME");
        } else {
            this.zzb = str;
        }
        return this;
    }

    public final zzadr zzd(String str) {
        if (str == null) {
            this.zzg.zza().add(IdvVerifyInfo.IDV_TYPE_EMAIL);
        } else {
            this.zzc = str;
        }
        return this;
    }

    public final zzadr zze(String str) {
        this.zza = Preconditions.checkNotEmpty(str);
        return this;
    }

    public final zzadr zzf(String str) {
        this.zze = Preconditions.checkNotEmpty(str);
        return this;
    }

    public final zzadr zzg(String str) {
        if (str == null) {
            this.zzg.zza().add("PASSWORD");
        } else {
            this.zzd = str;
        }
        return this;
    }

    public final zzadr zzh(String str) {
        if (str == null) {
            this.zzg.zza().add("PHOTO_URL");
        } else {
            this.zzf = str;
        }
        return this;
    }

    public final boolean zzn(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzg.zza().contains(str);
    }

    public final String zzm() {
        return this.zzf;
    }

    public final String zzl() {
        return this.zzd;
    }

    public final String zzk() {
        return this.zzc;
    }

    public final String zzj() {
        return this.zzb;
    }

    public final zzadr zzi(String str) {
        this.zzi = str;
        return this;
    }
}
