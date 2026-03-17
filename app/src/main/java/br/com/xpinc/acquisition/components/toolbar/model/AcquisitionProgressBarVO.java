package br.com.xpinc.acquisition.components.toolbar.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;", "", "", "stepsCount", "currentStep", "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lbr/com/xpinc/acquisition/components/toolbar/model/AcquisitionProgressBarVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getStepsCount", "getCurrentStep"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionProgressBarVO {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final int currentStep;
    private final int stepsCount;

    public AcquisitionProgressBarVO(int i, int i2) {
        this.stepsCount = i;
        this.currentStep = i2;
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.stepsCount;
        int i3 = this.currentStep;
        StringBuilder sb = new StringBuilder("AcquisitionProgressBarVO(stepsCount=");
        sb.append(i2);
        sb.append(", currentStep=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = IsEnabledMessage + 55;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 29 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = this.stepsCount;
        return i3 != 0 ? (i4 << 49) >> this.currentStep : (i4 * 31) + this.currentStep;
    }

    public final int getStepsCount() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 89;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.stepsCount;
        int i6 = i2 + 53;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int getCurrentStep() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.currentStep;
        int i6 = i3 + 27;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof AcquisitionProgressBarVO) {
            AcquisitionProgressBarVO acquisitionProgressBarVO = (AcquisitionProgressBarVO) other;
            if (this.stepsCount == acquisitionProgressBarVO.stepsCount) {
                return this.currentStep == acquisitionProgressBarVO.currentStep;
            }
            int i2 = IsEnabledMessage + 27;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 95;
        IsEnabledMessage = i4 % 128;
        boolean z = i4 % 2 == 0;
        int i5 = i3 + 39;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final AcquisitionProgressBarVO copy(int stepsCount, int currentStep) {
        int i = 2 % 2;
        AcquisitionProgressBarVO acquisitionProgressBarVO = new AcquisitionProgressBarVO(stepsCount, currentStep);
        int i2 = IsEnabledMessage + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 55 / 0;
        }
        return acquisitionProgressBarVO;
    }

    public final int component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.currentStep;
        int i6 = i3 + 83;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        int i5 = this.stepsCount;
        int i6 = i3 + 7;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public static /* synthetic */ AcquisitionProgressBarVO copy$default(AcquisitionProgressBarVO acquisitionProgressBarVO, int i, int i2, int i3, Object obj) {
        int i4 = 2 % 2;
        if ((i3 & 1) != 0) {
            i = acquisitionProgressBarVO.stepsCount;
            int i5 = IsEnabledMessage + 123;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        if ((i3 & 2) != 0) {
            int i7 = ColorUtilsCompanion + 79;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i2 = acquisitionProgressBarVO.currentStep;
        }
        return acquisitionProgressBarVO.copy(i, i2);
    }
}
