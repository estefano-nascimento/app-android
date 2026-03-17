package com.facetec.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class FaceTecIDScanResult implements Parcelable {
    public static final Parcelable.Creator<FaceTecIDScanResult> CREATOR = new Parcelable.Creator<FaceTecIDScanResult>() { // from class: com.facetec.sdk.FaceTecIDScanResult.1
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ FaceTecIDScanResult[] newArray(int i) {
            return new FaceTecIDScanResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FaceTecIDScanResult createFromParcel(Parcel parcel) {
            return new FaceTecIDScanResult(parcel);
        }
    };
    byte[] a;
    String b;
    private final FaceTecIDScanStatus c;
    ArrayList<String> d;
    ArrayList<String> e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final ArrayList<String> getBackImagesCompressedBase64() {
        return this.e;
    }

    public final ArrayList<String> getFrontImagesCompressedBase64() {
        return this.d;
    }

    public final byte[] getIDScan() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.a;
        return bArr2 != null ? bArr2 : bArr;
    }

    public final String getSessionId() {
        return this.b;
    }

    public final FaceTecIDScanStatus getStatus() {
        return this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeSerializable(this.c);
        ch.d(this.d, parcel);
        ch.d(this.e, parcel);
        ch.d(this.a, parcel);
        ch.d(this.b, parcel);
    }

    protected FaceTecIDScanResult(Parcel parcel) {
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.c = (FaceTecIDScanStatus) parcel.readSerializable();
        this.d = (ArrayList) ch.e(parcel);
        this.e = (ArrayList) ch.e(parcel);
        this.a = (byte[]) ch.e(parcel);
        this.b = (String) ch.e(parcel);
    }

    FaceTecIDScanResult(FaceTecIDScanStatus faceTecIDScanStatus) {
        this.d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.c = faceTecIDScanStatus;
    }

    public final String getIDScanBase64() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.a;
        if (bArr2 != null) {
            bArr = bArr2;
        }
        return Base64.encodeToString(bArr, 2);
    }
}
