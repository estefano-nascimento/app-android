package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import androidx.view.LiveDataScope;
import br.com.xpinc.termspolicy.ui.TermsPolicyUI;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0010\t\u001a\u00020\b*\b\u0012\u0004\u0012\u00020\u00010\u00002(\u0010\u0007\u001a$0\u0002j\u0011`\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "Lkotlin/ParameterName;", "name", "e", "it", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LgpdDialogViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogViewModel$state$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {40}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class LgpdDialogViewModel$state$2 extends SuspendLambda implements Function3<LiveDataScope<LgpdDialogState>, Exception, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    /* synthetic */ Object ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        if (i2 != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0 ? i2 != 1 : i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = i3 + 23;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            ResultKt.throwOnFailure(obj);
            int i7 = ColorUtils + 93;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
        } else {
            ResultKt.throwOnFailure(obj);
            LiveDataScope liveDataScope = (LiveDataScope) this.FlutterError;
            Exception exc = (Exception) this.ColorUtilsCompanion;
            TermsPolicyUI.Companion companion = TermsPolicyUI.INSTANCE;
            TermsPolicyUI.Companion.IsEnabledMessage().ColorUtilsCompanion().invoke(exc);
            this.FlutterError = null;
            this.IsEnabledMessageCompanion = 1;
            if (liveDataScope.emit(new LgpdDialogState.Error(exc), this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Unit unit = Unit.INSTANCE;
        int i9 = IsEnabledMessage + 47;
        ColorUtils = i9 % 128;
        if (i9 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(LiveDataScope<LgpdDialogState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(liveDataScope, exc, continuation);
        int i4 = IsEnabledMessage + 109;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return objIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Object IsEnabledMessageCompanion(LiveDataScope<LgpdDialogState> liveDataScope, Exception exc, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        LgpdDialogViewModel$state$2 lgpdDialogViewModel$state$2 = new LgpdDialogViewModel$state$2(continuation);
        lgpdDialogViewModel$state$2.FlutterError = liveDataScope;
        lgpdDialogViewModel$state$2.ColorUtilsCompanion = exc;
        Object objInvokeSuspend = lgpdDialogViewModel$state$2.invokeSuspend(Unit.INSTANCE);
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return objInvokeSuspend;
    }

    LgpdDialogViewModel$state$2(Continuation<? super LgpdDialogViewModel$state$2> continuation) {
        super(3, continuation);
    }
}
