package br.com.xpinc.mobile.commons.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0003\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u001e\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JL\u0010\u0011\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0016\b\u0003\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\fR(\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "userView", "userAction", "userPurchase", "", "", "userProperty", "<init>", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Ljava/util/Map;)V", "component1", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "component2", "component3", "component4", "()Ljava/util/Map;", "copy", "(Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;Ljava/util/Map;)Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsUserInteraction;", "getUserView", "getUserAction", "getUserPurchase", "Ljava/util/Map;", "getUserProperty"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AnalyticsModel {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final AnalyticsUserInteraction userAction;
    private final Map<String, String> userProperty;
    private final AnalyticsUserInteraction userPurchase;
    private final AnalyticsUserInteraction userView;

    public AnalyticsModel(@JsonProperty("userView") AnalyticsUserInteraction analyticsUserInteraction, @JsonProperty("userAction") AnalyticsUserInteraction analyticsUserInteraction2, @JsonProperty("userPurchase") AnalyticsUserInteraction analyticsUserInteraction3, @JsonProperty("userProperty") Map<String, String> map) {
        this.userView = analyticsUserInteraction;
        this.userAction = analyticsUserInteraction2;
        this.userPurchase = analyticsUserInteraction3;
        this.userProperty = map;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AnalyticsModel(AnalyticsUserInteraction analyticsUserInteraction, AnalyticsUserInteraction analyticsUserInteraction2, AnalyticsUserInteraction analyticsUserInteraction3, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            analyticsUserInteraction = null;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            analyticsUserInteraction2 = null;
        }
        analyticsUserInteraction3 = (i & 4) != 0 ? null : analyticsUserInteraction3;
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 111;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 35;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            map = null;
        }
        this(analyticsUserInteraction, analyticsUserInteraction2, analyticsUserInteraction3, map);
    }

    public final String toString() {
        int i = 2 % 2;
        AnalyticsUserInteraction analyticsUserInteraction = this.userView;
        AnalyticsUserInteraction analyticsUserInteraction2 = this.userAction;
        AnalyticsUserInteraction analyticsUserInteraction3 = this.userPurchase;
        Map<String, String> map = this.userProperty;
        StringBuilder sb = new StringBuilder("AnalyticsModel(userView=");
        sb.append(analyticsUserInteraction);
        sb.append(", userAction=");
        sb.append(analyticsUserInteraction2);
        sb.append(", userPurchase=");
        sb.append(analyticsUserInteraction3);
        sb.append(", userProperty=");
        sb.append(map);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 58 / 0;
        }
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001c A[PHI: r1 r3
      0x001c: PHI (r1v13 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction) = 
      (r1v4 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction)
      (r1v15 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction)
     binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]
      0x001c: PHI (r3v5 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001a A[PHI: r3
      0x001a: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:8:0x0018, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel.ColorUtils
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L15
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r1 = r6.userView
            r3 = 1
            if (r1 != 0) goto L1c
            goto L1a
        L15:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r1 = r6.userView
            r3 = r2
            if (r1 != 0) goto L1c
        L1a:
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r4 = r6.userAction
            if (r4 != 0) goto L2f
            int r4 = br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel.ColorUtils
            int r4 = r4 + 71
            int r5 = r4 % 128
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            r0 = r2
            goto L33
        L2f:
            int r0 = r4.hashCode()
        L33:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r4 = r6.userPurchase
            if (r4 != 0) goto L38
            goto L3c
        L38:
            int r2 = r4.hashCode()
        L3c:
            java.util.Map<java.lang.String, java.lang.String> r4 = r6.userProperty
            if (r4 == 0) goto L44
            int r3 = r4.hashCode()
        L44:
            int r1 = r1 * 31
            int r1 = r1 + r0
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r3
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel.hashCode():int");
    }

    public final AnalyticsUserInteraction getUserView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.userView;
        }
        throw null;
    }

    public final AnalyticsUserInteraction getUserPurchase() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        AnalyticsUserInteraction analyticsUserInteraction = this.userPurchase;
        int i4 = i2 + 49;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return analyticsUserInteraction;
        }
        obj.hashCode();
        throw null;
    }

    public final Map<String, String> getUserProperty() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userProperty;
        }
        throw null;
    }

    public final AnalyticsUserInteraction getUserAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        AnalyticsUserInteraction analyticsUserInteraction = this.userAction;
        int i5 = i3 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return analyticsUserInteraction;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 17;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AnalyticsModel)) {
            int i4 = ColorUtils + 3;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        AnalyticsModel analyticsModel = (AnalyticsModel) other;
        if (!Intrinsics.areEqual(this.userView, analyticsModel.userView)) {
            return false;
        }
        if (Intrinsics.areEqual(this.userAction, analyticsModel.userAction)) {
            if (!(!Intrinsics.areEqual(this.userPurchase, analyticsModel.userPurchase))) {
                return Intrinsics.areEqual(this.userProperty, analyticsModel.userProperty);
            }
            int i6 = ColorUtils + 119;
            IsEnabledMessageCompanion = i6 % 128;
            return i6 % 2 != 0;
        }
        int i7 = ColorUtils + 7;
        IsEnabledMessageCompanion = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsModel copy(@JsonProperty("userView") AnalyticsUserInteraction userView, @JsonProperty("userAction") AnalyticsUserInteraction userAction, @JsonProperty("userPurchase") AnalyticsUserInteraction userPurchase, @JsonProperty("userProperty") Map<String, String> userProperty) {
        int i = 2 % 2;
        AnalyticsModel analyticsModel = new AnalyticsModel(userView, userAction, userPurchase, userProperty);
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return analyticsModel;
        }
        throw null;
    }

    public final Map<String, String> component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Map<String, String> map = this.userProperty;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsUserInteraction component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userPurchase;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final AnalyticsUserInteraction component2() {
        AnalyticsUserInteraction analyticsUserInteraction;
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            analyticsUserInteraction = this.userAction;
            int i4 = 26 / 0;
        } else {
            analyticsUserInteraction = this.userAction;
        }
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return analyticsUserInteraction;
    }

    public final AnalyticsUserInteraction component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.userView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AnalyticsModel copy$default(AnalyticsModel analyticsModel, AnalyticsUserInteraction analyticsUserInteraction, AnalyticsUserInteraction analyticsUserInteraction2, AnalyticsUserInteraction analyticsUserInteraction3, Map map, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 73;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                analyticsUserInteraction = analyticsModel.userView;
                int i4 = 98 / 0;
            } else {
                analyticsUserInteraction = analyticsModel.userView;
            }
        }
        if ((i & 2) != 0) {
            analyticsUserInteraction2 = analyticsModel.userAction;
        }
        Object obj2 = null;
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 47;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                AnalyticsUserInteraction analyticsUserInteraction4 = analyticsModel.userPurchase;
                obj2.hashCode();
                throw null;
            }
            analyticsUserInteraction3 = analyticsModel.userPurchase;
        }
        if ((i & 8) != 0) {
            int i6 = IsEnabledMessageCompanion;
            int i7 = i6 + 19;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                Map<String, String> map2 = analyticsModel.userProperty;
                obj2.hashCode();
                throw null;
            }
            Map<String, String> map3 = analyticsModel.userProperty;
            int i8 = i6 + 31;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            map = map3;
        }
        return analyticsModel.copy(analyticsUserInteraction, analyticsUserInteraction2, analyticsUserInteraction3, map);
    }

    public AnalyticsModel() {
        this(null, null, null, null, 15, null);
    }
}
