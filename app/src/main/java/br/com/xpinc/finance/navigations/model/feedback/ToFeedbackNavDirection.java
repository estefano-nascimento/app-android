package br.com.xpinc.finance.navigations.model.feedback;

import br.com.xpinc.finance.navigations.model.feedback.model.FeedbackVO;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/navigations/model/feedback/ToFeedbackNavDirection;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "feedbackVO", "<init>", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)V", "component1", "()Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "copy", "(Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;)Lbr/com/xpinc/finance/navigations/model/feedback/ToFeedbackNavDirection;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/finance/navigations/model/feedback/model/FeedbackVO;", "getFeedbackVO"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ToFeedbackNavDirection implements NavDirection {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final FeedbackVO feedbackVO;

    public ToFeedbackNavDirection(FeedbackVO feedbackVO) {
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        this.feedbackVO = feedbackVO;
    }

    public final String toString() {
        int i = 2 % 2;
        FeedbackVO feedbackVO = this.feedbackVO;
        StringBuilder sb = new StringBuilder("ToFeedbackNavDirection(feedbackVO=");
        sb.append(feedbackVO);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = this.feedbackVO.hashCode();
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return iHashCode;
    }

    public final FeedbackVO getFeedbackVO() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        FeedbackVO feedbackVO = this.feedbackVO;
        int i5 = i3 + 107;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return feedbackVO;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ToFeedbackNavDirection)) {
            int i5 = i3 + 87;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.feedbackVO, ((ToFeedbackNavDirection) other).feedbackVO)) {
            return true;
        }
        int i7 = ColorUtilsCompanion + 99;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return false;
    }

    public final ToFeedbackNavDirection copy(FeedbackVO feedbackVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(feedbackVO, "");
        ToFeedbackNavDirection toFeedbackNavDirection = new ToFeedbackNavDirection(feedbackVO);
        int i2 = IsEnabledMessage + 67;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return toFeedbackNavDirection;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final FeedbackVO component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FeedbackVO feedbackVO = this.feedbackVO;
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return feedbackVO;
        }
        throw null;
    }

    public static /* synthetic */ ToFeedbackNavDirection copy$default(ToFeedbackNavDirection toFeedbackNavDirection, FeedbackVO feedbackVO, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 81;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            feedbackVO = toFeedbackNavDirection.feedbackVO;
        }
        ToFeedbackNavDirection toFeedbackNavDirectionCopy = toFeedbackNavDirection.copy(feedbackVO);
        int i5 = IsEnabledMessage + 29;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return toFeedbackNavDirectionCopy;
    }
}
