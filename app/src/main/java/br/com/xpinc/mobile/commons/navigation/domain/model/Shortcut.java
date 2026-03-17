package br.com.xpinc.mobile.commons.navigation.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ.\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/navigation/domain/model/Shortcut;", "", "", "title", "deeplink", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/navigation/domain/model/Shortcut;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getDeeplink", "getImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class Shortcut {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String deeplink;
    private final String image;
    private final String title;

    public Shortcut(String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.deeplink = str2;
        this.image = str3;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.deeplink;
        String str3 = this.image;
        StringBuilder sb = new StringBuilder("Shortcut(title=");
        sb.append(str);
        sb.append(", deeplink=");
        sb.append(str2);
        sb.append(", image=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessage = i2 % 128;
        return i2 % 2 != 0 ? (((r0 * 38) >>> this.deeplink.hashCode()) - 43) >>> this.image.hashCode() : (((this.title.hashCode() * 31) + this.deeplink.hashCode()) * 31) + this.image.hashCode();
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 31;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getImage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.image;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDeeplink() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.deeplink;
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Shortcut)) {
            int i2 = ColorUtilsCompanion + 59;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        Shortcut shortcut = (Shortcut) other;
        if (!(!Intrinsics.areEqual(this.title, shortcut.title))) {
            return Intrinsics.areEqual(this.deeplink, shortcut.deeplink) && Intrinsics.areEqual(this.image, shortcut.image);
        }
        int i4 = IsEnabledMessage + 93;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final Shortcut copy(String title, String deeplink, String image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(deeplink, "");
        Intrinsics.checkNotNullParameter(image, "");
        Shortcut shortcut = new Shortcut(title, deeplink, image);
        int i2 = IsEnabledMessage + 91;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return shortcut;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.image;
        int i4 = i3 + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            str = this.deeplink;
            int i4 = 97 / 0;
        } else {
            str = this.deeplink;
        }
        int i5 = i3 + 55;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 3;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ Shortcut copy$default(Shortcut shortcut, String str, String str2, String str3, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = shortcut.title;
        }
        if ((i & 2) != 0) {
            str2 = shortcut.deeplink;
        }
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 43;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            String str4 = shortcut.image;
            int i6 = i3 + 73;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str3 = str4;
        }
        return shortcut.copy(str, str2, str3);
    }
}
