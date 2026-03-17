package br.com.xpinc.mobile.facialbiometrics.signup.data.models.request;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ&\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "", "", "userStatusReason", "statusDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/facialbiometrics/signup/data/models/request/UserActivity;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUserStatusReason", "getStatusDescription"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserActivity {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final String statusDescription;
    private final String userStatusReason;

    public UserActivity(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        this.userStatusReason = str;
        this.statusDescription = str2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ UserActivity(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 91;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 7;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 2;
            } else {
                int i7 = 2 % 2;
            }
            str2 = null;
        }
        this(str, str2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.userStatusReason;
        String str2 = this.statusDescription;
        StringBuilder sb = new StringBuilder("UserActivity(userStatusReason=");
        sb.append(str);
        sb.append(", statusDescription=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i;
        int i2 = 2 % 2;
        int iHashCode = this.userStatusReason.hashCode();
        String str = this.statusDescription;
        if (str == null) {
            int i3 = IsEnabledMessageCompanion + 85;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            i = 0;
        } else {
            int iHashCode2 = str.hashCode();
            int i5 = IsEnabledMessageCompanion + 51;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 % 2;
            }
            i = iHashCode2;
        }
        return (iHashCode * 31) + i;
    }

    public final String getUserStatusReason() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 41;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.userStatusReason;
        int i5 = i2 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.statusDescription;
        if (i3 != 0) {
            int i4 = 76 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 57;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(!(other instanceof UserActivity))) {
            UserActivity userActivity = (UserActivity) other;
            return Intrinsics.areEqual(this.userStatusReason, userActivity.userStatusReason) && Intrinsics.areEqual(this.statusDescription, userActivity.statusDescription);
        }
        int i4 = ColorUtilsCompanion + 27;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 67;
        ColorUtilsCompanion = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final UserActivity copy(String userStatusReason, String statusDescription) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(userStatusReason, "");
        UserActivity userActivity = new UserActivity(userStatusReason, statusDescription);
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return userActivity;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.statusDescription;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.userStatusReason;
        }
        throw null;
    }

    public static /* synthetic */ UserActivity copy$default(UserActivity userActivity, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 51;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0) {
                String str3 = userActivity.userStatusReason;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = userActivity.userStatusReason;
            int i5 = i4 + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            int i7 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                str2 = userActivity.statusDescription;
                int i8 = 9 / 0;
            } else {
                str2 = userActivity.statusDescription;
            }
        }
        return userActivity.copy(str, str2);
    }
}
