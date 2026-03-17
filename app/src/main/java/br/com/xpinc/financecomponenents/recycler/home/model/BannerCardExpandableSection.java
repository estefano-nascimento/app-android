package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "title", "description", "buttonText", "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getDescription", "getButtonText", "I", "getImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BannerCardExpandableSection implements IHomeSection {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final String buttonText;
    private final String description;
    private final int image;
    private final String title;

    public BannerCardExpandableSection(String str, String str2, String str3, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.title = str;
        this.description = str2;
        this.buttonText = str3;
        this.image = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.description;
        String str3 = this.buttonText;
        int i2 = this.image;
        StringBuilder sb = new StringBuilder("BannerCardExpandableSection(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", buttonText=");
        sb.append(str3);
        sb.append(", image=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 119;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.buttonText.hashCode()) * 31) + this.image;
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 45;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 79;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final int getImage() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            i = this.image;
            int i5 = 4 / 0;
        } else {
            i = this.image;
        }
        int i6 = i3 + 63;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 92 / 0;
        }
        return i;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.description;
        int i4 = i3 + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        obj.hashCode();
        throw null;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.buttonText;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BannerCardExpandableSection)) {
            int i5 = i2 + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        BannerCardExpandableSection bannerCardExpandableSection = (BannerCardExpandableSection) other;
        if (!Intrinsics.areEqual(this.title, bannerCardExpandableSection.title)) {
            int i7 = FlutterError + 53;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, bannerCardExpandableSection.description)) {
            return false;
        }
        if (Intrinsics.areEqual(this.buttonText, bannerCardExpandableSection.buttonText)) {
            if (this.image == bannerCardExpandableSection.image) {
                return true;
            }
            int i9 = FlutterError + 43;
            ColorUtilsCompanion = i9 % 128;
            int i10 = i9 % 2;
            return false;
        }
        int i11 = ColorUtilsCompanion + 47;
        int i12 = i11 % 128;
        FlutterError = i12;
        boolean z = i11 % 2 != 0;
        int i13 = i12 + 35;
        ColorUtilsCompanion = i13 % 128;
        if (i13 % 2 == 0) {
            int i14 = 80 / 0;
        }
        return z;
    }

    public final BannerCardExpandableSection copy(String title, String description, String buttonText, int image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(buttonText, "");
        BannerCardExpandableSection bannerCardExpandableSection = new BannerCardExpandableSection(title, description, buttonText, image);
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return bannerCardExpandableSection;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.image;
        int i6 = i3 + 67;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 27;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonText;
        int i5 = i2 + 113;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 21 / 0;
        }
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i3 + 35;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return str;
    }

    public static /* synthetic */ BannerCardExpandableSection copy$default(BannerCardExpandableSection bannerCardExpandableSection, String str, String str2, String str3, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError;
        int i5 = i4 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        if ((i2 & 1) != 0) {
            str = bannerCardExpandableSection.title;
        }
        if ((i2 & 2) != 0) {
            int i7 = i4 + 63;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                String str4 = bannerCardExpandableSection.description;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            str2 = bannerCardExpandableSection.description;
        }
        if ((i2 & 4) != 0) {
            str3 = bannerCardExpandableSection.buttonText;
        }
        if ((i2 & 8) != 0) {
            i = bannerCardExpandableSection.image;
        }
        return bannerCardExpandableSection.copy(str, str2, str3, i);
    }
}
