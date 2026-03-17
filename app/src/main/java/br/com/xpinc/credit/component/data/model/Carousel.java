package br.com.xpinc.credit.component.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011JD\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0016J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\fJ\u001d\u0010\"\u001a\u00020!2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u0014¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0011"}, d2 = {"Lbr/com/xpinc/credit/component/data/model/Carousel;", "Landroid/os/Parcelable;", "", "icon", "title", "subtitle", "info", "Lbr/com/xpinc/credit/component/data/model/MoreInfo;", "moreInfo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/MoreInfo;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/credit/component/data/model/MoreInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/credit/component/data/model/MoreInfo;)Lbr/com/xpinc/credit/component/data/model/Carousel;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getIcon", "getTitle", "getSubtitle", "getInfo", "Lbr/com/xpinc/credit/component/data/model/MoreInfo;", "getMoreInfo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Carousel implements Parcelable {
    public static final Parcelable.Creator<Carousel> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String icon;
    private final String info;
    private final MoreInfo moreInfo;
    private final String subtitle;
    private final String title;

    public Carousel(String str, String str2, String str3, String str4, MoreInfo moreInfo) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.icon = str;
        this.title = str2;
        this.subtitle = str3;
        this.info = str4;
        this.moreInfo = moreInfo;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Carousel(String str, String str2, String str3, String str4, MoreInfo moreInfo, int i, DefaultConstructorMarker defaultConstructorMarker) {
        MoreInfo moreInfo2;
        if ((i & 16) != 0) {
            int i2 = FlutterError + 79;
            ColorUtilsCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            moreInfo2 = null;
        } else {
            moreInfo2 = moreInfo;
        }
        this(str, str2, str3, str4, moreInfo2);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.icon);
        dest.writeString(this.title);
        dest.writeString(this.subtitle);
        dest.writeString(this.info);
        MoreInfo moreInfo = this.moreInfo;
        if (moreInfo == null) {
            int i2 = FlutterError + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        moreInfo.writeToParcel(dest, flags);
        int i4 = ColorUtilsCompanion + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.info;
        MoreInfo moreInfo = this.moreInfo;
        StringBuilder sb = new StringBuilder("Carousel(icon=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", info=");
        sb.append(str4);
        sb.append(", moreInfo=");
        sb.append(moreInfo);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.icon.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.subtitle.hashCode();
        int iHashCode5 = this.info.hashCode();
        MoreInfo moreInfo = this.moreInfo;
        if (moreInfo == null) {
            int i4 = ColorUtilsCompanion + 11;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = moreInfo.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 70 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 93;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final MoreInfo getMoreInfo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        MoreInfo moreInfo = this.moreInfo;
        int i5 = i2 + 13;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 60 / 0;
        }
        return moreInfo;
    }

    public final String getInfo() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.info;
        if (i3 != 0) {
            int i4 = 50 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 == 0) {
            int i4 = 4 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Carousel)) {
            int i5 = i3 + 49;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        Carousel carousel = (Carousel) other;
        if (!Intrinsics.areEqual(this.icon, carousel.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, carousel.title)) {
            int i7 = ColorUtilsCompanion + 117;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, carousel.subtitle)) {
            int i9 = ColorUtilsCompanion + 63;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.info, carousel.info)) {
            return Intrinsics.areEqual(this.moreInfo, carousel.moreInfo);
        }
        int i11 = ColorUtilsCompanion + 13;
        FlutterError = i11 % 128;
        return i11 % 2 == 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

    public final Carousel copy(String icon, String title, String subtitle, String info, MoreInfo moreInfo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(icon, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(info, "");
        Carousel carousel = new Carousel(icon, title, subtitle, info, moreInfo);
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return carousel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final MoreInfo component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        MoreInfo moreInfo = this.moreInfo;
        int i5 = i3 + 115;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return moreInfo;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<Carousel> {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Carousel[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 113;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Carousel[] carouselArrFlutterError = FlutterError(i);
            int i5 = FlutterError + 49;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return carouselArrFlutterError;
            }
            throw null;
        }

        private static Carousel[] FlutterError(int i) {
            int i2 = 2 % 2;
            int i3 = IsEnabledMessageCompanion + 13;
            FlutterError = i3 % 128;
            Carousel[] carouselArr = new Carousel[i];
            if (i3 % 2 == 0) {
                return carouselArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ Carousel createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                ColorUtils(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Carousel carouselColorUtils = ColorUtils(parcel);
            int i3 = IsEnabledMessageCompanion + 21;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return carouselColorUtils;
        }

        private static Carousel ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            int i2 = FlutterError + 73;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            MoreInfo moreInfoCreateFromParcel = null;
            Intrinsics.checkNotNullParameter(parcel, "");
            if (i3 == 0) {
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readString();
                parcel.readInt();
                throw null;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                int i4 = FlutterError + 101;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            } else {
                moreInfoCreateFromParcel = MoreInfo.CREATOR.createFromParcel(parcel);
            }
            return new Carousel(string, string2, string3, string4, moreInfoCreateFromParcel);
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.info;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 99;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Carousel copy$default(Carousel carousel, String str, String str2, String str3, String str4, MoreInfo moreInfo, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 77;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                String str5 = carousel.icon;
                throw null;
            }
            str = carousel.icon;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = carousel.title;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i4 = ColorUtilsCompanion + 25;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                String str8 = carousel.subtitle;
                throw null;
            }
            str3 = carousel.subtitle;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i5 = FlutterError + 17;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            str4 = carousel.info;
            int i8 = i6 + 17;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            moreInfo = carousel.moreInfo;
        }
        return carousel.copy(str6, str7, str9, str10, moreInfo);
    }

    static {
        int i = ColorUtils + 47;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
