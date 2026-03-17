package br.com.xp.productoperations.acquisition.domain.model;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import br.com.xp.push.summary.domain.model.PendingItemContent;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\fJ\u001d\u0010!\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0014¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\fR\"\u0010\u0007\u001a\u00020\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0010\"\u0004\b)\u0010*R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b+\u0010\f"}, d2 = {"Lbr/com/xp/productoperations/acquisition/domain/model/TermItem;", "Landroid/os/Parcelable;", "", "title", "uri", PendingItemContent.TYPE_PDF, "", "checked", Constants.KEY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Z", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lbr/com/xp/productoperations/acquisition/domain/model/TermItem;", "", "describeContents", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getUri", "getPdf", "Z", "getChecked", "setChecked", "(Z)V", "getKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermItem implements Parcelable {
    public static final Parcelable.Creator<TermItem> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;
    private boolean checked;
    private final String key;
    private final String pdf;
    private final String title;
    private final String uri;

    public TermItem(String str, String str2, String str3, boolean z, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.title = str;
        this.uri = str2;
        this.pdf = str3;
        this.checked = z;
        this.key = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.title);
        dest.writeString(this.uri);
        dest.writeString(this.pdf);
        dest.writeInt(this.checked ? 1 : 0);
        dest.writeString(this.key);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.uri;
        String str3 = this.pdf;
        boolean z = this.checked;
        String str4 = this.key;
        StringBuilder sb = new StringBuilder("TermItem(title=");
        sb.append(str);
        sb.append(", uri=");
        sb.append(str2);
        sb.append(", pdf=");
        sb.append(str3);
        sb.append(", checked=");
        sb.append(z);
        sb.append(", key=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setChecked(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.checked = z;
        if (i4 != 0) {
            int i5 = 85 / 0;
        }
        int i6 = i2 + 7;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.title.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode2 = this.title.hashCode();
        String str = this.uri;
        if (str == null) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 97;
            ColorUtils = i4 % 128;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
            int i5 = i3 + 119;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + this.pdf.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.checked)) * 31) + this.key.hashCode();
    }

    public final String getUri() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.uri;
        int i5 = i3 + 83;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 119;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPdf() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.pdf;
        int i5 = i2 + 107;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getKey() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.key;
            int i4 = 59 / 0;
        } else {
            str = this.key;
        }
        int i5 = i3 + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getChecked() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.checked;
        int i4 = i3 + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof TermItem)) {
            return false;
        }
        TermItem termItem = (TermItem) other;
        if (!Intrinsics.areEqual(this.title, termItem.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.uri, termItem.uri)) {
            int i3 = ColorUtils + 23;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.pdf, termItem.pdf) || this.checked != termItem.checked || !Intrinsics.areEqual(this.key, termItem.key)) {
            return false;
        }
        int i5 = ColorUtils + 41;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final TermItem copy(String title, String uri, String pdf, boolean checked, String key) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(pdf, "");
        Intrinsics.checkNotNullParameter(key, "");
        TermItem termItem = new TermItem(title, uri, pdf, checked, key);
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return termItem;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.key;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<TermItem> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermItem[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 75;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            TermItem[] termItemArrColorUtils = ColorUtils(i);
            int i5 = ColorUtils + 63;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return termItemArrColorUtils;
            }
            throw null;
        }

        private static TermItem[] ColorUtils(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 97;
            ColorUtilsCompanion = i3 % 128;
            TermItem[] termItemArr = new TermItem[i];
            if (i3 % 2 == 0) {
                return termItemArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ TermItem createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(parcel);
            }
            IsEnabledMessage(parcel);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static TermItem IsEnabledMessage(Parcel parcel) {
            boolean z;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = ColorUtilsCompanion + 29;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                z = true;
            } else {
                int i4 = ColorUtilsCompanion + 11;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                z = false;
            }
            return new TermItem(string, string2, string3, z, parcel.readString());
        }
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.checked;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.pdf;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.uri;
        if (i3 != 0) {
            int i4 = 97 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TermItem copy$default(TermItem termItem, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 43;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = termItem.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            int i5 = i3 + 1;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            str2 = termItem.uri;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i7 = i3 + 51;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                String str7 = termItem.pdf;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str3 = termItem.pdf;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            int i8 = ColorUtils + 63;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            z = termItem.checked;
            if (i9 != 0) {
                int i10 = 23 / 0;
            }
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            str4 = termItem.key;
        }
        return termItem.copy(str5, str6, str8, z2, str4);
    }

    static {
        int i = IsEnabledMessageCompanion + 69;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
