package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

/* JADX INFO: loaded from: classes5.dex */
public final class LineItem extends AbstractSafeParcelable {
    public static final Parcelable.Creator<LineItem> CREATOR = new zzt();
    String description;
    String zzao;
    String zzap;
    String zzcb;
    String zzcc;
    int zzcd;

    public final class Builder {
        public static int ColorUtils;
        public static int IsEnabledMessage;

        private Builder() {
        }

        public final Builder setDescription(String str) {
            LineItem.this.description = str;
            return this;
        }

        public final Builder setQuantity(String str) {
            LineItem.this.zzcb = str;
            return this;
        }

        public final Builder setUnitPrice(String str) {
            LineItem.this.zzcc = str;
            return this;
        }

        public final Builder setTotalPrice(String str) {
            LineItem.this.zzao = str;
            return this;
        }

        public final Builder setRole(int i) {
            LineItem.this.zzcd = i;
            return this;
        }

        public final Builder setCurrencyCode(String str) {
            LineItem.this.zzap = str;
            return this;
        }

        public static int ColorUtils() {
            int i = ColorUtils;
            int i2 = i % 9013745;
            ColorUtils = i + 1;
            if (i2 != 0) {
                return IsEnabledMessage;
            }
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            IsEnabledMessage = iFreeMemory;
            return iFreeMemory;
        }

        public final LineItem build() {
            return LineItem.this;
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public interface Role {
        public static final int REGULAR = 0;
        public static final int SHIPPING = 2;
        public static final int TAX = 1;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.description, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzcb, false);
        SafeParcelWriter.writeString(parcel, 4, this.zzcc, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzao, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzcd);
        SafeParcelWriter.writeString(parcel, 7, this.zzap, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    LineItem(String str, String str2, String str3, String str4, int i, String str5) {
        this.description = str;
        this.zzcb = str2;
        this.zzcc = str3;
        this.zzao = str4;
        this.zzcd = i;
        this.zzap = str5;
    }

    LineItem() {
        this.zzcd = 0;
    }

    public final String getUnitPrice() {
        return this.zzcc;
    }

    public final String getTotalPrice() {
        return this.zzao;
    }

    public final int getRole() {
        return this.zzcd;
    }

    public final String getQuantity() {
        return this.zzcb;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getCurrencyCode() {
        return this.zzap;
    }
}
