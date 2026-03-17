package br.com.xpinc.pix.pix_service.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ:\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u001b\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u001c\u0010\n"}, d2 = {"Lbr/com/xpinc/pix/pix_service/model/PixBankOptionResponse;", "", "", "name", "ispb", "abbreviation", "iconUrl", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/pix/pix_service/model/PixBankOptionResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getName", "getIspb", "getAbbreviation", "getIconUrl"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PixBankOptionResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String abbreviation;
    private final String iconUrl;
    private final String ispb;
    private final String name;

    public PixBankOptionResponse(String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.name = str;
        this.ispb = str2;
        this.abbreviation = str3;
        this.iconUrl = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PixBankOptionResponse(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 37;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 3;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str4 = null;
        }
        this(str, str2, str3, str4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.name;
        String str2 = this.ispb;
        String str3 = this.abbreviation;
        String str4 = this.iconUrl;
        StringBuilder sb = new StringBuilder("PixBankOptionResponse(name=");
        sb.append(str);
        sb.append(", ispb=");
        sb.append(str2);
        sb.append(", abbreviation=");
        sb.append(str3);
        sb.append(", iconUrl=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.name.hashCode();
        int iHashCode3 = this.ispb.hashCode();
        int iHashCode4 = this.abbreviation.hashCode();
        String str = this.iconUrl;
        if (str == null) {
            int i2 = FlutterError + 21;
            int i3 = i2 % 128;
            ColorUtils = i3;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
            int i4 = i3 + 5;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = str.hashCode();
        }
        int i6 = (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode;
        int i7 = ColorUtils + 75;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.name;
        int i4 = i2 + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getIspb() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ispb;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIconUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.iconUrl;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAbbreviation() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.abbreviation;
        int i5 = i2 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 17;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i4 = i2 + 23;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
        if (!(other instanceof PixBankOptionResponse)) {
            int i6 = i2 + 73;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        PixBankOptionResponse pixBankOptionResponse = (PixBankOptionResponse) other;
        if (!Intrinsics.areEqual(this.name, pixBankOptionResponse.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ispb, pixBankOptionResponse.ispb)) {
            int i8 = ColorUtils + 103;
            FlutterError = i8 % 128;
            return i8 % 2 != 0;
        }
        if (Intrinsics.areEqual(this.abbreviation, pixBankOptionResponse.abbreviation)) {
            return Intrinsics.areEqual(this.iconUrl, pixBankOptionResponse.iconUrl);
        }
        int i9 = ColorUtils + 57;
        FlutterError = i9 % 128;
        if (i9 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final PixBankOptionResponse copy(String name, String ispb, String abbreviation, String iconUrl) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(ispb, "");
        Intrinsics.checkNotNullParameter(abbreviation, "");
        PixBankOptionResponse pixBankOptionResponse = new PixBankOptionResponse(name, ispb, abbreviation, iconUrl);
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return pixBankOptionResponse;
        }
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            str = this.iconUrl;
            int i4 = 78 / 0;
        } else {
            str = this.iconUrl;
        }
        int i5 = i3 + 75;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.abbreviation;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ispb;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PixBankOptionResponse copy$default(PixBankOptionResponse pixBankOptionResponse, String str, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 53;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                str = pixBankOptionResponse.name;
                int i4 = 72 / 0;
            } else {
                str = pixBankOptionResponse.name;
            }
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 101;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                String str5 = pixBankOptionResponse.ispb;
                throw null;
            }
            str2 = pixBankOptionResponse.ispb;
        }
        if ((i & 4) != 0) {
            str3 = pixBankOptionResponse.abbreviation;
        }
        if ((i & 8) != 0) {
            str4 = pixBankOptionResponse.iconUrl;
            int i6 = FlutterError + 91;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        }
        return pixBankOptionResponse.copy(str, str2, str3, str4);
    }
}
