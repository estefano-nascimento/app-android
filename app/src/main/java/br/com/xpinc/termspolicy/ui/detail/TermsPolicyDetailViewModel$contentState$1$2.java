package br.com.xpinc.termspolicy.ui.detail;

import androidx.view.LiveDataScope;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermDetailContentState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002(\u0010\u0007\u001a$0\u0002j\u0011`\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "e", "it", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyDetailViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$contentState$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {39}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyDetailViewModel$contentState$1$2 extends SuspendLambda implements Function3<LiveDataScope<TermDetailContentState>, Exception, Continuation<? super Unit>, Object> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    int ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 == 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            obj2.hashCode();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.ColorUtils;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            LiveDataScope liveDataScope = (LiveDataScope) this.ColorUtilsCompanion;
            Exception exc = (Exception) this.IsEnabledMessage;
            TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
            TermsPolicyUI.Companion.IsEnabledMessage().ColorUtilsCompanion().invoke(exc);
            this.ColorUtilsCompanion = null;
            this.ColorUtils = 1;
            if (liveDataScope.emit(new TermDetailContentState.Error(exc), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = FlutterError + 47;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(LiveDataScope<TermDetailContentState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        IsEnabledMessageCompanion = i2 % 128;
        LiveDataScope<TermDetailContentState> liveDataScope2 = liveDataScope;
        Exception exc2 = exc;
        if (i2 % 2 != 0) {
            return ColorUtils(liveDataScope2, exc2, continuation);
        }
        ColorUtils(liveDataScope2, exc2, continuation);
        throw null;
    }

    private static Object ColorUtils(LiveDataScope<TermDetailContentState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        TermsPolicyDetailViewModel$contentState$1$2 termsPolicyDetailViewModel$contentState$1$2 = new TermsPolicyDetailViewModel$contentState$1$2(continuation);
        termsPolicyDetailViewModel$contentState$1$2.ColorUtilsCompanion = liveDataScope;
        termsPolicyDetailViewModel$contentState$1$2.IsEnabledMessage = exc;
        Object objInvokeSuspend = termsPolicyDetailViewModel$contentState$1$2.invokeSuspend(Unit.INSTANCE);
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return objInvokeSuspend;
    }

    TermsPolicyDetailViewModel$contentState$1$2(Continuation<? super TermsPolicyDetailViewModel$contentState$1$2> continuation) {
        super(3, continuation);
    }
}
