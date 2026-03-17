package br.com.xpinc.finance.transference.ted.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class TransferenceUsingAgencyAndAccountActivity$setupObservers$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public final void IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        TransferenceUsingAgencyAndAccountActivity.ColorUtilsCompanion((TransferenceUsingAgencyAndAccountActivity) this.receiver, str);
        int i4 = FlutterError + 15;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 25;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(str);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    TransferenceUsingAgencyAndAccountActivity$setupObservers$2(Object obj) {
        super(1, obj, TransferenceUsingAgencyAndAccountActivity.class, "IsEnabledMessage", "IsEnabledMessage(Ljava/lang/String;)V", 0);
    }
}
