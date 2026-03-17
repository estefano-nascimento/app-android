package br.com.xpinc.widgets.tabbar.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "", "", "closeButtonTitle", "title", "description", "mainButtonTitle", "action", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/widgets/tabbar/data/model/ModalPendency;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getCloseButtonTitle", "getTitle", "getDescription", "getMainButtonTitle", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ModalPendency {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final String action;
    private final String closeButtonTitle;
    private final String description;
    private final String mainButtonTitle;
    private final String title;

    public ModalPendency(String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.closeButtonTitle = str;
        this.title = str2;
        this.description = str3;
        this.mainButtonTitle = str4;
        this.action = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.closeButtonTitle;
        String str2 = this.title;
        String str3 = this.description;
        String str4 = this.mainButtonTitle;
        String str5 = this.action;
        StringBuilder sb = new StringBuilder("ModalPendency(closeButtonTitle=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        sb.append(", mainButtonTitle=");
        sb.append(str4);
        sb.append(", action=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.closeButtonTitle.hashCode() * 31) + this.title.hashCode()) * 31) + this.description.hashCode()) * 31) + this.mainButtonTitle.hashCode()) * 31) + this.action.hashCode();
        int i4 = IsEnabledMessage + 83;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 0;
        }
        return iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 45 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getMainButtonTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainButtonTitle;
        int i5 = i2 + 3;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getCloseButtonTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.closeButtonTitle;
        if (i3 == 0) {
            int i4 = 37 / 0;
        }
        return str;
    }

    public final String getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 35;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.action;
        int i5 = i2 + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModalPendency)) {
            int i2 = ColorUtils + 79;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ModalPendency modalPendency = (ModalPendency) other;
        if (!Intrinsics.areEqual(this.closeButtonTitle, modalPendency.closeButtonTitle)) {
            int i4 = IsEnabledMessage + 45;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, modalPendency.title)) {
            int i6 = ColorUtils + 67;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, modalPendency.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.mainButtonTitle, modalPendency.mainButtonTitle)) {
            return Intrinsics.areEqual(this.action, modalPendency.action);
        }
        int i8 = IsEnabledMessage + 27;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final ModalPendency copy(String closeButtonTitle, String title, String description, String mainButtonTitle, String action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(closeButtonTitle, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(mainButtonTitle, "");
        Intrinsics.checkNotNullParameter(action, "");
        ModalPendency modalPendency = new ModalPendency(closeButtonTitle, title, description, mainButtonTitle, action);
        int i2 = ColorUtils + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return modalPendency;
        }
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.action;
        int i5 = i3 + 17;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.mainButtonTitle;
        int i5 = i2 + 11;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 26 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 80 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.closeButtonTitle;
        int i5 = i2 + 37;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ ModalPendency copy$default(ModalPendency modalPendency, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 37;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 && (i & 1) != 0) {
            int i5 = i4 + 83;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                str = modalPendency.closeButtonTitle;
                int i6 = 63 / 0;
            } else {
                str = modalPendency.closeButtonTitle;
            }
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = modalPendency.title;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i7 = i4 + 81;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            str3 = modalPendency.description;
            if (i8 != 0) {
                int i9 = 93 / 0;
            }
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = modalPendency.mainButtonTitle;
            int i10 = ColorUtils + 23;
            IsEnabledMessage = i10 % 128;
            int i11 = i10 % 2;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = modalPendency.action;
        }
        ModalPendency modalPendencyCopy = modalPendency.copy(str6, str7, str8, str9, str5);
        int i12 = ColorUtils + 79;
        IsEnabledMessage = i12 % 128;
        int i13 = i12 % 2;
        return modalPendencyCopy;
    }
}
