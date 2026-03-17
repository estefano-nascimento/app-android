package com.google.android.gms.tapandpay.globalactions;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class GetGlobalActionCardsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GetGlobalActionCardsRequest> CREATOR = new zzb();
    private int zza;
    private int zzb;
    private int zzc;

    public static final class Builder {
        private final GetGlobalActionCardsRequest zza;

        public Builder() {
            this.zza = new GetGlobalActionCardsRequest(null);
        }

        public final Builder setCardHeightPx(int i) {
            this.zza.zzc = i;
            return this;
        }

        public final Builder setCardWidthPx(int i) {
            this.zza.zzb = i;
            return this;
        }

        public final Builder setMaxCards(int i) {
            this.zza.zza = i;
            return this;
        }

        public Builder(GetGlobalActionCardsRequest getGlobalActionCardsRequest) {
            GetGlobalActionCardsRequest getGlobalActionCardsRequest2 = new GetGlobalActionCardsRequest(null);
            this.zza = getGlobalActionCardsRequest2;
            getGlobalActionCardsRequest2.zza = getGlobalActionCardsRequest.zza;
            getGlobalActionCardsRequest2.zzb = getGlobalActionCardsRequest.zzb;
            getGlobalActionCardsRequest2.zzc = getGlobalActionCardsRequest.zzc;
        }

        public final GetGlobalActionCardsRequest build() {
            return this.zza;
        }
    }

    private GetGlobalActionCardsRequest() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetGlobalActionCardsRequest)) {
            return false;
        }
        GetGlobalActionCardsRequest getGlobalActionCardsRequest = (GetGlobalActionCardsRequest) obj;
        return Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(getGlobalActionCardsRequest.zza)) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(getGlobalActionCardsRequest.zzb)) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(getGlobalActionCardsRequest.zzc));
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getMaxCards());
        SafeParcelWriter.writeInt(parcel, 2, getCardWidthPx());
        SafeParcelWriter.writeInt(parcel, 3, getCardHeightPx());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    GetGlobalActionCardsRequest(int i, int i2, int i3) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
    }

    public final int getMaxCards() {
        return this.zza;
    }

    public final int getCardWidthPx() {
        return this.zzb;
    }

    public final int getCardHeightPx() {
        return this.zzc;
    }

    /* synthetic */ GetGlobalActionCardsRequest(zza zzaVar) {
    }
}
