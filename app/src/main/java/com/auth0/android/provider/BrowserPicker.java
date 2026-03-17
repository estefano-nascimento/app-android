package com.auth0.android.provider;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class BrowserPicker implements Parcelable {
    static final List<String> CHROME_BROWSERS = Arrays.asList("com.android.chrome", "com.google.android.apps.chrome", "com.android.chrome.beta", "com.android.chrome.dev");
    public static final Parcelable.Creator<BrowserPicker> CREATOR = new Parcelable.Creator<BrowserPicker>() { // from class: com.auth0.android.provider.BrowserPicker.1
        @Override // android.os.Parcelable.Creator
        public /* synthetic */ BrowserPicker createFromParcel(Parcel parcel) {
            return new BrowserPicker(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ BrowserPicker[] newArray(int i) {
            return new BrowserPicker[i];
        }
    };
    final List<String> allowedPackages;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    private BrowserPicker(List<String> list) {
        this.allowedPackages = list;
    }

    protected BrowserPicker(Parcel parcel) {
        this.allowedPackages = parcel.createStringArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.allowedPackages);
    }

    public static Builder ColorUtilsCompanion() {
        return new Builder((byte) 0);
    }

    public static class Builder {
        List<String> ColorUtilsCompanion;

        /* synthetic */ Builder(byte b) {
            this();
        }

        private Builder() {
        }
    }

    static String ColorUtils(List<String> list, List<String> list2, String str) {
        if (str != null && list2.contains(str) && list.contains(str)) {
            return str;
        }
        for (String str2 : list2) {
            if (list.contains(str2)) {
                return str2;
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }
}
