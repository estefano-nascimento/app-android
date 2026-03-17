package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes9.dex */
public final class zzl implements Parcelable.Creator<WalletCardIntent> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ WalletCardIntent[] newArray(int i) {
        return new WalletCardIntent[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ WalletCardIntent createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        String strCreateString = null;
        String strCreateString2 = null;
        WalletCardIntentExtra[] walletCardIntentExtraArr = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                strCreateString = SafeParcelReader.createString(parcel, header);
            } else if (fieldId == 2) {
                strCreateString2 = SafeParcelReader.createString(parcel, header);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                walletCardIntentExtraArr = (WalletCardIntentExtra[]) SafeParcelReader.createTypedArray(parcel, header, WalletCardIntentExtra.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new WalletCardIntent(strCreateString, strCreateString2, walletCardIntentExtraArr);
    }
}
