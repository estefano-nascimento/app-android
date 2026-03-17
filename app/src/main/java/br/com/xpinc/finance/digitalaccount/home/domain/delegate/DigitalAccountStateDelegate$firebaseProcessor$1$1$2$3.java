package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3 extends FunctionReferenceImpl implements Function1<Throwable, DigitalAccountStateDelegate.Result.FirebaseResult.Failure> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    public static final DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3 IsEnabledMessageCompanion = new DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3();

    public final DigitalAccountStateDelegate.Result.FirebaseResult.Failure ColorUtils(Throwable th) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        DigitalAccountStateDelegate.Result.FirebaseResult.Failure failure = new DigitalAccountStateDelegate.Result.FirebaseResult.Failure(th);
        int i2 = IsEnabledMessage + 103;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return failure;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountStateDelegate.Result.FirebaseResult.Failure invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountStateDelegate.Result.FirebaseResult.Failure failureColorUtils = ColorUtils(th);
        if (i3 == 0) {
            int i4 = 5 / 0;
        }
        int i5 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return failureColorUtils;
    }

    DigitalAccountStateDelegate$firebaseProcessor$1$1$2$3() {
        super(1, DigitalAccountStateDelegate.Result.FirebaseResult.Failure.class, "<init>", "<init>(Ljava/lang/Throwable;)V", 0);
    }

    static {
        int i = FlutterError + 81;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
