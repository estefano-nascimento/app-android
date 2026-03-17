package br.com.xpinc.preferencecenter.channels.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001d\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannel;", "", "", "id", "title", "", "isEnabled", "analyticsKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Boolean;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannel;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "Ljava/lang/Boolean;", "getAnalyticsKey"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterChannel {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String analyticsKey;
    private final String id;
    private final Boolean isEnabled;
    private final String title;

    public PreferenceCenterChannel(String str, String str2, Boolean bool, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.title = str2;
        this.isEnabled = bool;
        this.analyticsKey = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterChannel(String str, String str2, Boolean bool, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 15;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            str2 = null;
        }
        if ((i & 4) != 0) {
            int i4 = 2 % 2;
            bool = null;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtilsCompanion + 53;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 15 / 0;
            }
            str3 = null;
        }
        this(str, str2, bool, str3);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        Boolean bool = this.isEnabled;
        String str3 = this.analyticsKey;
        StringBuilder sb = new StringBuilder("PreferenceCenterChannel(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", isEnabled=");
        sb.append(bool);
        sb.append(", analyticsKey=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isEnabled() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 65;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isEnabled;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0035 A[PHI: r1 r3 r4
      0x0035: PHI (r1v14 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r3v7 java.lang.String) = (r3v0 java.lang.String), (r3v9 java.lang.String) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r4v5 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[PHI: r1 r4
      0x0026: PHI (r1v6 int) = (r1v5 int), (r1v16 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]
      0x0026: PHI (r4v1 int) = (r4v0 int), (r4v6 int) binds: [B:8:0x0024, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int hashCode() {
        /*
            r7 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.ColorUtilsCompanion
            int r1 = r1 + 13
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1b
            java.lang.String r1 = r7.id
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.title
            r4 = 1
            if (r3 != 0) goto L35
            goto L26
        L1b:
            java.lang.String r1 = r7.id
            int r1 = r1.hashCode()
            java.lang.String r3 = r7.title
            r4 = r2
            if (r3 != 0) goto L35
        L26:
            int r3 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.IsEnabledMessage
            int r3 = r3 + 47
            int r5 = r3 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.ColorUtilsCompanion = r5
            int r3 = r3 % r0
            if (r3 != 0) goto L33
            int r3 = r0 / 3
        L33:
            r3 = r2
            goto L39
        L35:
            int r3 = r3.hashCode()
        L39:
            java.lang.Boolean r5 = r7.isEnabled
            if (r5 != 0) goto L47
            int r5 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.ColorUtilsCompanion
            int r5 = r5 + 29
            int r6 = r5 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.IsEnabledMessage = r6
            int r5 = r5 % r0
            goto L4b
        L47:
            int r2 = r5.hashCode()
        L4b:
            java.lang.String r0 = r7.analyticsKey
            if (r0 == 0) goto L53
            int r4 = r0.hashCode()
        L53:
            int r1 = r1 * 31
            int r1 = r1 + r3
            int r1 = r1 * 31
            int r1 = r1 + r2
            int r1 = r1 * 31
            int r1 = r1 + r4
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannel.hashCode():int");
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 == 0) {
            int i4 = 16 / 0;
        }
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getAnalyticsKey() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.analyticsKey;
            int i4 = 69 / 0;
        } else {
            str = this.analyticsKey;
        }
        int i5 = i3 + 77;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 79;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof PreferenceCenterChannel)) {
            return false;
        }
        PreferenceCenterChannel preferenceCenterChannel = (PreferenceCenterChannel) other;
        if (!Intrinsics.areEqual(this.id, preferenceCenterChannel.id) || !Intrinsics.areEqual(this.title, preferenceCenterChannel.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.isEnabled, preferenceCenterChannel.isEnabled)) {
            return Intrinsics.areEqual(this.analyticsKey, preferenceCenterChannel.analyticsKey);
        }
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        int i6 = i3 + 125;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final PreferenceCenterChannel copy(String id, String title, Boolean isEnabled, String analyticsKey) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        PreferenceCenterChannel preferenceCenterChannel = new PreferenceCenterChannel(id, title, isEnabled, analyticsKey);
        int i2 = ColorUtilsCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return preferenceCenterChannel;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.analyticsKey;
        }
        throw null;
    }

    public final Boolean component3() {
        Boolean bool;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            bool = this.isEnabled;
            int i4 = 5 / 0;
        } else {
            bool = this.isEnabled;
        }
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 67 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreferenceCenterChannel copy$default(PreferenceCenterChannel preferenceCenterChannel, String str, String str2, Boolean bool, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = preferenceCenterChannel.id;
        }
        Object obj2 = null;
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                String str4 = preferenceCenterChannel.title;
                obj2.hashCode();
                throw null;
            }
            str2 = preferenceCenterChannel.title;
        }
        if ((i & 4) != 0) {
            int i4 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                Boolean bool2 = preferenceCenterChannel.isEnabled;
                obj2.hashCode();
                throw null;
            }
            bool = preferenceCenterChannel.isEnabled;
        }
        if ((i & 8) != 0) {
            str3 = preferenceCenterChannel.analyticsKey;
        }
        return preferenceCenterChannel.copy(str, str2, bool, str3);
    }
}
