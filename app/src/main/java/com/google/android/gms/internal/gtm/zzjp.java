package com.google.android.gms.internal.gtm;

import android.content.Context;
import com.google.android.gms.analytics.GoogleAnalytics;
import com.google.android.gms.analytics.Tracker;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjp {
    private GoogleAnalytics zza;
    private final Context zzb;
    private Tracker zzc;

    private final void zzb(String str) {
        synchronized (this) {
            if (this.zza == null) {
                GoogleAnalytics googleAnalytics = GoogleAnalytics.getInstance(this.zzb);
                this.zza = googleAnalytics;
                googleAnalytics.setLogger(new zzjo());
                this.zzc = this.zza.newTracker("_GTM_DEFAULT_TRACKER_");
            }
        }
    }

    public final Tracker zza(String str) {
        zzb("_GTM_DEFAULT_TRACKER_");
        return this.zzc;
    }

    public zzjp(Context context) {
        this.zzb = context;
    }
}
