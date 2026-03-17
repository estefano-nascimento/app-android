package com.google.android.gms.tapandpay.issuer;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.identity.intents.AddressConstants;

/* JADX INFO: loaded from: classes9.dex */
public final class UserAddress extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<UserAddress> CREATOR = new zzn();
    String zza;
    String zzb;
    String zzc;
    String zzd;
    String zze;
    String zzf;
    String zzg;
    String zzh;
    String zzi;
    String zzj;
    String zzk;
    String zzl;
    boolean zzm;
    String zzn;
    String zzo;

    UserAddress() {
    }

    public static UserAddress fromIntent(Intent intent) {
        if (intent == null || !intent.hasExtra(AddressConstants.Extras.EXTRA_ADDRESS)) {
            return null;
        }
        return (UserAddress) intent.getParcelableExtra(AddressConstants.Extras.EXTRA_ADDRESS);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zza, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzb, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzd, false);
        SafeParcelWriter.writeString(parcel, 6, this.zze, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzf, false);
        SafeParcelWriter.writeString(parcel, 8, this.zzg, false);
        SafeParcelWriter.writeString(parcel, 9, this.zzh, false);
        SafeParcelWriter.writeString(parcel, 10, this.zzi, false);
        SafeParcelWriter.writeString(parcel, 11, this.zzj, false);
        SafeParcelWriter.writeString(parcel, 12, this.zzk, false);
        SafeParcelWriter.writeString(parcel, 13, this.zzl, false);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzm);
        SafeParcelWriter.writeString(parcel, 15, this.zzn, false);
        SafeParcelWriter.writeString(parcel, 16, this.zzo, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    UserAddress(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z, String str13, String str14) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = str7;
        this.zzh = str8;
        this.zzi = str9;
        this.zzj = str10;
        this.zzk = str11;
        this.zzl = str12;
        this.zzm = z;
        this.zzn = str13;
        this.zzo = str14;
    }

    public final boolean isPostBox() {
        return this.zzm;
    }

    public final String getSortingCode() {
        return this.zzk;
    }

    public final String getPostalCode() {
        return this.zzj;
    }

    public final String getPhoneNumber() {
        return this.zzl;
    }

    public final String getName() {
        return this.zza;
    }

    public final String getLocality() {
        return this.zzh;
    }

    public final String getEmailAddress() {
        return this.zzo;
    }

    public static class Builder {
        private String zza;
        private String zzb;
        private String zzc;
        private String zzd;
        private String zze;
        private String zzf;
        private String zzg;
        private String zzh;

        public UserAddress build() {
            return new UserAddress(this.zza, this.zzb, this.zzc, null, null, null, this.zzd, this.zze, this.zzf, this.zzg, null, this.zzh, false, null, null);
        }

        public Builder setPostalCode(String str) {
            this.zzg = str;
            return this;
        }

        public Builder setPhoneNumber(String str) {
            this.zzh = str;
            return this;
        }

        public Builder setName(String str) {
            this.zza = str;
            return this;
        }

        public Builder setLocality(String str) {
            this.zze = str;
            return this;
        }

        public Builder setCountryCode(String str) {
            this.zzf = str;
            return this;
        }

        public Builder setAdministrativeArea(String str) {
            this.zzd = str;
            return this;
        }

        public Builder setAddress2(String str) {
            this.zzc = str;
            return this;
        }

        public Builder setAddress1(String str) {
            this.zzb = str;
            return this;
        }
    }

    public final String getCountryCode() {
        return this.zzi;
    }

    public final String getCompanyName() {
        return this.zzn;
    }

    public final String getAdministrativeArea() {
        return this.zzg;
    }

    public final String getAddress5() {
        return this.zzf;
    }

    public final String getAddress4() {
        return this.zze;
    }

    public final String getAddress3() {
        return this.zzd;
    }

    public final String getAddress2() {
        return this.zzc;
    }

    public final String getAddress1() {
        return this.zzb;
    }

    public static Builder newBuilder() {
        return new Builder();
    }
}
