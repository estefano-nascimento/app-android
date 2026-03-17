package br.com.xpinc.termspolicy.ui.detail;

import androidx.view.LiveDataScope;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermAccordanceState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002(\u0010\u0007\u001a$0\u0002j\u0011`\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermAccordanceState;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "e", "it", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyDetailViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$accordanceState$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {56}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class TermsPolicyDetailViewModel$accordanceState$1$2 extends SuspendLambda implements Function3<LiveDataScope<TermAccordanceState>, Exception, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    int ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            throw null;
        }
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.ColorUtilsCompanion;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            LiveDataScope liveDataScope = (LiveDataScope) this.FlutterError;
            Exception exc = (Exception) this.IsEnabledMessageCompanion;
            TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
            TermsPolicyUI.Companion.IsEnabledMessage().ColorUtilsCompanion().invoke(exc);
            this.FlutterError = null;
            this.ColorUtilsCompanion = 1;
            if (liveDataScope.emit(new TermAccordanceState.Error(exc), this) == coroutine_suspended) {
                int i4 = IsEnabledMessage + 25;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 59 / 0;
                }
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(LiveDataScope<TermAccordanceState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        LiveDataScope<TermAccordanceState> liveDataScope2 = liveDataScope;
        Exception exc2 = exc;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            FlutterError(liveDataScope2, exc2, continuation2);
            obj.hashCode();
            throw null;
        }
        Object objFlutterError = FlutterError(liveDataScope2, exc2, continuation2);
        int i3 = IsEnabledMessage + 29;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return objFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    private static Object FlutterError(LiveDataScope<TermAccordanceState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        TermsPolicyDetailViewModel$accordanceState$1$2 termsPolicyDetailViewModel$accordanceState$1$2 = new TermsPolicyDetailViewModel$accordanceState$1$2(continuation);
        termsPolicyDetailViewModel$accordanceState$1$2.FlutterError = liveDataScope;
        termsPolicyDetailViewModel$accordanceState$1$2.IsEnabledMessageCompanion = exc;
        Object objInvokeSuspend = termsPolicyDetailViewModel$accordanceState$1$2.invokeSuspend(Unit.INSTANCE);
        int i2 = IsEnabledMessage + 73;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return objInvokeSuspend;
    }

    TermsPolicyDetailViewModel$accordanceState$1$2(Continuation<? super TermsPolicyDetailViewModel$accordanceState$1$2> continuation) {
        super(3, continuation);
    }
}
