package br.com.xpinc.termspolicy.ui.detail;

import androidx.view.LiveDataScope;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyDetailViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1", IsEnabledMessage = {0, 0, 1, 1}, IsEnabledMessageCompanion = {50, 51, 52}, ToggleMessage = {"L$0", "L$1", "L$0", "L$1"}, ToggleMessageCompanion = {"$this$baseLiveData", "acceptedTermsIds", "$this$baseLiveData", "acceptedTermsIds"})
final class TermsPolicyDetailViewModel$accordanceState$1$1 extends SuspendLambda implements Function2<LiveDataScope<TermAccordanceState>, Continuation<? super Unit>, Object> {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;
    Object ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ TermsPolicyDetailViewModel FlutterError;
    final /* synthetic */ Integer IsEnabledMessage;
    int IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.ToggleMessage
            int r1 = r1 + 75
            int r2 = r1 % 128
            br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.WakelockPlusApi = r2
            int r1 = r1 % r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r9.IsEnabledMessageCompanion
            r3 = 3
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5b
            int r6 = br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.WakelockPlusApi
            int r7 = r6 + 39
            int r8 = r7 % 128
            br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.ToggleMessage = r8
            int r7 = r7 % r0
            if (r2 == r4) goto L4f
            if (r2 == r0) goto L43
            if (r2 != r3) goto L3b
            int r6 = r6 + 91
            int r1 = r6 % 128
            br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.ToggleMessage = r1
            int r6 = r6 % r0
            if (r6 == 0) goto L34
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lb4
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            r5.hashCode()
            throw r5
        L3b:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L43:
            java.lang.Object r2 = r9.ColorUtils
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r9.ColorUtilsCompanion
            androidx.lifecycle.LiveDataScope r4 = (androidx.view.LiveDataScope) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L96
        L4f:
            java.lang.Object r2 = r9.ColorUtils
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r9.ColorUtilsCompanion
            androidx.lifecycle.LiveDataScope r4 = (androidx.view.LiveDataScope) r4
            kotlin.ResultKt.throwOnFailure(r10)
            goto L7b
        L5b:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.Object r10 = r9.ColorUtilsCompanion
            androidx.lifecycle.LiveDataScope r10 = (androidx.view.LiveDataScope) r10
            java.lang.Integer r2 = r9.IsEnabledMessage
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r2)
            br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState$Loading r6 = br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState.Loading.INSTANCE
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r9.ColorUtilsCompanion = r10
            r9.ColorUtils = r2
            r9.IsEnabledMessageCompanion = r4
            java.lang.Object r4 = r10.emit(r6, r7)
            if (r4 != r1) goto L7a
            return r1
        L7a:
            r4 = r10
        L7b:
            br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel r10 = r9.FlutterError
            br.com.xpinc.termspolicy.ui.data.TermsPolicyRepository r10 = br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel.FlutterError(r10)
            br.com.xpinc.termspolicy.core.data.model.TermsAccordance r6 = new br.com.xpinc.termspolicy.core.data.model.TermsAccordance
            r6.<init>(r2, r5, r0, r5)
            r7 = r9
            kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
            r9.ColorUtilsCompanion = r4
            r9.ColorUtils = r2
            r9.IsEnabledMessageCompanion = r0
            java.lang.Object r10 = r10.FlutterError(r6, r7)
            if (r10 != r1) goto L96
            return r1
        L96:
            br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState$Success r10 = new br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState$Success
            r10.<init>(r2)
            r2 = r9
            kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
            r9.ColorUtilsCompanion = r5
            r9.ColorUtils = r5
            r9.IsEnabledMessageCompanion = r3
            java.lang.Object r10 = r4.emit(r10, r2)
            if (r10 != r1) goto Lb4
            int r10 = br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.WakelockPlusApi
            int r10 = r10 + 57
            int r2 = r10 % 128
            br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.ToggleMessage = r2
            int r10 = r10 % r0
            return r1
        Lb4:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(LiveDataScope<TermAccordanceState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(liveDataScope, continuation);
        int i4 = WakelockPlusApi + 77;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return objColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Object ColorUtils(LiveDataScope<TermAccordanceState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 115;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((TermsPolicyDetailViewModel$accordanceState$1$1) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyDetailViewModel$accordanceState$1$1 termsPolicyDetailViewModel$accordanceState$1$1 = new TermsPolicyDetailViewModel$accordanceState$1$1(this.IsEnabledMessage, this.FlutterError, continuation);
        termsPolicyDetailViewModel$accordanceState$1$1.ColorUtilsCompanion = obj;
        TermsPolicyDetailViewModel$accordanceState$1$1 termsPolicyDetailViewModel$accordanceState$1$12 = termsPolicyDetailViewModel$accordanceState$1$1;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return termsPolicyDetailViewModel$accordanceState$1$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TermsPolicyDetailViewModel$accordanceState$1$1(Integer num, TermsPolicyDetailViewModel termsPolicyDetailViewModel, Continuation<? super TermsPolicyDetailViewModel$accordanceState$1$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = num;
        this.FlutterError = termsPolicyDetailViewModel;
    }
}
