package com.google.android.gms.wallet.wobs;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes9.dex */
public final class LoyaltyPointsBalance extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LoyaltyPointsBalance> CREATOR = new zzh();
    String zzbo;
    int zzgv;
    String zzgw;
    double zzgx;
    long zzgy;
    int zzgz;

    public final class Builder {
        private Builder() {
        }

        public final Builder setInt(int i) {
            LoyaltyPointsBalance.this.zzgv = i;
            LoyaltyPointsBalance.this.zzgz = 0;
            return this;
        }

        public final Builder setString(String str) {
            LoyaltyPointsBalance.this.zzgw = str;
            LoyaltyPointsBalance.this.zzgz = 1;
            return this;
        }

        public final Builder setDouble(double d) {
            LoyaltyPointsBalance.this.zzgx = d;
            LoyaltyPointsBalance.this.zzgz = 2;
            return this;
        }

        public final Builder setMoney(String str, long j) {
            LoyaltyPointsBalance.this.zzbo = str;
            LoyaltyPointsBalance.this.zzgy = j;
            LoyaltyPointsBalance.this.zzgz = 3;
            return this;
        }

        public final LoyaltyPointsBalance build() {
            return LoyaltyPointsBalance.this;
        }
    }

    public interface Type {
        public static final int DOUBLE = 2;
        public static final int INT = 0;
        public static final int MONEY = 3;
        public static final int STRING = 1;
        public static final int UNDEFINED = -1;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 2, this.zzgv);
        SafeParcelWriter.writeString(parcel, 3, this.zzgw, false);
        SafeParcelWriter.writeDouble(parcel, 4, this.zzgx);
        SafeParcelWriter.writeString(parcel, 5, this.zzbo, false);
        SafeParcelWriter.writeLong(parcel, 6, this.zzgy);
        SafeParcelWriter.writeInt(parcel, 7, this.zzgz);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    LoyaltyPointsBalance(int i, String str, double d, String str2, long j, int i2) {
        this.zzgv = i;
        this.zzgw = str;
        this.zzgx = d;
        this.zzbo = str2;
        this.zzgy = j;
        this.zzgz = i2;
    }

    LoyaltyPointsBalance() {
        this.zzgz = -1;
        this.zzgv = -1;
        this.zzgx = -1.0d;
    }

    public final int getType() {
        return this.zzgz;
    }

    public final String getString() {
        return this.zzgw;
    }

    public final int getInt() {
        return this.zzgv;
    }

    public final double getDouble() {
        return this.zzgx;
    }

    public final long getCurrencyMicros() {
        return this.zzgy;
    }

    public final String getCurrencyCode() {
        return this.zzbo;
    }
}
