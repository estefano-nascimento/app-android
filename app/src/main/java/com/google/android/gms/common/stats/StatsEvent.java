package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {

    public interface Types {
        public static final int EVENT_TYPE_ACQUIRE_WAKE_LOCK = 7;
        public static final int EVENT_TYPE_RELEASE_WAKE_LOCK = 8;
    }

    public final String toString() {
        long jZzb = zzb();
        int iZza = zza();
        String strZzc = zzc();
        StringBuilder sb = new StringBuilder();
        sb.append(jZzb);
        sb.append("\t");
        sb.append(iZza);
        sb.append("\t-1");
        sb.append(strZzc);
        return sb.toString();
    }

    public abstract int zza();

    public abstract long zzb();

    public abstract String zzc();
}
