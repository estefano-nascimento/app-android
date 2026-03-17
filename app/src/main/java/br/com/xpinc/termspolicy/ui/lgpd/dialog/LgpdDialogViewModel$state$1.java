package br.com.xpinc.termspolicy.ui.lgpd.dialog;

import androidx.view.LiveDataScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/LgpdDialogState;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "LgpdDialogViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogViewModel$state$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {27, 29, 30, 32, 35}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$baseLiveData", "$this$baseLiveData"})
final class LgpdDialogViewModel$state$1 extends SuspendLambda implements Function2<LiveDataScope<LgpdDialogState>, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    final /* synthetic */ LgpdDialogViewModel ColorUtils;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
    
        if (r2.emit(br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState.Available.INSTANCE, r7) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ac, code lost:
    
        if (r2.emit(br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogState.Available.INSTANCE, r7) == r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ae, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007a A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.lgpd.dialog.LgpdDialogViewModel$state$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(LiveDataScope<LgpdDialogState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(liveDataScope, continuation);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    private Object IsEnabledMessage(LiveDataScope<LgpdDialogState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((LgpdDialogViewModel$state$1) create(liveDataScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
        return objInvokeSuspend;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        LgpdDialogViewModel$state$1 lgpdDialogViewModel$state$1 = new LgpdDialogViewModel$state$1(this.ColorUtils, continuation);
        lgpdDialogViewModel$state$1.IsEnabledMessage = obj;
        LgpdDialogViewModel$state$1 lgpdDialogViewModel$state$12 = lgpdDialogViewModel$state$1;
        int i2 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return lgpdDialogViewModel$state$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LgpdDialogViewModel$state$1(LgpdDialogViewModel lgpdDialogViewModel, Continuation<? super LgpdDialogViewModel$state$1> continuation) {
        super(2, continuation);
        this.ColorUtils = lgpdDialogViewModel;
    }
}
