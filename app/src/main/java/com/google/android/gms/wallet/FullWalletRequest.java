package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class FullWalletRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<FullWalletRequest> CREATOR = new zzm();
    String zzax;
    String zzay;
    Cart zzbi;

    public final class Builder {
        private Builder() {
        }

        public final Builder setGoogleTransactionId(String str) {
            FullWalletRequest.this.zzax = str;
            return this;
        }

        public final Builder setMerchantTransactionId(String str) {
            FullWalletRequest.this.zzay = str;
            return this;
        }

        public final Builder setCart(Cart cart) {
            FullWalletRequest.this.zzbi = cart;
            return this;
        }

        public final FullWalletRequest build() {
            return FullWalletRequest.this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzax, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzay, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzbi, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    FullWalletRequest(String str, String str2, Cart cart) {
        this.zzax = str;
        this.zzay = str2;
        this.zzbi = cart;
    }

    FullWalletRequest() {
    }

    public final String getMerchantTransactionId() {
        return this.zzay;
    }

    public final String getGoogleTransactionId() {
        return this.zzax;
    }

    public final Cart getCart() {
        return this.zzbi;
    }
}
