package br.com.xpinc.acquisition.base.model.error;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;", "", "", "image", "title", "message", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "linkTextButton", "type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorComponentResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getImage", "getTitle", "getMessage", "Lbr/com/xpinc/acquisition/base/model/error/AcquisitionErrorLinkTextResponse;", "getLinkTextButton", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionErrorComponentResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String image;
    private final AcquisitionErrorLinkTextResponse linkTextButton;
    private final String message;
    private final String title;
    private final String type;

    public AcquisitionErrorComponentResponse(String str, String str2, String str3, AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse, String str4) {
        this.image = str;
        this.title = str2;
        this.message = str3;
        this.linkTextButton = acquisitionErrorLinkTextResponse;
        this.type = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionErrorComponentResponse(String str, String str2, String str3, AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse2;
        String str6 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i4 = 2 % 2;
            str5 = null;
        } else {
            str5 = str2;
        }
        String str7 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            acquisitionErrorLinkTextResponse2 = null;
        } else {
            acquisitionErrorLinkTextResponse2 = acquisitionErrorLinkTextResponse;
        }
        if ((i & 16) != 0) {
            int i8 = FlutterError + 67;
            int i9 = i8 % 128;
            ColorUtils = i9;
            int i10 = i8 % 2;
            int i11 = i9 + 35;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 2 % 2;
            }
        } else {
            str6 = str4;
        }
        this(str, str5, str7, acquisitionErrorLinkTextResponse2, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.image;
        String str2 = this.title;
        String str3 = this.message;
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = this.linkTextButton;
        String str4 = this.type;
        StringBuilder sb = new StringBuilder("AcquisitionErrorComponentResponse(image=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", message=");
        sb.append(str3);
        sb.append(", linkTextButton=");
        sb.append(acquisitionErrorLinkTextResponse);
        sb.append(", type=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.image;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        int iHashCode5 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.message;
        if (str3 == null) {
            int i4 = ColorUtils + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = this.linkTextButton;
        if (acquisitionErrorLinkTextResponse == null) {
            int i6 = FlutterError + 73;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = acquisitionErrorLinkTextResponse.hashCode();
        }
        String str4 = this.type;
        if (str4 != null) {
            int i8 = FlutterError + 39;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 12 / 0;
                iHashCode3 = str4.hashCode();
            } else {
                iHashCode3 = str4.hashCode();
            }
        }
        int i10 = (((((((iHashCode4 * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3;
        int i11 = ColorUtils + 27;
        FlutterError = i11 % 128;
        if (i11 % 2 != 0) {
            return i10;
        }
        throw null;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.type;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 3;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionErrorLinkTextResponse getLinkTextButton() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = this.linkTextButton;
        int i5 = i3 + 69;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionErrorLinkTextResponse;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.image;
        if (i3 != 0) {
            int i4 = 15 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionErrorComponentResponse)) {
            int i4 = i3 + 69;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 121;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse = (AcquisitionErrorComponentResponse) other;
        if (!Intrinsics.areEqual(this.image, acquisitionErrorComponentResponse.image)) {
            int i9 = ColorUtils + 69;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, acquisitionErrorComponentResponse.title) || !Intrinsics.areEqual(this.message, acquisitionErrorComponentResponse.message)) {
            return false;
        }
        if (Intrinsics.areEqual(this.linkTextButton, acquisitionErrorComponentResponse.linkTextButton)) {
            return Intrinsics.areEqual(this.type, acquisitionErrorComponentResponse.type);
        }
        int i11 = FlutterError + 29;
        ColorUtils = i11 % 128;
        return i11 % 2 != 0;
    }

    public final AcquisitionErrorComponentResponse copy(String image, String title, String message, AcquisitionErrorLinkTextResponse linkTextButton, String type) {
        int i = 2 % 2;
        AcquisitionErrorComponentResponse acquisitionErrorComponentResponse = new AcquisitionErrorComponentResponse(image, title, message, linkTextButton, type);
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionErrorComponentResponse;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final AcquisitionErrorLinkTextResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse = this.linkTextButton;
        int i4 = i2 + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionErrorLinkTextResponse;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.message;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 22 / 0;
        }
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.image;
            int i4 = 71 / 0;
        } else {
            str = this.image;
        }
        int i5 = i3 + 117;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ AcquisitionErrorComponentResponse copy$default(AcquisitionErrorComponentResponse acquisitionErrorComponentResponse, String str, String str2, String str3, AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 51;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                String str5 = acquisitionErrorComponentResponse.image;
                throw null;
            }
            str = acquisitionErrorComponentResponse.image;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            int i7 = i3 + 25;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                String str7 = acquisitionErrorComponentResponse.title;
                throw null;
            }
            str2 = acquisitionErrorComponentResponse.title;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = acquisitionErrorComponentResponse.message;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            acquisitionErrorLinkTextResponse = acquisitionErrorComponentResponse.linkTextButton;
        }
        AcquisitionErrorLinkTextResponse acquisitionErrorLinkTextResponse2 = acquisitionErrorLinkTextResponse;
        if ((i & 16) != 0) {
            str4 = acquisitionErrorComponentResponse.type;
        }
        return acquisitionErrorComponentResponse.copy(str6, str8, str9, acquisitionErrorLinkTextResponse2, str4);
    }

    public AcquisitionErrorComponentResponse() {
        this(null, null, null, null, null, 31, null);
    }
}
