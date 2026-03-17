package br.com.xpinc.credit.rotativeloan.presentation.activation.terms;

import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class RotativeLoanActivationTermsActivity$handleError$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {(RotativeLoanActivationTermsViewModel) this.receiver};
        int iIsEnabledMessage = FinanceStringExtKt.IsEnabledMessage();
        RotativeLoanActivationTermsViewModel.ColorUtilsCompanion(-28762603, FinanceStringExtKt.IsEnabledMessage(), FinanceStringExtKt.IsEnabledMessage(), objArr, FinanceStringExtKt.IsEnabledMessage(), 28762603, iIsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Unit invoke() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage();
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit2;
        }
        obj.hashCode();
        throw null;
    }

    RotativeLoanActivationTermsActivity$handleError$1$1(Object obj) {
        super(0, obj, RotativeLoanActivationTermsViewModel.class, "fetchContent", "fetchContent()V", 0);
    }
}
