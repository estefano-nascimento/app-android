package com.facetec.sdk;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;

/* JADX INFO: loaded from: classes4.dex */
public final class FaceTecSessionResult implements Parcelable {
    public static final Parcelable.Creator<FaceTecSessionResult> CREATOR = new Parcelable.Creator<FaceTecSessionResult>() { // from class: com.facetec.sdk.FaceTecSessionResult.2
        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ FaceTecSessionResult[] newArray(int i) {
            return new FaceTecSessionResult[i];
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ FaceTecSessionResult createFromParcel(Parcel parcel) {
            return new FaceTecSessionResult(parcel);
        }
    };
    private final byte[][] a;
    private final FaceTecSessionStatus b;
    private String c;
    private final byte[] d;
    private final byte[][] e;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    final void e(String str) {
        this.c = str;
    }

    public final byte[] getFaceScan() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.d;
        return bArr2 != null ? bArr2 : bArr;
    }

    public final String getSessionId() {
        return this.c;
    }

    public final FaceTecSessionStatus getStatus() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b.name());
        parcel.writeString(this.c);
        ch.d(this.e, parcel);
        ch.d(this.a, parcel);
        ch.d(this.d, parcel);
    }

    protected FaceTecSessionResult(Parcel parcel) {
        this.b = FaceTecSessionStatus.valueOf(parcel.readString());
        this.c = parcel.readString();
        this.e = (byte[][]) ch.e(parcel);
        this.a = (byte[][]) ch.e(parcel);
        this.d = (byte[]) ch.e(parcel);
    }

    FaceTecSessionResult(FaceTecSessionStatus faceTecSessionStatus, byte[][] bArr, byte[][] bArr2, byte[] bArr3) {
        this.b = faceTecSessionStatus;
        this.e = bArr;
        this.a = bArr2;
        this.d = bArr3;
    }

    public final String getFaceScanBase64() {
        byte[] bArr = new byte[0];
        byte[] bArr2 = this.d;
        if (bArr2 != null) {
            bArr = bArr2;
        }
        return Base64.encodeToString(bArr, 2);
    }

    public final String[] getLowQualityAuditTrailCompressedBase64() {
        byte[][] bArr = this.a;
        int i = 0;
        if (bArr == null) {
            return new String[0];
        }
        String[] strArr = new String[bArr.length];
        while (true) {
            byte[][] bArr2 = this.a;
            if (i >= bArr2.length) {
                return strArr;
            }
            strArr[i] = Base64.encodeToString(bArr2[i], 2);
            i++;
        }
    }

    public final String[] getAuditTrailCompressedBase64() {
        byte[][] bArr = this.e;
        int i = 0;
        if (bArr == null) {
            return new String[0];
        }
        String[] strArr = new String[bArr.length];
        while (true) {
            byte[][] bArr2 = this.e;
            if (i >= bArr2.length) {
                return strArr;
            }
            strArr[i] = Base64.encodeToString(bArr2[i], 2);
            i++;
        }
    }
}
