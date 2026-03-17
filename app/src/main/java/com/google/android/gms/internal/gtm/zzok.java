package com.google.android.gms.internal.gtm;

import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
public final class zzok implements zzjt {
    @Override // com.google.android.gms.internal.gtm.zzjt
    public final zzqw<?> zzd(zzib zzibVar, zzqw<?>... zzqwVarArr) {
        Preconditions.checkArgument(zzqwVarArr != null);
        Preconditions.checkArgument(zzqwVarArr.length == 0);
        return new zzrh(EventMetricsAggregator.OS_NAME);
    }
}
