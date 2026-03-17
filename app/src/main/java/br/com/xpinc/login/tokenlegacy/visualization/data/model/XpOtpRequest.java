package br.com.xpinc.login.tokenlegacy.visualization.data.model;

import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;", "", "", "account", "seed", "Ljava/util/Date;", "date", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/Date;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lbr/com/xpinc/login/tokenlegacy/visualization/data/model/XpOtpRequest;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAccount", "getSeed", "Ljava/util/Date;", "getDate"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class XpOtpRequest {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String account;
    private final Date date;
    private final String seed;

    public XpOtpRequest(String str, String str2, Date date) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.account = str;
        this.seed = str2;
        this.date = date;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XpOtpRequest(String str, String str2, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Object obj = null;
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 53;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            str2 = "";
            int i3 = 2 % 2;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessageCompanion;
            int i5 = i4 + 59;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                throw null;
            }
            int i6 = i4 + 63;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            date = null;
        }
        this(str, str2, date);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.account;
        String str2 = this.seed;
        Date date = this.date;
        StringBuilder sb = new StringBuilder("XpOtpRequest(account=");
        sb.append(str);
        sb.append(", seed=");
        sb.append(str2);
        sb.append(", date=");
        sb.append(date);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.account.hashCode();
            this.seed.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.account.hashCode();
        int iHashCode2 = this.seed.hashCode();
        Date date = this.date;
        int iHashCode3 = (((iHashCode * 31) + iHashCode2) * 31) + (date == null ? 0 : date.hashCode());
        int i3 = IsEnabledMessageCompanion + 23;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode3;
    }

    public final String getSeed() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.seed;
        int i5 = i2 + 65;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 98 / 0;
        }
        return str;
    }

    public final Date getDate() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Date date = this.date;
        int i5 = i3 + 95;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAccount() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.account;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 105;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof XpOtpRequest)) {
            return false;
        }
        XpOtpRequest xpOtpRequest = (XpOtpRequest) other;
        if (!Intrinsics.areEqual(this.account, xpOtpRequest.account)) {
            int i4 = ColorUtils + 85;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.seed, xpOtpRequest.seed)) {
            int i6 = ColorUtils + 75;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.date, xpOtpRequest.date)) {
            return true;
        }
        int i8 = ColorUtils + 25;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final XpOtpRequest copy(String account, String seed, Date date) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(account, "");
        Intrinsics.checkNotNullParameter(seed, "");
        XpOtpRequest xpOtpRequest = new XpOtpRequest(account, seed, date);
        int i2 = ColorUtils + 97;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return xpOtpRequest;
        }
        throw null;
    }

    public final Date component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.date;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.seed;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 11;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.account;
        int i4 = i2 + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ XpOtpRequest copy$default(XpOtpRequest xpOtpRequest, String str, String str2, Date date, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 99;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                String str3 = xpOtpRequest.account;
                throw null;
            }
            str = xpOtpRequest.account;
        }
        if ((i & 2) != 0) {
            int i4 = ColorUtils + 75;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                String str4 = xpOtpRequest.seed;
                throw null;
            }
            str2 = xpOtpRequest.seed;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtils + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            date = xpOtpRequest.date;
        }
        return xpOtpRequest.copy(str, str2, date);
    }
}
