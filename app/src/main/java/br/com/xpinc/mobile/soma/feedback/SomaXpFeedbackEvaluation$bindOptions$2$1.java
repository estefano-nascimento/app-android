package br.com.xpinc.mobile.soma.feedback;

import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SomaXpFeedbackEvaluation$bindOptions$2$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void FlutterError(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 121;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        SomaXpFeedbackEvaluation.ColorUtils(109901939, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{(SomaXpFeedbackEvaluation) this.receiver, Integer.valueOf(i)}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -109901937, LocalStorageInjector.ColorUtilsCompanion());
        int i5 = ColorUtilsCompanion + 87;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(num.intValue());
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtilsCompanion + 51;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    SomaXpFeedbackEvaluation$bindOptions$2$1(Object obj) {
        super(1, obj, SomaXpFeedbackEvaluation.class, "handleOptionEvents", "handleOptionEvents(I)V", 0);
    }
}
