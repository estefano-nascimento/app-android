package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public class IsTokenizedRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<IsTokenizedRequest> CREATOR = new zzb();
    final String zza;
    final int zzb;
    final int zzc;
    final String zzd;

    IsTokenizedRequest(String str, int i, int i2, String str2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = i2;
        this.zzd = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zza, false);
        SafeParcelWriter.writeInt(parcel, 2, this.zzb);
        SafeParcelWriter.writeInt(parcel, 3, this.zzc);
        SafeParcelWriter.writeString(parcel, 4, this.zzd, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public static class Builder {
        private String zza;
        private int zzb;
        private int zzc;
        private String zzd;

        public IsTokenizedRequest build() {
            return new IsTokenizedRequest(this.zza, this.zzb, this.zzc, this.zzd);
        }

        public Builder setTokenServiceProvider(int i) {
            this.zzc = i;
            return this;
        }

        public Builder setNetwork(int i) {
            this.zzb = i;
            return this;
        }

        public Builder setIssuerName(String str) {
            this.zzd = str;
            return this;
        }

        public Builder setIdentifier(String str) {
            this.zza = str;
            return this;
        }
    }
}
