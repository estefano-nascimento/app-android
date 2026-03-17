package br.com.xpinc.financecomponenents.recycler.home.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\r"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSection;", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "", "title", "buttonText", "", "image", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()I", "copy", "(Ljava/lang/String;Ljava/lang/String;I)Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardSection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getTitle", "getButtonText", "I", "getImage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BannerCardSection implements IHomeSection {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String buttonText;
    private final int image;
    private final String title;

    public BannerCardSection(String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.title = str;
        this.buttonText = str2;
        this.image = i;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.title;
        String str2 = this.buttonText;
        int i2 = this.image;
        StringBuilder sb = new StringBuilder("BannerCardSection(title=");
        sb.append(str);
        sb.append(", buttonText=");
        sb.append(str2);
        sb.append(", image=");
        sb.append(i2);
        sb.append(")");
        String string = sb.toString();
        int i3 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((this.title.hashCode() / 69) % this.buttonText.hashCode()) % 112) / this.image : (((this.title.hashCode() * 31) + this.buttonText.hashCode()) * 31) + this.image;
        int i3 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.title;
        int i4 = i2 + 93;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return str;
    }

    public final int getImage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.image;
        int i6 = i2 + 17;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 18 / 0;
        }
        return i5;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.buttonText;
        int i4 = i3 + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this != other) {
            if (!(other instanceof BannerCardSection)) {
                return false;
            }
            BannerCardSection bannerCardSection = (BannerCardSection) other;
            return Intrinsics.areEqual(this.title, bannerCardSection.title) && Intrinsics.areEqual(this.buttonText, bannerCardSection.buttonText) && this.image == bannerCardSection.image;
        }
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 21;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final BannerCardSection copy(String title, String buttonText, int image) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(buttonText, "");
        BannerCardSection bannerCardSection = new BannerCardSection(title, buttonText, image);
        int i2 = IsEnabledMessageCompanion + 99;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return bannerCardSection;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.image;
        }
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.buttonText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 27;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ BannerCardSection copy$default(BannerCardSection bannerCardSection, String str, String str2, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion;
        int i5 = i4 + 51;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0 && (i2 & 1) != 0) {
            str = bannerCardSection.title;
        }
        if ((i2 & 2) != 0) {
            int i6 = i4 + 91;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            str2 = bannerCardSection.buttonText;
        }
        if ((i2 & 4) != 0) {
            i = bannerCardSection.image;
            int i8 = i4 + 29;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
        }
        BannerCardSection bannerCardSectionCopy = bannerCardSection.copy(str, str2, i);
        int i10 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i10 % 128;
        int i11 = i10 % 2;
        return bannerCardSectionCopy;
    }
}
