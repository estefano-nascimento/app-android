package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class CardIconMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CardIconMessage> CREATOR = new zzb();
    private int[] zza;
    private int zzb;
    private String zzc;

    public static final class Builder {
        private final CardIconMessage zza;

        public Builder() {
            this.zza = new CardIconMessage(null);
        }

        public final Builder setConditions(int[] iArr) {
            this.zza.zza = iArr;
            return this;
        }

        public final Builder setIcon(int i) {
            this.zza.zzb = i;
            return this;
        }

        public final Builder setMessage(String str) {
            this.zza.zzc = str;
            return this;
        }

        public Builder(CardIconMessage cardIconMessage) {
            CardIconMessage cardIconMessage2 = new CardIconMessage(null);
            this.zza = cardIconMessage2;
            cardIconMessage2.zza = cardIconMessage.zza;
            cardIconMessage2.zzb = cardIconMessage.zzb;
            cardIconMessage2.zzc = cardIconMessage.zzc;
        }

        public final CardIconMessage build() {
            return this.zza;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Condition {
        public static final int NFC_OFF = 3;
        public static final int NFC_ON = 2;
        public static final int PHONE_LOCKED = 4;
        public static final int TRUE = 1;
        public static final int UNKNOWN_CONDITION = 0;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface Icon {
        public static final int LOCK = 4;
        public static final int NFC = 2;
        public static final int NFC_DISABLED = 3;
        public static final int NONE = 1;
        public static final int UNKNOWN_ICON = 0;
    }

    private CardIconMessage() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CardIconMessage)) {
            return false;
        }
        CardIconMessage cardIconMessage = (CardIconMessage) obj;
        return Arrays.equals(this.zza, cardIconMessage.zza) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(cardIconMessage.zzb)) && Objects.equal(this.zzc, cardIconMessage.zzc);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(Arrays.hashCode(this.zza)), Integer.valueOf(this.zzb), this.zzc);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeIntArray(parcel, 1, getConditions(), false);
        SafeParcelWriter.writeInt(parcel, 2, getIcon());
        SafeParcelWriter.writeString(parcel, 3, getMessage(), false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    CardIconMessage(int[] iArr, int i, String str) {
        this.zza = iArr;
        this.zzb = i;
        this.zzc = str;
    }

    public final String getMessage() {
        return this.zzc;
    }

    public final int getIcon() {
        return this.zzb;
    }

    public final int[] getConditions() {
        return this.zza;
    }

    /* synthetic */ CardIconMessage(zza zzaVar) {
    }
}
