package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b\u001f\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;", "", "", "text", "url", "action", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaCardTextButtonV0;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getText", "getUrl", "getAction", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCardTextButtonV0 {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String action;
    private final AnalyticsModel analyticsModel;
    private final String text;
    private final String url;

    public SomaCardTextButtonV0(@JsonProperty("text") String str, @JsonProperty("icon") String str2, @JsonProperty("action") @Json(name = "action") String str3, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        this.text = str;
        this.url = str2;
        this.action = str3;
        this.analyticsModel = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaCardTextButtonV0(String str, String str2, String str3, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = FlutterError + 87;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 93;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 5 % 2;
            } else {
                int i7 = 2 % 2;
            }
            str = null;
        }
        if ((i & 2) != 0) {
            int i8 = FlutterError;
            int i9 = i8 + 61;
            ColorUtils = i9 % 128;
            if (i9 % 2 == 0) {
                int i10 = 51 / 0;
            }
            int i11 = i8 + 33;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            int i13 = 2 % 2;
            str2 = null;
        }
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : analyticsModel);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.text;
        String str2 = this.url;
        String str3 = this.action;
        AnalyticsModel analyticsModel = this.analyticsModel;
        StringBuilder sb = new StringBuilder("SomaCardTextButtonV0(text=");
        sb.append(str);
        sb.append(", url=");
        sb.append(str2);
        sb.append(", action=");
        sb.append(str3);
        sb.append(", analyticsModel=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.text;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = ColorUtils + 25;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.url;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.action;
        if (str3 == null) {
            int i4 = FlutterError + 123;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        AnalyticsModel analyticsModel = this.analyticsModel;
        if (analyticsModel != null) {
            int i6 = FlutterError + 27;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                analyticsModel.hashCode();
                throw null;
            }
            iHashCode3 = analyticsModel.hashCode();
        }
        return (((((iHashCode * 31) + iHashCode4) * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getUrl() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.url;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.text;
        int i5 = i3 + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return str;
    }

    public final AnalyticsModel getAnalyticsModel() {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i3 + 107;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i3 + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 78 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 27;
            ColorUtils = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof SomaCardTextButtonV0)) {
            int i3 = ColorUtils + 105;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        SomaCardTextButtonV0 somaCardTextButtonV0 = (SomaCardTextButtonV0) other;
        if (!Intrinsics.areEqual(this.text, somaCardTextButtonV0.text)) {
            int i5 = FlutterError;
            int i6 = i5 + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 125;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.url, somaCardTextButtonV0.url)) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, somaCardTextButtonV0.action)) {
            return Intrinsics.areEqual(this.analyticsModel, somaCardTextButtonV0.analyticsModel);
        }
        int i10 = ColorUtils + 23;
        FlutterError = i10 % 128;
        if (i10 % 2 == 0) {
            return false;
        }
        throw null;
    }

    public final SomaCardTextButtonV0 copy(@JsonProperty("text") String text, @JsonProperty("icon") String url, @JsonProperty("action") @Json(name = "action") String action, @JsonProperty("analytics") @Json(name = "analytics") AnalyticsModel analyticsModel) {
        int i = 2 % 2;
        SomaCardTextButtonV0 somaCardTextButtonV0 = new SomaCardTextButtonV0(text, url, action, analyticsModel);
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return somaCardTextButtonV0;
    }

    public final AnalyticsModel component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analyticsModel;
        int i5 = i3 + 101;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.action;
        int i4 = i2 + 37;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.url;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.text;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaCardTextButtonV0 copy$default(SomaCardTextButtonV0 somaCardTextButtonV0, String str, String str2, String str3, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = somaCardTextButtonV0.text;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = FlutterError + 121;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                String str4 = somaCardTextButtonV0.url;
                throw null;
            }
            str2 = somaCardTextButtonV0.url;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            str3 = somaCardTextButtonV0.action;
        }
        if ((i & 8) != 0) {
            int i6 = FlutterError + 113;
            int i7 = i6 % 128;
            ColorUtils = i7;
            if (i6 % 2 == 0) {
                AnalyticsModel analyticsModel2 = somaCardTextButtonV0.analyticsModel;
                obj2.hashCode();
                throw null;
            }
            analyticsModel = somaCardTextButtonV0.analyticsModel;
            int i8 = i7 + 97;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        return somaCardTextButtonV0.copy(str, str2, str3, analyticsModel);
    }

    public SomaCardTextButtonV0() {
        this(null, null, null, null, 15, null);
    }
}
