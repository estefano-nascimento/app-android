package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BiometryRegistrationIncentiveViewModel$handleState$2 extends AdaptedFunctionReference implements Function3<BiometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult, Continuation<? super BiometryRegistrationIncentiveState>, Object>, SuspendFunction {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    private Object FlutterError(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult, Continuation<? super BiometryRegistrationIncentiveState> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = BiometryRegistrationIncentiveViewModel.IsEnabledMessage((BiometryRegistrationIncentiveViewModel) this.receiver, biometryRegistrationIncentiveState, biometryRegistrationIncentiveResult);
        int i4 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(BiometryRegistrationIncentiveState biometryRegistrationIncentiveState, BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult, Continuation<? super BiometryRegistrationIncentiveState> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i2 % 128;
        BiometryRegistrationIncentiveState biometryRegistrationIncentiveState2 = biometryRegistrationIncentiveState;
        BiometryRegistrationIncentiveResult biometryRegistrationIncentiveResult2 = biometryRegistrationIncentiveResult;
        Continuation<? super BiometryRegistrationIncentiveState> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return FlutterError(biometryRegistrationIncentiveState2, biometryRegistrationIncentiveResult2, continuation2);
        }
        FlutterError(biometryRegistrationIncentiveState2, biometryRegistrationIncentiveResult2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BiometryRegistrationIncentiveViewModel$handleState$2(Object obj) {
        super(3, obj, BiometryRegistrationIncentiveViewModel.class, "reducer", "reducer(Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;)Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveState;", 4);
    }
}
