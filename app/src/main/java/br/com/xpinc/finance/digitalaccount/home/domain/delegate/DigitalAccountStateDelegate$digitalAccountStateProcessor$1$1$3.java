package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3 extends FunctionReferenceImpl implements Function1<Throwable, DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    public static final DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3 FlutterError = new DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure ColorUtilsCompanion(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure failure = new DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure(th);
        int i2 = IsEnabledMessageCompanion + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return failure;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure failureColorUtilsCompanion = ColorUtilsCompanion(th);
        int i4 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return failureColorUtilsCompanion;
        }
        throw null;
    }

    DigitalAccountStateDelegate$digitalAccountStateProcessor$1$1$3() {
        super(1, DigitalAccountStateDelegate.Result.DigitalAccountStateResult.Failure.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
    }

    static {
        int i = ColorUtils + 57;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 45 / 0;
        }
    }
}
