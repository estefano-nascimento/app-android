package br.com.xpinc.acquisition.base.model;

import br.com.xpinc.acquisition.base.model.analytics.AcquisitionAnalyticsResponse;
import com.appsamurai.storyly.exoplayer2.core.analytics.AnalyticsListener;
import com.squareup.moshi.JsonClass;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b(\u0010)J\u008e\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010-\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00101\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b1\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u00105\u001a\u0004\b6\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010\u001dR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u00109\u001a\u0004\b:\u0010\u001fR\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010!R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\b@\u0010%R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bB\u0010'R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010C\u001a\u0004\bD\u0010)"}, d2 = {"Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "", "", "id", "uniqueId", "", "enabled", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "androidAction", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;", "data", "", "dependencies", "Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;", "sendableData", "", "height", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "style", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;Ljava/lang/Integer;Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "component5", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;", "component6", "()Ljava/util/List;", "component7", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;", "component8", "()Ljava/lang/Integer;", "component9", "()Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "component10", "()Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;Ljava/util/List;Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;Ljava/lang/Integer;Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;)Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentResponse;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getUniqueId", "Ljava/lang/Boolean;", "getEnabled", "Lbr/com/xpinc/acquisition/base/model/AcquisitionActionResponse;", "getAndroidAction", "Lbr/com/xpinc/acquisition/base/model/AcquisitionDataResponse;", "getData", "Ljava/util/List;", "getDependencies", "Lbr/com/xpinc/acquisition/base/model/AcquisitionSendableDataResponse;", "getSendableData", "Ljava/lang/Integer;", "getHeight", "Lbr/com/xpinc/acquisition/base/model/AcquisitionComponentStyleResponse;", "getStyle", "Lbr/com/xpinc/acquisition/base/model/analytics/AcquisitionAnalyticsResponse;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionComponentResponse {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final AcquisitionAnalyticsResponse analytics;
    private final AcquisitionActionResponse androidAction;
    private final AcquisitionDataResponse data;
    private final List<String> dependencies;
    private final Boolean enabled;
    private final Integer height;
    private final String id;
    private final AcquisitionSendableDataResponse sendableData;
    private final AcquisitionComponentStyleResponse style;
    private final String uniqueId;

    public AcquisitionComponentResponse(String str, String str2, Boolean bool, AcquisitionActionResponse acquisitionActionResponse, AcquisitionDataResponse acquisitionDataResponse, List<String> list, AcquisitionSendableDataResponse acquisitionSendableDataResponse, Integer num, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse) {
        this.id = str;
        this.uniqueId = str2;
        this.enabled = bool;
        this.androidAction = acquisitionActionResponse;
        this.data = acquisitionDataResponse;
        this.dependencies = list;
        this.sendableData = acquisitionSendableDataResponse;
        this.height = num;
        this.style = acquisitionComponentStyleResponse;
        this.analytics = acquisitionAnalyticsResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionComponentResponse(String str, String str2, Boolean bool, AcquisitionActionResponse acquisitionActionResponse, AcquisitionDataResponse acquisitionDataResponse, List list, AcquisitionSendableDataResponse acquisitionSendableDataResponse, Integer num, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str3;
        String str4;
        AcquisitionDataResponse acquisitionDataResponse2;
        Integer num2;
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse2;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse2 = null;
        if ((i & 1) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 45;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 13;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i & 2) != 0) {
            int i8 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        Boolean bool2 = (i & 4) != 0 ? null : bool;
        AcquisitionActionResponse acquisitionActionResponse2 = (i & 8) != 0 ? null : acquisitionActionResponse;
        if ((i & 16) != 0) {
            int i9 = ColorUtils + 119;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                acquisitionAnalyticsResponse2.hashCode();
                throw null;
            }
            acquisitionDataResponse2 = null;
        } else {
            acquisitionDataResponse2 = acquisitionDataResponse;
        }
        List list2 = (i & 32) != 0 ? null : list;
        AcquisitionSendableDataResponse acquisitionSendableDataResponse2 = (i & 64) != 0 ? null : acquisitionSendableDataResponse;
        if ((i & 128) != 0) {
            int i10 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        if ((i & 256) != 0) {
            int i11 = ColorUtils + 7;
            FlutterError = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = 59 / 0;
            }
            acquisitionComponentStyleResponse2 = null;
        } else {
            acquisitionComponentStyleResponse2 = acquisitionComponentStyleResponse;
        }
        if ((i & 512) != 0) {
            int i13 = FlutterError + 41;
            ColorUtils = i13 % 128;
            if (i13 % 2 == 0) {
                int i14 = 59 / 0;
            }
            int i15 = 2 % 2;
        } else {
            acquisitionAnalyticsResponse2 = acquisitionAnalyticsResponse;
        }
        this(str3, str4, bool2, acquisitionActionResponse2, acquisitionDataResponse2, list2, acquisitionSendableDataResponse2, num2, acquisitionComponentStyleResponse2, acquisitionAnalyticsResponse2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.uniqueId;
        Boolean bool = this.enabled;
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        AcquisitionDataResponse acquisitionDataResponse = this.data;
        List<String> list = this.dependencies;
        AcquisitionSendableDataResponse acquisitionSendableDataResponse = this.sendableData;
        Integer num = this.height;
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = this.style;
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        StringBuilder sb = new StringBuilder("AcquisitionComponentResponse(id=");
        sb.append(str);
        sb.append(", uniqueId=");
        sb.append(str2);
        sb.append(", enabled=");
        sb.append(bool);
        sb.append(", androidAction=");
        sb.append(acquisitionActionResponse);
        sb.append(", data=");
        sb.append(acquisitionDataResponse);
        sb.append(", dependencies=");
        sb.append(list);
        sb.append(", sendableData=");
        sb.append(acquisitionSendableDataResponse);
        sb.append(", height=");
        sb.append(num);
        sb.append(", style=");
        sb.append(acquisitionComponentStyleResponse);
        sb.append(", analytics=");
        sb.append(acquisitionAnalyticsResponse);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 83;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = 2 % 2;
        String str = this.id;
        int iHashCode5 = 0;
        if (str == null) {
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = ColorUtils + 95;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.uniqueId;
        int iHashCode6 = str2 == null ? 0 : str2.hashCode();
        Boolean bool = this.enabled;
        int iHashCode7 = bool == null ? 0 : bool.hashCode();
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        if (acquisitionActionResponse == null) {
            int i6 = ColorUtils + 87;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = acquisitionActionResponse.hashCode();
        }
        AcquisitionDataResponse acquisitionDataResponse = this.data;
        if (acquisitionDataResponse == null) {
            int i8 = FlutterError + 53;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            iHashCode3 = 0;
        } else {
            iHashCode3 = acquisitionDataResponse.hashCode();
        }
        List<String> list = this.dependencies;
        int iHashCode8 = list == null ? 0 : list.hashCode();
        AcquisitionSendableDataResponse acquisitionSendableDataResponse = this.sendableData;
        if (acquisitionSendableDataResponse == null) {
            iHashCode4 = 0;
        } else {
            iHashCode4 = acquisitionSendableDataResponse.hashCode();
            int i10 = ColorUtils + 101;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
        }
        Integer num = this.height;
        int iHashCode9 = num == null ? 0 : num.hashCode();
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = this.style;
        int iHashCode10 = acquisitionComponentStyleResponse == null ? 0 : acquisitionComponentStyleResponse.hashCode();
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        if (acquisitionAnalyticsResponse != null) {
            int i12 = FlutterError + 105;
            ColorUtils = i12 % 128;
            int i13 = i12 % 2;
            iHashCode5 = acquisitionAnalyticsResponse.hashCode();
        }
        return (((((((((((((((((iHashCode * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode8) * 31) + iHashCode4) * 31) + iHashCode9) * 31) + iHashCode10) * 31) + iHashCode5;
    }

    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionComponentStyleResponse getStyle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.style;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionSendableDataResponse getSendableData() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionSendableDataResponse acquisitionSendableDataResponse = this.sendableData;
        int i5 = i2 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionSendableDataResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getHeight() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.height;
        int i4 = i2 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return num;
    }

    public final Boolean getEnabled() {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.enabled;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 36 / 0;
        }
        return bool;
    }

    public final List<String> getDependencies() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.dependencies;
        int i4 = i3 + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return list;
    }

    public final AcquisitionDataResponse getData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDataResponse acquisitionDataResponse = this.data;
        int i5 = i2 + 111;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDataResponse;
    }

    public final AcquisitionActionResponse getAndroidAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        AcquisitionActionResponse acquisitionActionResponse = this.androidAction;
        int i4 = i3 + 39;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionActionResponse;
    }

    public final AcquisitionAnalyticsResponse getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse = this.analytics;
        int i4 = i2 + 105;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionAnalyticsResponse;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        Object obj = null;
        if (!(other instanceof AcquisitionComponentResponse)) {
            int i2 = FlutterError + 99;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentResponse acquisitionComponentResponse = (AcquisitionComponentResponse) other;
        if (!Intrinsics.areEqual(this.id, acquisitionComponentResponse.id) || !Intrinsics.areEqual(this.uniqueId, acquisitionComponentResponse.uniqueId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.enabled, acquisitionComponentResponse.enabled)) {
            int i3 = FlutterError;
            int i4 = i3 + 11;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 99;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.androidAction, acquisitionComponentResponse.androidAction)) {
            int i7 = ColorUtils + 73;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        if (!Intrinsics.areEqual(this.data, acquisitionComponentResponse.data)) {
            int i8 = ColorUtils + 85;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.dependencies, acquisitionComponentResponse.dependencies) || (!Intrinsics.areEqual(this.sendableData, acquisitionComponentResponse.sendableData)) || !Intrinsics.areEqual(this.height, acquisitionComponentResponse.height) || !Intrinsics.areEqual(this.style, acquisitionComponentResponse.style)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, acquisitionComponentResponse.analytics)) {
            return true;
        }
        int i10 = ColorUtils + 33;
        FlutterError = i10 % 128;
        return i10 % 2 != 0;
    }

    public final AcquisitionComponentResponse copy(String id, String uniqueId, Boolean enabled, AcquisitionActionResponse androidAction, AcquisitionDataResponse data, List<String> dependencies, AcquisitionSendableDataResponse sendableData, Integer height, AcquisitionComponentStyleResponse style, AcquisitionAnalyticsResponse analytics) {
        int i = 2 % 2;
        AcquisitionComponentResponse acquisitionComponentResponse = new AcquisitionComponentResponse(id, uniqueId, enabled, androidAction, data, dependencies, sendableData, height, style, analytics);
        int i2 = FlutterError + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionComponentResponse;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionComponentStyleResponse component9() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionComponentStyleResponse acquisitionComponentStyleResponse = this.style;
        int i4 = i3 + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionComponentStyleResponse;
    }

    public final Integer component8() {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.height;
        int i4 = i3 + 45;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final AcquisitionSendableDataResponse component7() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AcquisitionSendableDataResponse acquisitionSendableDataResponse = this.sendableData;
        int i4 = i2 + 111;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionSendableDataResponse;
    }

    public final List<String> component6() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.dependencies;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AcquisitionDataResponse component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        AcquisitionDataResponse acquisitionDataResponse = this.data;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return acquisitionDataResponse;
    }

    public final AcquisitionActionResponse component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.androidAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 113;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.enabled;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 119;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AcquisitionAnalyticsResponse component10() {
        AcquisitionAnalyticsResponse acquisitionAnalyticsResponse;
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            acquisitionAnalyticsResponse = this.analytics;
            int i4 = 66 / 0;
        } else {
            acquisitionAnalyticsResponse = this.analytics;
        }
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionAnalyticsResponse;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionComponentResponse copy$default(AcquisitionComponentResponse acquisitionComponentResponse, String str, String str2, Boolean bool, AcquisitionActionResponse acquisitionActionResponse, AcquisitionDataResponse acquisitionDataResponse, List list, AcquisitionSendableDataResponse acquisitionSendableDataResponse, Integer num, AcquisitionComponentStyleResponse acquisitionComponentStyleResponse, AcquisitionAnalyticsResponse acquisitionAnalyticsResponse, int i, Object obj) {
        String str3;
        AcquisitionSendableDataResponse acquisitionSendableDataResponse2;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        String str4 = (i & 1) != 0 ? acquisitionComponentResponse.id : str;
        if ((i & 2) != 0) {
            int i6 = i3 + 93;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                String str5 = acquisitionComponentResponse.uniqueId;
                throw null;
            }
            str3 = acquisitionComponentResponse.uniqueId;
        } else {
            str3 = str2;
        }
        Boolean bool2 = (i & 4) != 0 ? acquisitionComponentResponse.enabled : bool;
        AcquisitionActionResponse acquisitionActionResponse2 = (i & 8) != 0 ? acquisitionComponentResponse.androidAction : acquisitionActionResponse;
        AcquisitionDataResponse acquisitionDataResponse2 = (i & 16) != 0 ? acquisitionComponentResponse.data : acquisitionDataResponse;
        List list2 = (i & 32) != 0 ? acquisitionComponentResponse.dependencies : list;
        if ((i & 64) != 0) {
            acquisitionSendableDataResponse2 = acquisitionComponentResponse.sendableData;
            int i7 = i3 + 119;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
        } else {
            acquisitionSendableDataResponse2 = acquisitionSendableDataResponse;
        }
        return acquisitionComponentResponse.copy(str4, str3, bool2, acquisitionActionResponse2, acquisitionDataResponse2, list2, acquisitionSendableDataResponse2, (i & 128) != 0 ? acquisitionComponentResponse.height : num, (i & 256) != 0 ? acquisitionComponentResponse.style : acquisitionComponentStyleResponse, (i & 512) != 0 ? acquisitionComponentResponse.analytics : acquisitionAnalyticsResponse);
    }

    public AcquisitionComponentResponse() {
        this(null, null, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }
}
