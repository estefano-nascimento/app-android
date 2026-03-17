package br.com.xpinc.stock.dynamic.data.model;

import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,"}, d2 = {"Lbr/com/xpinc/stock/dynamic/data/model/SelectableTextVO;", "Lbr/com/xpinc/stock/dynamic/domain/DynamicComparable;", "", "title", "value", "queryString", "", "selected", "", "filter", "description", "", "colorTextSelected", "colorBackgroundSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getValue", "getQueryString", "Ljava/lang/Boolean;", "getSelected", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Object;", "getFilter", "()Ljava/lang/Object;", "setFilter", "(Ljava/lang/Object;)V", "getDescription", "setDescription", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getColorTextSelected", "()Ljava/lang/Integer;", "setColorTextSelected", "(Ljava/lang/Integer;)V", "getColorBackgroundSelected", "setColorBackgroundSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableTextVO implements DynamicComparable {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private Integer colorBackgroundSelected;
    private Integer colorTextSelected;
    private String description;
    private Object filter;
    private final String queryString;
    private Boolean selected;
    private final String title;
    private final String value;

    @JsonCreator
    public SelectableTextVO(@JsonProperty("title") String str, @JsonProperty("value") String str2, @JsonProperty("queryString") String str3, @JsonProperty("selected") Boolean bool, @JsonProperty("filter") Object obj, @JsonProperty("description") String str4, @JsonProperty("colorTextSelected") Integer num, @JsonProperty("colorBackgroundSelected") Integer num2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.value = str2;
        this.queryString = str3;
        this.selected = bool;
        this.filter = obj;
        this.description = str4;
        this.colorTextSelected = num;
        this.colorBackgroundSelected = num2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelectableTextVO(String str, String str2, String str3, Boolean bool, Object obj, String str4, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj2;
        Integer num3;
        Integer num4;
        Object obj3 = null;
        if ((i & 16) != 0) {
            int i2 = 2 % 2;
            obj2 = null;
        } else {
            obj2 = obj;
        }
        String str5 = (i & 32) != 0 ? "" : str4;
        if ((i & 64) != 0) {
            int i3 = ColorUtils + 35;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                Integer.valueOf(-1);
                obj3.hashCode();
                throw null;
            }
            num3 = -1;
        } else {
            num3 = num;
        }
        if ((i & 128) != 0) {
            int i4 = ColorUtils + 9;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                Integer.valueOf(-1);
                throw null;
            }
            int i5 = FlutterError + 19;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            num4 = -1;
        } else {
            num4 = num2;
        }
        this(str, str2, str3, bool, obj2, str5, num3, num4);
    }

    @Override // br.com.xpinc.stock.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.areEqual(this, other);
            throw null;
        }
        if (!Intrinsics.areEqual(this, other)) {
            int i3 = FlutterError + 103;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                return false;
            }
            throw null;
        }
        Intrinsics.checkNotNull(other, "");
        SelectableTextVO selectableTextVO = (SelectableTextVO) other;
        if (!Intrinsics.areEqual(this.title, selectableTextVO.title) || !Intrinsics.areEqual(this.selected, selectableTextVO.selected)) {
            return false;
        }
        int i4 = ColorUtils + 123;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        if (!Intrinsics.areEqual(this.colorBackgroundSelected, selectableTextVO.colorBackgroundSelected) || (!Intrinsics.areEqual(this.colorTextSelected, selectableTextVO.colorTextSelected)) || !Intrinsics.areEqual(this.description, selectableTextVO.description) || !Intrinsics.areEqual(this.filter, selectableTextVO.filter)) {
            return false;
        }
        int i6 = FlutterError + 123;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            Intrinsics.checkNotNull(other, "");
            return Intrinsics.areEqual(this.title, ((SelectableTextVO) other).title);
        }
        int i4 = ColorUtils + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title.hashCode();
        }
        this.title.hashCode();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setSelected(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.selected = bool;
        if (i4 == 0) {
            int i5 = 75 / 0;
        }
        int i6 = i2 + 85;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setFilter(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        this.filter = obj;
        if (i4 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 17 / 0;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.description = str;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
    }

    public final void setColorTextSelected(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        this.colorTextSelected = num;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setColorBackgroundSelected(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.colorBackgroundSelected = num;
        int i5 = i2 + 17;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Boolean getSelected() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 107;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            bool = this.selected;
            int i4 = 12 / 0;
        } else {
            bool = this.selected;
        }
        int i5 = i2 + 105;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String getQueryString() {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.queryString;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Object getFilter() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 25;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Object obj = this.filter;
        int i5 = i2 + 59;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return obj;
        }
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 91;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getColorTextSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 101;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.colorTextSelected;
        int i5 = i2 + 21;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return num;
    }

    public final Integer getColorBackgroundSelected() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Integer num = this.colorBackgroundSelected;
        int i5 = i3 + 81;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }
}
