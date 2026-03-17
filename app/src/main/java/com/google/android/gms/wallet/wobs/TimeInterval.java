package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class TimeInterval extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TimeInterval> CREATOR = new zzk();
    private long zzhd;
    private long zzhe;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeLong(parcel, 2, this.zzhd);
        SafeParcelWriter.writeLong(parcel, 3, this.zzhe);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public TimeInterval(long j, long j2) {
        this.zzhd = j;
        this.zzhe = j2;
    }

    TimeInterval() {
    }

    public final long getStartTimestamp() {
        return this.zzhd;
    }

    public final long getEndTimestamp() {
        return this.zzhe;
    }
}
