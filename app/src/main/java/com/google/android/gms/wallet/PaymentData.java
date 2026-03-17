package com.google.android.gms.wallet;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelableSerializer;
import com.google.android.gms.identity.intents.model.UserAddress;

/* JADX INFO: loaded from: classes9.dex */
public final class PaymentData extends AbstractSafeParcelable implements AutoResolvableResult {
    public static final Parcelable.Creator<PaymentData> CREATOR = new zzad();
    private String zzax;
    private String zzba;
    private PaymentMethodToken zzbh;
    private String zzbz;
    private CardInfo zzdt;
    private UserAddress zzdu;
    private Bundle zzdv;

    public final class zza {
        private zza() {
        }
    }

    PaymentData(String str, CardInfo cardInfo, UserAddress userAddress, PaymentMethodToken paymentMethodToken, String str2, Bundle bundle, String str3) {
        this.zzba = str;
        this.zzdt = cardInfo;
        this.zzdu = userAddress;
        this.zzbh = paymentMethodToken;
        this.zzax = str2;
        this.zzdv = bundle;
        this.zzbz = str3;
    }

    private PaymentData() {
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.zzba, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzdt, i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzdu, i, false);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zzbh, i, false);
        SafeParcelWriter.writeString(parcel, 5, this.zzax, false);
        SafeParcelWriter.writeBundle(parcel, 6, this.zzdv, false);
        SafeParcelWriter.writeString(parcel, 7, this.zzbz, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public static PaymentData fromJson(String str) {
        zza zzaVar = new zza();
        PaymentData.this.zzbz = (String) Preconditions.checkNotNull(str, "paymentDataJson cannot be null!");
        return PaymentData.this;
    }

    public static PaymentData getFromIntent(Intent intent) {
        return (PaymentData) SafeParcelableSerializer.deserializeFromIntentExtra(intent, "com.google.android.gms.wallet.PaymentData", CREATOR);
    }

    @Override // com.google.android.gms.wallet.AutoResolvableResult
    public final void putIntoIntent(Intent intent) {
        SafeParcelableSerializer.serializeToIntentExtra(this, intent, "com.google.android.gms.wallet.PaymentData");
    }

    public final String toJson() {
        return this.zzbz;
    }

    public final UserAddress getShippingAddress() {
        return this.zzdu;
    }

    public final PaymentMethodToken getPaymentMethodToken() {
        return this.zzbh;
    }

    public final String getGoogleTransactionId() {
        return this.zzax;
    }

    public final Bundle getExtraData() {
        return this.zzdv;
    }

    public final String getEmail() {
        return this.zzba;
    }

    public final CardInfo getCardInfo() {
        return this.zzdt;
    }
}
