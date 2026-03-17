package br.com.xpinc.finance.financecomponents.extensions.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010JD\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b \u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/extensions/model/ConnectConstraintCommand;", "Lbr/com/xpinc/finance/financecomponents/extensions/model/ConstraintCommand;", "", "startID", "startSide", "endID", "endSide", "margin", "<init>", "(IIIILjava/lang/Integer;)V", "component1", "()I", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(IIIILjava/lang/Integer;)Lbr/com/xpinc/finance/financecomponents/extensions/model/ConnectConstraintCommand;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getStartID", "getStartSide", "getEndID", "getEndSide", "Ljava/lang/Integer;", "getMargin"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConnectConstraintCommand implements ConstraintCommand {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final int endID;
    private final int endSide;
    private final Integer margin;
    private final int startID;
    private final int startSide;

    public ConnectConstraintCommand(int i, int i2, int i3, int i4, Integer num) {
        this.startID = i;
        this.startSide = i2;
        this.endID = i3;
        this.endSide = i4;
        this.margin = num;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ConnectConstraintCommand(int i, int i2, int i3, int i4, Integer num, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        Integer num2;
        if ((i5 & 16) != 0) {
            int i6 = IsEnabledMessageCompanion + 17;
            ColorUtils = i6 % 128;
            if (i6 % 2 == 0) {
                throw null;
            }
            int i7 = 2 % 2;
            num2 = null;
        } else {
            num2 = num;
        }
        this(i, i2, i3, i4, num2);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.startID;
        int i3 = this.startSide;
        int i4 = this.endID;
        int i5 = this.endSide;
        Integer num = this.margin;
        StringBuilder sb = new StringBuilder("ConnectConstraintCommand(startID=");
        sb.append(i2);
        sb.append(", startSide=");
        sb.append(i3);
        sb.append(", endID=");
        sb.append(i4);
        sb.append(", endSide=");
        sb.append(i5);
        sb.append(", margin=");
        sb.append(num);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtils + 71;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int i3 = this.startID;
        int i4 = this.startSide;
        int i5 = this.endID;
        int i6 = this.endSide;
        Integer num = this.margin;
        if (num == null) {
            int i7 = ColorUtils + 113;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = 0;
        } else {
            int iHashCode = num.hashCode();
            int i9 = IsEnabledMessageCompanion + 61;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            i = iHashCode;
        }
        return (((((((i3 * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i;
    }

    public final int getStartSide() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.startSide;
        int i6 = i3 + 23;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getStartID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.startID;
        }
        throw null;
    }

    public final Integer getMargin() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Integer num = this.margin;
        int i4 = i3 + 107;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final int getEndSide() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 111;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 != 0) {
            i = this.endSide;
            int i5 = 64 / 0;
        } else {
            i = this.endSide;
        }
        int i6 = i4 + 17;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final int getEndID() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.endID;
        if (i3 == 0) {
            int i5 = 96 / 0;
        }
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        if (this == other) {
            int i6 = i2 + 81;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return true;
        }
        if (!(other instanceof ConnectConstraintCommand)) {
            int i8 = i4 + 123;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        ConnectConstraintCommand connectConstraintCommand = (ConnectConstraintCommand) other;
        if (this.startID != connectConstraintCommand.startID || this.startSide != connectConstraintCommand.startSide || this.endID != connectConstraintCommand.endID) {
            return false;
        }
        if (this.endSide == connectConstraintCommand.endSide) {
            return Intrinsics.areEqual(this.margin, connectConstraintCommand.margin);
        }
        int i10 = i2 + 25;
        IsEnabledMessageCompanion = i10 % 128;
        return i10 % 2 != 0;
    }

    public final ConnectConstraintCommand copy(int startID, int startSide, int endID, int endSide, Integer margin) {
        int i = 2 % 2;
        ConnectConstraintCommand connectConstraintCommand = new ConnectConstraintCommand(startID, startSide, endID, endSide, margin);
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return connectConstraintCommand;
    }

    public final Integer component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.margin;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return num;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.endSide;
        int i6 = i2 + 105;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.endID;
        int i6 = i3 + 107;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.startSide;
        int i6 = i3 + 43;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 95;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.startID;
        int i6 = i2 + 83;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ConnectConstraintCommand copy$default(ConnectConstraintCommand connectConstraintCommand, int i, int i2, int i3, int i4, Integer num, int i5, Object obj) {
        int i6 = 2 % 2;
        int i7 = IsEnabledMessageCompanion + 105;
        int i8 = i7 % 128;
        ColorUtils = i8;
        int i9 = i7 % 2;
        if ((i5 & 1) != 0) {
            int i10 = i8 + 79;
            IsEnabledMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            i = connectConstraintCommand.startID;
            if (i11 != 0) {
                int i12 = 99 / 0;
            }
        }
        int i13 = i;
        if ((i5 & 2) != 0) {
            i2 = connectConstraintCommand.startSide;
        }
        int i14 = i2;
        if ((i5 & 4) != 0) {
            int i15 = IsEnabledMessageCompanion + 125;
            ColorUtils = i15 % 128;
            int i16 = i15 % 2;
            i3 = connectConstraintCommand.endID;
        }
        int i17 = i3;
        if ((i5 & 8) != 0) {
            int i18 = IsEnabledMessageCompanion + 9;
            ColorUtils = i18 % 128;
            int i19 = i18 % 2;
            i4 = connectConstraintCommand.endSide;
            if (i19 == 0) {
                int i20 = 88 / 0;
            }
        }
        int i21 = i4;
        if ((i5 & 16) != 0) {
            int i22 = ColorUtils + 101;
            IsEnabledMessageCompanion = i22 % 128;
            if (i22 % 2 != 0) {
                Integer num2 = connectConstraintCommand.margin;
                throw null;
            }
            num = connectConstraintCommand.margin;
        }
        return connectConstraintCommand.copy(i13, i14, i17, i21, num);
    }
}
