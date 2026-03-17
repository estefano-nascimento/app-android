package br.com.xp.dynamic.data.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0001\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ$\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JR\u0010\u0014\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u001c\b\u0003\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u000eR.\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010#\u001a\u0004\b$\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/data/model/WealthPreviewVO;", "", "", "action", "title", "Ljava/util/ArrayList;", "Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "Lkotlin/collections/ColorUtilsCompanion;", "filters", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/ArrayList;", "component4", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)Lbr/com/xp/dynamic/data/model/WealthPreviewVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAction", "getTitle", "Ljava/util/ArrayList;", "getFilters", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WealthPreviewVO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String action;
    private final AnalyticsModel analytics;
    private final ArrayList<OptionFilterVO> filters;
    private final String title;

    @JsonCreator
    public WealthPreviewVO(@JsonProperty("action") String str, @JsonProperty("title") String str2, @JsonProperty("filters") ArrayList<OptionFilterVO> arrayList, @JsonProperty("analytics") AnalyticsModel analyticsModel) {
        this.action = str;
        this.title = str2;
        this.filters = arrayList;
        this.analytics = analyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WealthPreviewVO(String str, String str2, ArrayList arrayList, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 % 2;
            }
            analyticsModel = null;
        }
        this(str, str2, arrayList, analyticsModel);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.action;
        String str2 = this.title;
        ArrayList<OptionFilterVO> arrayList = this.filters;
        AnalyticsModel analyticsModel = this.analytics;
        StringBuilder sb = new StringBuilder("WealthPreviewVO(action=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", filters=");
        sb.append(arrayList);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.action;
        if (str == null) {
            int i5 = i3 + 99;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.title;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        ArrayList<OptionFilterVO> arrayList = this.filters;
        int iHashCode3 = arrayList == null ? 0 : arrayList.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (analyticsModel != null ? analyticsModel.hashCode() : 0);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 71;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final ArrayList<OptionFilterVO> getFilters() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ArrayList<OptionFilterVO> arrayList = this.filters;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
        return arrayList;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 111;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        AnalyticsModel analyticsModel = this.analytics;
        int i4 = i2 + 27;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return analyticsModel;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 37;
        int i4 = i3 % 128;
        ColorUtils = i4;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            int i5 = i2 + 97;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof WealthPreviewVO)) {
            int i6 = i4 + 69;
            FlutterError = i6 % 128;
            if (i6 % 2 == 0) {
                return false;
            }
            throw null;
        }
        WealthPreviewVO wealthPreviewVO = (WealthPreviewVO) other;
        if (!Intrinsics.areEqual(this.action, wealthPreviewVO.action)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.title, wealthPreviewVO.title)) {
            int i7 = FlutterError + 111;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.filters, wealthPreviewVO.filters)) {
            return false;
        }
        if (Intrinsics.areEqual(this.analytics, wealthPreviewVO.analytics)) {
            return true;
        }
        int i9 = FlutterError + 19;
        ColorUtils = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final WealthPreviewVO copy(@JsonProperty("action") String action, @JsonProperty("title") String title, @JsonProperty("filters") ArrayList<OptionFilterVO> filters, @JsonProperty("analytics") AnalyticsModel analytics) {
        int i = 2 % 2;
        WealthPreviewVO wealthPreviewVO = new WealthPreviewVO(action, title, filters, analytics);
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return wealthPreviewVO;
    }

    public final AnalyticsModel component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 55;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return analyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ArrayList<OptionFilterVO> component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ArrayList<OptionFilterVO> arrayList = this.filters;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return arrayList;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 12 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 93;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WealthPreviewVO copy$default(WealthPreviewVO wealthPreviewVO, String str, String str2, ArrayList arrayList, AnalyticsModel analyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = wealthPreviewVO.action;
            int i3 = FlutterError + 23;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str2 = wealthPreviewVO.title;
            int i5 = ColorUtils + 23;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 4) != 0) {
            arrayList = wealthPreviewVO.filters;
        }
        if ((i & 8) != 0) {
            analyticsModel = wealthPreviewVO.analytics;
        }
        return wealthPreviewVO.copy(str, str2, arrayList, analyticsModel);
    }
}
