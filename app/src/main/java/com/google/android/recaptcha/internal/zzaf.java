package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaf {
    private final zzln zza;
    private final String zzb;
    private final String zzc;
    private final String zzd;
    private final String zze = null;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzaf)) {
            return false;
        }
        zzaf zzafVar = (zzaf) obj;
        if (zzafVar.zza != this.zza || !Intrinsics.areEqual(zzafVar.zzb, this.zzb) || !Intrinsics.areEqual(zzafVar.zzc, this.zzc) || !Intrinsics.areEqual(zzafVar.zzd, this.zzd)) {
            return false;
        }
        String str = zzafVar.zze;
        return Intrinsics.areEqual((Object) null, (Object) null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd, null});
    }

    public final String zzd() {
        return this.zzd;
    }

    public final String zzc() {
        return this.zzc;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzln zza() {
        return this.zza;
    }

    public zzaf(zzln zzlnVar, String str, String str2, String str3, String str4) {
        this.zza = zzlnVar;
        this.zzb = str;
        this.zzc = str2;
        this.zzd = str3;
    }
}
