package br.com.xpinc.mobile.soma.feedback;

import br.com.xpinc.login.tokenlegacy.storage.di.LocalStorageInjector;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SomaXpFeedbackEvaluation$bindOptions$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            SomaXpFeedbackEvaluation.ColorUtils(109901939, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{(SomaXpFeedbackEvaluation) this.receiver, Integer.valueOf(i)}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -109901937, LocalStorageInjector.ColorUtilsCompanion());
            throw null;
        }
        SomaXpFeedbackEvaluation.ColorUtils(109901939, LocalStorageInjector.ColorUtilsCompanion(), new Object[]{(SomaXpFeedbackEvaluation) this.receiver, Integer.valueOf(i)}, LocalStorageInjector.ColorUtilsCompanion(), LocalStorageInjector.ColorUtilsCompanion(), -109901937, LocalStorageInjector.ColorUtilsCompanion());
        int i4 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 72 / 0;
        }
        return unit;
    }

    SomaXpFeedbackEvaluation$bindOptions$1$1(Object obj) {
        super(1, obj, SomaXpFeedbackEvaluation.class, "ColorUtils", "ColorUtils(I)V", 0);
    }
}
