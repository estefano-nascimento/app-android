package br.com.xp.dynamic.data.model;

import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001By\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0007\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00072\b\u0010\u0012\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010'R\"\u0010\r\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101"}, d2 = {"Lbr/com/xp/dynamic/data/model/OptionFilterVO;", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "", Constants.KEY, "title", "value", "queryString", "", "selected", "", "filter", "description", "icon", "selectable", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getQueryString", "()Ljava/lang/String;", "Ljava/lang/Boolean;", "getSelected", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Object;", "getFilter", "()Ljava/lang/Object;", "setFilter", "(Ljava/lang/Object;)V", "getDescription", "setDescription", "(Ljava/lang/String;)V", "getIcon", "setIcon", "Z", "getSelectable", "()Z", "setSelectable", "(Z)V", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionFilterVO extends SimpleVO {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final AnalyticsModel analytics;
    private String description;
    private Object filter;
    private String icon;
    private final String queryString;
    private boolean selectable;
    private Boolean selected;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionFilterVO(String str, String str2, String str3, String str4, Boolean bool, Object obj, String str5, String str6, boolean z, AnalyticsModel analyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj2;
        String str7;
        String str8;
        boolean z2;
        if ((i & 32) != 0) {
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 3 / 0;
            }
            obj2 = null;
        } else {
            obj2 = obj;
        }
        if ((i & 64) != 0) {
            int i4 = FlutterError + 119;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str7 = "";
        } else {
            str7 = str5;
        }
        if ((i & 128) != 0) {
            int i7 = FlutterError + 107;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                throw null;
            }
            str8 = null;
        } else {
            str8 = str6;
        }
        if ((i & 256) != 0) {
            int i8 = 2 % 2;
            z2 = true;
        } else {
            z2 = z;
        }
        this(str, str2, str3, str4, bool, obj2, str7, str8, z2, (i & 512) != 0 ? null : analyticsModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public OptionFilterVO(@JsonProperty(Constants.KEY) String str, @JsonProperty("title") String str2, @JsonProperty("value") String str3, @JsonProperty("queryString") String str4, @JsonProperty("selected") Boolean bool, @JsonProperty("filter") Object obj, @JsonProperty("description") String str5, @JsonProperty("icon") String str6, @JsonProperty("selectable") boolean z, @JsonProperty("analytics") AnalyticsModel analyticsModel) {
        super(str, str2, str3);
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.queryString = str4;
        this.selected = bool;
        this.filter = obj;
        this.description = str5;
        this.icon = str6;
        this.selectable = z;
        this.analytics = analyticsModel;
    }

    @Override // br.com.xp.dynamic.data.model.SimpleVO
    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (!(other instanceof OptionFilterVO)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(((OptionFilterVO) other).queryString, this.queryString);
        int i4 = ColorUtils + 39;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return zAreEqual;
        }
        throw null;
    }

    @Override // br.com.xp.dynamic.data.model.SimpleVO
    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.queryString.hashCode();
        int i4 = FlutterError + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return iHashCode;
    }

    public final void setSelected(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.selected = bool;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    public final void setSelectable(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.selectable = z;
        int i5 = i2 + 25;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIcon(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.icon = str;
        if (i3 == 0) {
            int i4 = 81 / 0;
        }
    }

    public final void setFilter(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.filter = obj;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean getSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Boolean bool = this.selected;
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return bool;
    }

    public final boolean getSelectable() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        boolean z = this.selectable;
        int i5 = i3 + 19;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getQueryString() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.queryString;
        int i5 = i2 + 45;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 84 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Object getFilter() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.filter;
        }
        throw null;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 12 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i3 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return analyticsModel;
    }
}
