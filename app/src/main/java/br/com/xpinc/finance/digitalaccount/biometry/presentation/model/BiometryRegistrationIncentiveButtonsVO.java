package br.com.xpinc.finance.digitalaccount.biometry.presentation.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;", "", "", "primaryActionButton", "secondaryActionButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveButtonsVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getPrimaryActionButton", "getSecondaryActionButton"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class BiometryRegistrationIncentiveButtonsVO {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final String primaryActionButton;
    private final String secondaryActionButton;

    public BiometryRegistrationIncentiveButtonsVO(String str, String str2) {
        this.primaryActionButton = str;
        this.secondaryActionButton = str2;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.primaryActionButton;
        String str2 = this.secondaryActionButton;
        StringBuilder sb = new StringBuilder("BiometryRegistrationIncentiveButtonsVO(primaryActionButton=");
        sb.append(str);
        sb.append(", secondaryActionButton=");
        sb.append(str2);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.primaryActionButton;
        int iHashCode2 = 0;
        if (str == null) {
            int i5 = i2 + 69;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.secondaryActionButton;
        if (str2 != null) {
            int i7 = ColorUtilsCompanion + 61;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                str2.hashCode();
                throw null;
            }
            iHashCode2 = str2.hashCode();
        }
        return (iHashCode * 31) + iHashCode2;
    }

    public final String getSecondaryActionButton() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 59;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.secondaryActionButton;
            int i4 = 2 / 0;
        } else {
            str = this.secondaryActionButton;
        }
        int i5 = i2 + 123;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getPrimaryActionButton() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 97;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.primaryActionButton;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001a, code lost:
    
        if ((r6 instanceof br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        r3 = r3 + 91;
        br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion = r3 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        if ((r3 % 2) != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0026, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
    
        r6 = (br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO) r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.primaryActionButton, r6.primaryActionButton) != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0033, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x003c, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r5.secondaryActionButton, r6.secondaryActionButton) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003e, code lost:
    
        r6 = br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion + 97;
        r1 = r6 % 128;
        br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.IsEnabledMessage = r1;
        r6 = r6 % 2;
        r1 = r1 + 81;
        br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion = r1 % 128;
        r1 = r1 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004e, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r5 == r6) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion
            r2 = 1
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.IsEnabledMessage = r3
            int r1 = r1 % r0
            r4 = 0
            if (r1 == 0) goto L15
            r1 = 22
            int r1 = r1 / r4
            if (r5 != r6) goto L18
            goto L17
        L15:
            if (r5 != r6) goto L18
        L17:
            return r2
        L18:
            boolean r1 = r6 instanceof br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO
            if (r1 != 0) goto L27
            int r3 = r3 + 91
            int r6 = r3 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion = r6
            int r3 = r3 % r0
            if (r3 != 0) goto L26
            return r2
        L26:
            return r4
        L27:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO r6 = (br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO) r6
            java.lang.String r1 = r5.primaryActionButton
            java.lang.String r3 = r6.primaryActionButton
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L34
            return r4
        L34:
            java.lang.String r1 = r5.secondaryActionButton
            java.lang.String r6 = r6.secondaryActionButton
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 != 0) goto L4f
            int r6 = br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion
            int r6 = r6 + 97
            int r1 = r6 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.IsEnabledMessage = r1
            int r6 = r6 % r0
            int r1 = r1 + 81
            int r6 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.ColorUtilsCompanion = r6
            int r1 = r1 % r0
            return r4
        L4f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveButtonsVO.equals(java.lang.Object):boolean");
    }

    public final BiometryRegistrationIncentiveButtonsVO copy(String primaryActionButton, String secondaryActionButton) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO = new BiometryRegistrationIncentiveButtonsVO(primaryActionButton, secondaryActionButton);
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveButtonsVO;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.secondaryActionButton;
        if (i3 == 0) {
            int i4 = 79 / 0;
        }
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 115;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.primaryActionButton;
        int i5 = i2 + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public static /* synthetic */ BiometryRegistrationIncentiveButtonsVO copy$default(BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVO, String str, String str2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            str = biometryRegistrationIncentiveButtonsVO.primaryActionButton;
            int i3 = ColorUtilsCompanion + 11;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
        if ((i & 2) != 0) {
            str2 = biometryRegistrationIncentiveButtonsVO.secondaryActionButton;
            int i5 = ColorUtilsCompanion + 105;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
        }
        BiometryRegistrationIncentiveButtonsVO biometryRegistrationIncentiveButtonsVOCopy = biometryRegistrationIncentiveButtonsVO.copy(str, str2);
        int i7 = ColorUtilsCompanion + 3;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return biometryRegistrationIncentiveButtonsVOCopy;
    }
}
