package br.com.xp.notificationcenter.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "", "", "count", "<init>", "(I)V", "component1", "()I", "copy", "(I)Lbr/com/xp/notificationcenter/domain/model/BadgeCount;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getCount"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BadgeCount {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final int count;

    public BadgeCount(int i) {
        this.count = i;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.count;
        StringBuilder sb = new StringBuilder("BadgeCount(count=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.count;
        if (i3 == 0) {
            int i5 = 57 / 0;
        }
        return i4;
    }

    public final int getCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        int i4 = this.count;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        if (this != other) {
            return (other instanceof BadgeCount) && this.count == ((BadgeCount) other).count;
        }
        int i5 = i2 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final BadgeCount copy(int count) {
        int i = 2 % 2;
        BadgeCount badgeCount = new BadgeCount(count);
        int i2 = ColorUtilsCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return badgeCount;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.count;
        int i6 = i3 + 29;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BadgeCount copy$default(BadgeCount badgeCount, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 3;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            i = badgeCount.count;
            int i7 = i4 + 57;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return badgeCount.copy(i);
    }
}
