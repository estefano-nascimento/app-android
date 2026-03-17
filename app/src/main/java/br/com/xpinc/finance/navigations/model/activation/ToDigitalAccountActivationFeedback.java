package br.com.xpinc.finance.navigations.model.activation;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationFeedback;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "vo", "<init>", "(Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "copy", "(Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;)Lbr/com/xpinc/finance/navigations/model/activation/ToDigitalAccountActivationFeedback;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/activation/DigitalAccountActivationFeedbackVO;", "getVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToDigitalAccountActivationFeedback implements NavDirection {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final DigitalAccountActivationFeedbackVO vo;

    public ToDigitalAccountActivationFeedback(DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO) {
        Intrinsics.checkNotNullParameter(digitalAccountActivationFeedbackVO, "");
        this.vo = digitalAccountActivationFeedbackVO;
    }

    public final String toString() {
        int i = 2 % 2;
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = this.vo;
        StringBuilder sb = new StringBuilder("ToDigitalAccountActivationFeedback(vo=");
        sb.append(digitalAccountActivationFeedbackVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 125;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.vo.hashCode();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iHashCode = this.vo.hashCode();
        int i3 = IsEnabledMessage + 85;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 92 / 0;
        }
        return iHashCode;
    }

    public final DigitalAccountActivationFeedbackVO getVo() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 51;
        IsEnabledMessage = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = this.vo;
        int i4 = i2 + 33;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountActivationFeedbackVO;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToDigitalAccountActivationFeedback)) {
            int i2 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!(!Intrinsics.areEqual(this.vo, ((ToDigitalAccountActivationFeedback) other).vo))) {
            return true;
        }
        int i4 = IsEnabledMessageCompanion + 115;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return false;
    }

    public final ToDigitalAccountActivationFeedback copy(DigitalAccountActivationFeedbackVO vo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        ToDigitalAccountActivationFeedback toDigitalAccountActivationFeedback = new ToDigitalAccountActivationFeedback(vo);
        int i2 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 43 / 0;
        }
        return toDigitalAccountActivationFeedback;
    }

    public final DigitalAccountActivationFeedbackVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO = this.vo;
        int i4 = i3 + 1;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return digitalAccountActivationFeedbackVO;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToDigitalAccountActivationFeedback copy$default(ToDigitalAccountActivationFeedback toDigitalAccountActivationFeedback, DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 45;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                DigitalAccountActivationFeedbackVO digitalAccountActivationFeedbackVO2 = toDigitalAccountActivationFeedback.vo;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            digitalAccountActivationFeedbackVO = toDigitalAccountActivationFeedback.vo;
        }
        ToDigitalAccountActivationFeedback toDigitalAccountActivationFeedbackCopy = toDigitalAccountActivationFeedback.copy(digitalAccountActivationFeedbackVO);
        int i4 = IsEnabledMessageCompanion + 9;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return toDigitalAccountActivationFeedbackCopy;
    }
}
