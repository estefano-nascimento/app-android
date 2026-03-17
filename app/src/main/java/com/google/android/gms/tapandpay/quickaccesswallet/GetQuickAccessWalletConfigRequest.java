package com.google.android.gms.tapandpay.quickaccesswallet;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class GetQuickAccessWalletConfigRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetQuickAccessWalletConfigRequest> CREATOR = new zzd();
    private int zza;
    private Account zzb;

    public static final class Builder {
        private final GetQuickAccessWalletConfigRequest zza;

        public Builder() {
            this.zza = new GetQuickAccessWalletConfigRequest(null);
        }

        public final Builder setAccount(Account account) {
            this.zza.zzb = account;
            return this;
        }

        public final Builder setSource(int i) {
            this.zza.zza = i;
            return this;
        }

        public Builder(GetQuickAccessWalletConfigRequest getQuickAccessWalletConfigRequest) {
            GetQuickAccessWalletConfigRequest getQuickAccessWalletConfigRequest2 = new GetQuickAccessWalletConfigRequest(null);
            this.zza = getQuickAccessWalletConfigRequest2;
            getQuickAccessWalletConfigRequest2.zza = getQuickAccessWalletConfigRequest.zza;
            getQuickAccessWalletConfigRequest2.zzb = getQuickAccessWalletConfigRequest.zzb;
        }

        public final GetQuickAccessWalletConfigRequest build() {
            return this.zza;
        }
    }

    private GetQuickAccessWalletConfigRequest() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetQuickAccessWalletConfigRequest)) {
            return false;
        }
        GetQuickAccessWalletConfigRequest getQuickAccessWalletConfigRequest = (GetQuickAccessWalletConfigRequest) obj;
        return Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(getQuickAccessWalletConfigRequest.zza)) && Objects.equal(this.zzb, getQuickAccessWalletConfigRequest.zzb);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), this.zzb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getSource());
        SafeParcelWriter.writeParcelable(parcel, 2, getAccount(), i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    GetQuickAccessWalletConfigRequest(int i, Account account) {
        this.zza = i;
        this.zzb = account;
    }

    public final int getSource() {
        return this.zza;
    }

    public final Account getAccount() {
        return this.zzb;
    }

    /* synthetic */ GetQuickAccessWalletConfigRequest(zzc zzcVar) {
    }
}
