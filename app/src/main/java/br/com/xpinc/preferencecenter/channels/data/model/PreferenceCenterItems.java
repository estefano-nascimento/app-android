package br.com.xpinc.preferencecenter.channels.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u0005\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterItems;", "", "", "itemType", "", "isVisible", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;", "data", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;)V", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Boolean;", "component3", "()Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterItems;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getItemType", "Ljava/lang/Boolean;", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterItems {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final PreferenceCenterChannelItem data;
    private final Boolean isVisible;
    private final String itemType;

    public PreferenceCenterItems(String str, Boolean bool, PreferenceCenterChannelItem preferenceCenterChannelItem) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(preferenceCenterChannelItem, "");
        this.itemType = str;
        this.isVisible = bool;
        this.data = preferenceCenterChannelItem;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterItems(String str, Boolean bool, PreferenceCenterChannelItem preferenceCenterChannelItem, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 27;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 17;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            bool = null;
        }
        this(str, bool, preferenceCenterChannelItem);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.itemType;
        Boolean bool = this.isVisible;
        PreferenceCenterChannelItem preferenceCenterChannelItem = this.data;
        StringBuilder sb = new StringBuilder("PreferenceCenterItems(itemType=");
        sb.append(str);
        sb.append(", isVisible=");
        sb.append(bool);
        sb.append(", data=");
        sb.append(preferenceCenterChannelItem);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final Boolean isVisible() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.isVisible;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.itemType.hashCode();
        Boolean bool = this.isVisible;
        if (bool == null) {
            int i4 = ColorUtils + 19;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        return (((iHashCode2 * 31) + iHashCode) * 31) + this.data.hashCode();
    }

    public final String getItemType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemType;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreferenceCenterChannelItem getData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.data;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if ((r6 instanceof br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.itemType, r6.itemType) != false) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        r6 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.ColorUtils + 67;
        br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.isVisible, r6.isVisible) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        r6 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage + 91;
        br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0057, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.data, r6.data) == true) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0059, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
        r2 = r2 + 39;
        br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.ColorUtils = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 != 0) goto L16
            r1 = 57
            int r1 = r1 / r4
            if (r5 != r6) goto L20
            goto L18
        L16:
            if (r5 != r6) goto L20
        L18:
            int r2 = r2 + 39
            int r6 = r2 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage = r6
            int r2 = r2 % r0
            return r3
        L20:
            boolean r1 = r6 instanceof br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems
            if (r1 != 0) goto L25
            return r4
        L25:
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems r6 = (br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems) r6
            java.lang.String r1 = r5.itemType
            java.lang.String r2 = r6.itemType
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L3b
            int r6 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.ColorUtils
            int r6 = r6 + 67
            int r1 = r6 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L3b:
            java.lang.Boolean r1 = r5.isVisible
            java.lang.Boolean r2 = r6.isVisible
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L4f
            int r6 = br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.IsEnabledMessage
            int r6 = r6 + 91
            int r1 = r6 % 128
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.ColorUtils = r1
            int r6 = r6 % r0
            return r4
        L4f:
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelItem r0 = r5.data
            br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterChannelItem r6 = r6.data
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r6 == r3) goto L5a
            return r4
        L5a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.preferencecenter.channels.data.model.PreferenceCenterItems.equals(java.lang.Object):boolean");
    }

    public final PreferenceCenterItems copy(String itemType, Boolean isVisible, PreferenceCenterChannelItem data) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(itemType, "");
        Intrinsics.checkNotNullParameter(data, "");
        PreferenceCenterItems preferenceCenterItems = new PreferenceCenterItems(itemType, isVisible, data);
        int i2 = IsEnabledMessage + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 15 / 0;
        }
        return preferenceCenterItems;
    }

    public final PreferenceCenterChannelItem component3() {
        PreferenceCenterChannelItem preferenceCenterChannelItem;
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            preferenceCenterChannelItem = this.data;
            int i4 = 12 / 0;
        } else {
            preferenceCenterChannelItem = this.data;
        }
        int i5 = i3 + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 53 / 0;
        }
        return preferenceCenterChannelItem;
    }

    public final Boolean component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.isVisible;
        int i4 = i3 + 87;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return bool;
        }
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.itemType;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
        return str;
    }

    public static /* synthetic */ PreferenceCenterItems copy$default(PreferenceCenterItems preferenceCenterItems, String str, Boolean bool, PreferenceCenterChannelItem preferenceCenterChannelItem, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 123;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            str = preferenceCenterItems.itemType;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 69;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 != 0) {
                Boolean bool2 = preferenceCenterItems.isVisible;
                throw null;
            }
            bool = preferenceCenterItems.isVisible;
        }
        if ((i & 4) != 0) {
            preferenceCenterChannelItem = preferenceCenterItems.data;
            int i7 = i3 + 79;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        }
        return preferenceCenterItems.copy(str, bool, preferenceCenterChannelItem);
    }
}
