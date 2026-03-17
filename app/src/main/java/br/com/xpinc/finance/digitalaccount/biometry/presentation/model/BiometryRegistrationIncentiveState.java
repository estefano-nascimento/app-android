package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0014J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJv\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010\"\u001a\u00020\u00042\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b&\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010)\u001a\u0004\b+\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010\u0014R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b/\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b0\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00103\u001a\u0004\b4\u0010\u001e"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;", "", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "vo", "", "showLoadingButton", "showLoadingView", "showErrorView", "", "navigationTitle", "analyticsScreenTag", "termId", "", "illustrationRes", "showLinkText", "<init>", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "component1", "()Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "component2", "()Z", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "()Ljava/lang/Integer;", "component9", "()Ljava/lang/Boolean;", "copy", "(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveVO;", "getVo", "Z", "getShowLoadingButton", "getShowLoadingView", "getShowErrorView", "Ljava/lang/String;", "getNavigationTitle", "getAnalyticsScreenTag", "getTermId", "Ljava/lang/Integer;", "getIllustrationRes", "Ljava/lang/Boolean;", "getShowLinkText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BiometryRegistrationIncentiveState {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String analyticsScreenTag;
    private final Integer illustrationRes;
    private final String navigationTitle;
    private final boolean showErrorView;
    private final Boolean showLinkText;
    private final boolean showLoadingButton;
    private final boolean showLoadingView;
    private final String termId;
    private final BiometryRegistrationIncentiveVO vo;

    public BiometryRegistrationIncentiveState(BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO, boolean z, boolean z2, boolean z3, String str, String str2, String str3, Integer num, Boolean bool) {
        this.vo = biometryRegistrationIncentiveVO;
        this.showLoadingButton = z;
        this.showLoadingView = z2;
        this.showErrorView = z3;
        this.navigationTitle = str;
        this.analyticsScreenTag = str2;
        this.termId = str3;
        this.illustrationRes = num;
        this.showLinkText = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BiometryRegistrationIncentiveState(BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO, boolean z, boolean z2, boolean z3, String str, String str2, String str3, Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO2;
        String str4;
        String str5;
        if ((i & 1) != 0) {
            int i2 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            biometryRegistrationIncentiveVO2 = null;
        } else {
            biometryRegistrationIncentiveVO2 = biometryRegistrationIncentiveVO;
        }
        boolean z4 = false;
        boolean z5 = (i & 2) != 0 ? false : z;
        boolean z6 = (i & 4) != 0 ? false : z2;
        if ((i & 8) != 0) {
            int i4 = 2 % 2;
        } else {
            z4 = z3;
        }
        String str6 = (i & 16) != 0 ? null : str;
        if ((i & 32) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 33;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 15;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 64) != 0) {
            int i11 = IsEnabledMessageCompanion + 111;
            IsEnabledMessage = i11 % 128;
            int i12 = i11 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        this(biometryRegistrationIncentiveVO2, z5, z6, z4, str6, str4, str5, (i & 128) != 0 ? null : num, (i & 256) == 0 ? bool : null);
    }

    public final String toString() {
        int i = 2 % 2;
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
        boolean z = this.showLoadingButton;
        boolean z2 = this.showLoadingView;
        boolean z3 = this.showErrorView;
        String str = this.navigationTitle;
        String str2 = this.analyticsScreenTag;
        String str3 = this.termId;
        Integer num = this.illustrationRes;
        Boolean bool = this.showLinkText;
        StringBuilder sb = new StringBuilder("BiometryRegistrationIncentiveState(vo=");
        sb.append(biometryRegistrationIncentiveVO);
        sb.append(", showLoadingButton=");
        sb.append(z);
        sb.append(", showLoadingView=");
        sb.append(z2);
        sb.append(", showErrorView=");
        sb.append(z3);
        sb.append(", navigationTitle=");
        sb.append(str);
        sb.append(", analyticsScreenTag=");
        sb.append(str2);
        sb.append(", termId=");
        sb.append(str3);
        sb.append(", illustrationRes=");
        sb.append(num);
        sb.append(", showLinkText=");
        sb.append(bool);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
        int iHashCode3 = 0;
        if (biometryRegistrationIncentiveVO == null) {
            int i2 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = biometryRegistrationIncentiveVO.hashCode();
        }
        int iM = UByte$$ExternalSyntheticBackport0.m(this.showLoadingButton);
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.showLoadingView);
        int iM3 = UByte$$ExternalSyntheticBackport0.m(this.showErrorView);
        String str = this.navigationTitle;
        if (str == null) {
            int i4 = IsEnabledMessage + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str.hashCode();
        }
        String str2 = this.analyticsScreenTag;
        int iHashCode4 = str2 == null ? 0 : str2.hashCode();
        String str3 = this.termId;
        int iHashCode5 = str3 == null ? 0 : str3.hashCode();
        Integer num = this.illustrationRes;
        int iHashCode6 = num == null ? 0 : num.hashCode();
        Boolean bool = this.showLinkText;
        if (bool != null) {
            iHashCode3 = bool.hashCode();
            int i6 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return (((((((((((((((iHashCode * 31) + iM) * 31) + iM2) * 31) + iM3) * 31) + iHashCode2) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode3;
    }

    public final BiometryRegistrationIncentiveVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
        int i4 = i3 + 55;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return biometryRegistrationIncentiveVO;
    }

    public final String getTermId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.termId;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final boolean getShowLoadingView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.showLoadingView;
        int i5 = i3 + 33;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean getShowLoadingButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 91;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.showLoadingButton;
        int i4 = i2 + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final Boolean getShowLinkText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Boolean bool = this.showLinkText;
        int i5 = i2 + 49;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return bool;
    }

    public final boolean getShowErrorView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.showErrorView;
        }
        throw null;
    }

    public final String getNavigationTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.navigationTitle;
        int i5 = i3 + 99;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getIllustrationRes() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Integer num = this.illustrationRes;
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final String getAnalyticsScreenTag() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.analyticsScreenTag;
        if (i3 != 0) {
            int i4 = 73 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof BiometryRegistrationIncentiveState)) {
            return false;
        }
        BiometryRegistrationIncentiveState biometryRegistrationIncentiveState = (BiometryRegistrationIncentiveState) other;
        if (!Intrinsics.areEqual(this.vo, biometryRegistrationIncentiveState.vo)) {
            int i4 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (this.showLoadingButton != biometryRegistrationIncentiveState.showLoadingButton || this.showLoadingView != biometryRegistrationIncentiveState.showLoadingView) {
            return false;
        }
        if (this.showErrorView != biometryRegistrationIncentiveState.showErrorView) {
            int i5 = IsEnabledMessage + 105;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.navigationTitle, biometryRegistrationIncentiveState.navigationTitle)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.analyticsScreenTag, biometryRegistrationIncentiveState.analyticsScreenTag)) {
            int i7 = IsEnabledMessage + 61;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.termId, biometryRegistrationIncentiveState.termId)) {
            return Intrinsics.areEqual(this.illustrationRes, biometryRegistrationIncentiveState.illustrationRes) && Intrinsics.areEqual(this.showLinkText, biometryRegistrationIncentiveState.showLinkText);
        }
        int i9 = IsEnabledMessageCompanion + 5;
        IsEnabledMessage = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final BiometryRegistrationIncentiveState copy(BiometryRegistrationIncentiveVO vo, boolean showLoadingButton, boolean showLoadingView, boolean showErrorView, String navigationTitle, String analyticsScreenTag, String termId, Integer illustrationRes, Boolean showLinkText) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveState biometryRegistrationIncentiveState = new BiometryRegistrationIncentiveState(vo, showLoadingButton, showLoadingView, showErrorView, navigationTitle, analyticsScreenTag, termId, illustrationRes, showLinkText);
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryRegistrationIncentiveState;
        }
        throw null;
    }

    public final Boolean component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Boolean bool = this.showLinkText;
        int i4 = i3 + 105;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 48 / 0;
        }
        return bool;
    }

    public final Integer component8() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Integer num = this.illustrationRes;
        if (i3 == 0) {
            int i4 = 30 / 0;
        }
        return num;
    }

    public final String component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termId;
        int i5 = i2 + 119;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 105;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.analyticsScreenTag;
        int i5 = i2 + 105;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 67 / 0;
        }
        return str;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 69;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.navigationTitle;
        int i5 = i2 + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.showErrorView;
        int i4 = i3 + 65;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final boolean component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.showLoadingView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        boolean z = this.showLoadingButton;
        int i5 = i3 + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final BiometryRegistrationIncentiveVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO = this.vo;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return biometryRegistrationIncentiveVO;
    }

    public static /* synthetic */ BiometryRegistrationIncentiveState copy$default(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO, boolean z, boolean z2, boolean z3, String str, String str2, String str3, Integer num, Boolean bool, int i, Object obj) {
        Integer num2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 29;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i3 % 2;
        BiometryRegistrationIncentiveVO biometryRegistrationIncentiveVO2 = (i & 1) != 0 ? biometryRegistrationIncentiveState.vo : biometryRegistrationIncentiveVO;
        boolean z4 = (i & 2) != 0 ? biometryRegistrationIncentiveState.showLoadingButton : z;
        boolean z5 = (i & 4) != 0 ? biometryRegistrationIncentiveState.showLoadingView : z2;
        boolean z6 = (i & 8) != 0 ? biometryRegistrationIncentiveState.showErrorView : z3;
        String str4 = (i & 16) != 0 ? biometryRegistrationIncentiveState.navigationTitle : str;
        String str5 = (i & 32) != 0 ? biometryRegistrationIncentiveState.analyticsScreenTag : str2;
        String str6 = (i & 64) != 0 ? biometryRegistrationIncentiveState.termId : str3;
        if ((i & 128) != 0) {
            int i6 = i4 + 115;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            num2 = biometryRegistrationIncentiveState.illustrationRes;
        } else {
            num2 = num;
        }
        return biometryRegistrationIncentiveState.copy(biometryRegistrationIncentiveVO2, z4, z5, z6, str4, str5, str6, num2, (i & 256) != 0 ? biometryRegistrationIncentiveState.showLinkText : bool);
    }

    public BiometryRegistrationIncentiveState() {
        this(null, false, false, false, null, null, null, null, null, 511, null);
    }
}
