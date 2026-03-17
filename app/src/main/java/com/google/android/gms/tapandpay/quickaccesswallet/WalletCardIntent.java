package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class WalletCardIntent extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WalletCardIntent> CREATOR = new zzl();
    private String zza;
    private String zzb;
    private WalletCardIntentExtra[] zzc;

    public static final class Builder {
        private final WalletCardIntent zza;

        public Builder() {
            this.zza = new WalletCardIntent(null);
        }

        public final Builder setAction(String str) {
            this.zza.zzb = str;
            return this;
        }

        public final Builder setClassName(String str) {
            this.zza.zza = str;
            return this;
        }

        public final Builder setExtras(WalletCardIntentExtra[] walletCardIntentExtraArr) {
            this.zza.zzc = walletCardIntentExtraArr;
            return this;
        }

        public Builder(WalletCardIntent walletCardIntent) {
            WalletCardIntent walletCardIntent2 = new WalletCardIntent(null);
            this.zza = walletCardIntent2;
            walletCardIntent2.zza = walletCardIntent.zza;
            walletCardIntent2.zzb = walletCardIntent.zzb;
            walletCardIntent2.zzc = walletCardIntent.zzc;
        }

        public final WalletCardIntent build() {
            return this.zza;
        }
    }

    private WalletCardIntent() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WalletCardIntent)) {
            return false;
        }
        WalletCardIntent walletCardIntent = (WalletCardIntent) obj;
        return Objects.equal(this.zza, walletCardIntent.zza) && Objects.equal(this.zzb, walletCardIntent.zzb) && Arrays.equals(this.zzc, walletCardIntent.zzc);
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, Integer.valueOf(Arrays.hashCode(this.zzc)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getClassName(), false);
        SafeParcelWriter.writeString(parcel, 2, getAction(), false);
        SafeParcelWriter.writeTypedArray(parcel, 3, getExtras(), i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    WalletCardIntent(String str, String str2, WalletCardIntentExtra[] walletCardIntentExtraArr) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = walletCardIntentExtraArr;
    }

    public final WalletCardIntentExtra[] getExtras() {
        return this.zzc;
    }

    public final String getClassName() {
        return this.zza;
    }

    public final String getAction() {
        return this.zzb;
    }

    /* synthetic */ WalletCardIntent(zzk zzkVar) {
    }
}
