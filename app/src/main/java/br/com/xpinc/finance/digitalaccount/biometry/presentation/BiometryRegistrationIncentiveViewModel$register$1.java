package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n"}, d2 = {"Lkotlinx/coroutines/flow/FlowCollector;", "Lbr/com/xpinc/finance/digitalaccount/biometry/presentation/model/BiometryRegistrationIncentiveResult;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$register$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {170, 171, 174, 177}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$flow", "$this$flow"})
final class BiometryRegistrationIncentiveViewModel$register$1 extends SuspendLambda implements Function2<FlowCollector<? super BiometryRegistrationIncentiveResult>, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    int ColorUtilsCompanion;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:23:0x0068 A[PHI: r2
      0x0068: PHI (r2v13 java.lang.Object) = (r2v4 java.lang.Object), (r2v14 java.lang.Object) binds: [B:8:0x0027, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029 A[PHI: r2 r8
      0x0029: PHI (r2v5 java.lang.Object) = (r2v4 java.lang.Object), (r2v14 java.lang.Object) binds: [B:8:0x0027, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]
      0x0029: PHI (r8v1 int) = (r8v0 int), (r8v10 int) binds: [B:8:0x0027, B:5:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$register$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object ColorUtils(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((BiometryRegistrationIncentiveViewModel$register$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 85;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        ColorUtils = i2 % 128;
        FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector2 = flowCollector;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            return ColorUtils(flowCollector2, continuation2);
        }
        ColorUtils(flowCollector2, continuation2);
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$register$1 biometryRegistrationIncentiveViewModel$register$1 = new BiometryRegistrationIncentiveViewModel$register$1(this.IsEnabledMessageCompanion, continuation);
        biometryRegistrationIncentiveViewModel$register$1.IsEnabledMessage = obj;
        BiometryRegistrationIncentiveViewModel$register$1 biometryRegistrationIncentiveViewModel$register$12 = biometryRegistrationIncentiveViewModel$register$1;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveViewModel$register$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$register$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$register$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = biometryRegistrationIncentiveViewModel;
    }
}
