package br.com.xp.base;

import com.google.android.gms.actions.SearchIntents;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011"}, d2 = {"Lbr/com/xp/base/UserIp;", "", "", "userIp", "<init>", "(Ljava/lang/String;)V", "copy", "(Ljava/lang/String;)Lbr/com/xp/base/UserIp;", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class UserIp {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String userIp;

    public UserIp(@Json(name = SearchIntents.EXTRA_QUERY) String str) {
        this.userIp = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.userIp;
        StringBuilder sb = new StringBuilder("UserIp(userIp=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.userIp;
        if (str == null) {
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i2 = FlutterError + 23;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return iHashCode;
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        if (this == p0) {
            int i5 = i2 + 23;
            int i6 = i5 % 128;
            ColorUtils = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 11;
            FlutterError = i8 % 128;
            int i9 = i8 % 2;
            return true;
        }
        if (p0 instanceof UserIp) {
            if (Intrinsics.areEqual(this.userIp, ((UserIp) p0).userIp)) {
                return true;
            }
            int i10 = ColorUtils + 13;
            FlutterError = i10 % 128;
            return i10 % 2 != 0;
        }
        int i11 = i2 + 11;
        ColorUtils = i11 % 128;
        if (i11 % 2 != 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final UserIp copy(@Json(name = SearchIntents.EXTRA_QUERY) String userIp) {
        int i = 2 % 2;
        UserIp userIp2 = new UserIp(userIp);
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 71 / 0;
        }
        return userIp2;
    }

    public static /* synthetic */ UserIp copy$default(UserIp userIp, String str, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 45;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 51;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = userIp.userIp;
            if (i7 == 0) {
                int i8 = 62 / 0;
            }
        }
        return userIp.copy(str);
    }
}
