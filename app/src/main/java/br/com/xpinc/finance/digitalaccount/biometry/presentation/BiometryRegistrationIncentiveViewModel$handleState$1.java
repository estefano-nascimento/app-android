package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveIntent;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BiometryRegistrationIncentiveViewModel$handleState$1 extends AdaptedFunctionReference implements Function2<BiometryRegistrationIncentiveIntent, Continuation<? super Flow<? extends BiometryRegistrationIncentiveResult>>, Object>, SuspendFunction {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    private Object ColorUtilsCompanion(BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent, Continuation<? super Flow<? extends BiometryRegistrationIncentiveResult>> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = BiometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion((BiometryRegistrationIncentiveViewModel) this.receiver, biometryRegistrationIncentiveIntent);
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent, Continuation<? super Flow<? extends BiometryRegistrationIncentiveResult>> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        BiometryRegistrationIncentiveIntent biometryRegistrationIncentiveIntent2 = biometryRegistrationIncentiveIntent;
        Continuation<? super Flow<? extends BiometryRegistrationIncentiveResult>> continuation2 = continuation;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(biometryRegistrationIncentiveIntent2, continuation2);
        }
        ColorUtilsCompanion(biometryRegistrationIncentiveIntent2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BiometryRegistrationIncentiveViewModel$handleState$1(Object obj) {
        super(2, obj, BiometryRegistrationIncentiveViewModel.class, "intentToResult", "intentToResult(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveIntent;)Lkotlinx/coroutines/flow/Flow;", 4);
    }
}
