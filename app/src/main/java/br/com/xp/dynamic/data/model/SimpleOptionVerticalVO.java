package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JB\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00022\b\b\u0003\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\rR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010\u0013"}, d2 = {"Lbr/com/xp/dynamic/data/model/SimpleOptionVerticalVO;", "", "", "label", "value", "", "icon", "warning", "", "showWarning", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "component4", "component5", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)Lbr/com/xp/dynamic/data/model/SimpleOptionVerticalVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getLabel", "getValue", "I", "getIcon", "getWarning", "Z", "getShowWarning"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleOptionVerticalVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final int icon;
    private final String label;
    private final boolean showWarning;
    private final String value;
    private final String warning;

    @JsonCreator
    public SimpleOptionVerticalVO(@JsonProperty("label") String str, @JsonProperty("value") String str2, @JsonProperty("icon") int i, @JsonProperty("warning") String str3, @JsonProperty("showWarning") boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.label = str;
        this.value = str2;
        this.icon = i;
        this.warning = str3;
        this.showWarning = z;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.label;
        String str2 = this.value;
        int i2 = this.icon;
        String str3 = this.warning;
        boolean z = this.showWarning;
        StringBuilder sb = new StringBuilder("SimpleOptionVerticalVO(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", warning=");
        sb.append(str3);
        sb.append(", showWarning=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.label.hashCode() * 31) + this.value.hashCode()) * 31) + this.icon) * 31) + this.warning.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.showWarning);
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getWarning() {
        String str;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.warning;
            int i4 = 20 / 0;
        } else {
            str = this.warning;
        }
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.value;
        int i4 = i3 + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getShowWarning() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.showWarning;
        if (i3 == 0) {
            int i4 = 77 / 0;
        }
        return z;
    }

    public final String getLabel() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 35;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.label;
        int i5 = i2 + 11;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 != 0) {
            int i5 = 21 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 5;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i4 + 11;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof SimpleOptionVerticalVO)) {
            int i8 = i2 + 101;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        SimpleOptionVerticalVO simpleOptionVerticalVO = (SimpleOptionVerticalVO) other;
        if (!Intrinsics.areEqual(this.label, simpleOptionVerticalVO.label) || !Intrinsics.areEqual(this.value, simpleOptionVerticalVO.value) || this.icon != simpleOptionVerticalVO.icon) {
            return false;
        }
        if (Intrinsics.areEqual(this.warning, simpleOptionVerticalVO.warning)) {
            return this.showWarning == simpleOptionVerticalVO.showWarning;
        }
        int i10 = IsEnabledMessageCompanion + 99;
        FlutterError = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final SimpleOptionVerticalVO copy(@JsonProperty("label") String label, @JsonProperty("value") String value, @JsonProperty("icon") int icon, @JsonProperty("warning") String warning, @JsonProperty("showWarning") boolean showWarning) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(label, "");
        Intrinsics.checkNotNullParameter(value, "");
        Intrinsics.checkNotNullParameter(warning, "");
        SimpleOptionVerticalVO simpleOptionVerticalVO = new SimpleOptionVerticalVO(label, value, icon, warning, showWarning);
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return simpleOptionVerticalVO;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        boolean z = this.showWarning;
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 75;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.warning;
        int i5 = i2 + 105;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.icon;
        int i6 = i3 + 25;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.value;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.label;
        int i5 = i3 + 41;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ SimpleOptionVerticalVO copy$default(SimpleOptionVerticalVO simpleOptionVerticalVO, String str, String str2, int i, String str3, boolean z, int i2, Object obj) {
        int i3 = 2 % 2;
        Object obj2 = null;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 49;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                String str4 = simpleOptionVerticalVO.label;
                throw null;
            }
            str = simpleOptionVerticalVO.label;
        }
        String str5 = str;
        if ((i2 & 2) != 0) {
            int i5 = FlutterError + 81;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                String str6 = simpleOptionVerticalVO.value;
                obj2.hashCode();
                throw null;
            }
            str2 = simpleOptionVerticalVO.value;
        }
        String str7 = str2;
        if ((i2 & 4) != 0) {
            i = simpleOptionVerticalVO.icon;
        }
        int i6 = i;
        if ((i2 & 8) != 0) {
            int i7 = FlutterError + 59;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            str3 = simpleOptionVerticalVO.warning;
        }
        String str8 = str3;
        if ((i2 & 16) != 0) {
            z = simpleOptionVerticalVO.showWarning;
        }
        return simpleOptionVerticalVO.copy(str5, str7, i6, str8, z);
    }
}
