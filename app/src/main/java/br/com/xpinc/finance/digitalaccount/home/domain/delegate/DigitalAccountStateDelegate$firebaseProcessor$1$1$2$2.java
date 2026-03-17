package br.com.xpinc.finance.digitalaccount.home.domain.delegate;

import br.com.xpinc.finance.digitalaccount.home.domain.delegate.DigitalAccountStateDelegate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2 extends FunctionReferenceImpl implements Function1<String, DigitalAccountStateDelegate.Result.FirebaseResult.Success> {
    public static final DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2 ColorUtils = new DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2();
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public final DigitalAccountStateDelegate.Result.FirebaseResult.Success IsEnabledMessageCompanion(String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        DigitalAccountStateDelegate.Result.FirebaseResult.Success success = new DigitalAccountStateDelegate.Result.FirebaseResult.Success(str);
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return success;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ DigitalAccountStateDelegate.Result.FirebaseResult.Success invoke(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtilsCompanion = i2 % 128;
        String str2 = str;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(str2);
        }
        IsEnabledMessageCompanion(str2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountStateDelegate$firebaseProcessor$1$1$2$2() {
        super(1, DigitalAccountStateDelegate.Result.FirebaseResult.Success.class, "<init>", "<init>(Ljava/lang/String;)V", 0);
    }

    static {
        int i = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
