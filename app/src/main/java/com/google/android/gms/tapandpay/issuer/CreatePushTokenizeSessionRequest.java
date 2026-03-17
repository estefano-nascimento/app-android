package com.google.android.gms.tapandpay.issuer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public class CreatePushTokenizeSessionRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CreatePushTokenizeSessionRequest> CREATOR = new zza();
    final UserAddress zza;
    final String zzb;
    final String zzc;

    CreatePushTokenizeSessionRequest(UserAddress userAddress, String str, String str2) {
        this.zza = userAddress;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzc, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public static class Builder {
        private UserAddress zza;
        private String zzb;
        private String zzc;

        public CreatePushTokenizeSessionRequest build() {
            return new CreatePushTokenizeSessionRequest(this.zza, this.zzb, this.zzc);
        }

        public Builder setUserAddress(UserAddress userAddress) {
            this.zza = userAddress;
            return this;
        }

        public Builder setClientSessionId(String str) {
            this.zzb = str;
            return this;
        }

        public Builder setCardDisplayName(String str) {
            this.zzc = str;
            return this;
        }
    }
}
