package br.com.xpinc.stock.commons.remoteConfig.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\tJ\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;", "Landroid/os/Parcelable;", "", "title", "description", "imageUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/stock/commons/remoteConfig/model/SharingSocialMedia;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "getDescription", "getImageUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SharingSocialMedia implements Parcelable {
    public static final Parcelable.Creator<SharingSocialMedia> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String description;
    private final String imageUrl;
    private final String title;

    public SharingSocialMedia(String str, String str2, String str3) {
        this.title = str;
        this.description = str2;
        this.imageUrl = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SharingSocialMedia(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 3;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str = null;
        }
        str2 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i4 = ColorUtils + 43;
            int i5 = i4 % 128;
            ColorUtilsCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 115;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 2 % 2;
            }
            str3 = null;
        }
        this(str, str2, str3);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        if (i3 == 0) {
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.imageUrl);
            int i4 = 43 / 0;
        } else {
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.imageUrl);
        }
        int i5 = ColorUtilsCompanion + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.imageUrl;
        StringBuilder sb = new StringBuilder("SharingSocialMedia(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", imageUrl=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 70 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 123;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
            int i4 = ColorUtils + 27;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 % 3;
            }
        }
        String str3 = this.imageUrl;
        if (str3 != null) {
            int i6 = ColorUtilsCompanion + 51;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = str3.hashCode();
        }
        return (((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return str;
    }

    public final String getImageUrl() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.imageUrl;
            int i4 = 7 / 0;
        } else {
            str = this.imageUrl;
        }
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 41;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            int i4 = i3 + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof SharingSocialMedia)) {
            int i6 = i3 + 65;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        SharingSocialMedia sharingSocialMedia = (SharingSocialMedia) other;
        if (Intrinsics.areEqual(this.title, sharingSocialMedia.title)) {
            return Intrinsics.areEqual(this.description, sharingSocialMedia.description) && !(Intrinsics.areEqual(this.imageUrl, sharingSocialMedia.imageUrl) ^ true);
        }
        int i7 = ColorUtilsCompanion + 91;
        int i8 = i7 % 128;
        ColorUtils = i8;
        int i9 = i7 % 2;
        int i10 = i8 + 123;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        return i2 % 2 == 0 ? 1 : 0;
    }

    public final SharingSocialMedia copy(String title, String description, String imageUrl) {
        int i = 2 % 2;
        SharingSocialMedia sharingSocialMedia = new SharingSocialMedia(title, description, imageUrl);
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return sharingSocialMedia;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SharingSocialMedia> {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingSocialMedia[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 15;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            SharingSocialMedia[] sharingSocialMediaArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
            int i5 = FlutterError + 115;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return sharingSocialMediaArrIsEnabledMessageCompanion;
        }

        private static SharingSocialMedia[] IsEnabledMessageCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 3;
            FlutterError = i4 % 128;
            SharingSocialMedia[] sharingSocialMediaArr = new SharingSocialMedia[i];
            if (i4 % 2 != 0) {
                int i5 = 15 / 0;
            }
            int i6 = i3 + 43;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return sharingSocialMediaArr;
            }
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ SharingSocialMedia createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtilsCompanion(parcel);
            }
            ColorUtilsCompanion(parcel);
            throw null;
        }

        private static SharingSocialMedia ColorUtilsCompanion(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            SharingSocialMedia sharingSocialMedia = new SharingSocialMedia(parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = ColorUtilsCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return sharingSocialMedia;
        }
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.imageUrl;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    public static /* synthetic */ SharingSocialMedia copy$default(SharingSocialMedia sharingSocialMedia, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = sharingSocialMedia.title;
        }
        if ((i & 2) != 0) {
            int i7 = i4 + 91;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str4 = sharingSocialMedia.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = sharingSocialMedia.description;
        }
        if ((i & 4) != 0) {
            str3 = sharingSocialMedia.imageUrl;
        }
        return sharingSocialMedia.copy(str, str2, str3);
    }

    public SharingSocialMedia() {
        this(null, null, null, 7, null);
    }

    static {
        int i = FlutterError + 55;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
