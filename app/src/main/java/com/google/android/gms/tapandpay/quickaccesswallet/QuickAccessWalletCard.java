package com.google.android.gms.tapandpay.quickaccesswallet;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class QuickAccessWalletCard extends AbstractSafeParcelable {
    public static final Parcelable.Creator<QuickAccessWalletCard> CREATOR = new zzf();
    private String zza;
    private Bitmap zzb;
    private String zzc;
    private WalletCardIntent[] zzd;
    private CardIconMessage[] zze;
    private long zzf;
    private long zzg;

    public static final class Builder {
        private final QuickAccessWalletCard zza;

        public Builder() {
            this.zza = new QuickAccessWalletCard(null);
        }

        public final Builder setAvailableTimestamp(long j) {
            this.zza.zzf = j;
            return this;
        }

        public final Builder setCardId(String str) {
            this.zza.zza = str;
            return this;
        }

        public final Builder setCardImage(Bitmap bitmap) {
            this.zza.zzb = bitmap;
            return this;
        }

        public final Builder setContentDescription(String str) {
            this.zza.zzc = str;
            return this;
        }

        public final Builder setExpirationTimestamp(long j) {
            this.zza.zzg = j;
            return this;
        }

        public final Builder setIconMessages(CardIconMessage[] cardIconMessageArr) {
            this.zza.zze = cardIconMessageArr;
            return this;
        }

        public final Builder setIntents(WalletCardIntent[] walletCardIntentArr) {
            this.zza.zzd = walletCardIntentArr;
            return this;
        }

        public Builder(QuickAccessWalletCard quickAccessWalletCard) {
            QuickAccessWalletCard quickAccessWalletCard2 = new QuickAccessWalletCard(null);
            this.zza = quickAccessWalletCard2;
            quickAccessWalletCard2.zza = quickAccessWalletCard.zza;
            quickAccessWalletCard2.zzb = quickAccessWalletCard.zzb;
            quickAccessWalletCard2.zzc = quickAccessWalletCard.zzc;
            quickAccessWalletCard2.zzd = quickAccessWalletCard.zzd;
            quickAccessWalletCard2.zze = quickAccessWalletCard.zze;
            quickAccessWalletCard2.zzf = quickAccessWalletCard.zzf;
            quickAccessWalletCard2.zzg = quickAccessWalletCard.zzg;
        }

        public final QuickAccessWalletCard build() {
            return this.zza;
        }
    }

    private QuickAccessWalletCard() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QuickAccessWalletCard)) {
            return false;
        }
        QuickAccessWalletCard quickAccessWalletCard = (QuickAccessWalletCard) obj;
        return Objects.equal(this.zza, quickAccessWalletCard.zza) && Objects.equal(this.zzb, quickAccessWalletCard.zzb) && Objects.equal(this.zzc, quickAccessWalletCard.zzc) && Arrays.equals(this.zzd, quickAccessWalletCard.zzd) && Arrays.equals(this.zze, quickAccessWalletCard.zze) && Objects.equal(Long.valueOf(this.zzf), Long.valueOf(quickAccessWalletCard.zzf)) && Objects.equal(Long.valueOf(this.zzg), Long.valueOf(quickAccessWalletCard.zzg));
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, this.zzb, this.zzc, Integer.valueOf(Arrays.hashCode(this.zzd)), Integer.valueOf(Arrays.hashCode(this.zze)), Long.valueOf(this.zzf), Long.valueOf(this.zzg));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getCardId(), false);
        SafeParcelWriter.writeParcelable(parcel, 2, getCardImage(), i, false);
        SafeParcelWriter.writeString(parcel, 3, getContentDescription(), false);
        SafeParcelWriter.writeTypedArray(parcel, 4, getIntents(), i, false);
        SafeParcelWriter.writeTypedArray(parcel, 5, getIconMessages(), i, false);
        SafeParcelWriter.writeLong(parcel, 6, getAvailableTimestamp());
        SafeParcelWriter.writeLong(parcel, 7, getExpirationTimestamp());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    QuickAccessWalletCard(String str, Bitmap bitmap, String str2, WalletCardIntent[] walletCardIntentArr, CardIconMessage[] cardIconMessageArr, long j, long j2) {
        this.zza = str;
        this.zzb = bitmap;
        this.zzc = str2;
        this.zzd = walletCardIntentArr;
        this.zze = cardIconMessageArr;
        this.zzf = j;
        this.zzg = j2;
    }

    public final WalletCardIntent[] getIntents() {
        return this.zzd;
    }

    public final CardIconMessage[] getIconMessages() {
        return this.zze;
    }

    public final long getExpirationTimestamp() {
        return this.zzg;
    }

    public final String getContentDescription() {
        return this.zzc;
    }

    public final Bitmap getCardImage() {
        return this.zzb;
    }

    public final String getCardId() {
        return this.zza;
    }

    public final long getAvailableTimestamp() {
        return this.zzf;
    }

    /* synthetic */ QuickAccessWalletCard(zze zzeVar) {
    }
}
