package br.com.xpinc.preferencecenter.core.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "", "", "title", "description", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/core/domain/model/PreferenceCenterSelectAll;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Ljava/lang/Boolean;", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterSelectAll {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String analyticsKey;
    private final String description;
    private final Boolean isEnabled;
    private final String title;

    public PreferenceCenterSelectAll(String str, String str2, Boolean bool, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.description = str2;
        this.isEnabled = bool;
        this.analyticsKey = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterSelectAll(String str, String str2, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 60 / 0;
            }
            int i4 = 2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i5 = IsEnabledMessageCompanion + 55;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            bool = null;
        }
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 13;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            str3 = null;
        }
        this(str, str2, bool, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        Boolean bool = this.isEnabled;
        String str3 = this.analyticsKey;
        StringBuilder sb = new StringBuilder("PreferenceCenterSelectAll(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", isEnabled=");
        sb.append(bool);
        sb.append(", analyticsKey=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.isEnabled;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.title.hashCode();
        String str = this.description;
        int i2 = 0;
        if (str == null) {
            int i3 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i3 % 128;
            iHashCode = i3 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        Boolean bool = this.isEnabled;
        if (bool == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = bool.hashCode();
            int i4 = IsEnabledMessage + 5;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.analyticsKey;
        if (str2 != null) {
            int i6 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int iHashCode4 = str2.hashCode();
            if (i7 == 0) {
                int i8 = 41 / 0;
            }
            i2 = iHashCode4;
        }
        return (((((iHashCode3 * 31) + iHashCode) * 31) + iHashCode2) * 31) + i2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 107;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 99;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getAnalyticsKey() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analyticsKey;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 5;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterSelectAll)) {
            int i5 = i2 + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        PreferenceCenterSelectAll preferenceCenterSelectAll = (PreferenceCenterSelectAll) other;
        if (!Intrinsics.areEqual(this.title, preferenceCenterSelectAll.title)) {
            int i7 = IsEnabledMessage + 49;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.description, preferenceCenterSelectAll.description)) {
            return Intrinsics.areEqual(this.isEnabled, preferenceCenterSelectAll.isEnabled) && Intrinsics.areEqual(this.analyticsKey, preferenceCenterSelectAll.analyticsKey);
        }
        int i9 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i9 % 128;
        return i9 % 2 != 0;
    }

    public final PreferenceCenterSelectAll copy(String title, String description, Boolean isEnabled, String analyticsKey) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        PreferenceCenterSelectAll preferenceCenterSelectAll = new PreferenceCenterSelectAll(title, description, isEnabled, analyticsKey);
        int i2 = IsEnabledMessageCompanion + 77;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterSelectAll;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticsKey;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isEnabled;
        int i5 = i2 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.title;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreferenceCenterSelectAll copy$default(PreferenceCenterSelectAll preferenceCenterSelectAll, String str, String str2, Boolean bool, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessageCompanion + 61;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            if (i3 % 2 != 0) {
                String str4 = preferenceCenterSelectAll.title;
                throw null;
            }
            str = preferenceCenterSelectAll.title;
            int i5 = i4 + 93;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i & 2) != 0) {
            str2 = preferenceCenterSelectAll.description;
            int i7 = IsEnabledMessage + 51;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        if ((i & 4) != 0) {
            int i9 = IsEnabledMessage + 97;
            IsEnabledMessageCompanion = i9 % 128;
            if (i9 % 2 == 0) {
                Boolean bool2 = preferenceCenterSelectAll.isEnabled;
                obj2.hashCode();
                throw null;
            }
            bool = preferenceCenterSelectAll.isEnabled;
        }
        if ((i & 8) != 0) {
            int i10 = IsEnabledMessageCompanion + 101;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str3 = preferenceCenterSelectAll.analyticsKey;
        }
        return preferenceCenterSelectAll.copy(str, str2, bool, str3);
    }
}
