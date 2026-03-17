package com.google.android.gms.internal.gtm;

import android.os.Process;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zzqq {
    public static int IsEnabledMessage;
    public static int IsEnabledMessageCompanion;
    private final Integer zza;
    private final Object zzb;
    private final List<Integer> zzc = new ArrayList();
    private boolean zzd = false;

    public zzqq(int i, Object obj) {
        this.zza = Integer.valueOf(i);
        this.zzb = obj;
    }

    public final zzqq zza(int i) {
        this.zzc.add(Integer.valueOf(i));
        return this;
    }

    public final zzqs zzc() {
        Preconditions.checkNotNull(this.zza);
        Preconditions.checkNotNull(this.zzb);
        return new zzqs(this.zza, this.zzb, this.zzc, this.zzd, null);
    }

    public static int ColorUtilsCompanion() {
        int i = IsEnabledMessage;
        int i2 = i % 8360808;
        IsEnabledMessage = i + 1;
        if (i2 != 0) {
            return IsEnabledMessageCompanion;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        IsEnabledMessageCompanion = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public final zzqq zzb(boolean z) {
        this.zzd = true;
        return this;
    }
}
