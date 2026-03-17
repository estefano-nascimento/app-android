package br.com.xp.dynamic.data.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\rJF\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0012R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b%\u0010\r"}, d2 = {"Lbr/com/xp/dynamic/data/model/CircleChartVO;", "", "", "title", "value", "", "percentage", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;FLbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()F", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;FLbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Ljava/lang/String;)Lbr/com/xp/dynamic/data/model/CircleChartVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getValue", CoreConstants.Wrapper.Type.FLUTTER, "getPercentage", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CircleChartVO {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final AnalyticsModel analytics;
    private final float percentage;
    private final String title;
    private final String value;

    @JsonCreator
    public CircleChartVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("percentage") float f, @JsonProperty("analytics") AnalyticsModel analyticsModel, @JsonProperty("action") String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.value = str2;
        this.percentage = f;
        this.analytics = analyticsModel;
        this.action = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.value;
        float f = this.percentage;
        AnalyticsModel analyticsModel = this.analytics;
        String str3 = this.action;
        StringBuilder sb = new StringBuilder("CircleChartVO(title=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", percentage=");
        sb.append(f);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(", action=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0047 A[PHI: r1 r3 r4 r5
      0x0047: PHI (r1v16 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r3v4 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r4v4 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r5v5 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel) = 
      (r5v0 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
      (r5v6 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
     binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c A[PHI: r1 r3 r4
      0x003c: PHI (r1v6 int) = (r1v5 int), (r1v18 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r3v2 int) = (r3v1 int), (r3v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r4v2 int) = (r4v1 int), (r4v6 int) binds: [B:8:0x003a, B:5:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.dynamic.data.model.CircleChartVO.FlutterError
            int r1 = r1 + 65
            int r2 = r1 % 128
            br.com.xp.dynamic.data.model.CircleChartVO.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L26
            java.lang.String r1 = r7.title
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.value
            int r3 = r3.hashCode()
            float r4 = r7.percentage
            int r4 = java.lang.Float.floatToIntBits(r4)
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r5 = r7.analytics
            if (r5 != 0) goto L47
            goto L3c
        L26:
            java.lang.String r1 = r7.title
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.value
            int r3 = r3.hashCode()
            float r4 = r7.percentage
            int r4 = java.lang.Float.floatToIntBits(r4)
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r5 = r7.analytics
            if (r5 != 0) goto L47
        L3c:
            int r5 = br.com.xp.dynamic.data.model.CircleChartVO.IsEnabledMessage
            int r5 = r5 + 95
            int r6 = r5 % 128
            br.com.xp.dynamic.data.model.CircleChartVO.FlutterError = r6
            int r5 = r5 % r0
            r0 = r2
            goto L4b
        L47:
            int r0 = r5.hashCode()
        L4b:
            java.lang.String r5 = r7.action
            if (r5 == 0) goto L53
            int r2 = r5.hashCode()
        L53:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.data.model.CircleChartVO.hashCode():int");
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.title;
            int i4 = 82 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 41;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final float getPercentage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        float f = this.percentage;
        int i5 = i2 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return f;
        }
        throw null;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsModel analyticsModel = this.analytics;
        int i4 = i2 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 123;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 7 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CircleChartVO)) {
            int i2 = FlutterError + 107;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        CircleChartVO circleChartVO = (CircleChartVO) other;
        if (!Intrinsics.areEqual(this.title, circleChartVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.value, circleChartVO.value)) {
            int i4 = FlutterError + 27;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Float.compare(this.percentage, circleChartVO.percentage) != 0 || !Intrinsics.areEqual(this.analytics, circleChartVO.analytics)) {
            return false;
        }
        if (Intrinsics.areEqual(this.action, circleChartVO.action)) {
            return true;
        }
        int i6 = IsEnabledMessage + 117;
        FlutterError = i6 % 128;
        return i6 % 2 != 0;
    }

    public final CircleChartVO copy(@JsonProperty("title") String title, @JsonProperty("value") String value, @JsonProperty("percentage") float percentage, @JsonProperty("analytics") AnalyticsModel analytics, @JsonProperty("action") String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(value, "");
        CircleChartVO circleChartVO = new CircleChartVO(title, value, percentage, analytics, action);
        int i2 = FlutterError + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return circleChartVO;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 5;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public final AnalyticsModel component4() {
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            analyticsModel = this.analytics;
            int i4 = 9 / 0;
        } else {
            analyticsModel = this.analytics;
        }
        int i5 = i3 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }

    public final float component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 85;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        float f = this.percentage;
        int i5 = i2 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return f;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 == 0) {
            int i4 = 44 / 0;
        }
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 71 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 123;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ CircleChartVO copy$default(CircleChartVO circleChartVO, String str, String str2, float f, AnalyticsModel analyticsModel, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = circleChartVO.title;
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = circleChartVO.value;
            int i3 = FlutterError + 89;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            int i5 = FlutterError + 65;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            f = circleChartVO.percentage;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            int i7 = FlutterError + 79;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            analyticsModel = circleChartVO.analytics;
        }
        AnalyticsModel analyticsModel2 = analyticsModel;
        if ((i & 16) != 0) {
            int i9 = IsEnabledMessage + 33;
            int i10 = i9 % 128;
            FlutterError = i10;
            int i11 = i9 % 2;
            str3 = circleChartVO.action;
            int i12 = i10 + 61;
            IsEnabledMessage = i12 % 128;
            int i13 = i12 % 2;
        }
        return circleChartVO.copy(str4, str5, f2, analyticsModel2, str3);
    }
}
