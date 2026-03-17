package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001BW\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0001\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ^\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u00062\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b!\u0010\u0015J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010'\u001a\u0004\b(\u0010\u0015R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0019R\"\u0010\r\u001a\u00020\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001b\"\u0004\b/\u00100"}, d2 = {"Lbr/com/xp/dynamic/data/model/OptionPreviewVO;", "", "", "title", "name", "description", "", "id", "", "symbols", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "analytics", "", "showLoading", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "component5", "()Ljava/util/List;", "component6", "()Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "component7", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;Z)Lbr/com/xp/dynamic/data/model/OptionPreviewVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getName", "getDescription", "I", "getId", "Ljava/util/List;", "getSymbols", "Lbr/com/xpinc/mobile/commons/dynamic/data/model/AnalyticsModel;", "getAnalytics", "Z", "getShowLoading", "setShowLoading", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OptionPreviewVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final AnalyticsModel analytics;
    private final String description;
    private final int id;
    private final String name;
    private boolean showLoading;
    private final List<String> symbols;
    private final String title;

    @JsonCreator
    public OptionPreviewVO(@JsonProperty("title") String str, @JsonProperty("name") String str2, @JsonProperty("description") String str3, @JsonProperty("id") int i, @JsonProperty("symbols") List<String> list, @JsonProperty("analytics") AnalyticsModel analyticsModel, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.title = str;
        this.name = str2;
        this.description = str3;
        this.id = i;
        this.symbols = list;
        this.analytics = analyticsModel;
        this.showLoading = z;
    }

    public /* synthetic */ OptionPreviewVO(String str, String str2, String str3, int i, List list, AnalyticsModel analyticsModel, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        AnalyticsModel analyticsModel2;
        boolean z2;
        if ((i2 & 32) != 0) {
            AnalyticsModel analyticsModel3 = new AnalyticsModel(null, null, null, null, 15, null);
            int i3 = ColorUtilsCompanion + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = 2 % 2;
            analyticsModel2 = analyticsModel3;
        } else {
            analyticsModel2 = analyticsModel;
        }
        if ((i2 & 64) != 0) {
            int i6 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 3 % 2;
            } else {
                int i8 = 2 % 2;
            }
            z2 = false;
        } else {
            z2 = z;
        }
        this(str, str2, str3, i, list, analyticsModel2, z2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.name;
        String str3 = this.description;
        int i2 = this.id;
        List<String> list = this.symbols;
        AnalyticsModel analyticsModel = this.analytics;
        boolean z = this.showLoading;
        StringBuilder sb = new StringBuilder("OptionPreviewVO(title=");
        sb.append(str);
        sb.append(", name=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", id=");
        sb.append(i2);
        sb.append(", symbols=");
        sb.append(list);
        sb.append(", analytics=");
        sb.append(analyticsModel);
        sb.append(", showLoading=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 103;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final void setShowLoading(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.showLoading = z;
        int i5 = i3 + 125;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int iHashCode = this.title.hashCode();
        int iHashCode2 = this.name.hashCode();
        int iHashCode3 = this.description.hashCode();
        int i5 = this.id;
        int iHashCode4 = this.symbols.hashCode();
        AnalyticsModel analyticsModel = this.analytics;
        if (analyticsModel == null) {
            i = 0;
        } else {
            int iHashCode5 = analyticsModel.hashCode();
            int i6 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = iHashCode5;
        }
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i5) * 31) + iHashCode4) * 31) + i) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.showLoading);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 39;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final List<String> getSymbols() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final boolean getShowLoading() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.showLoading;
        int i5 = i2 + 83;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getName() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.name;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 23;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.id;
        int i6 = i2 + 27;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final AnalyticsModel getAnalytics() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        AnalyticsModel analyticsModel = this.analytics;
        int i5 = i3 + 113;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 79 / 0;
        }
        return analyticsModel;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 63;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof OptionPreviewVO)) {
            return false;
        }
        OptionPreviewVO optionPreviewVO = (OptionPreviewVO) other;
        if (!Intrinsics.areEqual(this.title, optionPreviewVO.title)) {
            int i3 = ColorUtilsCompanion + 41;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.name, optionPreviewVO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, optionPreviewVO.description)) {
            int i5 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.id != optionPreviewVO.id || !Intrinsics.areEqual(this.symbols, optionPreviewVO.symbols)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.analytics, optionPreviewVO.analytics)) {
            int i7 = ColorUtilsCompanion + 57;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                return false;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.showLoading != optionPreviewVO.showLoading) {
            int i8 = IsEnabledMessage + 89;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        int i10 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return true;
    }

    public final OptionPreviewVO copy(@JsonProperty("title") String title, @JsonProperty("name") String name, @JsonProperty("description") String description, @JsonProperty("id") int id, @JsonProperty("symbols") List<String> symbols, @JsonProperty("analytics") AnalyticsModel analytics, boolean showLoading) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(name, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(symbols, "");
        OptionPreviewVO optionPreviewVO = new OptionPreviewVO(title, name, description, id, symbols, analytics, showLoading);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return optionPreviewVO;
    }

    public final boolean component7() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            z = this.showLoading;
            int i4 = 15 / 0;
        } else {
            z = this.showLoading;
        }
        int i5 = i2 + 85;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AnalyticsModel component6() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analytics;
        }
        throw null;
    }

    public final List<String> component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.symbols;
        int i5 = i2 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.id;
        if (i3 != 0) {
            int i5 = 32 / 0;
        }
        return i4;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.name;
        int i5 = i3 + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 31 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 25;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OptionPreviewVO copy$default(OptionPreviewVO optionPreviewVO, String str, String str2, String str3, int i, List list, AnalyticsModel analyticsModel, boolean z, int i2, Object obj) {
        int i3;
        List list2;
        AnalyticsModel analyticsModel2;
        boolean z2;
        int i4 = 2 % 2;
        int i5 = IsEnabledMessage;
        int i6 = i5 + 57;
        ColorUtilsCompanion = i6 % 128;
        String str4 = (i6 % 2 == 0 && (i2 & 1) != 0) ? optionPreviewVO.title : str;
        String str5 = (i2 & 2) != 0 ? optionPreviewVO.name : str2;
        String str6 = (i2 & 4) != 0 ? optionPreviewVO.description : str3;
        if ((i2 & 8) != 0) {
            i3 = optionPreviewVO.id;
            int i7 = i5 + 97;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            i3 = i;
        }
        Object obj2 = null;
        if ((i2 & 16) != 0) {
            int i9 = ColorUtilsCompanion + 45;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                List<String> list3 = optionPreviewVO.symbols;
                obj2.hashCode();
                throw null;
            }
            list2 = optionPreviewVO.symbols;
        } else {
            list2 = list;
        }
        if ((i2 & 32) != 0) {
            int i10 = ColorUtilsCompanion + 97;
            IsEnabledMessage = i10 % 128;
            if (i10 % 2 == 0) {
                AnalyticsModel analyticsModel3 = optionPreviewVO.analytics;
                throw null;
            }
            analyticsModel2 = optionPreviewVO.analytics;
        } else {
            analyticsModel2 = analyticsModel;
        }
        if ((i2 & 64) != 0) {
            int i11 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 == 0) {
                boolean z3 = optionPreviewVO.showLoading;
                obj2.hashCode();
                throw null;
            }
            z2 = optionPreviewVO.showLoading;
        } else {
            z2 = z;
        }
        return optionPreviewVO.copy(str4, str5, str6, i3, list2, analyticsModel2, z2);
    }
}
