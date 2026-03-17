package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class QuickAccessWalletConfig extends AbstractSafeParcelable {
    public static final Parcelable.Creator<QuickAccessWalletConfig> CREATOR = new zzh();
    private int zza;
    private int zzb;
    private int zzc;
    private String[] zzd;

    public static final class Builder {
        private final QuickAccessWalletConfig zza;

        public Builder() {
            this.zza = new QuickAccessWalletConfig(null);
        }

        public final Builder setCardHeightPx(int i) {
            this.zza.zzb = i;
            return this;
        }

        public final Builder setCardWidthPx(int i) {
            this.zza.zza = i;
            return this;
        }

        public final Builder setCurrentWalletCardIds(String[] strArr) {
            this.zza.zzd = strArr;
            return this;
        }

        public final Builder setMaxCards(int i) {
            this.zza.zzc = i;
            return this;
        }

        public Builder(QuickAccessWalletConfig quickAccessWalletConfig) {
            QuickAccessWalletConfig quickAccessWalletConfig2 = new QuickAccessWalletConfig(null);
            this.zza = quickAccessWalletConfig2;
            quickAccessWalletConfig2.zza = quickAccessWalletConfig.zza;
            quickAccessWalletConfig2.zzb = quickAccessWalletConfig.zzb;
            quickAccessWalletConfig2.zzc = quickAccessWalletConfig.zzc;
            quickAccessWalletConfig2.zzd = quickAccessWalletConfig.zzd;
        }

        public final QuickAccessWalletConfig build() {
            return this.zza;
        }
    }

    private QuickAccessWalletConfig() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickAccessWalletConfig)) {
            return false;
        }
        QuickAccessWalletConfig quickAccessWalletConfig = (QuickAccessWalletConfig) obj;
        return Objects.equal(Integer.valueOf(this.zza), Integer.valueOf(quickAccessWalletConfig.zza)) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(quickAccessWalletConfig.zzb)) && Objects.equal(Integer.valueOf(this.zzc), Integer.valueOf(quickAccessWalletConfig.zzc)) && Arrays.equals(this.zzd, quickAccessWalletConfig.zzd);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(Arrays.hashCode(this.zzd)));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getCardWidthPx());
        SafeParcelWriter.writeInt(parcel, 2, getCardHeightPx());
        SafeParcelWriter.writeInt(parcel, 3, getMaxCards());
        SafeParcelWriter.writeStringArray(parcel, 5, getCurrentWalletCardIds(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    QuickAccessWalletConfig(int i, int i2, int i3, String[] strArr) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = strArr;
    }

    public final int getMaxCards() {
        return this.zzc;
    }

    public final String[] getCurrentWalletCardIds() {
        return this.zzd;
    }

    public final int getCardWidthPx() {
        return this.zza;
    }

    public final int getCardHeightPx() {
        return this.zzb;
    }

    /* synthetic */ QuickAccessWalletConfig(zzg zzgVar) {
    }
}
