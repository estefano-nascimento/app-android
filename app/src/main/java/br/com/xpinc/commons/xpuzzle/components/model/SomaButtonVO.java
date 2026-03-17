package br.com.xpinc.commons.xpuzzle.components.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonVO;", "", "", "title", "action", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;", "style", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getAction", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonStyle;", "getStyle", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaButtonVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String action;
    private final AnalyticsModel analytics;
    private final SomaButtonStyle style;
    private final String title;

    public SomaButtonVO(@JsonProperty("text") String str, @JsonProperty("action") String str2, @JsonProperty("style") SomaButtonStyle somaButtonStyle, @JsonProperty("analytics") AnalyticsModel analyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.action = str2;
        this.style = somaButtonStyle;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaButtonVO(String str, String str2, SomaButtonStyle somaButtonStyle, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 53;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            somaButtonStyle = null;
        }
        if ((i & 8) != 0) {
            int i9 = 2 % 2;
            analyticsModel = null;
        }
        this(str, str2, somaButtonStyle, analyticsModel);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.action;
        SomaButtonStyle somaButtonStyle = this.style;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("SomaButtonVO(title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(str2);
        sb.append(", style=");
        sb.append(somaButtonStyle);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 64 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027 A[PHI: r1 r2 r4
      0x0027: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0023, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r2v9 int) = (r2v1 int), (r2v0 int) binds: [B:8:0x0023, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0027: PHI (r4v4 java.lang.String) = (r4v0 java.lang.String), (r4v6 java.lang.String) binds: [B:8:0x0023, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025 A[PHI: r1 r2
      0x0025: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0023, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]
      0x0025: PHI (r2v2 int) = (r2v1 int), (r2v0 int) binds: [B:8:0x0023, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO.IsEnabledMessageCompanion
            r2 = 1
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO.IsEnabledMessage = r3
            int r1 = r1 % r0
            r3 = 0
            if (r1 != 0) goto L1a
            java.lang.String r1 = r7.title
            int r1 = r1.hashCode()
            java.lang.String r4 = r7.action
            if (r4 != 0) goto L27
            goto L25
        L1a:
            java.lang.String r1 = r7.title
            int r1 = r1.hashCode()
            java.lang.String r4 = r7.action
            r2 = r3
            if (r4 != 0) goto L27
        L25:
            r4 = r3
            goto L2b
        L27:
            int r4 = r4.hashCode()
        L2b:
            br.com.xpinc.commons.xpuzzle.components.model.SomaButtonStyle r5 = r7.style
            if (r5 != 0) goto L31
            r5 = r3
            goto L35
        L31:
            int r5 = r5.hashCode()
        L35:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r6 = r7.analytics
            if (r6 == 0) goto L3d
            int r2 = r6.hashCode()
        L3d:
            int r1 = r1 * 31
            int r1 = r1 + r4
            int r1 = r1 * 31
            int r1 = r1 + r5
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r2 = br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO.IsEnabledMessage
            int r2 = r2 + 99
            int r4 = r2 % 128
            br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO.IsEnabledMessageCompanion = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L54
            r0 = 9
            int r0 = r0 / r3
        L54:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO.hashCode():int");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SomaButtonStyle getStyle() {
        SomaButtonStyle somaButtonStyle;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            somaButtonStyle = this.style;
            int i4 = 47 / 0;
        } else {
            somaButtonStyle = this.style;
        }
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaButtonStyle;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AnalyticsModel analyticsModel = this.analytics;
        int i4 = i3 + 99;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 94 / 0;
        }
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 79;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 51;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaButtonVO)) {
            return false;
        }
        SomaButtonVO somaButtonVO = (SomaButtonVO) other;
        if (!Intrinsics.areEqual(this.title, somaButtonVO.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.action, somaButtonVO.action)) {
            int i2 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.style, somaButtonVO.style)) {
            int i4 = IsEnabledMessageCompanion + 45;
            IsEnabledMessage = i4 % 128;
            return i4 % 2 == 0;
        }
        if (Intrinsics.areEqual(this.analytics, somaButtonVO.analytics)) {
            return true;
        }
        int i5 = IsEnabledMessageCompanion + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final SomaButtonVO copy(@JsonProperty("text") String title, @JsonProperty("action") String action, @JsonProperty("style") SomaButtonStyle style, @JsonProperty("analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        SomaButtonVO somaButtonVO = new SomaButtonVO(title, action, style, analytics);
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaButtonVO;
    }

    public final AnalyticsModel component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return analyticsModel;
    }

    public final SomaButtonStyle component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        SomaButtonStyle somaButtonStyle = this.style;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return somaButtonStyle;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.action;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SomaButtonVO copy$default(SomaButtonVO somaButtonVO, String str, String str2, SomaButtonStyle somaButtonStyle, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 77;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = somaButtonVO.title;
        }
        if ((i & 2) != 0) {
            str2 = somaButtonVO.action;
        }
        if ((i & 4) != 0) {
            somaButtonStyle = somaButtonVO.style;
        }
        if ((i & 8) != 0) {
            int i6 = i3 + 81;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            analyticsModel = somaButtonVO.analytics;
        }
        return somaButtonVO.copy(str, str2, somaButtonStyle, analyticsModel);
    }
}
