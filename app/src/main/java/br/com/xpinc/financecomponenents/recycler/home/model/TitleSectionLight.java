package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSectionLight;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "title", "", "style", "<init>", "(Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lbr/com/xpinc/financecomponenents/recycler/home/model/TitleSectionLight;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "I", "getStyle"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TitleSectionLight implements IHomeSection {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final int style;
    private final String title;

    public TitleSectionLight(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        this.title = str;
        this.style = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        int i2 = this.style;
        StringBuilder sb = new StringBuilder("TitleSectionLight(title=");
        sb.append(str);
        sb.append(", style=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtils + 35;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.title.hashCode() * 31) + this.style;
        int i4 = ColorUtils + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 55;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getStyle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        int i4 = this.style;
        int i5 = i3 + 63;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 111;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TitleSectionLight)) {
            return false;
        }
        TitleSectionLight titleSectionLight = (TitleSectionLight) other;
        if (!Intrinsics.areEqual(this.title, titleSectionLight.title)) {
            int i4 = ColorUtils + 97;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.style != titleSectionLight.style) {
            int i6 = IsEnabledMessageCompanion + 69;
            ColorUtils = i6 % 128;
            return i6 % 2 != 0;
        }
        int i7 = ColorUtils + 79;
        IsEnabledMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return true;
    }

    public final TitleSectionLight copy(String title, int style) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        TitleSectionLight titleSectionLight = new TitleSectionLight(title, style);
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return titleSectionLight;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.style;
        if (i3 == 0) {
            int i5 = 7 / 0;
        }
        return i4;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 113;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TitleSectionLight copy$default(TitleSectionLight titleSectionLight, String str, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                String str2 = titleSectionLight.title;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str = titleSectionLight.title;
        }
        if ((i2 & 2) != 0) {
            int i5 = IsEnabledMessageCompanion;
            int i6 = i5 + 81;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = titleSectionLight.style;
            int i9 = i5 + 51;
            ColorUtils = i9 % 128;
            int i10 = i9 % 2;
            i = i8;
        }
        TitleSectionLight titleSectionLightCopy = titleSectionLight.copy(str, i);
        int i11 = IsEnabledMessageCompanion + 119;
        ColorUtils = i11 % 128;
        int i12 = i11 % 2;
        return titleSectionLightCopy;
    }
}
