package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import br.com.xpinc.finance.navigations.model.activation.DigitalAccountActivationFeedbackVO;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0003\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "", "", "isSuccess", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "feedbackVO", "<init>", "(ZLbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;)V", "component1", "()Z", "component2", "()Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "copy", "(ZLbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountActivationResultVO;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Z", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "getFeedbackVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DigitalAccountActivationResultVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final DigitalAccountActivationFeedbackVO feedbackVO;
    private final boolean isSuccess;

    public DigitalAccountActivationResultVO(boolean z, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO) {
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackVO, "");
        this.isSuccess = z;
        this.feedbackVO = digitalAccountActivationFeedbackVO;
    }

    public final String toString() {
        int i = 2 % 2;
        boolean z = this.isSuccess;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = this.feedbackVO;
        StringBuilder sb = new StringBuilder("DigitalAccountActivationResultVO(isSuccess=");
        sb.append(z);
        sb.append(", feedbackVO=");
        sb.append(digitalAccountActivationFeedbackVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 31;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 34 / 0;
        }
        return string;
    }

    public final boolean isSuccess() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 19;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.isSuccess;
        int i4 = i2 + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iM = UByte$$ExternalSyntheticBackport0.m(this.isSuccess);
        return (i3 == 0 ? iM >>> 88 : iM * 31) + this.feedbackVO.hashCode();
    }

    public final DigitalAccountActivationFeedbackVO getFeedbackVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.feedbackVO;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 79;
            IsEnabledMessageCompanion = i2 % 128;
            return i2 % 2 == 0;
        }
        if (other instanceof DigitalAccountActivationResultVO) {
            DigitalAccountActivationResultVO digitalAccountActivationResultVO = (DigitalAccountActivationResultVO) other;
            return this.isSuccess == digitalAccountActivationResultVO.isSuccess && Intrinsics.areEqual(this.feedbackVO, digitalAccountActivationResultVO.feedbackVO);
        }
        int i3 = IsEnabledMessageCompanion + 73;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    public final DigitalAccountActivationResultVO copy(boolean isSuccess, DigitalAccountActivationFeedbackVO feedbackVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        DigitalAccountActivationResultVO digitalAccountActivationResultVO = new DigitalAccountActivationResultVO(isSuccess, feedbackVO);
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return digitalAccountActivationResultVO;
    }

    public final DigitalAccountActivationFeedbackVO component2() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 91;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = this.feedbackVO;
        int i5 = i2 + 97;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return digitalAccountActivationFeedbackVO;
    }

    public final boolean component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 25;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isSuccess;
        }
        throw null;
    }

    public static /* synthetic */ DigitalAccountActivationResultVO copy$default(DigitalAccountActivationResultVO digitalAccountActivationResultVO, boolean z, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 19;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            z = digitalAccountActivationResultVO.isSuccess;
            int i6 = i4 + 123;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            digitalAccountActivationFeedbackVO = digitalAccountActivationResultVO.feedbackVO;
            int i8 = IsEnabledMessageCompanion + 125;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
        }
        return digitalAccountActivationResultVO.copy(z, digitalAccountActivationFeedbackVO);
    }
}
