package br.com.xp.push.shoppingCart.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ8\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0012J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\nJ\u001d\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b#\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b$\u0010\n"}, d2 = {"Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "Landroid/os/Parcelable;", "", "header", "title", "url", "documentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "", "describeContents", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getHeader", "getTitle", "getUrl", "getDocumentType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XPDynamicPushPdf implements Parcelable {
    public static final Parcelable.Creator<XPDynamicPushPdf> CREATOR = new Creator();
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private static int IsEnabledMessageCompanion;
    private final String documentType;
    private final String header;
    private final String title;
    private final String url;

    @JsonCreator
    public XPDynamicPushPdf(@JsonProperty("header") String str, @JsonProperty("title") String str2, @JsonProperty("url") String str3, @JsonProperty("documentType") String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.header = str;
        this.title = str2;
        this.url = str3;
        this.documentType = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int i = 2 % 2;
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dest, "");
        dest.writeString(this.header);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.documentType);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.header;
        String str2 = this.title;
        String str3 = this.url;
        String str4 = this.documentType;
        StringBuilder sb = new StringBuilder("XPDynamicPushPdf(header=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", url=");
        sb.append(str3);
        sb.append(", documentType=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 69 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.header.hashCode();
        if (i3 != 0) {
            iHashCode = ((((iHashCode2 >> 100) >>> this.title.hashCode()) - 96) % this.url.hashCode()) << 97;
            str = this.documentType;
        } else {
            iHashCode = ((((iHashCode2 * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31;
            str = this.documentType;
        }
        return iHashCode + str.hashCode();
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getHeader() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.header;
        int i5 = i3 + 107;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getDocumentType() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.documentType;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i5 = i4 + 89;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return true;
        }
        if (!(other instanceof XPDynamicPushPdf)) {
            int i7 = i2 + 99;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        XPDynamicPushPdf xPDynamicPushPdf = (XPDynamicPushPdf) other;
        if ((!Intrinsics.areEqual(this.header, xPDynamicPushPdf.header)) || !Intrinsics.areEqual(this.title, xPDynamicPushPdf.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.url, xPDynamicPushPdf.url)) {
            return Intrinsics.areEqual(this.documentType, xPDynamicPushPdf.documentType);
        }
        int i9 = FlutterError;
        int i10 = i9 + 93;
        ColorUtils = i10 % 128;
        boolean z = i10 % 2 == 0;
        int i11 = i9 + 7;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return 0;
    }

    public final XPDynamicPushPdf copy(@JsonProperty("header") String header, @JsonProperty("title") String title, @JsonProperty("url") String url, @JsonProperty("documentType") String documentType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(header, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(url, "");
        Intrinsics.checkNotNullParameter(documentType, "");
        XPDynamicPushPdf xPDynamicPushPdf = new XPDynamicPushPdf(header, title, url, documentType);
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 98 / 0;
        }
        return xPDynamicPushPdf;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<XPDynamicPushPdf> {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushPdf[] newArray(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            XPDynamicPushPdf[] xPDynamicPushPdfArrColorUtilsCompanion = ColorUtilsCompanion(i);
            int i5 = ColorUtilsCompanion + 59;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return xPDynamicPushPdfArrColorUtilsCompanion;
        }

        private static XPDynamicPushPdf[] ColorUtilsCompanion(int i) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 77;
            IsEnabledMessageCompanion = i4 % 128;
            XPDynamicPushPdf[] xPDynamicPushPdfArr = new XPDynamicPushPdf[i];
            if (i4 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i5 = i3 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 69 / 0;
            }
            return xPDynamicPushPdfArr;
        }

        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ XPDynamicPushPdf createFromParcel(Parcel parcel) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 15;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ColorUtils(parcel);
                throw null;
            }
            XPDynamicPushPdf xPDynamicPushPdfColorUtils = ColorUtils(parcel);
            int i3 = ColorUtilsCompanion + 125;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return xPDynamicPushPdfColorUtils;
        }

        private static XPDynamicPushPdf ColorUtils(Parcel parcel) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(parcel, "");
            XPDynamicPushPdf xPDynamicPushPdf = new XPDynamicPushPdf(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            int i2 = IsEnabledMessageCompanion + 117;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return xPDynamicPushPdf;
        }
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.documentType;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 13;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.header;
        }
        throw null;
    }

    public static /* synthetic */ XPDynamicPushPdf copy$default(XPDynamicPushPdf xPDynamicPushPdf, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 97;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = xPDynamicPushPdf.header;
        }
        if ((i & 2) != 0) {
            str2 = xPDynamicPushPdf.title;
        }
        if ((i & 4) != 0) {
            str3 = xPDynamicPushPdf.url;
            int i6 = i4 + 103;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 8) != 0) {
            int i8 = ColorUtils + 47;
            int i9 = i8 % 128;
            FlutterError = i9;
            if (i8 % 2 != 0) {
                str4 = xPDynamicPushPdf.documentType;
                int i10 = 74 / 0;
            } else {
                str4 = xPDynamicPushPdf.documentType;
            }
            int i11 = i9 + 85;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
        }
        return xPDynamicPushPdf.copy(str, str2, str3, str4);
    }

    static {
        int i = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
