package br.com.xpinc.mobile.facialbiometrics.signup.presentation;

import android.widget.ViewFlipper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SignupActivity$observeStates$5 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtilsCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ((ViewFlipper) this.receiver).setDisplayedChild(i);
        int i5 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = num.intValue();
        if (i3 != 0) {
            ColorUtilsCompanion(iIntValue);
            return Unit.INSTANCE;
        }
        ColorUtilsCompanion(iIntValue);
        int i4 = 89 / 0;
        return Unit.INSTANCE;
    }

    SignupActivity$observeStates$5(Object obj) {
        super(1, obj, ViewFlipper.class, "setDisplayedChild", "setDisplayedChild(I)V", 0);
    }
}
