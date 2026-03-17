package br.com.xpinc.preferencecenter.channels.data.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0018\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\rJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\rJR\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b!\u0010\u0010R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\"\u0010\rR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b#\u0010\r"}, d2 = {"Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;", "", "", "title", "description", "", "Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannel;", "channels", "icon", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/channels/data/model/PreferenceCenterChannelItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Ljava/util/List;", "getChannels", "getIcon", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterChannelItem {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String action;
    private final List<PreferenceCenterChannel> channels;
    private final String description;
    private final String icon;
    private final String title;

    public PreferenceCenterChannelItem(String str, String str2, List<PreferenceCenterChannel> list, String str3, String str4) {
        this.title = str;
        this.description = str2;
        this.channels = list;
        this.icon = str3;
        this.action = str4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterChannelItem(String str, String str2, List list, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        String str5;
        String str6;
        String str7 = (i & 1) != 0 ? null : str;
        String str8 = (i & 2) != 0 ? null : str2;
        if ((i & 4) != 0) {
            int i2 = ColorUtils + 55;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 31 / 0;
            }
            int i4 = 2 % 2;
            list2 = null;
        } else {
            list2 = list;
        }
        if ((i & 8) != 0) {
            int i5 = ColorUtils + 47;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 / 4;
            } else {
                int i7 = 2 % 2;
            }
            str5 = null;
        } else {
            str5 = str3;
        }
        if ((i & 16) != 0) {
            int i8 = ColorUtils + 35;
            IsEnabledMessageCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                throw null;
            }
            str6 = null;
        } else {
            str6 = str4;
        }
        this(str7, str8, list2, str5, str6);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        List<PreferenceCenterChannel> list = this.channels;
        String str3 = this.icon;
        String str4 = this.action;
        StringBuilder sb = new StringBuilder("PreferenceCenterChannelItem(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", channels=");
        sb.append(list);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(", action=");
        sb.append(str4);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode4 = 0;
        if (str == null) {
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i4 = IsEnabledMessageCompanion + 83;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 5 / 3;
            }
        }
        String str2 = this.description;
        if (str2 == null) {
            int i6 = ColorUtils + 81;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        List<PreferenceCenterChannel> list = this.channels;
        if (list == null) {
            int i8 = IsEnabledMessageCompanion + 59;
            ColorUtils = i8 % 128;
            iHashCode3 = i8 % 2 != 0 ? 1 : 0;
        } else {
            iHashCode3 = list.hashCode();
        }
        String str3 = this.icon;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        String str4 = this.action;
        if (str4 != null) {
            int i9 = ColorUtils + 55;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            iHashCode4 = str4.hashCode();
        }
        return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode5) * 31) + iHashCode4;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final List<PreferenceCenterChannel> getChannels() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 15;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<PreferenceCenterChannel> list = this.channels;
        int i5 = i2 + 67;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 22 / 0;
        }
        return list;
    }

    public final String getAction() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.action;
            int i4 = 34 / 0;
        } else {
            str = this.action;
        }
        int i5 = i3 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 29 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils;
            int i3 = i2 + 33;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 16 / 0;
            }
            return true;
        }
        if (!(other instanceof PreferenceCenterChannelItem)) {
            int i7 = IsEnabledMessageCompanion + 21;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        PreferenceCenterChannelItem preferenceCenterChannelItem = (PreferenceCenterChannelItem) other;
        if (!Intrinsics.areEqual(this.title, preferenceCenterChannelItem.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, preferenceCenterChannelItem.description)) {
            int i9 = ColorUtils + 87;
            IsEnabledMessageCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.channels, preferenceCenterChannelItem.channels)) {
            int i11 = IsEnabledMessageCompanion + 33;
            ColorUtils = i11 % 128;
            int i12 = i11 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, preferenceCenterChannelItem.icon)) {
            int i13 = IsEnabledMessageCompanion + 101;
            ColorUtils = i13 % 128;
            int i14 = i13 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.action, preferenceCenterChannelItem.action))) {
            return true;
        }
        int i15 = ColorUtils + 87;
        IsEnabledMessageCompanion = i15 % 128;
        int i16 = i15 % 2;
        return false;
    }

    public final PreferenceCenterChannelItem copy(String title, String description, List<PreferenceCenterChannel> channels, String icon, String action) {
        int i = 2 % 2;
        PreferenceCenterChannelItem preferenceCenterChannelItem = new PreferenceCenterChannelItem(title, description, channels, icon, action);
        int i2 = ColorUtils + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterChannelItem;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 109;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 73;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 53;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final List<PreferenceCenterChannel> component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        List<PreferenceCenterChannel> list = this.channels;
        int i4 = i3 + 13;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.description;
        if (i3 == 0) {
            int i4 = 35 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 57;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterChannelItem copy$default(PreferenceCenterChannelItem preferenceCenterChannelItem, String str, String str2, List list, String str3, String str4, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 27;
        int i4 = i3 % 128;
        ColorUtils = i4;
        if (i3 % 2 == 0 && (i & 1) != 0) {
            str = preferenceCenterChannelItem.title;
        }
        String str5 = str;
        if ((i & 2) != 0) {
            str2 = preferenceCenterChannelItem.description;
        }
        String str6 = str2;
        if ((i & 4) != 0) {
            int i5 = i4 + 25;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            list = preferenceCenterChannelItem.channels;
        }
        List list2 = list;
        if ((i & 8) != 0) {
            int i7 = IsEnabledMessageCompanion + 95;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str3 = preferenceCenterChannelItem.icon;
            if (i8 != 0) {
                int i9 = 65 / 0;
            }
        }
        String str7 = str3;
        if ((i & 16) != 0) {
            int i10 = IsEnabledMessageCompanion + 17;
            ColorUtils = i10 % 128;
            if (i10 % 2 != 0) {
                String str8 = preferenceCenterChannelItem.action;
                throw null;
            }
            str4 = preferenceCenterChannelItem.action;
        }
        return preferenceCenterChannelItem.copy(str5, str6, list2, str7, str4);
    }

    public PreferenceCenterChannelItem() {
        this(null, null, null, null, null, 31, null);
    }
}
