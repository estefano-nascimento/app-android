package br.com.xpinc.finance.navigations.model.schedules;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/schedules/ToScheduleListNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "", "type", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/finance/navigations/model/schedules/ToScheduleListNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToScheduleListNavDirection implements NavDirection {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String type;

    public ToScheduleListNavDirection(String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.type = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.type;
        StringBuilder sb = new StringBuilder("ToScheduleListNavDirection(type=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 19;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.type.hashCode();
        int i4 = ColorUtilsCompanion + 45;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getType() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.type;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof ToScheduleListNavDirection)) {
            int i3 = ColorUtilsCompanion + 49;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.type, ((ToScheduleListNavDirection) other).type)) {
            return true;
        }
        int i5 = ColorUtils + 11;
        ColorUtilsCompanion = i5 % 128;
        return i5 % 2 != 0;
    }

    public final ToScheduleListNavDirection copy(String type) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(type, "");
        ToScheduleListNavDirection toScheduleListNavDirection = new ToScheduleListNavDirection(type);
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toScheduleListNavDirection;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.type;
        int i4 = i2 + 55;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ ToScheduleListNavDirection copy$default(ToScheduleListNavDirection toScheduleListNavDirection, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 79;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                String str2 = toScheduleListNavDirection.type;
                throw null;
            }
            str = toScheduleListNavDirection.type;
        }
        ToScheduleListNavDirection toScheduleListNavDirectionCopy = toScheduleListNavDirection.copy(str);
        int i7 = ColorUtils + 13;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        return toScheduleListNavDirectionCopy;
    }
}
