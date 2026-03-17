package com.google.android.gms.wallet.fragment;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.wallet.MaskedWallet;
import com.google.android.gms.wallet.MaskedWalletRequest;

/* JADX INFO: loaded from: classes9.dex */
public final class WalletFragmentInitParams extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<WalletFragmentInitParams> CREATOR = new zzd();
    private String zzcj;
    private MaskedWalletRequest zzfk;
    private MaskedWallet zzfl;
    private int zzfz;

    public final class Builder {
        private Builder() {
        }

        public final Builder setAccountName(String str) {
            WalletFragmentInitParams.this.zzcj = str;
            return this;
        }

        public final Builder setMaskedWalletRequest(MaskedWalletRequest maskedWalletRequest) {
            WalletFragmentInitParams.this.zzfk = maskedWalletRequest;
            return this;
        }

        public final Builder setMaskedWalletRequestCode(int i) {
            WalletFragmentInitParams.this.zzfz = i;
            return this;
        }

        public final Builder setMaskedWallet(MaskedWallet maskedWallet) {
            WalletFragmentInitParams.this.zzfl = maskedWallet;
            return this;
        }

        public final WalletFragmentInitParams build() {
            Preconditions.checkState((WalletFragmentInitParams.this.zzfl != null && WalletFragmentInitParams.this.zzfk == null) || (WalletFragmentInitParams.this.zzfl == null && WalletFragmentInitParams.this.zzfk != null), "Exactly one of MaskedWallet or MaskedWalletRequest is required");
            Preconditions.checkState(WalletFragmentInitParams.this.zzfz >= 0, "masked wallet request code is required and must be non-negative");
            return WalletFragmentInitParams.this;
        }

        /* synthetic */ Builder(WalletFragmentInitParams walletFragmentInitParams, zzc zzcVar) {
            this();
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    private WalletFragmentInitParams() {
        this.zzfz = -1;
    }

    WalletFragmentInitParams(String str, MaskedWalletRequest maskedWalletRequest, int i, MaskedWallet maskedWallet) {
        this.zzcj = str;
        this.zzfk = maskedWalletRequest;
        this.zzfz = i;
        this.zzfl = maskedWallet;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, getAccountName(), false);
        SafeParcelWriter.writeParcelable(parcel, 3, getMaskedWalletRequest(), i, false);
        SafeParcelWriter.writeInt(parcel, 4, getMaskedWalletRequestCode());
        SafeParcelWriter.writeParcelable(parcel, 5, getMaskedWallet(), i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final int getMaskedWalletRequestCode() {
        return this.zzfz;
    }

    public final MaskedWalletRequest getMaskedWalletRequest() {
        return this.zzfk;
    }

    public final MaskedWallet getMaskedWallet() {
        return this.zzfl;
    }

    public final String getAccountName() {
        return this.zzcj;
    }
}
