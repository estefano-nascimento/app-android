package com.evrencoskun.tableview.save;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes9.dex */
public class CachedRow implements Parcelable {
    public static final Parcelable.Creator<CachedRow> CREATOR = new Parcelable.Creator<CachedRow>() { // from class: com.evrencoskun.tableview.save.CachedRow.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CachedRow createFromParcel(Parcel parcel) {
            return new CachedRow(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CachedRow[] newArray(int i) {
            return new CachedRow[i];
        }
    };
    private SparseArray<Object> cellRows;
    private int row;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CachedRow(int i, SparseArray<Object> sparseArray) {
        this.row = i;
        this.cellRows = sparseArray;
    }

    protected CachedRow(Parcel parcel) {
        this.row = parcel.readInt();
        this.cellRows = parcel.readSparseArray(CachedRow.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.row);
        parcel.writeSparseArray(this.cellRows);
    }
}
