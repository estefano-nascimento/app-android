package com.evrencoskun.tableview.preference;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public class Preferences implements Parcelable {
    public static final Parcelable.Creator<Preferences> CREATOR = new Parcelable.Creator<Preferences>() { // from class: com.evrencoskun.tableview.preference.Preferences.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Preferences createFromParcel(Parcel parcel) {
            return new Preferences(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ Preferences[] newArray(int i) {
            return new Preferences[i];
        }
    };
    public int columnPosition;
    public int columnPositionOffset;
    public int rowPosition;
    public int rowPositionOffset;
    public int selectedColumnPosition;
    public int selectedRowPosition;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Preferences() {
    }

    protected Preferences(Parcel parcel) {
        this.rowPosition = parcel.readInt();
        this.rowPositionOffset = parcel.readInt();
        this.columnPosition = parcel.readInt();
        this.columnPositionOffset = parcel.readInt();
        this.selectedRowPosition = parcel.readInt();
        this.selectedColumnPosition = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.rowPosition);
        parcel.writeInt(this.rowPositionOffset);
        parcel.writeInt(this.columnPosition);
        parcel.writeInt(this.columnPositionOffset);
        parcel.writeInt(this.selectedRowPosition);
        parcel.writeInt(this.selectedColumnPosition);
    }
}
