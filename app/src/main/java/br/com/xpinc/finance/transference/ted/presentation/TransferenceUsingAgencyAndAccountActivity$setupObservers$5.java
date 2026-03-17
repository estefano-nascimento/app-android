package br.com.xpinc.finance.transference.ted.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$setupObservers$5 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final void IsEnabledMessageCompanion(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 73;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            TransferenceUsingAgencyAndAccountActivity.IsEnabledMessage((TransferenceUsingAgencyAndAccountActivity) this.receiver, i);
            throw null;
        }
        TransferenceUsingAgencyAndAccountActivity.IsEnabledMessage((TransferenceUsingAgencyAndAccountActivity) this.receiver, i);
        int i4 = IsEnabledMessageCompanion + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Integer num) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(num.intValue());
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 115;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    TransferenceUsingAgencyAndAccountActivity$setupObservers$5(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(I)V", 0);
    }
}
