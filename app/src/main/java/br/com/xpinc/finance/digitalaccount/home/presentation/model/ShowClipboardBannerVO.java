package br.com.xpinc.finance.digitalaccount.home.presentation.model;

import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000eJ\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001e\u001a\u0004\b!\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b\"\u0010\u000e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "clipboardData", "", "bannerIcon", "bannerTitleText", "bannerText", "bannerButtonLabel", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;IIII)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "component2", "()I", "component3", "component4", "component5", "copy", "(Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;IIII)Lbr/com/xpinc/finance/digitalaccount/home/presentation/model/ShowClipboardBannerVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "getClipboardData", "I", "getBannerIcon", "getBannerTitleText", "getBannerText", "getBannerButtonLabel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShowClipboardBannerVO {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final int bannerButtonLabel;
    private final int bannerIcon;
    private final int bannerText;
    private final int bannerTitleText;
    private final ClipboardData clipboardData;

    public ShowClipboardBannerVO(ClipboardData clipboardData, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(clipboardData, "");
        this.clipboardData = clipboardData;
        this.bannerIcon = i;
        this.bannerTitleText = i2;
        this.bannerText = i3;
        this.bannerButtonLabel = i4;
    }

    public final String toString() {
        int i = 2 % 2;
        ClipboardData clipboardData = this.clipboardData;
        int i2 = this.bannerIcon;
        int i3 = this.bannerTitleText;
        int i4 = this.bannerText;
        int i5 = this.bannerButtonLabel;
        StringBuilder sb = new StringBuilder("ShowClipboardBannerVO(clipboardData=");
        sb.append(clipboardData);
        sb.append(", bannerIcon=");
        sb.append(i2);
        sb.append(", bannerTitleText=");
        sb.append(i3);
        sb.append(", bannerText=");
        sb.append(i4);
        sb.append(", bannerButtonLabel=");
        sb.append(i5);
        sb.append(")");
        String string = sb.toString();
        int i6 = ColorUtils + 1;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (((((((this.clipboardData.hashCode() << 115) % this.bannerIcon) / 61) * this.bannerTitleText) % 72) - this.bannerText) + 80) / this.bannerButtonLabel : (((((((this.clipboardData.hashCode() * 31) + this.bannerIcon) * 31) + this.bannerTitleText) * 31) + this.bannerText) * 31) + this.bannerButtonLabel;
        int i3 = ColorUtilsCompanion + 15;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final ClipboardData getClipboardData() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        ClipboardData clipboardData = this.clipboardData;
        int i4 = i2 + 119;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return clipboardData;
    }

    public final int getBannerTitleText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 51;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bannerTitleText;
        int i6 = i2 + 29;
        ColorUtils = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final int getBannerText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.bannerText;
        int i6 = i3 + 45;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getBannerIcon() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 33;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.bannerIcon;
        int i6 = i2 + 83;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int getBannerButtonLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = this.bannerButtonLabel;
        int i5 = i3 + 9;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowClipboardBannerVO)) {
            return false;
        }
        ShowClipboardBannerVO showClipboardBannerVO = (ShowClipboardBannerVO) other;
        if (!Intrinsics.areEqual(this.clipboardData, showClipboardBannerVO.clipboardData)) {
            int i4 = ColorUtilsCompanion + 75;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (this.bannerIcon != showClipboardBannerVO.bannerIcon) {
            int i6 = ColorUtils + 99;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (this.bannerTitleText != showClipboardBannerVO.bannerTitleText) {
            int i8 = ColorUtilsCompanion + 3;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            return false;
        }
        if (this.bannerText != showClipboardBannerVO.bannerText) {
            return false;
        }
        if (this.bannerButtonLabel == showClipboardBannerVO.bannerButtonLabel) {
            return true;
        }
        int i10 = ColorUtils + 47;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return false;
    }

    public final ShowClipboardBannerVO copy(ClipboardData clipboardData, int bannerIcon, int bannerTitleText, int bannerText, int bannerButtonLabel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(clipboardData, "");
        ShowClipboardBannerVO showClipboardBannerVO = new ShowClipboardBannerVO(clipboardData, bannerIcon, bannerTitleText, bannerText, bannerButtonLabel);
        int i2 = ColorUtils + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return showClipboardBannerVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.bannerButtonLabel;
        int i6 = i3 + 65;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public final int component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.bannerText;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.bannerTitleText;
        int i6 = i3 + 75;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 85 / 0;
        }
        return i5;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.bannerIcon;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final ClipboardData component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 125;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        ClipboardData clipboardData = this.clipboardData;
        int i5 = i3 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return clipboardData;
    }

    public static /* synthetic */ ShowClipboardBannerVO copy$default(ShowClipboardBannerVO showClipboardBannerVO, ClipboardData clipboardData, int i, int i2, int i3, int i4, int i5, Object obj) {
        int i6 = 2 % 2;
        if ((i5 & 1) != 0) {
            clipboardData = showClipboardBannerVO.clipboardData;
        }
        ClipboardData clipboardData2 = clipboardData;
        if ((i5 & 2) != 0) {
            i = showClipboardBannerVO.bannerIcon;
        }
        int i7 = i;
        if ((i5 & 4) != 0) {
            i2 = showClipboardBannerVO.bannerTitleText;
            int i8 = ColorUtilsCompanion + 17;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        int i10 = i2;
        if ((i5 & 8) != 0) {
            i3 = showClipboardBannerVO.bannerText;
        }
        int i11 = i3;
        if ((i5 & 16) != 0) {
            int i12 = ColorUtils + 123;
            ColorUtilsCompanion = i12 % 128;
            int i13 = i12 % 2;
            i4 = showClipboardBannerVO.bannerButtonLabel;
        }
        return showClipboardBannerVO.copy(clipboardData2, i7, i10, i11, i4);
    }
}
