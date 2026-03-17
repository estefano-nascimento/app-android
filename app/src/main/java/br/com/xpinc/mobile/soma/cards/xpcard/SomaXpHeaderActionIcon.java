package br.com.xpinc.mobile.soma.cards.xpcard;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0011\u0010\u0010R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;", "", "", "p0", "", "p1", "p2", "p3", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;", "FlutterError", "IsEnabledMessageCompanion", "Ljava/lang/Integer;", "ColorUtils", "()Ljava/lang/Integer;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpHeaderActionIcon {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;
    private final Integer ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Integer ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    private SomaXpHeaderActionIcon(String str, Integer num, String str2, Integer num2) {
        this.IsEnabledMessageCompanion = str;
        this.ColorUtils = num;
        this.IsEnabledMessage = str2;
        this.ColorUtilsCompanion = num2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpHeaderActionIcon(String str, Integer num, String str2, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 1) != 0) {
            int i2 = Messages_gKt + 43;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 115;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i7 = i5 + 67;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
            num = null;
        }
        if ((i & 4) != 0) {
            int i10 = IsEnabledMessageCompanion + 5;
            Messages_gKt = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 2 % 2;
            }
            str2 = null;
        }
        this(str, num, str2, (i & 8) != 0 ? null : num2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        Integer num = this.ColorUtils;
        String str2 = this.IsEnabledMessage;
        Integer num2 = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("SomaXpHeaderActionIcon(IsEnabledMessageCompanion=");
        sb.append(str);
        sb.append(", ColorUtils=");
        sb.append(num);
        sb.append(", IsEnabledMessage=");
        sb.append(str2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(num2);
        sb.append(")");
        String string = sb.toString();
        int i2 = Messages_gKt + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.IsEnabledMessageCompanion;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 35;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        Integer num = this.ColorUtils;
        if (num == null) {
            int i4 = Messages_gKt + 49;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = num.hashCode();
        }
        String str2 = this.IsEnabledMessage;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        Integer num2 = this.ColorUtilsCompanion;
        if (num2 != null) {
            int i6 = IsEnabledMessageCompanion + 5;
            Messages_gKt = i6 % 128;
            if (i6 % 2 == 0) {
                int iHashCode5 = num2.hashCode();
                int i7 = 63 / 0;
                iHashCode3 = iHashCode5;
            } else {
                iHashCode3 = num2.hashCode();
            }
        }
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode3;
    }

    public final Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 77 / 0;
        }
        return num;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return str;
    }

    public final Integer IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 61;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Integer num = this.ColorUtilsCompanion;
        int i5 = i2 + 57;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return num;
        }
        throw null;
    }

    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.IsEnabledMessage;
        int i5 = i2 + 17;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaXpHeaderActionIcon)) {
            int i2 = IsEnabledMessageCompanion + 111;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        SomaXpHeaderActionIcon somaXpHeaderActionIcon = (SomaXpHeaderActionIcon) p0;
        if (!Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpHeaderActionIcon.IsEnabledMessageCompanion)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ColorUtils, somaXpHeaderActionIcon.ColorUtils)) {
            int i4 = Messages_gKt + 81;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessage, somaXpHeaderActionIcon.IsEnabledMessage)) {
            return Intrinsics.areEqual(this.ColorUtilsCompanion, somaXpHeaderActionIcon.ColorUtilsCompanion);
        }
        int i6 = Messages_gKt + 19;
        IsEnabledMessageCompanion = i6 % 128;
        return i6 % 2 != 0;
    }

    public SomaXpHeaderActionIcon() {
        this(null, null, null, null, 15, null);
    }
}
