package br.com.xpinc.stock.home.domain.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "", "", "description", "Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;", "button", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;)Lbr/com/xpinc/stock/home/domain/model/SimpleBanner;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDescription", "Lbr/com/xpinc/stock/home/domain/model/SimpleBannerButton;", "getButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SimpleBanner {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SimpleBannerButton button;
    private final String description;

    public SimpleBanner(String str, SimpleBannerButton simpleBannerButton) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(simpleBannerButton, "");
        this.description = str;
        this.button = simpleBannerButton;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.description;
        SimpleBannerButton simpleBannerButton = this.button;
        StringBuilder sb = new StringBuilder("SimpleBanner(description=");
        sb.append(str);
        sb.append(", button=");
        sb.append(simpleBannerButton);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (this.description.hashCode() - 8) - this.button.hashCode() : (this.description.hashCode() * 31) + this.button.hashCode();
        int i3 = ColorUtilsCompanion + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getDescription() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.description;
            int i4 = 93 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 67;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SimpleBannerButton getButton() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SimpleBannerButton simpleBannerButton = this.button;
        int i5 = i2 + 21;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return simpleBannerButton;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (other instanceof SimpleBanner) {
            SimpleBanner simpleBanner = (SimpleBanner) other;
            return Intrinsics.areEqual(this.description, simpleBanner.description) && Intrinsics.areEqual(this.button, simpleBanner.button);
        }
        int i4 = i2 + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final SimpleBanner copy(String description, SimpleBannerButton button) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(button, "");
        SimpleBanner simpleBanner = new SimpleBanner(description, button);
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return simpleBanner;
    }

    public final SimpleBannerButton component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SimpleBannerButton simpleBannerButton = this.button;
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
        return simpleBannerButton;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 19;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.description;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 25 / 0;
        }
        return str;
    }

    public static /* synthetic */ SimpleBanner copy$default(SimpleBanner simpleBanner, String str, SimpleBannerButton simpleBannerButton, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0 && (i & 1) != 0) {
            int i5 = i3 + 37;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str = simpleBanner.description;
        }
        if ((i & 2) != 0) {
            simpleBannerButton = simpleBanner.button;
            int i7 = i3 + 57;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        return simpleBanner.copy(str, simpleBannerButton);
    }
}
