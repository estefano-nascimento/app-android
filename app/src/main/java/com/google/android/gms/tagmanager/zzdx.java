package com.google.android.gms.tagmanager;

import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzdx extends zzbu {
    private static final String zza = com.google.android.gms.internal.gtm.zza.PLATFORM.toString();
    private static final com.google.android.gms.internal.gtm.zzak zzb = zzfv.zzc(EventMetricsAggregator.OS_NAME);

    public zzdx() {
        super(zza, new String[0]);
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.tagmanager.zzbu
    public final com.google.android.gms.internal.gtm.zzak zza(Map<String, com.google.android.gms.internal.gtm.zzak> map) {
        return zzb;
    }
}
