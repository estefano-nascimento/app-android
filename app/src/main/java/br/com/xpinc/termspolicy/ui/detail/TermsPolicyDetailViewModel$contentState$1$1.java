package br.com.xpinc.termspolicy.ui.detail;

import androidx.view.LiveDataScope;
import br.com.xpinc.termspolicy.ui.lgpd.dialog.TermDetailContentState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n"}, d2 = {"Landroidx/lifecycle/LiveDataScope;", "Lbr/com/xpinc/termspolicy/ui/lgpd/dialog/TermDetailContentState;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TermsPolicyDetailViewModel.kt", FlutterError = "br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$contentState$1$1", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {27, 29, 31, 33}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"$this$baseLiveData", "$this$baseLiveData"})
final class TermsPolicyDetailViewModel$contentState$1$1 extends SuspendLambda implements Function2<LiveDataScope<TermDetailContentState>, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    final /* synthetic */ TermsPolicyDetailViewModel ColorUtils;
    int FlutterError;
    final /* synthetic */ Integer IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.termspolicy.ui.detail.TermsPolicyDetailViewModel$contentState$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(LiveDataScope<TermDetailContentState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(liveDataScope, continuation);
        int i4 = ToggleMessageCompanion + 59;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return objColorUtils;
        }
        throw null;
    }

    private Object ColorUtils(LiveDataScope<TermDetailContentState> liveDataScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsPolicyDetailViewModel$contentState$1$1 termsPolicyDetailViewModel$contentState$1$1 = (TermsPolicyDetailViewModel$contentState$1$1) create(liveDataScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            termsPolicyDetailViewModel$contentState$1$1.invokeSuspend(unit);
            throw null;
        }
        Object objInvokeSuspend = termsPolicyDetailViewModel$contentState$1$1.invokeSuspend(unit);
        int i4 = ColorUtilsCompanion + 67;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        TermsPolicyDetailViewModel$contentState$1$1 termsPolicyDetailViewModel$contentState$1$1 = new TermsPolicyDetailViewModel$contentState$1$1(this.ColorUtils, this.IsEnabledMessage, continuation);
        termsPolicyDetailViewModel$contentState$1$1.IsEnabledMessageCompanion = obj;
        TermsPolicyDetailViewModel$contentState$1$1 termsPolicyDetailViewModel$contentState$1$12 = termsPolicyDetailViewModel$contentState$1$1;
        int i2 = ToggleMessageCompanion + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return termsPolicyDetailViewModel$contentState$1$12;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TermsPolicyDetailViewModel$contentState$1$1(TermsPolicyDetailViewModel termsPolicyDetailViewModel, Integer num, Continuation<? super TermsPolicyDetailViewModel$contentState$1$1> continuation) {
        super(2, continuation);
        this.ColorUtils = termsPolicyDetailViewModel;
        this.IsEnabledMessage = num;
    }
}
