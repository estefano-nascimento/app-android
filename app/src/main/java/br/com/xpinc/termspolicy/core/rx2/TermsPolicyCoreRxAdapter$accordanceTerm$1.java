package br.com.xpinc.termspolicy.core.rx2;

import br.com.xpinc.termspolicy.core.data.model.TermsAccordance;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyCoreRxAdapter.kt", FlutterError = "br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {41}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyCoreRxAdapter$accordanceTerm$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    final /* synthetic */ TermsAccordance ColorUtils;
    int FlutterError;
    final /* synthetic */ TermsPolicyCoreRxAdapter IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:13:0x003b A[PHI: r1
      0x003b: PHI (r1v8 java.lang.Object) = (r1v4 java.lang.Object), (r1v9 java.lang.Object) binds: [B:8:0x0022, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024 A[PHI: r3
      0x0024: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:8:0x0022, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.ColorUtilsCompanion
            int r1 = r1 + 97
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.IsEnabledMessage = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L1c
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r5.FlutterError
            r4 = 94
            int r4 = r4 / 0
            if (r3 == 0) goto L3b
            goto L24
        L1c:
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r5.FlutterError
            if (r3 == 0) goto L3b
        L24:
            if (r3 != r2) goto L33
            int r1 = br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.ColorUtilsCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.IsEnabledMessage = r2
            int r1 = r1 % r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L61
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter r6 = r5.IsEnabledMessageCompanion
            br.com.xpinc.termspolicy.core.TermsPolicyCore r6 = br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter.IsEnabledMessageCompanion(r6)
            br.com.xpinc.termspolicy.core.data.model.TermsAccordance r3 = r5.ColorUtils
            r4 = r5
            kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4
            r5.FlutterError = r2
            java.lang.Object r6 = r6.IsEnabledMessageCompanion(r3, r4)
            if (r6 != r1) goto L61
            int r6 = br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.ColorUtilsCompanion
            int r6 = r6 + 63
            int r2 = r6 % 128
            br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.IsEnabledMessage = r2
            int r6 = r6 % r0
            if (r6 == 0) goto L60
            r6 = 56
            int r6 = r6 / 0
        L60:
            return r1
        L61:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.core.rx2.TermsPolicyCoreRxAdapter$accordanceTerm$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((TermsPolicyCoreRxAdapter$accordanceTerm$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        if (i3 != 0) {
            int i4 = 0 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtilsCompanion = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation2);
            int i3 = 93 / 0;
        } else {
            objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation2);
        }
        int i4 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyCoreRxAdapter$accordanceTerm$1 termsPolicyCoreRxAdapter$accordanceTerm$1 = new TermsPolicyCoreRxAdapter$accordanceTerm$1(this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
        int i2 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyCoreRxAdapter$accordanceTerm$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TermsPolicyCoreRxAdapter$accordanceTerm$1(TermsPolicyCoreRxAdapter termsPolicyCoreRxAdapter, TermsAccordance termsAccordance, Continuation<? super TermsPolicyCoreRxAdapter$accordanceTerm$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = termsPolicyCoreRxAdapter;
        this.ColorUtils = termsAccordance;
    }
}
