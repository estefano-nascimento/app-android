package br.com.xpinc.financeui.bankcontacts.contacts.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JB\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0012J\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u0010R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0012R\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b#\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "", "", "title", "description", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "navigation", "", "icon", "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;II)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "component4", "()I", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;II)Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "getNavigation", "I", "getIcon", "getIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TransferOptionsVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String description;
    private final int icon;
    private final int iconColor;
    private final LobbyNavigation navigation;
    private final String title;

    public TransferOptionsVO(String str, String str2, LobbyNavigation lobbyNavigation, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(lobbyNavigation, "");
        this.title = str;
        this.description = str2;
        this.navigation = lobbyNavigation;
        this.icon = i;
        this.iconColor = i2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        LobbyNavigation lobbyNavigation = this.navigation;
        int i2 = this.icon;
        int i3 = this.iconColor;
        StringBuilder sb = new StringBuilder("TransferOptionsVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", navigation=");
        sb.append(lobbyNavigation);
        sb.append(", icon=");
        sb.append(i2);
        sb.append(", iconColor=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = ColorUtils + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.title.hashCode();
        return i3 != 0 ? (((((((iHashCode - 63) * this.description.hashCode()) << 86) + this.navigation.hashCode()) << 26) * this.icon) >>> 10) / this.iconColor : (((((((iHashCode * 31) + this.description.hashCode()) * 31) + this.navigation.hashCode()) * 31) + this.icon) * 31) + this.iconColor;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 95;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final LobbyNavigation getNavigation() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.navigation;
        }
        throw null;
    }

    public final int getIconColor() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        int i4 = this.iconColor;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 33 / 0;
        }
        return i4;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 != 0) {
            int i5 = 51 / 0;
        }
        return i4;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001b, code lost:
    
        if ((r6 instanceof br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO) != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r6 = (br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(r5.title, r6.title)) == true) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0033, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.description, r6.description) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
    
        r6 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtils + 67;
        br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtilsCompanion = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.navigation, r6.navigation) == false) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r5.icon == r6.icon) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0054, code lost:
    
        if (r5.iconColor == r6.iconColor) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0056, code lost:
    
        r6 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtilsCompanion + 39;
        br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtils = r6 % 128;
        r6 = r6 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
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
            int r1 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtils
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L16
            r1 = 47
            int r1 = r1 / r3
            if (r5 != r6) goto L19
            goto L18
        L16:
            if (r5 != r6) goto L19
        L18:
            return r2
        L19:
            boolean r1 = r6 instanceof br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO
            if (r1 != 0) goto L1e
            return r3
        L1e:
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO r6 = (br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO) r6
            java.lang.String r1 = r5.title
            java.lang.String r4 = r6.title
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            r1 = r1 ^ r2
            if (r1 == r2) goto L61
            java.lang.String r1 = r5.description
            java.lang.String r4 = r6.description
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 != 0) goto L3f
            int r6 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtils
            int r6 = r6 + 67
            int r1 = r6 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtilsCompanion = r1
            int r6 = r6 % r0
            return r3
        L3f:
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation r1 = r5.navigation
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation r4 = r6.navigation
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r1 == 0) goto L61
            int r1 = r5.icon
            int r4 = r6.icon
            if (r1 == r4) goto L50
            return r3
        L50:
            int r1 = r5.iconColor
            int r6 = r6.iconColor
            if (r1 == r6) goto L60
            int r6 = br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtilsCompanion
            int r6 = r6 + 39
            int r1 = r6 % 128
            br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.ColorUtils = r1
            int r6 = r6 % r0
            return r3
        L60:
            return r2
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO.equals(java.lang.Object):boolean");
    }

    public final TransferOptionsVO copy(String title, String description, LobbyNavigation navigation, int icon, int iconColor) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(navigation, "");
        TransferOptionsVO transferOptionsVO = new TransferOptionsVO(title, description, navigation, icon, iconColor);
        int i2 = ColorUtilsCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return transferOptionsVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 69;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.iconColor;
        int i6 = i2 + 97;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 == 0) {
            int i5 = 70 / 0;
        }
        return i4;
    }

    public final LobbyNavigation component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.navigation;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.description;
            int i4 = 13 / 0;
        } else {
            str = this.description;
        }
        int i5 = i2 + 95;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 93;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.title;
            int i4 = 47 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 46 / 0;
        }
        return str;
    }

    public static /* synthetic */ TransferOptionsVO copy$default(TransferOptionsVO transferOptionsVO, String str, String str2, LobbyNavigation lobbyNavigation, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        int i5 = ColorUtilsCompanion;
        int i6 = i5 + 95;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0 && (i3 & 1) != 0) {
            str = transferOptionsVO.title;
        }
        String str3 = str;
        if ((i3 & 2) != 0) {
            str2 = transferOptionsVO.description;
        }
        String str4 = str2;
        if ((i3 & 4) != 0) {
            int i7 = i5 + 53;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            lobbyNavigation = transferOptionsVO.navigation;
            if (i8 == 0) {
                int i9 = 49 / 0;
            }
        }
        LobbyNavigation lobbyNavigation2 = lobbyNavigation;
        if ((i3 & 8) != 0) {
            int i10 = ColorUtils;
            int i11 = i10 + 79;
            ColorUtilsCompanion = i11 % 128;
            int i12 = i11 % 2;
            i = transferOptionsVO.icon;
            int i13 = i10 + 47;
            ColorUtilsCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 4 / 4;
            }
        }
        int i15 = i;
        if ((i3 & 16) != 0) {
            i2 = transferOptionsVO.iconColor;
        }
        return transferOptionsVO.copy(str3, str4, lobbyNavigation2, i15, i2);
    }
}
