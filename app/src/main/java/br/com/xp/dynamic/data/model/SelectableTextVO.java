package br.com.xp.dynamic.data.model;

import br.com.xp.dynamic.domain.DynamicComparable;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001Be\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u001a\u0010\u0018R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0016\u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010'R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R$\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,"}, d2 = {"Lbr/com/xp/dynamic/data/model/SelectableTextVO;", "Lbr/com/xp/dynamic/domain/DynamicComparable;", "", "title", "value", "queryString", "", "selected", "", "filter", "description", "", "colorTextSelected", "colorBackgroundSelected", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "other", "contentEquals", "(Ljava/lang/Object;)Z", "equals", "hashCode", "()I", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getValue", "getQueryString", "Ljava/lang/Boolean;", "getSelected", "()Ljava/lang/Boolean;", "setSelected", "(Ljava/lang/Boolean;)V", "Ljava/lang/Object;", "getFilter", "()Ljava/lang/Object;", "setFilter", "(Ljava/lang/Object;)V", "getDescription", "setDescription", "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getColorTextSelected", "()Ljava/lang/Integer;", "setColorTextSelected", "(Ljava/lang/Integer;)V", "getColorBackgroundSelected", "setColorBackgroundSelected"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectableTextVO implements DynamicComparable {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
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
        if ((i & 16) != 0) {
            int i2 = IsEnabledMessageCompanion + 89;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            obj2 = null;
        } else {
            obj2 = obj;
        }
        String str5 = (i & 32) != 0 ? "" : str4;
        if ((i & 64) != 0) {
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            num3 = -1;
        } else {
            num3 = num;
        }
        if ((i & 128) != 0) {
            int i7 = FlutterError + 91;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            num4 = -1;
        } else {
            num4 = num2;
        }
        this(str, str2, str3, bool, obj2, str5, num3, num4);
    }

    @Override // br.com.xp.dynamic.domain.DynamicComparable
    public final boolean contentEquals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            if (!Intrinsics.areEqual(this, other)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "");
            SelectableTextVO selectableTextVO = (SelectableTextVO) other;
            if (!Intrinsics.areEqual(this.title, selectableTextVO.title) || !Intrinsics.areEqual(this.selected, selectableTextVO.selected) || !Intrinsics.areEqual(this.colorBackgroundSelected, selectableTextVO.colorBackgroundSelected) || !Intrinsics.areEqual(this.colorTextSelected, selectableTextVO.colorTextSelected)) {
                return false;
            }
            int i3 = FlutterError + 83;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return Intrinsics.areEqual(this.description, selectableTextVO.description) && Intrinsics.areEqual(this.filter, selectableTextVO.filter);
        }
        Intrinsics.areEqual(this, other);
        throw null;
    }

    public final boolean equals(Object other) {
        Class<?> cls;
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (other != null) {
            int i4 = FlutterError + 75;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            cls = other.getClass();
        } else {
            cls = null;
        }
        if (Intrinsics.areEqual(cls2, cls)) {
            Intrinsics.checkNotNull(other, "");
            return Intrinsics.areEqual(this.title, ((SelectableTextVO) other).title);
        }
        int i6 = FlutterError + 21;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.title.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.title.hashCode();
        int i3 = IsEnabledMessageCompanion + 69;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final void setSelected(Boolean bool) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        this.selected = bool;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setFilter(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.filter = obj;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final void setDescription(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.description = str;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 95 / 0;
        }
    }

    public final void setColorTextSelected(Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.colorTextSelected = num;
        int i5 = i2 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setColorBackgroundSelected(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.colorBackgroundSelected = num;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.value;
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return str;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 37;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean getSelected() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.selected;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQueryString() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.queryString;
        if (i3 == 0) {
            int i4 = 72 / 0;
        }
        return str;
    }

    public final Object getFilter() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.filter;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getColorTextSelected() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.colorTextSelected;
        if (i3 == 0) {
            int i4 = 28 / 0;
        }
        return num;
    }

    public final Integer getColorBackgroundSelected() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 25;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.colorBackgroundSelected;
        int i4 = i2 + 39;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return num;
    }
}
