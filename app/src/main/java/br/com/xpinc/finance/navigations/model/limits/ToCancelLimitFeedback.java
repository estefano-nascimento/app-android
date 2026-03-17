package br.com.xpinc.finance.navigations.model.limits;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/limits/ToCancelLimitFeedback;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "feedbackVO", "<init>", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "copy", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)Lbr/com/xpinc/finance/navigations/model/limits/ToCancelLimitFeedback;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "getFeedbackVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToCancelLimitFeedback implements NavDirection {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final FeedbackVO feedbackVO;

    public ToCancelLimitFeedback(FeedbackVO feedbackVO) {
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        this.feedbackVO = feedbackVO;
    }

    public final String toString() {
        int i = 2 % 2;
        FeedbackVO feedbackVO = this.feedbackVO;
        StringBuilder sb = new StringBuilder("ToCancelLimitFeedback(feedbackVO=");
        sb.append(feedbackVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            iHashCode = this.feedbackVO.hashCode();
            int i3 = 4 / 0;
        } else {
            iHashCode = this.feedbackVO.hashCode();
        }
        int i4 = IsEnabledMessageCompanion + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        throw null;
    }

    public final FeedbackVO getFeedbackVO() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 37;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        FeedbackVO feedbackVO = this.feedbackVO;
        int i4 = i2 + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return feedbackVO;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (other instanceof ToCancelLimitFeedback) {
            return Intrinsics.areEqual(this.feedbackVO, ((ToCancelLimitFeedback) other).feedbackVO);
        }
        int i5 = i3 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return false;
    }

    public final ToCancelLimitFeedback copy(FeedbackVO feedbackVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        ToCancelLimitFeedback toCancelLimitFeedback = new ToCancelLimitFeedback(feedbackVO);
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return toCancelLimitFeedback;
    }

    public final FeedbackVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 87;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FeedbackVO feedbackVO = this.feedbackVO;
        int i5 = i2 + 23;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return feedbackVO;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ToCancelLimitFeedback copy$default(ToCancelLimitFeedback toCancelLimitFeedback, FeedbackVO feedbackVO, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 117;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        int i5 = i & 1;
        if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
            int i6 = i4 + 41;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            feedbackVO = toCancelLimitFeedback.feedbackVO;
            if (i7 == 0) {
                int i8 = 8 / 0;
            }
        }
        ToCancelLimitFeedback toCancelLimitFeedbackCopy = toCancelLimitFeedback.copy(feedbackVO);
        int i9 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return toCancelLimitFeedbackCopy;
    }
}
