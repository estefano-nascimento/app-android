package br.com.xpinc.financecomponenents.feedback;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class FeedbackActivity$setupAntifraudFeedbackView$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ((FeedbackActivityViewModel) this.receiver).IsEnabledMessage();
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion();
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return unit;
    }

    FeedbackActivity$setupAntifraudFeedbackView$1(Object obj) {
        super(0, obj, FeedbackActivityViewModel.class, "IsEnabledMessage", "IsEnabledMessage()V", 0);
    }
}
