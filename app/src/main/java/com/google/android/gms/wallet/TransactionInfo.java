package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class TransactionInfo extends AbstractSafeParcelable {
    public static final Parcelable.Creator<TransactionInfo> CREATOR = new zzap();
    String zzao;
    String zzap;
    int zzep;

    public final class Builder {
        private Builder() {
        }

        public final Builder setTotalPriceStatus(int i) {
            TransactionInfo.this.zzep = i;
            return this;
        }

        public final Builder setTotalPrice(String str) {
            TransactionInfo.this.zzao = str;
            return this;
        }

        public final Builder setCurrencyCode(String str) {
            TransactionInfo.this.zzap = str;
            return this;
        }

        public final TransactionInfo build() {
            Preconditions.checkNotEmpty(TransactionInfo.this.zzap, "currencyCode must be set!");
            if (TransactionInfo.this.zzep != 1 && TransactionInfo.this.zzep != 2 && TransactionInfo.this.zzep != 3) {
                throw new IllegalArgumentException("totalPriceStatus must be set to one of WalletConstants.TotalPriceStatus!");
            }
            if (TransactionInfo.this.zzep == 2) {
                Preconditions.checkNotEmpty(TransactionInfo.this.zzao, "An estimated total price must be set if totalPriceStatus is set to WalletConstants.TOTAL_PRICE_STATUS_ESTIMATED!");
            }
            if (TransactionInfo.this.zzep == 3) {
                Preconditions.checkNotEmpty(TransactionInfo.this.zzao, "An final total price must be set if totalPriceStatus is set to WalletConstants.TOTAL_PRICE_STATUS_FINAL!");
            }
            return TransactionInfo.this;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.zzep);
        SafeParcelWriter.writeString(parcel, 2, this.zzao, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzap, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public TransactionInfo(int i, String str, String str2) {
        this.zzep = i;
        this.zzao = str;
        this.zzap = str2;
    }

    private TransactionInfo() {
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    public final int getTotalPriceStatus() {
        return this.zzep;
    }

    public final String getTotalPrice() {
        return this.zzao;
    }

    public final String getCurrencyCode() {
        return this.zzap;
    }
}
