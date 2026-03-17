package br.com.xpinc.acquisition.base.model.dialog;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\rJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JX\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b!\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\"\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b\t\u0010\u0013"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;", "", "", "label", "message", "closeIcon", "infoIcon", "infoIconColor", "", "isHidden", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lbr/com/xpinc/acquisition/base/model/dialog/AcquisitionDialogDataResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLabel", "getMessage", "getCloseIcon", "getInfoIcon", "getInfoIconColor", "Ljava/lang/Boolean;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionDialogDataResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String closeIcon;
    private final String infoIcon;
    private final String infoIconColor;
    private final Boolean isHidden;
    private final String label;
    private final String message;

    public AcquisitionDialogDataResponse(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this.label = str;
        this.message = str2;
        this.closeIcon = str3;
        this.infoIcon = str4;
        this.infoIconColor = str5;
        this.isHidden = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionDialogDataResponse(String str, String str2, String str3, String str4, String str5, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        Boolean bool2 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 87;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 121;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
            str6 = null;
        } else {
            str6 = str2;
        }
        String str9 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i6 = FlutterError + 85;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str7 = null;
        } else {
            str7 = str4;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtils + 85;
            FlutterError = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            int i9 = 2 % 2;
            str8 = null;
        } else {
            str8 = str5;
        }
        if ((i & 32) != 0) {
            int i10 = ColorUtils + 29;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        } else {
            bool2 = bool;
        }
        this(str, str6, str9, str7, str8, bool2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.message;
        String str3 = this.closeIcon;
        String str4 = this.infoIcon;
        String str5 = this.infoIconColor;
        Boolean bool = this.isHidden;
        StringBuilder sb = new StringBuilder("AcquisitionDialogDataResponse(label=");
        sb.append(str);
        sb.append(", message=");
        sb.append(str2);
        sb.append(", closeIcon=");
        sb.append(str3);
        sb.append(", infoIcon=");
        sb.append(str4);
        sb.append(", infoIconColor=");
        sb.append(str5);
        sb.append(", isHidden=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean isHidden() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isHidden;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.label;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.message;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.closeIcon;
        if (str3 == null) {
            int i4 = ColorUtils + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str3.hashCode();
        }
        String str4 = this.infoIcon;
        int iHashCode4 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.infoIconColor;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        Boolean bool = this.isHidden;
        return (((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (bool != null ? bool.hashCode() : 0);
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.label;
        }
        throw null;
    }

    public final String getInfoIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.infoIconColor;
        int i4 = i3 + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getInfoIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.infoIcon;
        }
        throw null;
    }

    public final String getCloseIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.closeIcon;
        int i5 = i3 + 87;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 81;
            FlutterError = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof AcquisitionDialogDataResponse)) {
            int i3 = ColorUtils + 27;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        AcquisitionDialogDataResponse acquisitionDialogDataResponse = (AcquisitionDialogDataResponse) other;
        if (!Intrinsics.areEqual(this.label, acquisitionDialogDataResponse.label)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.message, acquisitionDialogDataResponse.message)) {
            int i5 = ColorUtils + 35;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.closeIcon, acquisitionDialogDataResponse.closeIcon)) {
            return false;
        }
        if (Intrinsics.areEqual(this.infoIcon, acquisitionDialogDataResponse.infoIcon)) {
            return Intrinsics.areEqual(this.infoIconColor, acquisitionDialogDataResponse.infoIconColor) && !(Intrinsics.areEqual(this.isHidden, acquisitionDialogDataResponse.isHidden) ^ true);
        }
        int i7 = ColorUtils + 109;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final AcquisitionDialogDataResponse copy(String label, String message, String closeIcon, String infoIcon, String infoIconColor, Boolean isHidden) {
        int i = 2 % 2;
        AcquisitionDialogDataResponse acquisitionDialogDataResponse = new AcquisitionDialogDataResponse(label, message, closeIcon, infoIcon, infoIconColor, isHidden);
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return acquisitionDialogDataResponse;
        }
        throw null;
    }

    public final Boolean component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        Boolean bool = this.isHidden;
        int i5 = i3 + 55;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 65 / 0;
        }
        return bool;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.infoIconColor;
        int i5 = i2 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.infoIcon;
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.closeIcon;
        int i5 = i2 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.message;
        int i5 = i3 + 17;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ AcquisitionDialogDataResponse copy$default(AcquisitionDialogDataResponse acquisitionDialogDataResponse, String str, String str2, String str3, String str4, String str5, Boolean bool, int i, Object obj) {
        String str6;
        String str7;
        String str8;
        String str9;
        int i2 = 2 % 2;
        int i3 = FlutterError + 13;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str6 = acquisitionDialogDataResponse.label;
            int i5 = i4 + 57;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } else {
            str6 = str;
        }
        String str10 = (i & 2) != 0 ? acquisitionDialogDataResponse.message : str2;
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i7 = FlutterError + 75;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                String str11 = acquisitionDialogDataResponse.closeIcon;
                throw null;
            }
            str7 = acquisitionDialogDataResponse.closeIcon;
        } else {
            str7 = str3;
        }
        if ((i & 8) != 0) {
            int i8 = FlutterError + 125;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                String str12 = acquisitionDialogDataResponse.infoIcon;
                obj2.hashCode();
                throw null;
            }
            str8 = acquisitionDialogDataResponse.infoIcon;
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i9 = FlutterError + 35;
            ColorUtils = i9 % 128;
            if (i9 % 2 != 0) {
                str9 = acquisitionDialogDataResponse.infoIconColor;
                int i10 = 94 / 0;
            } else {
                str9 = acquisitionDialogDataResponse.infoIconColor;
            }
        } else {
            str9 = str5;
        }
        AcquisitionDialogDataResponse acquisitionDialogDataResponseCopy = acquisitionDialogDataResponse.copy(str6, str10, str7, str8, str9, (i & 32) != 0 ? acquisitionDialogDataResponse.isHidden : bool);
        int i11 = FlutterError + 45;
        ColorUtils = i11 % 128;
        if (i11 % 2 == 0) {
            return acquisitionDialogDataResponseCopy;
        }
        obj2.hashCode();
        throw null;
    }

    public AcquisitionDialogDataResponse() {
        this(null, null, null, null, null, null, 63, null);
    }
}
