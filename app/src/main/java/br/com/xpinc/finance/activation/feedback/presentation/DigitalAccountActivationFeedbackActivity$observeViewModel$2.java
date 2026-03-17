package br.com.xpinc.finance.activation.feedback.presentation;

import com.jakewharton.rxbinding2.widget.RxToolbar$$ExternalSyntheticLambda1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountActivationFeedbackActivity$observeViewModel$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void IsEnabledMessageCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountActivationFeedbackActivity.FlutterError(RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), 2033238345, new Object[]{(DigitalAccountActivationFeedbackActivity) this.receiver, Boolean.valueOf(z)}, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion(), -2033238343, RxToolbar$$ExternalSyntheticLambda1.ColorUtilsCompanion());
        int i4 = ColorUtils + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(bool.booleanValue());
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            int i4 = 0 / 0;
        }
        int i5 = ColorUtilsCompanion + 93;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountActivationFeedbackActivity$observeViewModel$2(Object obj) {
        super(1, obj, DigitalAccountActivationFeedbackActivity.class, "FlutterError", "FlutterError(Z)V", 0);
    }
}
