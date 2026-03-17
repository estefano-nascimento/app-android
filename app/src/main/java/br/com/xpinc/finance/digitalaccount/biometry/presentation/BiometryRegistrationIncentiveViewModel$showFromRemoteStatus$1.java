package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "showFromRemoteStatus", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {140, 141, 143, 146, 149, 156, 163}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"this", "$this$showFromRemoteStatus", "this", "$this$showFromRemoteStatus"})
final class BiometryRegistrationIncentiveViewModel$showFromRemoteStatus$1 extends ContinuationImpl {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 103;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        Object objFlutterError = BiometryRegistrationIncentiveViewModel.FlutterError(this.ColorUtils, null, this);
        int i4 = ToggleMessage + 7;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$showFromRemoteStatus$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$showFromRemoteStatus$1> continuation) {
        super(continuation);
        this.ColorUtils = biometryRegistrationIncentiveViewModel;
    }
}
