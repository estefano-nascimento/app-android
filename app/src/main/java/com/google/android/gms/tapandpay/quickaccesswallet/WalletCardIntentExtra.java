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
public final class WalletCardIntentExtra extends AbstractSafeParcelable {
    public static final Parcelable.Creator<WalletCardIntentExtra> CREATOR = new zzn();
    private String zza;
    private int zzb;
    private String zzc;
    private byte[] zzd;
    private boolean zze;
    private int zzf;
    private long zzg;

    public static final class Builder {
        private final WalletCardIntentExtra zza;

        public Builder() {
            this.zza = new WalletCardIntentExtra(null);
        }

        public final Builder setKey(String str) {
            this.zza.zza = str;
            return this;
        }

        public final Builder setValueBoolean(boolean z) {
            this.zza.zze = z;
            return this;
        }

        public final Builder setValueBytes(byte[] bArr) {
            this.zza.zzd = bArr;
            return this;
        }

        public final Builder setValueInt(int i) {
            this.zza.zzf = i;
            return this;
        }

        public final Builder setValueLong(long j) {
            this.zza.zzg = j;
            return this;
        }

        public final Builder setValueString(String str) {
            this.zza.zzc = str;
            return this;
        }

        public final Builder setValueType(int i) {
            this.zza.zzb = i;
            return this;
        }

        public Builder(WalletCardIntentExtra walletCardIntentExtra) {
            WalletCardIntentExtra walletCardIntentExtra2 = new WalletCardIntentExtra(null);
            this.zza = walletCardIntentExtra2;
            walletCardIntentExtra2.zza = walletCardIntentExtra.zza;
            walletCardIntentExtra2.zzb = walletCardIntentExtra.zzb;
            walletCardIntentExtra2.zzc = walletCardIntentExtra.zzc;
            walletCardIntentExtra2.zzd = walletCardIntentExtra.zzd;
            walletCardIntentExtra2.zze = walletCardIntentExtra.zze;
            walletCardIntentExtra2.zzf = walletCardIntentExtra.zzf;
            walletCardIntentExtra2.zzg = walletCardIntentExtra.zzg;
        }

        public final WalletCardIntentExtra build() {
            return this.zza;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Retention(RetentionPolicy.SOURCE)
    public @interface ValueType {
        public static final int BOOLEAN = 3;
        public static final int BYTES = 2;
        public static final int INT = 4;
        public static final int LONG = 5;
        public static final int STRING = 1;
        public static final int VALUE_TYPE_UNKNOWN = 0;
    }

    private WalletCardIntentExtra() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WalletCardIntentExtra)) {
            return false;
        }
        WalletCardIntentExtra walletCardIntentExtra = (WalletCardIntentExtra) obj;
        return Objects.equal(this.zza, walletCardIntentExtra.zza) && Objects.equal(Integer.valueOf(this.zzb), Integer.valueOf(walletCardIntentExtra.zzb)) && Objects.equal(this.zzc, walletCardIntentExtra.zzc) && Arrays.equals(this.zzd, walletCardIntentExtra.zzd) && Objects.equal(Boolean.valueOf(this.zze), Boolean.valueOf(walletCardIntentExtra.zze)) && Objects.equal(Integer.valueOf(this.zzf), Integer.valueOf(walletCardIntentExtra.zzf)) && Objects.equal(Long.valueOf(this.zzg), Long.valueOf(walletCardIntentExtra.zzg));
    }

    public final int hashCode() {
        return Objects.hashCode(this.zza, Integer.valueOf(this.zzb), this.zzc, Integer.valueOf(Arrays.hashCode(this.zzd)), Boolean.valueOf(this.zze), Integer.valueOf(this.zzf), Long.valueOf(this.zzg));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getKey(), false);
        SafeParcelWriter.writeInt(parcel, 2, getValueType());
        SafeParcelWriter.writeString(parcel, 3, getValueString(), false);
        SafeParcelWriter.writeByteArray(parcel, 4, getValueBytes(), false);
        SafeParcelWriter.writeBoolean(parcel, 5, getValueBoolean());
        SafeParcelWriter.writeInt(parcel, 6, getValueInt());
        SafeParcelWriter.writeLong(parcel, 7, getValueLong());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    WalletCardIntentExtra(String str, int i, String str2, byte[] bArr, boolean z, int i2, long j) {
        this.zza = str;
        this.zzb = i;
        this.zzc = str2;
        this.zzd = bArr;
        this.zze = z;
        this.zzf = i2;
        this.zzg = j;
    }

    public final int getValueType() {
        return this.zzb;
    }

    public final String getValueString() {
        return this.zzc;
    }

    public final long getValueLong() {
        return this.zzg;
    }

    public final int getValueInt() {
        return this.zzf;
    }

    public final byte[] getValueBytes() {
        return this.zzd;
    }

    public final boolean getValueBoolean() {
        return this.zze;
    }

    public final String getKey() {
        return this.zza;
    }

    /* synthetic */ WalletCardIntentExtra(zzm zzmVar) {
    }
}
