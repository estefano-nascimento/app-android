package br.com.xpinc.stock.services.feedback;

import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001f\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/stock/services/feedback/FeedbackException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "p0", "", "p1", "<init>", "(Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;Ljava/lang/Throwable;)V", "FlutterError", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackException extends Exception {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Feedback ColorUtils;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FeedbackException(Feedback feedback, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ColorUtils + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            int i4 = 2 % 2;
            feedback = null;
        }
        if ((i & 2) != 0) {
            int i5 = ColorUtils + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            th = null;
        }
        this(feedback, th);
    }

    private FeedbackException(Feedback feedback, Throwable th) {
        super(th);
        this.ColorUtils = feedback;
    }

    public final Feedback IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Feedback feedback = this.ColorUtils;
        int i4 = i3 + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return feedback;
    }

    public FeedbackException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
