package com.google.android.gms.tapandpay.quickaccesswallet;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes9.dex */
public final class zzj implements Parcelable.Creator<SetQuickAccessWalletCardsRequest> {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ SetQuickAccessWalletCardsRequest[] newArray(int i) {
        return new SetQuickAccessWalletCardsRequest[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ SetQuickAccessWalletCardsRequest createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i = 0;
        Account account = null;
        QuickAccessWalletCard[] quickAccessWalletCardArr = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            int fieldId = SafeParcelReader.getFieldId(header);
            if (fieldId == 1) {
                i = SafeParcelReader.readInt(parcel, header);
            } else if (fieldId == 2) {
                account = (Account) SafeParcelReader.createParcelable(parcel, header, Account.CREATOR);
            } else if (fieldId != 3) {
                SafeParcelReader.skipUnknownField(parcel, header);
            } else {
                quickAccessWalletCardArr = (QuickAccessWalletCard[]) SafeParcelReader.createTypedArray(parcel, header, QuickAccessWalletCard.CREATOR);
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new SetQuickAccessWalletCardsRequest(i, account, quickAccessWalletCardArr);
    }
}
