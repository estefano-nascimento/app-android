package br.com.xpinc.finance.digitalaccount.biometry.presentation;

import br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BiometryRegistrationIncentiveViewModel.kt", FlutterError = "br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {115, 117}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BiometryRegistrationIncentiveViewModel$load$1 extends SuspendLambda implements Function2<FlowCollector<? super BiometryRegistrationIncentiveResult>, Continuation<? super Unit>, Object> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    final /* synthetic */ BiometryRegistrationIncentiveViewModel ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ BiometryRegistrationStatus FlutterError;
    int IsEnabledMessage;

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(r6.ColorUtils, r7, r4, r6) == r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(r6.ColorUtils, r7, r4, r6) == r1) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.IsEnabledMessageCompanion + 25;
        br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.ToggleMessageCompanion = r7 % 128;
        r7 = r7 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r6.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L1d
            if (r2 == r3) goto L19
            if (r2 != r0) goto L11
            goto L19
        L11:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L19:
            kotlin.ResultKt.throwOnFailure(r7)
            goto L7f
        L1d:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.Object r7 = r6.ColorUtilsCompanion
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r2 = r6.ColorUtils
            boolean r2 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ToggleMessage(r2)
            if (r2 == 0) goto L68
            int r2 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.IsEnabledMessageCompanion
            int r4 = r2 + 39
            int r5 = r4 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.ToggleMessageCompanion = r5
            int r4 = r4 % r0
            br.com.xpinc.finance.digitalaccount.biometry.domain.BiometryRegistrationStatus r4 = r6.FlutterError
            if (r4 == 0) goto L68
            int r2 = r2 + 3
            int r5 = r2 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.ToggleMessageCompanion = r5
            int r2 = r2 % r0
            if (r2 != 0) goto L51
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r2 = r6.ColorUtils
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r5 = 0
            r6.IsEnabledMessage = r5
            java.lang.Object r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(r2, r7, r4, r3)
            if (r7 != r1) goto L7f
            goto L5e
        L51:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r2 = r6.ColorUtils
            r5 = r6
            kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5
            r6.IsEnabledMessage = r3
            java.lang.Object r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.ColorUtilsCompanion(r2, r7, r4, r5)
            if (r7 != r1) goto L7f
        L5e:
            int r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.IsEnabledMessageCompanion
            int r7 = r7 + 25
            int r2 = r7 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.ToggleMessageCompanion = r2
            int r7 = r7 % r0
            return r1
        L68:
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel r2 = r6.ColorUtils
            r3 = r6
            kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3
            r6.IsEnabledMessage = r0
            java.lang.Object r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel.FlutterError(r2, r7, r3)
            if (r7 != r1) goto L7f
            int r7 = br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.ToggleMessageCompanion
            int r7 = r7 + 55
            int r2 = r7 % 128
            br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.IsEnabledMessageCompanion = r2
            int r7 = r7 % r0
            return r1
        L7f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.digitalaccount.biometry.presentation.BiometryRegistrationIncentiveViewModel$load$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object IsEnabledMessage(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometryRegistrationIncentiveViewModel$load$1 biometryRegistrationIncentiveViewModel$load$1 = (BiometryRegistrationIncentiveViewModel$load$1) create(flowCollector, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            biometryRegistrationIncentiveViewModel$load$1.invokeSuspend(unit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objInvokeSuspend = biometryRegistrationIncentiveViewModel$load$1.invokeSuspend(unit);
        int i4 = ToggleMessageCompanion + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(FlowCollector<? super BiometryRegistrationIncentiveResult> flowCollector, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(flowCollector, continuation);
        int i4 = ToggleMessageCompanion + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        BiometryRegistrationIncentiveViewModel$load$1 biometryRegistrationIncentiveViewModel$load$1 = new BiometryRegistrationIncentiveViewModel$load$1(this.ColorUtils, this.FlutterError, continuation);
        biometryRegistrationIncentiveViewModel$load$1.ColorUtilsCompanion = obj;
        BiometryRegistrationIncentiveViewModel$load$1 biometryRegistrationIncentiveViewModel$load$12 = biometryRegistrationIncentiveViewModel$load$1;
        int i2 = ToggleMessageCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return biometryRegistrationIncentiveViewModel$load$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BiometryRegistrationIncentiveViewModel$load$1(BiometryRegistrationIncentiveViewModel biometryRegistrationIncentiveViewModel, BiometryRegistrationStatus biometryRegistrationStatus, Continuation<? super BiometryRegistrationIncentiveViewModel$load$1> continuation) {
        super(2, continuation);
        this.ColorUtils = biometryRegistrationIncentiveViewModel;
        this.FlutterError = biometryRegistrationStatus;
    }
}
