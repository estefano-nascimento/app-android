package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import br.com.xpinc.finance.digitalaccount.home.domain.model.DigitalAccountState;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2 extends FunctionReferenceImpl implements Function1<DigitalAccountState, DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success> {
    private static int ColorUtils = 1;
    public static final DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2 ColorUtilsCompanion = new DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2();
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success ColorUtilsCompanion(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(digitalAccountState, "");
        DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success success = new DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success(digitalAccountState);
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return success;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success invoke(DigitalAccountState digitalAccountState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success successColorUtilsCompanion = ColorUtilsCompanion(digitalAccountState);
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return successColorUtilsCompanion;
    }

    DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$2() {
        super(1, DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Success.class, "<init>", "<init>(Lbr/com/xpinc/finance/digitalaccount/home/domain/model/DigitalAccountState;)V", 0);
    }

    static {
        int i = IsEnabledMessage + 121;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
