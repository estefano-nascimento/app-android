package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019Jb\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b'\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010(\u001a\u0004\b)\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010\u0017R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b-\u0010\u0019"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "", "", "type", "path", "nextScreenType", "nextScreenTitle", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "body", "", "clearStack", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;ZLbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "component6", "()Z", "component7", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;ZLbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getPath", "getNextScreenType", "getNextScreenTitle", "Lbr/com/xpinc/acquisition/base/model/AcquisitionOrderBodyResponse;", "getBody", "Z", "getClearStack", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionActionResponse {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final AcquisitionAnalyticsResponse analytics;
    private final AcquisitionOrderBodyResponse body;
    private final boolean clearStack;
    private final String nextScreenTitle;
    private final String nextScreenType;
    private final String path;
    private final String type;

    public AcquisitionActionResponse(String str, String str2, String str3, String str4, AcquisitionOrderBodyResponse acquisitionOrderBodyResponse, boolean z, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse) {
        this.type = str;
        this.path = str2;
        this.nextScreenType = str3;
        this.nextScreenTitle = str4;
        this.body = acquisitionOrderBodyResponse;
        this.clearStack = z;
        this.analytics = acquisitionAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionActionResponse(String str, String str2, String str3, String str4, AcquisitionOrderBodyResponse acquisitionOrderBodyResponse, boolean z, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse2;
        boolean z2 = false;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse2 = null;
        if ((i & 1) != 0) {
            int i2 = ColorUtilsCompanion + 21;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 14 / 0;
            }
            int i4 = 2 % 2;
            str = null;
        }
        String str6 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i5 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        String str7 = (i & 8) != 0 ? null : str4;
        if ((i & 16) != 0) {
            int i6 = ColorUtilsCompanion + 121;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 33 / 0;
            }
            acquisitionOrderBodyResponse2 = null;
        } else {
            acquisitionOrderBodyResponse2 = acquisitionOrderBodyResponse;
        }
        if ((i & 32) != 0) {
            int i8 = ColorUtilsCompanion + 3;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        } else {
            z2 = z;
        }
        if ((i & 64) != 0) {
            int i10 = 2 % 2;
        } else {
            acquisitionAnalyticsResponse2 = acquisitionAnalyticsResponse;
        }
        this(str, str6, str5, str7, acquisitionOrderBodyResponse2, z2, acquisitionAnalyticsResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        String str2 = this.path;
        String str3 = this.nextScreenType;
        String str4 = this.nextScreenTitle;
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse = this.body;
        boolean z = this.clearStack;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionActionResponse(type=");
        sb.append(str);
        sb.append(", path=");
        sb.append(str2);
        sb.append(", nextScreenType=");
        sb.append(str3);
        sb.append(", nextScreenTitle=");
        sb.append(str4);
        sb.append(", body=");
        sb.append(acquisitionOrderBodyResponse);
        sb.append(", clearStack=");
        sb.append(z);
        sb.append(", analytics=");
        sb.append(acquisitionAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.type;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.path;
        if (str2 == null) {
            int i2 = ColorUtilsCompanion + 25;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 5 % 5;
            }
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.nextScreenType;
        if (str3 == null) {
            int i4 = ColorUtilsCompanion + 25;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.nextScreenTitle;
        if (str4 == null) {
            int i6 = ColorUtils + 67;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = str4.hashCode();
        }
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse = this.body;
        int iHashCode5 = acquisitionOrderBodyResponse == null ? 0 : acquisitionOrderBodyResponse.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.clearStack);
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        return (((((((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iM) * 31) + (acquisitionAnalyticsResponse != null ? acquisitionAnalyticsResponse.hashCode() : 0);
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return str;
    }

    public final String getPath() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.path;
        int i5 = i2 + 7;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNextScreenType() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nextScreenType;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getNextScreenTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.nextScreenTitle;
        int i5 = i2 + 59;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean getClearStack() {
        boolean z;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            z = this.clearStack;
            int i4 = 96 / 0;
        } else {
            z = this.clearStack;
        }
        int i5 = i3 + 73;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionOrderBodyResponse getBody() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 13;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse = this.body;
        int i4 = i2 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionOrderBodyResponse;
    }

    public final AcquisitionAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 47;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        int i5 = i2 + 89;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionAnalyticsResponse;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AcquisitionActionResponse)) {
            int i4 = i3 + 25;
            ColorUtilsCompanion = i4 % 128;
            return i4 % 2 == 0;
        }
        AcquisitionActionResponse acquisitionActionResponse = (AcquisitionActionResponse) other;
        if (!Intrinsics.areEqual(this.type, acquisitionActionResponse.type) || !Intrinsics.areEqual(this.path, acquisitionActionResponse.path)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.nextScreenType, acquisitionActionResponse.nextScreenType)) {
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 71;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.nextScreenTitle, acquisitionActionResponse.nextScreenTitle)) {
            int i10 = ColorUtils + 29;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.body, acquisitionActionResponse.body)) {
            return false;
        }
        if (this.clearStack == acquisitionActionResponse.clearStack) {
            return Intrinsics.areEqual(this.analytics, acquisitionActionResponse.analytics);
        }
        int i12 = ColorUtils + 95;
        int i13 = i12 % 128;
        ColorUtilsCompanion = i13;
        boolean z = i12 % 2 == 0;
        int i14 = i13 + 13;
        ColorUtils = i14 % 128;
        if (i14 % 2 == 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final AcquisitionActionResponse copy(String type, String path, String nextScreenType, String nextScreenTitle, AcquisitionOrderBodyResponse body, boolean clearStack, AcquisitionAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionActionResponse acquisitionActionResponse = new AcquisitionActionResponse(type, path, nextScreenType, nextScreenTitle, body, clearStack, analytics);
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 63 / 0;
        }
        return acquisitionActionResponse;
    }

    public final AcquisitionAnalyticsResponse component7() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        int i4 = i3 + 85;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsResponse;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.clearStack;
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionOrderBodyResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.body;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.nextScreenTitle;
        int i5 = i3 + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        ColorUtils = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.nextScreenType;
        int i4 = i3 + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.path;
        int i4 = i3 + 83;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.type;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AcquisitionActionResponse copy$default(AcquisitionActionResponse acquisitionActionResponse, String str, String str2, String str3, String str4, AcquisitionOrderBodyResponse acquisitionOrderBodyResponse, boolean z, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, Object obj) {
        String str5;
        boolean z2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse2;
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 47;
        ColorUtilsCompanion = i4 % 128;
        String str6 = (i4 % 2 == 0 || (i & 1) == 0) ? str : acquisitionActionResponse.type;
        String str7 = (i & 2) != 0 ? acquisitionActionResponse.path : str2;
        String str8 = (i & 4) != 0 ? acquisitionActionResponse.nextScreenType : str3;
        if ((i & 8) != 0) {
            int i5 = i3 + 59;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                str5 = acquisitionActionResponse.nextScreenTitle;
                int i6 = 79 / 0;
            } else {
                str5 = acquisitionActionResponse.nextScreenTitle;
            }
        } else {
            str5 = str4;
        }
        AcquisitionOrderBodyResponse acquisitionOrderBodyResponse2 = (i & 16) != 0 ? acquisitionActionResponse.body : acquisitionOrderBodyResponse;
        if ((i & 32) != 0) {
            int i7 = i3 + 41;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            z2 = acquisitionActionResponse.clearStack;
        } else {
            z2 = z;
        }
        if ((i & 64) != 0) {
            acquisitionAnalyticsResponse2 = acquisitionActionResponse.analytics;
            int i9 = i3 + 85;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
        } else {
            acquisitionAnalyticsResponse2 = acquisitionAnalyticsResponse;
        }
        return acquisitionActionResponse.copy(str6, str7, str8, str5, acquisitionOrderBodyResponse2, z2, acquisitionAnalyticsResponse2);
    }

    public AcquisitionActionResponse() {
        this(null, null, null, null, null, false, null, 127, null);
    }
}
