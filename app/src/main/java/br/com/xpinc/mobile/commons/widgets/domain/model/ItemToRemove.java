package br.com.xpinc.mobile.commons.widgets.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;", "", "", "id", "", "position", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getId", "I", "getPosition"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ItemToRemove {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final String id;
    private final int position;

    public ItemToRemove(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.id = str;
        this.position = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        int i2 = this.position;
        StringBuilder sb = new StringBuilder("ItemToRemove(id=");
        sb.append(str);
        sb.append(", position=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.id.hashCode() * 31) + this.position;
        int i4 = ColorUtilsCompanion + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final int getPosition() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 115;
        int i4 = i3 % 128;
        ColorUtilsCompanion = i4;
        if (i3 % 2 == 0) {
            i = this.position;
            int i5 = 25 / 0;
        } else {
            i = this.position;
        }
        int i6 = i4 + 83;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.id;
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItemToRemove)) {
            int i5 = i3 + 101;
            ColorUtils = i5 % 128;
            return !(i5 % 2 == 0);
        }
        ItemToRemove itemToRemove = (ItemToRemove) other;
        if (Intrinsics.areEqual(this.id, itemToRemove.id)) {
            return this.position == itemToRemove.position;
        }
        int i6 = ColorUtils + 97;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final ItemToRemove copy(String id, int position) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        ItemToRemove itemToRemove = new ItemToRemove(id, position);
        int i2 = ColorUtils + 111;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return itemToRemove;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 63;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.position;
        int i5 = i2 + 79;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.id;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ItemToRemove copy$default(ItemToRemove itemToRemove, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            int i7 = i4 + 115;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0) {
                String str2 = itemToRemove.id;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = itemToRemove.id;
        }
        if ((i2 & 2) != 0) {
            i = itemToRemove.position;
            int i8 = ColorUtils + 61;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
        }
        return itemToRemove.copy(str, i);
    }
}
