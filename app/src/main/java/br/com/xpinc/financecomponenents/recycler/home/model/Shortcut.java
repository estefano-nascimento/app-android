package br.com.xpinc.financecomponenents.recycler.home.model;

import br.com.xpinc.financecomponenents.patterns.IShortcutAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000bJ\u0010\u0010\u0017\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0017\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "", "", "icon", "", "title", "Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;", "action", "<init>", "(ILjava/lang/String;Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;)V", "component1", "()I", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;", "copy", "(ILjava/lang/String;Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;)Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getIcon", "Ljava/lang/String;", "getTitle", "Lbr/com/xpinc/financecomponenents/patterns/IShortcutAction;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Shortcut {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final IShortcutAction action;
    private final int icon;
    private final String title;

    public Shortcut(int i, String str, IShortcutAction iShortcutAction) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(iShortcutAction, "");
        this.icon = i;
        this.title = str;
        this.action = iShortcutAction;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.icon;
        String str = this.title;
        IShortcutAction iShortcutAction = this.action;
        StringBuilder sb = new StringBuilder("Shortcut(icon=");
        sb.append(i2);
        sb.append(", title=");
        sb.append(str);
        sb.append(", action=");
        sb.append(iShortcutAction);
        sb.append(")");
        String string = sb.toString();
        int i3 = FlutterError + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((this.icon >> 53) - this.title.hashCode()) % 79) / this.action.hashCode() : (((this.icon * 31) + this.title.hashCode()) * 31) + this.action.hashCode();
        int i3 = IsEnabledMessageCompanion + 109;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final int getIcon() {
        int i;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 91;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 != 0) {
            i = this.icon;
            int i5 = 13 / 0;
        } else {
            i = this.icon;
        }
        int i6 = i4 + 91;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 49 / 0;
        }
        return i;
    }

    public final IShortcutAction getAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        IShortcutAction iShortcutAction = this.action;
        int i5 = i3 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return iShortcutAction;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 57;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return true;
            }
            throw null;
        }
        if (!(other instanceof Shortcut)) {
            int i3 = FlutterError + 111;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        Shortcut shortcut = (Shortcut) other;
        if (this.icon != shortcut.icon) {
            int i5 = FlutterError + 93;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, shortcut.title)) {
            int i7 = IsEnabledMessageCompanion + 45;
            FlutterError = i7 % 128;
            return i7 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.action, shortcut.action)) {
            int i8 = FlutterError + 45;
            IsEnabledMessageCompanion = i8 % 128;
            return i8 % 2 == 0;
        }
        int i9 = FlutterError + 105;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return true;
    }

    public final Shortcut copy(int icon, String title, IShortcutAction action) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(action, "");
        Shortcut shortcut = new Shortcut(icon, title, action);
        int i2 = FlutterError + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 61 / 0;
        }
        return shortcut;
    }

    public final IShortcutAction component3() {
        IShortcutAction iShortcutAction;
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            iShortcutAction = this.action;
            int i4 = 79 / 0;
        } else {
            iShortcutAction = this.action;
        }
        int i5 = i3 + 87;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return iShortcutAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 17;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 38 / 0;
        }
        return str;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.icon;
        if (i3 == 0) {
            int i5 = 85 / 0;
        }
        return i4;
    }

    public static /* synthetic */ Shortcut copy$default(Shortcut shortcut, int i, String str, IShortcutAction iShortcutAction, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 75;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            i = shortcut.icon;
            if (i8 == 0) {
                int i9 = 29 / 0;
            }
        }
        if ((i2 & 2) != 0) {
            str = shortcut.title;
        }
        if ((i2 & 4) != 0) {
            iShortcutAction = shortcut.action;
        }
        return shortcut.copy(i, str, iShortcutAction);
    }
}
