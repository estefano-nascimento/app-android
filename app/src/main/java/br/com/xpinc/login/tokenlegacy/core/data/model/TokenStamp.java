package br.com.xpinc.login.tokenlegacy.core.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0007"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenStamp;", "", "", "stamp", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/login/tokenlegacy/core/data/model/TokenStamp;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getStamp"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TokenStamp {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final String stamp;

    public TokenStamp(String str) {
        this.stamp = str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.stamp;
        StringBuilder sb = new StringBuilder("TokenStamp(stamp=");
        sb.append(str);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.stamp;
        if (str == null) {
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        int i4 = FlutterError + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStamp() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.stamp;
        int i5 = i3 + 117;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TokenStamp)) {
            int i5 = i3 + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.stamp, ((TokenStamp) other).stamp))) {
            return true;
        }
        int i7 = ColorUtils + 99;
        FlutterError = i7 % 128;
        return i7 % 2 != 0;
    }

    public final TokenStamp copy(String stamp) {
        int i = 2 % 2;
        TokenStamp tokenStamp = new TokenStamp(stamp);
        int i2 = FlutterError + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return tokenStamp;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.stamp;
        int i5 = i2 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 89 / 0;
        }
        return str;
    }

    public static /* synthetic */ TokenStamp copy$default(TokenStamp tokenStamp, String str, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils + 7;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0) {
                String str2 = tokenStamp.stamp;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = tokenStamp.stamp;
            int i5 = i4 + 73;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
        return tokenStamp.copy(str);
    }
}
