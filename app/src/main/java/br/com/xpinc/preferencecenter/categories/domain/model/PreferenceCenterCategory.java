package br.com.xpinc.preferencecenter.categories.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJL\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "", "", "id", "title", "description", "icon", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/categories/domain/model/PreferenceCenterCategory;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getDescription", "getIcon", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterCategory {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String action;
    private final String description;
    private final String icon;
    private final String id;
    private final String title;

    public PreferenceCenterCategory(String str, String str2, String str3, String str4, String str5) {
        this.id = str;
        this.title = str2;
        this.description = str3;
        this.icon = str4;
        this.action = str5;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ PreferenceCenterCategory(String str, String str2, String str3, String str4, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        String str7;
        String str8;
        String str9 = null;
        if ((i & 1) != 0) {
            int i2 = 2 % 2;
            str = null;
        }
        if ((i & 2) != 0) {
            int i3 = ColorUtilsCompanion + 9;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
            str6 = null;
        } else {
            str6 = str2;
        }
        if ((i & 4) != 0) {
            int i5 = ColorUtilsCompanion + 85;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                str9.hashCode();
                throw null;
            }
            str7 = null;
        } else {
            str7 = str3;
        }
        if ((i & 8) != 0) {
            int i6 = ColorUtils + 43;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                str9.hashCode();
                throw null;
            }
            str8 = null;
        } else {
            str8 = str4;
        }
        if ((i & 16) != 0) {
            int i7 = ColorUtilsCompanion + 25;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 / 4;
            } else {
                int i9 = 2 % 2;
            }
        } else {
            str9 = str5;
        }
        this(str, str6, str7, str8, str9);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.icon;
        String str5 = this.action;
        StringBuilder sb = new StringBuilder("PreferenceCenterCategory(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", icon=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.id;
        int iHashCode3 = 0;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.title;
        if (str2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
            int i2 = ColorUtils + 49;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        String str3 = this.description;
        if (str3 == null) {
            int i4 = ColorUtils + 37;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str3.hashCode();
        }
        String str4 = this.icon;
        int iHashCode5 = str4 == null ? 0 : str4.hashCode();
        String str5 = this.action;
        if (str5 != null) {
            int i6 = ColorUtils + 1;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = str5.hashCode();
        }
        return (((((((iHashCode4 * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode5) * 31) + iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 23;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 103;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 75;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.icon;
        int i5 = i2 + 35;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 43;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.action;
        int i4 = i2 + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 19;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof PreferenceCenterCategory)) {
            int i4 = ColorUtilsCompanion + 99;
            ColorUtils = i4 % 128;
            return i4 % 2 == 0;
        }
        PreferenceCenterCategory preferenceCenterCategory = (PreferenceCenterCategory) other;
        if (!Intrinsics.areEqual(this.id, preferenceCenterCategory.id)) {
            int i5 = ColorUtilsCompanion + 113;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, preferenceCenterCategory.title)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.description, preferenceCenterCategory.description)) {
            int i7 = ColorUtilsCompanion + 93;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icon, preferenceCenterCategory.icon)) {
            int i9 = ColorUtils + 7;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.action, preferenceCenterCategory.action)) {
            return true;
        }
        int i11 = ColorUtilsCompanion + 63;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return false;
    }

    public final PreferenceCenterCategory copy(String id, String title, String description, String icon, String action) {
        int i = 2 % 2;
        PreferenceCenterCategory preferenceCenterCategory = new PreferenceCenterCategory(id, title, description, icon, action);
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return preferenceCenterCategory;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 43;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.icon;
            int i4 = 89 / 0;
        } else {
            str = this.icon;
        }
        int i5 = i3 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.description;
        int i5 = i3 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 56 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 49;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ PreferenceCenterCategory copy$default(PreferenceCenterCategory preferenceCenterCategory, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        String str6;
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = preferenceCenterCategory.id;
            int i3 = ColorUtils + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        String str7 = str;
        if ((i & 2) != 0) {
            int i5 = ColorUtils;
            int i6 = i5 + 51;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str2 = preferenceCenterCategory.title;
            int i8 = i5 + 9;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = preferenceCenterCategory.description;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            int i10 = ColorUtilsCompanion + 13;
            ColorUtils = i10 % 128;
            if (i10 % 2 == 0) {
                str6 = preferenceCenterCategory.icon;
                int i11 = 41 / 0;
            } else {
                str6 = preferenceCenterCategory.icon;
            }
            str4 = str6;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = preferenceCenterCategory.action;
        }
        return preferenceCenterCategory.copy(str7, str8, str9, str10, str5);
    }

    public PreferenceCenterCategory() {
        this(null, null, null, null, null, 31, null);
    }
}
