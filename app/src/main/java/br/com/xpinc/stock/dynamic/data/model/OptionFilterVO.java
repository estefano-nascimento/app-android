package br.com.xpinc.stock.dynamic.data.model;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.flutter.plugins.firebase.crashlytics.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0019\b\u0007\u0018\u00002\u00020\u0001Bm\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\tH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010%R$\u0010\f\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0016\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010%R\"\u0010\r\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "", Constants.KEY, "title", "value", "queryString", "", "selected", "", "filter", "description", "icon", "selectable", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Z)V", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Ljava/lang/String;", "getQueryString", "()Ljava/lang/String;", "Ljava/lang/Boolean;", "getSelected", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Object;", "getFilter", "()Ljava/lang/Object;", "setFilter", "(Ljava/lang/Object;)V", "getDescription", "setDescription", "(Ljava/lang/String;)V", "getIcon", "setIcon", "Z", "getSelectable", "()Z", "setSelectable", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OptionFilterVO extends SimpleVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private String description;
    private Object filter;
    private String icon;
    private final String queryString;
    private boolean selectable;
    private Boolean selected;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OptionFilterVO(String str, String str2, String str3, String str4, Boolean bool, Object obj, String str5, String str6, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj2;
        String str7;
        String str8;
        if ((i & 32) != 0) {
            int i2 = 2 % 2;
            obj2 = null;
        } else {
            obj2 = obj;
        }
        if ((i & 64) != 0) {
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 79;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 45;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str7 = "";
        } else {
            str7 = str5;
        }
        if ((i & 128) != 0) {
            int i9 = ColorUtilsCompanion + 29;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            int i11 = 2 % 2;
            str8 = null;
        } else {
            str8 = str6;
        }
        this(str, str2, str3, str4, bool, obj2, str7, str8, (i & 256) != 0 ? true : z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JsonCreator
    public OptionFilterVO(@JsonProperty(Constants.KEY) String str, @JsonProperty("title") String str2, @JsonProperty("value") String str3, @JsonProperty("queryString") String str4, @JsonProperty("selected") Boolean bool, @JsonProperty("filter") Object obj, @JsonProperty("description") String str5, @JsonProperty("icon") String str6, @JsonProperty("selectable") boolean z) {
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
    }

    @Override // br.com.xpinc.stock.dynamic.data.model.SimpleVO
    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (!(other instanceof OptionFilterVO)) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(((OptionFilterVO) other).queryString, this.queryString);
        int i4 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 39 / 0;
        }
        return zAreEqual;
    }

    @Override // br.com.xpinc.stock.dynamic.data.model.SimpleVO
    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.queryString.hashCode();
        int i4 = ColorUtilsCompanion + 23;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final void setSelected(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.selected = bool;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelectable(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.selectable = z;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 115;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 23 / 0;
        }
    }

    public final void setIcon(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.icon = str;
        int i5 = i2 + 117;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setFilter(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.filter = obj;
        int i5 = i3 + 27;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        this.description = str;
        if (i4 == 0) {
            int i5 = 20 / 0;
        }
        int i6 = i3 + 45;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final Boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Boolean bool = this.selected;
        int i5 = i3 + 43;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return bool;
        }
        throw null;
    }

    public final boolean getSelectable() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.selectable;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final String getQueryString() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.queryString;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i3 + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Object getFilter() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Object obj = this.filter;
        int i5 = i3 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return obj;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
