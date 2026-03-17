package br.com.xpinc.pix.withdraw.search.domain.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¨\u0006\u0003"}, d2 = {CoreConstants.Wrapper.Type.REACT_NATIVE, "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Result;", "br/com/xpinc/finance/extensions/FinanceCoroutinesExtKt$runOn$2", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawSearchViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawState>>>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ Object ColorUtils;
    final /* synthetic */ PixWithdrawSearchViewModel FlutterError;
    final /* synthetic */ IReporter IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessageCompanion;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1 pixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1 = this;
                IPixWithdrawSearchInteractor iPixWithdrawSearchInteractorColorUtilsCompanion = PixWithdrawSearchViewModel.ColorUtilsCompanion(this.FlutterError);
                this.IsEnabledMessageCompanion = 1;
                obj = iPixWithdrawSearchInteractorColorUtilsCompanion.IsEnabledMessage(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i3 = ColorUtilsCompanion + 9;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                ResultKt.throwOnFailure(obj);
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
        } catch (Throwable th) {
            IReporter iReporter = this.IsEnabledMessage;
            if (iReporter != null) {
                iReporter.FlutterError(th);
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
            int i5 = WakelockPlusApiCompanion + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return Result.m1871boximpl(objM1872constructorimpl);
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawState>>> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = WakelockPlusApiCompanion + 1;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawState>>> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(coroutineScope, continuation);
        int i4 = WakelockPlusApiCompanion + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1 pixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1 = new PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1(this.ColorUtils, this.IsEnabledMessage, continuation, this.FlutterError);
        int i2 = ColorUtilsCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixWithdrawSearchViewModel pixWithdrawSearchViewModel) {
        super(2, continuation);
        this.ColorUtils = obj;
        this.IsEnabledMessage = iReporter;
        this.FlutterError = pixWithdrawSearchViewModel;
    }
}
