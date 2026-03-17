package br.com.xpinc.finance.digitalaccount.home.domain.model;

import br.com.xpinc.finance.digitalaccount.R;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0013J\u0010\u0010\u001a\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0013Jd\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\"\u0010\u0013J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b*\u0010\u0011R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0018R\u001a\u0010\u000b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010&\u001a\u0004\b-\u0010\u0013R\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010&\u001a\u0004\b.\u0010\u0013R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b/\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutItem;", "", "", "title", "", "icon", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "type", "deeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "navDirection", "background", "iconColor", "titleColor", "<init>", "(Ljava/lang/String;ILbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;III)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "()Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "component4", "component5", "()Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "component6", "component7", "component8", "copy", "(Ljava/lang/String;ILbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;III)Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutItem;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getIcon", "Lbr/com/xpinc/finance/digitalaccount/home/domain/model/ShortcutType;", "getType", "getDeeplink", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "getNavDirection", "getBackground", "getIconColor", "getTitleColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShortcutItem {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int background;
    private final String deeplink;
    private final int icon;
    private final int iconColor;
    private final NavDirection navDirection;
    private final String title;
    private final int titleColor;
    private final ShortcutType type;

    public ShortcutItem(String str, int i, ShortcutType shortcutType, String str2, NavDirection navDirection, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(shortcutType, "");
        this.title = str;
        this.icon = i;
        this.type = shortcutType;
        this.deeplink = str2;
        this.navDirection = navDirection;
        this.background = i2;
        this.iconColor = i3;
        this.titleColor = i4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ ShortcutItem(String str, int i, ShortcutType shortcutType, String str2, NavDirection navDirection, int i2, int i3, int i4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        NavDirection navDirection2;
        int i6;
        int i7;
        int i8;
        String str3 = (i5 & 8) != 0 ? null : str2;
        if ((i5 & 16) != 0) {
            int i9 = IsEnabledMessageCompanion + 15;
            IsEnabledMessage = i9 % 128;
            int i10 = i9 % 2;
            navDirection2 = null;
        } else {
            navDirection2 = navDirection;
        }
        if ((i5 & 32) != 0) {
            int i11 = IsEnabledMessageCompanion + 53;
            IsEnabledMessage = i11 % 128;
            if (i11 % 2 != 0) {
                int i12 = R.drawable.ICustomTabsService;
                throw null;
            }
            i6 = R.drawable.ICustomTabsService;
        } else {
            i6 = i2;
        }
        if ((i5 & 64) != 0) {
            int i13 = IsEnabledMessage + 109;
            IsEnabledMessageCompanion = i13 % 128;
            int i14 = i13 % 2;
            i7 = R.color.ColorUtilsCompanion;
        } else {
            i7 = i3;
        }
        if ((i5 & 128) != 0) {
            int i15 = 2 % 2;
            i8 = R.color.IsEnabledMessageCompanion;
        } else {
            i8 = i4;
        }
        this(str, i, shortcutType, str3, navDirection2, i6, i7, i8);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.icon;
        ShortcutType shortcutType = this.type;
        String str2 = this.deeplink;
        NavDirection navDirection = this.navDirection;
        int i3 = this.background;
        int i4 = this.iconColor;
        int i5 = this.titleColor;
        StringBuilder sb = new StringBuilder("ShortcutItem(title=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", type=");
        sb.append(shortcutType);
        sb.append(", deeplink=");
        sb.append(str2);
        sb.append(", navDirection=");
        sb.append(navDirection);
        sb.append(", background=");
        sb.append(i3);
        sb.append(", iconColor=");
        sb.append(i4);
        sb.append(", titleColor=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 81 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.title.hashCode();
        int i2 = this.icon;
        int iHashCode3 = this.type.hashCode();
        String str = this.deeplink;
        int iHashCode4 = 0;
        if (str == null) {
            int i3 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
            int i5 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        NavDirection navDirection = this.navDirection;
        if (navDirection != null) {
            int i7 = IsEnabledMessageCompanion + 123;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            iHashCode4 = navDirection.hashCode();
        }
        return (((((((((((((iHashCode2 * 31) + i2) * 31) + iHashCode3) * 31) + iHashCode) * 31) + iHashCode4) * 31) + this.background) * 31) + this.iconColor) * 31) + this.titleColor;
    }

    public final ShortcutType getType() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        ShortcutType shortcutType = this.type;
        int i5 = i3 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return shortcutType;
    }

    public final int getTitleColor() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.titleColor;
        int i6 = i3 + 41;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final NavDirection getNavDirection() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 31;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        NavDirection navDirection = this.navDirection;
        int i4 = i2 + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return navDirection;
        }
        throw null;
    }

    public final int getIconColor() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 111;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.iconColor;
            int i5 = 96 / 0;
        } else {
            i = this.iconColor;
        }
        int i6 = i4 + 39;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 62 / 0;
        }
        return i;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 != 0) {
            int i5 = 53 / 0;
        }
        return i4;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.deeplink;
        int i4 = i2 + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final int getBackground() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.background;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem) != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        r2 = r2 + 113;
        br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r6 = (br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title) != false) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5.icon == r6.icon) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion + 69;
        br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.type, r6.type) == false) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.deeplink, r6.deeplink) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.navDirection, r6.navDirection) != false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (r5.background == r6.background) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0068, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion + 31;
        br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0071, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0076, code lost:
    
        if (r5.iconColor == r6.iconColor) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0078, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage + 25;
        br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        if (r5.titleColor == r6.titleColor) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0088, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion + 121;
        br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0091, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0013, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0016, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
    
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
            int r1 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion
            int r1 = r1 + 115
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r2
            int r1 = r1 % r0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L16
            r1 = 47
            int r1 = r1 / r4
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r3
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem
            if (r1 != 0) goto L25
            int r2 = r2 + 113
            int r6 = r2 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion = r6
            int r2 = r2 % r0
            return r4
        L25:
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem r6 = (br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem) r6
            java.lang.String r1 = r5.title
            java.lang.String r2 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L32
            return r4
        L32:
            int r1 = r5.icon
            int r2 = r6.icon
            if (r1 == r2) goto L42
            int r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion
            int r6 = r6 + 69
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L42:
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutType r1 = r5.type
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutType r2 = r6.type
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L93
            java.lang.String r1 = r5.deeplink
            java.lang.String r2 = r6.deeplink
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L57
            return r4
        L57:
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r1 = r5.navDirection
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r2 = r6.navDirection
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L62
            return r4
        L62:
            int r1 = r5.background
            int r2 = r6.background
            if (r1 == r2) goto L72
            int r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion
            int r6 = r6 + 31
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L72:
            int r1 = r5.iconColor
            int r2 = r6.iconColor
            if (r1 == r2) goto L82
            int r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage
            int r6 = r6 + 25
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r4
        L82:
            int r1 = r5.titleColor
            int r6 = r6.titleColor
            if (r1 == r6) goto L92
            int r6 = br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessageCompanion
            int r6 = r6 + 121
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.IsEnabledMessage = r1
            int r6 = r6 % r0
            return r4
        L92:
            return r3
        L93:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.home.domain.model.ShortcutItem.equals(java.lang.Object):boolean");
    }

    public final ShortcutItem copy(String title, int icon, ShortcutType type, String deeplink, NavDirection navDirection, int background, int iconColor, int titleColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(type, "");
        ShortcutItem shortcutItem = new ShortcutItem(title, icon, type, deeplink, navDirection, background, iconColor, titleColor);
        int i2 = IsEnabledMessage + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return shortcutItem;
    }

    public final int component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.titleColor;
        if (i3 != 0) {
            int i5 = 97 / 0;
        }
        return i4;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 71;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconColor;
        int i6 = i2 + 9;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 13;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.background;
        int i6 = i3 + 109;
        IsEnabledMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final NavDirection component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        NavDirection navDirection = this.navDirection;
        int i5 = i3 + 121;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return navDirection;
    }

    public final String component4() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 31;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.deeplink;
            int i4 = 94 / 0;
        } else {
            str = this.deeplink;
        }
        int i5 = i2 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final ShortcutType component3() {
        ShortcutType shortcutType;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 41;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            shortcutType = this.type;
            int i4 = 67 / 0;
        } else {
            shortcutType = this.type;
        }
        int i5 = i2 + 25;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return shortcutType;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 1;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ ShortcutItem copy$default(ShortcutItem shortcutItem, String str, int i, ShortcutType shortcutType, String str2, NavDirection navDirection, int i2, int i3, int i4, int i5, Object obj) {
        String str3;
        int i6;
        ShortcutType shortcutType2;
        int i7;
        int i8;
        int i9 = 2 % 2;
        if ((i5 & 1) != 0) {
            int i10 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
            str3 = shortcutItem.title;
        } else {
            str3 = str;
        }
        if ((i5 & 2) != 0) {
            int i12 = IsEnabledMessage + 33;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            i6 = shortcutItem.icon;
        } else {
            i6 = i;
        }
        if ((i5 & 4) != 0) {
            int i14 = IsEnabledMessageCompanion + 67;
            IsEnabledMessage = i14 % 128;
            int i15 = i14 % 2;
            shortcutType2 = shortcutItem.type;
        } else {
            shortcutType2 = shortcutType;
        }
        String str4 = (i5 & 8) != 0 ? shortcutItem.deeplink : str2;
        NavDirection navDirection2 = (i5 & 16) != 0 ? shortcutItem.navDirection : navDirection;
        int i16 = (i5 & 32) != 0 ? shortcutItem.background : i2;
        if ((i5 & 64) != 0) {
            int i17 = IsEnabledMessageCompanion + 11;
            IsEnabledMessage = i17 % 128;
            if (i17 % 2 != 0) {
                int i18 = 33 / 0;
                i7 = shortcutItem.iconColor;
            } else {
                i7 = shortcutItem.iconColor;
            }
        } else {
            i7 = i3;
        }
        if ((i5 & 128) != 0) {
            int i19 = IsEnabledMessageCompanion + 99;
            IsEnabledMessage = i19 % 128;
            if (i19 % 2 != 0) {
                int i20 = shortcutItem.titleColor;
                throw null;
            }
            i8 = shortcutItem.titleColor;
        } else {
            i8 = i4;
        }
        return shortcutItem.copy(str3, i6, shortcutType2, str4, navDirection2, i16, i7, i8);
    }
}
