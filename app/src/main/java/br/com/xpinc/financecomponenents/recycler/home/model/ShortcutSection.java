package br.com.xpinc.financecomponenents.recycler.home.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/ShortcutSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/Shortcut;", "shortcuts", "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lbr/com/xpinc/financecomponenents/recycler/home/model/ShortcutSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Ljava/util/List;", "getShortcuts"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShortcutSection implements IHomeSection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final List<Shortcut> shortcuts;

    public ShortcutSection(List<Shortcut> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.shortcuts = list;
    }

    public final String toString() {
        int i = 2 % 2;
        List<Shortcut> list = this.shortcuts;
        StringBuilder sb = new StringBuilder("ShortcutSection(shortcuts=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List<Shortcut> list = this.shortcuts;
        if (i3 == 0) {
            return list.hashCode();
        }
        list.hashCode();
        throw null;
    }

    public final List<Shortcut> getShortcuts() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List<Shortcut> list = this.shortcuts;
        if (i3 == 0) {
            int i4 = 86 / 0;
        }
        return list;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 37;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof ShortcutSection)) {
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.shortcuts, ((ShortcutSection) other).shortcuts)) {
            return true;
        }
        int i6 = IsEnabledMessage + 77;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ShortcutSection copy(List<Shortcut> shortcuts) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(shortcuts, "");
        ShortcutSection shortcutSection = new ShortcutSection(shortcuts);
        int i2 = ColorUtils + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return shortcutSection;
    }

    public final List<Shortcut> component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 39;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.shortcuts;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ShortcutSection copy$default(ShortcutSection shortcutSection, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage;
        int i4 = i3 + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 101;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                List<Shortcut> list2 = shortcutSection.shortcuts;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            list = shortcutSection.shortcuts;
        }
        return shortcutSection.copy(list);
    }
}
