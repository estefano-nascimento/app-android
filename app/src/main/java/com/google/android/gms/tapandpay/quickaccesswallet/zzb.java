package com.google.android.gms.tapandpay.quickaccesswallet;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes9.dex */
public final class zzb implements Parcelable.Creator<CardIconMessage> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ CardIconMessage[] newArray(int i) {
        return new CardIconMessage[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ CardIconMessage createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int[] iArrCreateIntArray = null;
        int i = 0;
        String strCreateString = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                iArrCreateIntArray = SafeParcelReader.createIntArray(parcel, header);
            } else if (fieldId == 2) {
                i = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                strCreateString = SafeParcelReader.createString(parcel, header);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new CardIconMessage(iArrCreateIntArray, i, strCreateString);
    }
}
