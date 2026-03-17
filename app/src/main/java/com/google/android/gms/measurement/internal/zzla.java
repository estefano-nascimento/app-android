package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
final class zzla implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb = "_err";
    final /* synthetic */ Bundle zzc;
    final /* synthetic */ zzlb zzd;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zza.zzF((zzaw) Preconditions.checkNotNull(this.zzd.zza.zzv().zzz(this.zza, this.zzb, this.zzc, TtmlNode.TEXT_EMPHASIS_AUTO, this.zzd.zza.zzax().currentTimeMillis(), false, true)), this.zza);
    }

    zzla(zzlb zzlbVar, String str, String str2, Bundle bundle) {
        this.zzd = zzlbVar;
        this.zza = str;
        this.zzc = bundle;
    }
}
