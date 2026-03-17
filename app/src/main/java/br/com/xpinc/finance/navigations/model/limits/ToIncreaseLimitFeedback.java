package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToIncreaseLimitFeedback;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;", "vo", "<init>", "(Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;", "copy", "(Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;)Lbr/com/xpinc/finance/navigations/model/limits/ToIncreaseLimitFeedback;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/limits/IncreaseLimitValueVO;", "getVo"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToIncreaseLimitFeedback implements NavDirection {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final IncreaseLimitValueVO vo;

    public ToIncreaseLimitFeedback(IncreaseLimitValueVO increaseLimitValueVO) {
        Intrinsics.checkNotNullParameter(increaseLimitValueVO, "");
        this.vo = increaseLimitValueVO;
    }

    public final String toString() {
        int i = 2 % 2;
        IncreaseLimitValueVO increaseLimitValueVO = this.vo;
        StringBuilder sb = new StringBuilder("ToIncreaseLimitFeedback(vo=");
        sb.append(increaseLimitValueVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            iHashCode = this.vo.hashCode();
            int i3 = 23 / 0;
        } else {
            iHashCode = this.vo.hashCode();
        }
        int i4 = FlutterError + 67;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final IncreaseLimitValueVO getVo() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 111;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        IncreaseLimitValueVO increaseLimitValueVO = this.vo;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return increaseLimitValueVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = FlutterError + 73;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 != 0;
        }
        if (!(other instanceof ToIncreaseLimitFeedback)) {
            int i3 = ColorUtilsCompanion + 71;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.vo, ((ToIncreaseLimitFeedback) other).vo)) {
            return false;
        }
        int i5 = ColorUtilsCompanion + 123;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    public final ToIncreaseLimitFeedback copy(IncreaseLimitValueVO vo) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(vo, "");
        ToIncreaseLimitFeedback toIncreaseLimitFeedback = new ToIncreaseLimitFeedback(vo);
        int i2 = FlutterError + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toIncreaseLimitFeedback;
    }

    public final IncreaseLimitValueVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IncreaseLimitValueVO increaseLimitValueVO = this.vo;
        if (i3 != 0) {
            int i4 = 91 / 0;
        }
        return increaseLimitValueVO;
    }

    public static /* synthetic */ ToIncreaseLimitFeedback copy$default(ToIncreaseLimitFeedback toIncreaseLimitFeedback, IncreaseLimitValueVO increaseLimitValueVO, int i, Object obj) {
        int i2 = 2 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                IncreaseLimitValueVO increaseLimitValueVO2 = toIncreaseLimitFeedback.vo;
                obj2.hashCode();
                throw null;
            }
            increaseLimitValueVO = toIncreaseLimitFeedback.vo;
        }
        ToIncreaseLimitFeedback toIncreaseLimitFeedbackCopy = toIncreaseLimitFeedback.copy(increaseLimitValueVO);
        int i4 = FlutterError + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return toIncreaseLimitFeedbackCopy;
        }
        obj2.hashCode();
        throw null;
    }
}
