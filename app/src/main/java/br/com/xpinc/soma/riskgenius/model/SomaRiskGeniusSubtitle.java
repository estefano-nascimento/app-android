package br.com.xpinc.soma.riskgenius.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJF\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001f\u0010\fR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b \u0010\fR\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b!\u0010\f"}, d2 = {"Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;", "", "", "icon", "", "iconColor", "description", "policy", "value", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/soma/riskgenius/model/SomaRiskGeniusSubtitle;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getIcon", "Ljava/lang/Integer;", "getIconColor", "getDescription", "getPolicy", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaRiskGeniusSubtitle {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final String description;
    private final String icon;
    private final Integer iconColor;
    private final String policy;
    private final String value;

    public SomaRiskGeniusSubtitle(String str, Integer num, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.icon = str;
        this.iconColor = num;
        this.description = str2;
        this.policy = str3;
        this.value = str4;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.icon;
        Integer num = this.iconColor;
        String str2 = this.description;
        String str3 = this.policy;
        String str4 = this.value;
        StringBuilder sb = new StringBuilder("SomaRiskGeniusSubtitle(icon=");
        sb.append(str);
        sb.append(", iconColor=");
        sb.append(num);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", policy=");
        sb.append(str3);
        sb.append(", value=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.icon;
        if (str == null) {
            int i2 = FlutterError + 7;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = FlutterError + 23;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Integer num = this.iconColor;
        return (((((((iHashCode * 31) + (num != null ? num.hashCode() : 0)) * 31) + this.description.hashCode()) * 31) + this.policy.hashCode()) * 31) + this.value.hashCode();
    }

    public final String getValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getPolicy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.policy;
        }
        throw null;
    }

    public final Integer getIconColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        Integer num = this.iconColor;
        int i4 = i3 + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 68 / 0;
        }
        return num;
    }

    public final String getIcon() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            str = this.icon;
            int i4 = 72 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 32 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof SomaRiskGeniusSubtitle)) {
            int i4 = IsEnabledMessageCompanion + 117;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }
        SomaRiskGeniusSubtitle somaRiskGeniusSubtitle = (SomaRiskGeniusSubtitle) other;
        if (!Intrinsics.areEqual(this.icon, somaRiskGeniusSubtitle.icon)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.iconColor, somaRiskGeniusSubtitle.iconColor)) {
            int i5 = FlutterError + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, somaRiskGeniusSubtitle.description)) {
            return Intrinsics.areEqual(this.policy, somaRiskGeniusSubtitle.policy) && Intrinsics.areEqual(this.value, somaRiskGeniusSubtitle.value);
        }
        int i7 = FlutterError + 101;
        IsEnabledMessageCompanion = i7 % 128;
        return i7 % 2 != 0;
    }

    public final SomaRiskGeniusSubtitle copy(String icon, Integer iconColor, String description, String policy, String value) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(policy, "");
        Intrinsics.checkNotNullParameter(value, "");
        SomaRiskGeniusSubtitle somaRiskGeniusSubtitle = new SomaRiskGeniusSubtitle(icon, iconColor, description, policy, value);
        int i2 = FlutterError + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaRiskGeniusSubtitle;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.value;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.policy;
        int i5 = i3 + 85;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer component2() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.iconColor;
        int i4 = i2 + 15;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
        return num;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        return str;
    }

    public static /* synthetic */ SomaRiskGeniusSubtitle copy$default(SomaRiskGeniusSubtitle somaRiskGeniusSubtitle, String str, Integer num, String str2, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = somaRiskGeniusSubtitle.icon;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            num = somaRiskGeniusSubtitle.iconColor;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            str2 = somaRiskGeniusSubtitle.description;
        }
        String str6 = str2;
        if ((i & 8) != 0) {
            int i5 = i3 + 99;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str3 = somaRiskGeniusSubtitle.policy;
            if (i6 == 0) {
                int i7 = 48 / 0;
            }
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            str4 = somaRiskGeniusSubtitle.value;
            int i8 = i3 + 87;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
        }
        return somaRiskGeniusSubtitle.copy(str5, num2, str6, str7, str4);
    }
}
