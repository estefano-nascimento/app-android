package br.com.xpinc.credit.rotativeloan.presentation.activation.landingpage;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationLandingPageActivity$handleError$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ((RotativeLoanActivationLandingPageViewModel) this.receiver).IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ((RotativeLoanActivationLandingPageViewModel) this.receiver).IsEnabledMessageCompanion();
        int i3 = IsEnabledMessageCompanion + 81;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    RotativeLoanActivationLandingPageActivity$handleError$1$1(Object obj) {
        super(0, obj, RotativeLoanActivationLandingPageViewModel.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion()V", 0);
    }
}
