package br.com.xpinc.pix.withdraw.search.domain.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawSearchViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawCity>>>, Object> {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;
    int ColorUtils;
    final /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ PixWithdrawStateVO FlutterError;
    final /* synthetic */ IReporter IsEnabledMessage;
    final /* synthetic */ PixWithdrawSearchViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.ColorUtils;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1 pixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1 = this;
                IPixWithdrawSearchInteractor iPixWithdrawSearchInteractorColorUtilsCompanion = PixWithdrawSearchViewModel.ColorUtilsCompanion(this.IsEnabledMessageCompanion);
                String state = this.FlutterError.getState();
                this.ColorUtils = 1;
                obj = iPixWithdrawSearchInteractorColorUtilsCompanion.ColorUtils(state, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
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
        }
        Result resultM1871boximpl = Result.m1871boximpl(objM1872constructorimpl);
        int i5 = ToggleMessageCompanion + 31;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return resultM1871boximpl;
        }
        throw null;
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawCity>>> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawCity>>> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope, continuation);
        int i4 = WakelockPlusApiCompanion + 45;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtilsCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1 pixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1 = new PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1(this.ColorUtilsCompanion, this.IsEnabledMessage, continuation, this.IsEnabledMessageCompanion, this.FlutterError);
        int i2 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixWithdrawSearchViewModel pixWithdrawSearchViewModel, PixWithdrawStateVO pixWithdrawStateVO) {
        super(2, continuation);
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage = iReporter;
        this.IsEnabledMessageCompanion = pixWithdrawSearchViewModel;
        this.FlutterError = pixWithdrawStateVO;
    }
}
