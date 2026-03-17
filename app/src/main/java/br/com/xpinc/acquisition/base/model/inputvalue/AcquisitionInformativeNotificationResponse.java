package br.com.xpinc.acquisition.base.model.inputvalue;

import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJX\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\"\u0010\f"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "", "", "onWarning", "onMinimum", "onMinimumDiscounted", "onMaximum", "onInformative", "onOverBalance", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/acquisition/base/model/inputvalue/AcquisitionInformativeNotificationResponse;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getOnWarning", "getOnMinimum", "getOnMinimumDiscounted", "getOnMaximum", "getOnInformative", "getOnOverBalance"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionInformativeNotificationResponse {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String onInformative;
    private final String onMaximum;
    private final String onMinimum;
    private final String onMinimumDiscounted;
    private final String onOverBalance;
    private final String onWarning;

    public AcquisitionInformativeNotificationResponse(String str, String str2, String str3, String str4, String str5, String str6) {
        this.onWarning = str;
        this.onMinimum = str2;
        this.onMinimumDiscounted = str3;
        this.onMaximum = str4;
        this.onInformative = str5;
        this.onOverBalance = str6;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionInformativeNotificationResponse(String str, String str2, String str3, String str4, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str7;
        String str8;
        String str9;
        Object obj = null;
        String str10 = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 45;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            str7 = null;
        } else {
            str7 = str2;
        }
        String str11 = (i & 4) != 0 ? null : str3;
        if ((i & 8) != 0) {
            int i4 = ColorUtils + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str8 = null;
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtils + 29;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                throw null;
            }
            int i8 = 2 % 2;
            str9 = null;
        } else {
            str9 = str5;
        }
        this(str10, str7, str11, str8, str9, (i & 32) != 0 ? null : str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.onWarning;
        String str2 = this.onMinimum;
        String str3 = this.onMinimumDiscounted;
        String str4 = this.onMaximum;
        String str5 = this.onInformative;
        String str6 = this.onOverBalance;
        StringBuilder sb = new StringBuilder("AcquisitionInformativeNotificationResponse(onWarning=");
        sb.append(str);
        sb.append(", onMinimum=");
        sb.append(str2);
        sb.append(", onMinimumDiscounted=");
        sb.append(str3);
        sb.append(", onMaximum=");
        sb.append(str4);
        sb.append(", onInformative=");
        sb.append(str5);
        sb.append(", onOverBalance=");
        sb.append(str6);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        int iHashCode2 = 0;
        int iHashCode3 = (i2 % 2 != 0 ? (str = this.onWarning) != null : (str = this.onWarning) != null) ? str.hashCode() : 0;
        String str2 = this.onMinimum;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.onMinimumDiscounted;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.onMaximum;
        if (str4 == null) {
            int i3 = FlutterError + 71;
            ColorUtils = i3 % 128;
            iHashCode = i3 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode = str4.hashCode();
        }
        String str5 = this.onInformative;
        int iHashCode6 = str5 == null ? 0 : str5.hashCode();
        String str6 = this.onOverBalance;
        if (str6 != null) {
            iHashCode2 = str6.hashCode();
            int i4 = ColorUtils + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode) * 31) + iHashCode6) * 31) + iHashCode2;
    }

    public final String getOnWarning() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onWarning;
        int i5 = i2 + 63;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOnOverBalance() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onOverBalance;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getOnMinimumDiscounted() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.onMinimumDiscounted;
        }
        throw null;
    }

    public final String getOnMinimum() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onMinimum;
        int i5 = i2 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 5 / 0;
        }
        return str;
    }

    public final String getOnMaximum() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onMaximum;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getOnInformative() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.onInformative;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 49 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionInformativeNotificationResponse)) {
            int i2 = ColorUtils + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse = (AcquisitionInformativeNotificationResponse) other;
        if (!Intrinsics.areEqual(this.onWarning, acquisitionInformativeNotificationResponse.onWarning) || !Intrinsics.areEqual(this.onMinimum, acquisitionInformativeNotificationResponse.onMinimum)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.onMinimumDiscounted, acquisitionInformativeNotificationResponse.onMinimumDiscounted)) {
            int i4 = FlutterError + 89;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.onMaximum, acquisitionInformativeNotificationResponse.onMaximum) || !Intrinsics.areEqual(this.onInformative, acquisitionInformativeNotificationResponse.onInformative) || !Intrinsics.areEqual(this.onOverBalance, acquisitionInformativeNotificationResponse.onOverBalance)) {
            return false;
        }
        int i6 = ColorUtils + 49;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        throw null;
    }

    public final AcquisitionInformativeNotificationResponse copy(String onWarning, String onMinimum, String onMinimumDiscounted, String onMaximum, String onInformative, String onOverBalance) {
        int i = 2 % 2;
        AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse = new AcquisitionInformativeNotificationResponse(onWarning, onMinimum, onMinimumDiscounted, onMaximum, onInformative, onOverBalance);
        int i2 = ColorUtils + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionInformativeNotificationResponse;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onOverBalance;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 79;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onInformative;
        int i5 = i2 + 19;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onMaximum;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.onMinimumDiscounted;
        if (i3 != 0) {
            int i4 = 81 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.onMinimum;
        int i5 = i2 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.onWarning;
        int i5 = i3 + 53;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionInformativeNotificationResponse copy$default(AcquisitionInformativeNotificationResponse acquisitionInformativeNotificationResponse, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = acquisitionInformativeNotificationResponse.onWarning;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            str2 = acquisitionInformativeNotificationResponse.onMinimum;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = acquisitionInformativeNotificationResponse.onMinimumDiscounted;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i3 = ColorUtils + 33;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            str4 = acquisitionInformativeNotificationResponse.onMaximum;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            int i5 = ColorUtils + 85;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                String str11 = acquisitionInformativeNotificationResponse.onInformative;
                throw null;
            }
            str5 = acquisitionInformativeNotificationResponse.onInformative;
        }
        String str12 = str5;
        if ((i & 32) != 0) {
            int i6 = FlutterError + 41;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str6 = acquisitionInformativeNotificationResponse.onOverBalance;
        }
        return acquisitionInformativeNotificationResponse.copy(str7, str8, str9, str10, str12, str6);
    }

    public AcquisitionInformativeNotificationResponse() {
        this(null, null, null, null, null, null, 63, null);
    }
}
