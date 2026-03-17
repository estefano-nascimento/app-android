package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoe {
    private final zznx zza;
    private final List zzb;

    @Nullable
    private final Integer zzc;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzoe)) {
            return false;
        }
        zzoe zzoeVar = (zzoe) obj;
        if (this.zza.equals(zzoeVar.zza) && this.zzb.equals(zzoeVar.zzb)) {
            Integer num = this.zzc;
            Integer num2 = zzoeVar.zzc;
            if (num == num2) {
                return true;
            }
            if (num != null && num.equals(num2)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        return String.format("(annotations=%s, entries=%s, primaryKeyId=%s)", this.zza, this.zzb, this.zzc);
    }

    /* synthetic */ zzoe(zznx zznxVar, List list, Integer num, zzod zzodVar) {
        this.zza = zznxVar;
        this.zzb = list;
        this.zzc = num;
    }
}
