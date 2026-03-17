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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1", IsEnabledMessage = {0, 1, 2}, IsEnabledMessageCompanion = {259, 260, 261, 262}, ToggleMessage = {"L$0", "L$0", "L$0"}, ToggleMessageCompanion = {"$this$flow", "$this$flow", "$this$flow"})
final class BiometryRegistrationIncentiveViewModel$loadTerms$1 extends SuspendLambda implements Function2<FlowCollector<? super BiometryRegistrationIncentiveResult>, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    int ColorUtils;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.FlutterError
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.ColorUtils
            r3 = 0
            r4 = 4
            r5 = 3
            r6 = 1
            if (r2 == 0) goto L54
            if (r2 == r6) goto L4c
            if (r2 == r0) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L34
            int r1 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.FlutterError
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L30
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lbe
        L30:
            kotlin.ResultKt.throwOnFailure(r9)
            throw r3
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L3c:
            java.lang.Object r0 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto Lae
        L44:
            java.lang.Object r2 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L89
        L4c:
            java.lang.Object r2 = r8.IsEnabledMessageCompanion
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L6c
        L54:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.IsEnabledMessageCompanion
            r2 = r9
            kotlinx.coroutines.flow.FlowCollector r2 = (kotlinx.coroutines.flow.FlowCollector) r2
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult$Loading r9 = br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult.Loading.INSTANCE
            r7 = r8
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r8.IsEnabledMessageCompanion = r2
            r8.ColorUtils = r6
            java.lang.Object r9 = r2.emit(r9, r7)
            if (r9 != r1) goto L6c
            return r1
        L6c:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r9 = r8.IsEnabledMessage
            br.com.xpinc.finance.digitalaccount.biometry.domain.IBiometryRegistrationIncentiveInteractor r9 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.IsEnabledMessageCompanion(r9)
            r6 = r8
            kotlin.coroutines.Continuation r6 = (kotlin.coroutines.Continuation) r6
            r8.IsEnabledMessageCompanion = r2
            r8.ColorUtils = r0
            java.lang.Object r9 = r9.FlutterError(r6)
            if (r9 != r1) goto L89
            int r9 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.ColorUtilsCompanion
            int r9 = r9 + 89
            int r2 = r9 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.FlutterError = r2
            int r9 = r9 % r0
            return r1
        L89:
            java.lang.String r9 = (java.lang.String) r9
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r6 = r8.IsEnabledMessage
            kotlinx.coroutines.flow.MutableSharedFlow r6 = r6.FlutterError()
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand$ShowTerms r7 = new br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveCommand$ShowTerms
            r7.<init>(r9)
            r9 = r8
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            r8.IsEnabledMessageCompanion = r2
            r8.ColorUtils = r5
            java.lang.Object r9 = r6.emit(r7, r9)
            if (r9 != r1) goto Lad
            int r9 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.FlutterError
            int r9 = r9 + 123
            int r2 = r9 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.ColorUtilsCompanion = r2
            int r9 = r9 % r0
            return r1
        Lad:
            r0 = r2
        Lae:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult$Idle r9 = br.com.xpinc.finance.digitalaccount.biometry.presentation.model.BiometryRegistrationIncentiveResult.Idle.INSTANCE
            r2 = r8
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r8.IsEnabledMessageCompanion = r3
            r8.ColorUtils = r4
            java.lang.Object r9 = r0.emit(r9, r2)
            if (r9 != r1) goto Lbe
            return r1
        Lbe:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$loadTerms$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object ColorUtils(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((BiometryRegistrationIncentiveViewModel$loadTerms$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 7;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(flowCollector, continuation);
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$loadTerms$1 biometryRegistrationIncentiveViewModel$loadTerms$1 = new BiometryRegistrationIncentiveViewModel$loadTerms$1(this.IsEnabledMessage, continuation);
        biometryRegistrationIncentiveViewModel$loadTerms$1.IsEnabledMessageCompanion = obj;
        BiometryRegistrationIncentiveViewModel$loadTerms$1 biometryRegistrationIncentiveViewModel$loadTerms$12 = biometryRegistrationIncentiveViewModel$loadTerms$1;
        int i2 = FlutterError + 1;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 20 / 0;
        }
        return biometryRegistrationIncentiveViewModel$loadTerms$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$loadTerms$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, Continuation<? super BiometryRegistrationIncentiveViewModel$loadTerms$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = biometryRegistrationIncentiveViewModel;
    }
}
