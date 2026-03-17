package br.com.xpinc.pdfviewer.presentation.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0018\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/pdfviewer/presentation/model/AdditionalResourcesVO;", "", "", "hasTopProgressBar", "", "buttonText", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "buttonNavigation", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;)V", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "()Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;)Lbr/com/xpinc/pdfviewer/presentation/model/AdditionalResourcesVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/Boolean;", "getHasTopProgressBar", "Ljava/lang/String;", "getButtonText", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "getButtonNavigation"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AdditionalResourcesVO {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final ButtonNavigation buttonNavigation;
    private final String buttonText;
    private final Boolean hasTopProgressBar;

    public AdditionalResourcesVO(Boolean bool, String str, ButtonNavigation buttonNavigation) {
        this.hasTopProgressBar = bool;
        this.buttonText = str;
        this.buttonNavigation = buttonNavigation;
    }

    public final String toString() {
        int i = 2 % 2;
        Boolean bool = this.hasTopProgressBar;
        String str = this.buttonText;
        ButtonNavigation buttonNavigation = this.buttonNavigation;
        StringBuilder sb = new StringBuilder("AdditionalResourcesVO(hasTopProgressBar=");
        sb.append(bool);
        sb.append(", buttonText=");
        sb.append(str);
        sb.append(", buttonNavigation=");
        sb.append(buttonNavigation);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        Boolean bool = this.hasTopProgressBar;
        int iHashCode3 = 0;
        if (bool == null) {
            int i2 = IsEnabledMessage + 95;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = bool.hashCode();
        }
        String str = this.buttonText;
        if (str == null) {
            int i4 = IsEnabledMessage + 83;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        ButtonNavigation buttonNavigation = this.buttonNavigation;
        if (buttonNavigation != null) {
            int i6 = IsEnabledMessage + 81;
            ColorUtils = i6 % 128;
            if (i6 % 2 != 0) {
                int iHashCode4 = buttonNavigation.hashCode();
                int i7 = 88 / 0;
                iHashCode3 = iHashCode4;
            } else {
                iHashCode3 = buttonNavigation.hashCode();
            }
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final Boolean getHasTopProgressBar() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 113;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Boolean bool = this.hasTopProgressBar;
        int i4 = i2 + 111;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    public final String getButtonText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.buttonText;
        int i4 = i2 + 1;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final ButtonNavigation getButtonNavigation() {
        ButtonNavigation buttonNavigation;
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            buttonNavigation = this.buttonNavigation;
            int i4 = 86 / 0;
        } else {
            buttonNavigation = this.buttonNavigation;
        }
        int i5 = i3 + 41;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return buttonNavigation;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof AdditionalResourcesVO)) {
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 33 / 0;
            }
            return false;
        }
        AdditionalResourcesVO additionalResourcesVO = (AdditionalResourcesVO) other;
        if (!(!Intrinsics.areEqual(this.hasTopProgressBar, additionalResourcesVO.hasTopProgressBar))) {
            return Intrinsics.areEqual(this.buttonText, additionalResourcesVO.buttonText) && Intrinsics.areEqual(this.buttonNavigation, additionalResourcesVO.buttonNavigation);
        }
        int i6 = IsEnabledMessage + 29;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
        return false;
    }

    public final AdditionalResourcesVO copy(Boolean hasTopProgressBar, String buttonText, ButtonNavigation buttonNavigation) {
        int i = 2 % 2;
        AdditionalResourcesVO additionalResourcesVO = new AdditionalResourcesVO(hasTopProgressBar, buttonText, buttonNavigation);
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return additionalResourcesVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final ButtonNavigation component3() {
        ButtonNavigation buttonNavigation;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 87;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            buttonNavigation = this.buttonNavigation;
            int i4 = 46 / 0;
        } else {
            buttonNavigation = this.buttonNavigation;
        }
        int i5 = i2 + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return buttonNavigation;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.buttonText;
        int i5 = i2 + 63;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Boolean component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasTopProgressBar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ AdditionalResourcesVO copy$default(AdditionalResourcesVO additionalResourcesVO, Boolean bool, String str, ButtonNavigation buttonNavigation, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 81;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        if (i3 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            bool = additionalResourcesVO.hasTopProgressBar;
        }
        if ((i & 2) != 0) {
            int i5 = i4 + 61;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                String str2 = additionalResourcesVO.buttonText;
                throw null;
            }
            str = additionalResourcesVO.buttonText;
        }
        if ((i & 4) != 0) {
            int i6 = i4 + 35;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            buttonNavigation = additionalResourcesVO.buttonNavigation;
        }
        return additionalResourcesVO.copy(bool, str, buttonNavigation);
    }
}
