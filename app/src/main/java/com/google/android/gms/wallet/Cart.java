package com.google.android.gms.wallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class Cart extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<Cart> CREATOR = new zzg();
    String zzao;
    String zzap;
    ArrayList<LineItem> zzaq;

    public final class Builder {
        private Builder() {
        }

        public final Builder setTotalPrice(String str) {
            Cart.this.zzao = str;
            return this;
        }

        public final Builder setCurrencyCode(String str) {
            Cart.this.zzap = str;
            return this;
        }

        public final Builder setLineItems(List<LineItem> list) {
            Cart.this.zzaq.clear();
            Cart.this.zzaq.addAll(list);
            return this;
        }

        public final Builder addLineItem(LineItem lineItem) {
            Cart.this.zzaq.add(lineItem);
            return this;
        }

        public final Cart build() {
            return Cart.this;
        }
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 2, this.zzao, false);
        SafeParcelWriter.writeString(parcel, 3, this.zzap, false);
        SafeParcelWriter.writeTypedList(parcel, 4, this.zzaq, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    Cart(String str, String str2, ArrayList<LineItem> arrayList) {
        this.zzao = str;
        this.zzap = str2;
        this.zzaq = arrayList;
    }

    Cart() {
        this.zzaq = new ArrayList<>();
    }

    public final String getTotalPrice() {
        return this.zzao;
    }

    public final ArrayList<LineItem> getLineItems() {
        return this.zzaq;
    }

    public final String getCurrencyCode() {
        return this.zzap;
    }
}
