package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.internal.Preconditions;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class zzrf extends zzqw<String> {
    private final String zzb;
    private final List<zzqw<?>> zzc;

    public zzrf(String str, List<zzqw<?>> list) {
        Preconditions.checkNotNull(str, "Instruction name must be a string.");
        Preconditions.checkNotNull(list);
        this.zzb = str;
        this.zzc = list;
    }

    @Override // com.google.android.gms.internal.gtm.zzqw
    /* JADX INFO: renamed from: toString, reason: merged with bridge method [inline-methods] */
    public final String zzc() {
        String str = this.zzb;
        String string = this.zzc.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 3 + String.valueOf(string).length());
        sb.append("*");
        sb.append(str);
        sb.append(": ");
        sb.append(string);
        return sb.toString();
    }

    public final List<zzqw<?>> zzj() {
        return this.zzc;
    }

    public final String zzi() {
        return this.zzb;
    }
}
