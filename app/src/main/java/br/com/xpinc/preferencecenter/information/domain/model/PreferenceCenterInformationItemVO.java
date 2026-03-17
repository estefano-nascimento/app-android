package br.com.xpinc.preferencecenter.information.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "", "", "title", "description", "icon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getIcon"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterInformationItemVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final String description;
    private final String icon;
    private final String title;

    public PreferenceCenterInformationItemVO(String str, String str2, String str3) {
        this.title = str;
        this.description = str2;
        this.icon = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.icon;
        StringBuilder sb = new StringBuilder("PreferenceCenterInformationItemVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        String str = this.title;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        String str2 = this.description;
        if (str2 == null) {
            int i2 = ColorUtils + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str2.hashCode();
        }
        String str3 = this.icon;
        int iHashCode3 = (((iHashCode2 * 31) + iHashCode) * 31) + (str3 != null ? str3.hashCode() : 0);
        int i4 = ColorUtils + 13;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode3;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.title;
        if (i3 != 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final String getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.icon;
        int i4 = i2 + 95;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceCenterInformationItemVO)) {
            return false;
        }
        PreferenceCenterInformationItemVO preferenceCenterInformationItemVO = (PreferenceCenterInformationItemVO) other;
        if (!Intrinsics.areEqual(this.title, preferenceCenterInformationItemVO.title)) {
            return false;
        }
        if (Intrinsics.areEqual(this.description, preferenceCenterInformationItemVO.description)) {
            if (Intrinsics.areEqual(this.icon, preferenceCenterInformationItemVO.icon)) {
                return true;
            }
            int i2 = ColorUtils + 43;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        int i4 = ColorUtils;
        int i5 = i4 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i4 + 39;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 == 0) {
            return false;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final PreferenceCenterInformationItemVO copy(String title, String description, String icon) {
        int i = 2 % 2;
        PreferenceCenterInformationItemVO preferenceCenterInformationItemVO = new PreferenceCenterInformationItemVO(title, description, icon);
        int i2 = IsEnabledMessage + 31;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return preferenceCenterInformationItemVO;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.icon;
        if (i3 == 0) {
            int i4 = 17 / 0;
        }
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 49;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 79 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 29;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 35;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ PreferenceCenterInformationItemVO copy$default(PreferenceCenterInformationItemVO preferenceCenterInformationItemVO, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtils;
            int i4 = i3 + 119;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            String str4 = preferenceCenterInformationItemVO.title;
            int i6 = i3 + 105;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str = str4;
        }
        if ((i & 2) != 0) {
            int i8 = ColorUtils + 103;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 != 0) {
                String str5 = preferenceCenterInformationItemVO.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = preferenceCenterInformationItemVO.description;
        }
        if ((i & 4) != 0) {
            str3 = preferenceCenterInformationItemVO.icon;
        }
        return preferenceCenterInformationItemVO.copy(str, str2, str3);
    }
}
