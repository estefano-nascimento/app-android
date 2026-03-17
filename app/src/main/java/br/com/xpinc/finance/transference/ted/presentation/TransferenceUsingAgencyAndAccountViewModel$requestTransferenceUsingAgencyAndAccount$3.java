package br.com.xpinc.finance.transference.ted.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$3 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public final void IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        TransferenceUsingAgencyAndAccountViewModel.IsEnabledMessageCompanion((TransferenceUsingAgencyAndAccountViewModel) this.receiver, th);
        int i4 = FlutterError + 89;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        Unit unit;
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(th);
        if (i3 == 0) {
            unit = Unit.INSTANCE;
            int i4 = 76 / 0;
        } else {
            unit = Unit.INSTANCE;
        }
        int i5 = FlutterError + 15;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return unit;
    }

    TransferenceUsingAgencyAndAccountViewModel$requestTransferenceUsingAgencyAndAccount$3(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountViewModel.class, "ColorUtils", "ColorUtils(Ljava/lang/Throwable;)V", 0);
    }
}
