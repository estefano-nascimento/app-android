package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class WalletObjectMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WalletObjectMessage> CREATOR = new zzn();
    String zzhb;
    String zzhc;
    TimeInterval zzhg;

    @Deprecated
    UriData zzhh;

    @Deprecated
    UriData zzhi;

    public final class Builder {
        private Builder() {
        }

        public final Builder setHeader(String str) {
            WalletObjectMessage.this.zzhb = str;
            return this;
        }

        public final Builder setBody(String str) {
            WalletObjectMessage.this.zzhc = str;
            return this;
        }

        public final Builder setDisplayInterval(TimeInterval timeInterval) {
            WalletObjectMessage.this.zzhg = timeInterval;
            return this;
        }

        @Deprecated
        public final Builder setActionUri(UriData uriData) {
            WalletObjectMessage.this.zzhh = uriData;
            return this;
        }

        @Deprecated
        public final Builder setImageUri(UriData uriData) {
            WalletObjectMessage.this.zzhi = uriData;
            return this;
        }

        public final WalletObjectMessage build() {
            return WalletObjectMessage.this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzhb, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzhc, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzhg, i, false);
        SafeParcelWriter.writeParcelable(parcel, 5, this.zzhh, i, false);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzhi, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    WalletObjectMessage(String str, String str2, TimeInterval timeInterval, UriData uriData, UriData uriData2) {
        this.zzhb = str;
        this.zzhc = str2;
        this.zzhg = timeInterval;
        this.zzhh = uriData;
        this.zzhi = uriData2;
    }

    WalletObjectMessage() {
    }

    @Deprecated
    public final UriData getImageUri() {
        return this.zzhi;
    }

    public final String getHeader() {
        return this.zzhb;
    }

    public final TimeInterval getDisplayInterval() {
        return this.zzhg;
    }

    public final String getBody() {
        return this.zzhc;
    }

    @Deprecated
    public final UriData getActionUri() {
        return this.zzhh;
    }
}
