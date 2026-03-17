package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import com.appsamurai.storyly.j;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(ColorUtils = "runAntifraudAnalysis", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {213, 214}, ToggleMessage = {"L$0", "L$1", "L$2"}, ToggleMessageCompanion = {"this", "$this$runAntifraudAnalysis", "productAggregateId"})
final class BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1 extends ContinuationImpl {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    /* synthetic */ Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel Messages_gKt;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        this.ColorUtils = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel = this.Messages_gKt;
        if (i3 == 0) {
            return BiometryRegistrationIncentiveViewModel.ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel, null, this}, 1404917152, j.ColorUtils(), j.ColorUtils(), -1404917151);
        }
        BiometryRegistrationIncentiveViewModel.ColorUtils(j.ColorUtils(), j.ColorUtils(), new Object[]{biometryRegistrationIncentiveViewModel, null, this}, 1404917152, j.ColorUtils(), j.ColorUtils(), -1404917151);
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$runAntifraudAnalysis$1> continuation) {
        super(continuation);
        this.Messages_gKt = biometryRegistrationIncentiveViewModel;
    }
}
