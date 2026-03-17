package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0011J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0011J\u0010\u0010\u0018\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJd\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\u0019J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b*\u0010\u0011R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0019R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010-\u001a\u0004\b.\u0010\u001b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "", "", "heading", "description", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;", "buttonsVO", "navigationTitle", "analyticsScreenTag", "termId", "", "illustrationRes", "", "showLinkText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;", "component4", "component5", "component6", "component7", "()I", "component8", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Ljava/lang/String;", "getHeading", "getDescription", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;", "getButtonsVO", "getNavigationTitle", "getAnalyticsScreenTag", "getTermId", "I", "getIllustrationRes", "Z", "getShowLinkText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BiometryRegistrationIncentiveVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final String analyticsScreenTag;
    private final BiometryRegistrationIncentiveButtonsVO buttonsVO;
    private final String description;
    private final String heading;
    private final int illustrationRes;
    private final String navigationTitle;
    private final boolean showLinkText;
    private final String termId;

    public BiometryRegistrationIncentiveVO(String str, String str2, BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO, String str3, String str4, String str5, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(biometryRegistrationIncentiveButtonsVO, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        this.heading = str;
        this.description = str2;
        this.buttonsVO = biometryRegistrationIncentiveButtonsVO;
        this.navigationTitle = str3;
        this.analyticsScreenTag = str4;
        this.termId = str5;
        this.illustrationRes = i;
        this.showLinkText = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BiometryRegistrationIncentiveVO(String str, String str2, BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO, String str3, String str4, String str5, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str6;
        if ((i2 & 32) != 0) {
            int i3 = IsEnabledMessage + 87;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = 2 % 2;
            str6 = null;
        } else {
            str6 = str5;
        }
        this(str, str2, biometryRegistrationIncentiveButtonsVO, str3, str4, str6, i, z);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.heading;
        String str2 = this.description;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = this.buttonsVO;
        String str3 = this.navigationTitle;
        String str4 = this.analyticsScreenTag;
        String str5 = this.termId;
        int i2 = this.illustrationRes;
        boolean z = this.showLinkText;
        StringBuilder sb = new StringBuilder("BiometryRegistrationIncentiveVO(heading=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        sb.append(", buttonsVO=");
        sb.append(biometryRegistrationIncentiveButtonsVO);
        sb.append(", navigationTitle=");
        sb.append(str3);
        sb.append(", analyticsScreenTag=");
        sb.append(str4);
        sb.append(", termId=");
        sb.append(str5);
        sb.append(", illustrationRes=");
        sb.append(i2);
        sb.append(", showLinkText=");
        sb.append(z);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.heading.hashCode();
        String str = this.description;
        int iHashCode2 = 0;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int iHashCode4 = this.buttonsVO.hashCode();
        int iHashCode5 = this.navigationTitle.hashCode();
        int iHashCode6 = this.analyticsScreenTag.hashCode();
        String str2 = this.termId;
        if (str2 != null) {
            int i4 = ColorUtilsCompanion + 91;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = str2.hashCode();
        }
        return (((((((((((((iHashCode * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode2) * 31) + this.illustrationRes) * 31) + UByte$$ExternalSyntheticBackport0.m(this.showLinkText);
    }

    public final String getTermId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termId;
        int i5 = i2 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 70 / 0;
        }
        return str;
    }

    public final boolean getShowLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showLinkText;
        }
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 1;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int getIllustrationRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.illustrationRes;
        int i6 = i3 + 3;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final String getHeading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.heading;
        int i5 = i2 + 13;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getDescription() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.description;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BiometryRegistrationIncentiveButtonsVO getButtonsVO() {
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            biometryRegistrationIncentiveButtonsVO = this.buttonsVO;
            int i4 = 66 / 0;
        } else {
            biometryRegistrationIncentiveButtonsVO = this.buttonsVO;
        }
        int i5 = i2 + 105;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return biometryRegistrationIncentiveButtonsVO;
    }

    public final String getAnalyticsScreenTag() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.analyticsScreenTag;
            int i4 = 84 / 0;
        } else {
            str = this.analyticsScreenTag;
        }
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BiometryRegistrationIncentiveVO)) {
            int i2 = IsEnabledMessage + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = (BiometryRegistrationIncentiveVO) other;
        if (!Intrinsics.areEqual(this.heading, biometryRegistrationIncentiveVO.heading)) {
            int i4 = IsEnabledMessage + 1;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.description, biometryRegistrationIncentiveVO.description)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.buttonsVO, biometryRegistrationIncentiveVO.buttonsVO)) {
            int i6 = ColorUtilsCompanion + 47;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.navigationTitle, biometryRegistrationIncentiveVO.navigationTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.analyticsScreenTag, biometryRegistrationIncentiveVO.analyticsScreenTag)) {
            int i8 = IsEnabledMessage + 33;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return false;
            }
            throw null;
        }
        if (!Intrinsics.areEqual(this.termId, biometryRegistrationIncentiveVO.termId) || this.illustrationRes != biometryRegistrationIncentiveVO.illustrationRes) {
            return false;
        }
        if (this.showLinkText == biometryRegistrationIncentiveVO.showLinkText) {
            return true;
        }
        int i9 = IsEnabledMessage + 121;
        ColorUtilsCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final BiometryRegistrationIncentiveVO copy(String heading, String description, BiometryRegistrationIncentiveButtonsVO buttonsVO, String navigationTitle, String analyticsScreenTag, String termId, int illustrationRes, boolean showLinkText) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(heading, "");
        Intrinsics.checkNotNullParameter(buttonsVO, "");
        Intrinsics.checkNotNullParameter(navigationTitle, "");
        Intrinsics.checkNotNullParameter(analyticsScreenTag, "");
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = new BiometryRegistrationIncentiveVO(heading, description, buttonsVO, navigationTitle, analyticsScreenTag, termId, illustrationRes, showLinkText);
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveVO;
    }

    public final boolean component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 57;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showLinkText;
        int i5 = i3 + 59;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.illustrationRes;
        }
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 61;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termId;
        int i5 = i2 + 57;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.analyticsScreenTag;
        }
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.navigationTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final BiometryRegistrationIncentiveButtonsVO component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = this.buttonsVO;
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return biometryRegistrationIncentiveButtonsVO;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            str = this.description;
            int i4 = 96 / 0;
        } else {
            str = this.description;
        }
        int i5 = i3 + 61;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 77 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.heading;
        int i4 = i3 + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return str;
    }

    public static /* synthetic */ BiometryRegistrationIncentiveVO copy$default(BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO, String str, String str2, BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO, String str3, String str4, String str5, int i, boolean z, int i2, Object obj) {
        String str6;
        String str7;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO2;
        int i3;
        boolean z2;
        int i4 = 2 % 2;
        if ((i2 & 1) != 0) {
            int i5 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            str6 = biometryRegistrationIncentiveVO.heading;
        } else {
            str6 = str;
        }
        if ((i2 & 2) != 0) {
            int i7 = IsEnabledMessage + 21;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                String str8 = biometryRegistrationIncentiveVO.description;
                throw null;
            }
            str7 = biometryRegistrationIncentiveVO.description;
        } else {
            str7 = str2;
        }
        if ((i2 & 4) != 0) {
            int i8 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i8 % 128;
            int i9 = i8 % 2;
            biometryRegistrationIncentiveButtonsVO2 = biometryRegistrationIncentiveVO.buttonsVO;
        } else {
            biometryRegistrationIncentiveButtonsVO2 = biometryRegistrationIncentiveButtonsVO;
        }
        String str9 = (i2 & 8) != 0 ? biometryRegistrationIncentiveVO.navigationTitle : str3;
        String str10 = (i2 & 16) != 0 ? biometryRegistrationIncentiveVO.analyticsScreenTag : str4;
        String str11 = (i2 & 32) != 0 ? biometryRegistrationIncentiveVO.termId : str5;
        if ((i2 & 64) != 0) {
            i3 = biometryRegistrationIncentiveVO.illustrationRes;
            int i10 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i10 % 128;
            int i11 = i10 % 2;
        } else {
            i3 = i;
        }
        if ((i2 & 128) != 0) {
            int i12 = IsEnabledMessage + 25;
            ColorUtilsCompanion = i12 % 128;
            if (i12 % 2 != 0) {
                z2 = biometryRegistrationIncentiveVO.showLinkText;
                int i13 = 33 / 0;
            } else {
                z2 = biometryRegistrationIncentiveVO.showLinkText;
            }
        } else {
            z2 = z;
        }
        return biometryRegistrationIncentiveVO.copy(str6, str7, biometryRegistrationIncentiveButtonsVO2, str9, str10, str11, i3, z2);
    }
}
