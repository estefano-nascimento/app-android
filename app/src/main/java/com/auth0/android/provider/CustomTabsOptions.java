package com.auth0.android.provider;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes9.dex */
public class CustomTabsOptions implements Parcelable {
    public static final Parcelable.Creator<CustomTabsOptions> CREATOR = new Parcelable.Creator<CustomTabsOptions>() { // from class: com.auth0.android.provider.CustomTabsOptions.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ CustomTabsOptions createFromParcel(Parcel parcel) {
            return new CustomTabsOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CustomTabsOptions[] newArray(int i) {
            return new CustomTabsOptions[i];
        }
    };
    final BrowserPicker browserPicker;
    final boolean showTitle;
    final int toolbarColor;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private CustomTabsOptions(boolean z, int i, BrowserPicker browserPicker) {
        this.showTitle = z;
        this.toolbarColor = i;
        this.browserPicker = browserPicker;
    }

    protected CustomTabsOptions(Parcel parcel) {
        this.showTitle = parcel.readByte() != 0;
        this.toolbarColor = parcel.readInt();
        this.browserPicker = (BrowserPicker) parcel.readParcelable(BrowserPicker.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.showTitle ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.toolbarColor);
        parcel.writeParcelable(this.browserPicker, i);
    }

    public static class Builder {
        private boolean IsEnabledMessage = false;
        private int FlutterError = 0;
        private BrowserPicker IsEnabledMessageCompanion = new BrowserPicker(BrowserPicker.ColorUtilsCompanion().ColorUtilsCompanion);

        Builder() {
        }
    }
}
