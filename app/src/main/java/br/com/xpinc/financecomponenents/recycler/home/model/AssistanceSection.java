package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "icon", "", "title", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;", "action", "<init>", "(ILjava/lang/String;Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;", "copy", "(ILjava/lang/String;Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;)Lbr/com/xpinc/financecomponenents/recycler/home/model/AssistanceSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getIcon", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Assistance;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssistanceSection implements IHomeSection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Assistance action;
    private final int icon;
    private final String title;

    public AssistanceSection(int i, String str, Assistance assistance) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(assistance, "");
        this.icon = i;
        this.title = str;
        this.action = assistance;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.icon;
        String str = this.title;
        Assistance assistance = this.action;
        StringBuilder sb = new StringBuilder("AssistanceSection(icon=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(assistance);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 9;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.icon * 31) + this.title.hashCode()) * 31) + this.action.hashCode();
        int i4 = ColorUtils + 85;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 111;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 17;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getIcon() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Assistance getAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.action;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 27;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 63 / 0;
            }
            return true;
        }
        if (!(other instanceof AssistanceSection)) {
            return false;
        }
        AssistanceSection assistanceSection = (AssistanceSection) other;
        if (this.icon != assistanceSection.icon) {
            int i4 = ColorUtils + 101;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, assistanceSection.title)) {
            return false;
        }
        if (this.action == assistanceSection.action) {
            return true;
        }
        int i6 = IsEnabledMessage + 51;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AssistanceSection copy(int icon, String title, Assistance action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        AssistanceSection assistanceSection = new AssistanceSection(icon, title, action);
        int i2 = ColorUtils + 75;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 54 / 0;
        }
        return assistanceSection;
    }

    public final Assistance component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        Assistance assistance = this.action;
        int i5 = i3 + 109;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return assistance;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 13;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.icon;
        }
        throw null;
    }

    public static /* synthetic */ AssistanceSection copy$default(AssistanceSection assistanceSection, int i, String str, Assistance assistance, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessage + 103;
        int i5 = i4 % 128;
        ColorUtils = i5;
        if (i4 % 2 == 0 && (i2 & 1) != 0) {
            int i6 = i5 + 97;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                int i7 = assistanceSection.icon;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            i = assistanceSection.icon;
        }
        if ((i2 & 2) != 0) {
            str = assistanceSection.title;
        }
        if ((i2 & 4) != 0) {
            assistance = assistanceSection.action;
            int i8 = i5 + 79;
            IsEnabledMessage = i8 % 128;
            if (i8 % 2 == 0) {
                int i9 = 4 % 2;
            }
        }
        return assistanceSection.copy(i, str, assistance);
    }
}
