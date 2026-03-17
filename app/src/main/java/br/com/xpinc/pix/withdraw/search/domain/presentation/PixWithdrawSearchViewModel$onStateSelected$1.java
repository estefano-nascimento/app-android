package br.com.xpinc.pix.withdraw.search.domain.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawCityVO;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawSearchViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$onStateSelected$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {107}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixWithdrawSearchViewModel$onStateSelected$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    final /* synthetic */ PixWithdrawStateVO ColorUtils;
    private /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ PixWithdrawSearchViewModel FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        Object obj2 = null;
        if (i2 != 0) {
            int i3 = IsEnabledMessageCompanion + 99;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0 ? i2 != 1 : i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtilsCompanion;
            CoroutineDispatcher coroutineDispatcherColorUtils = PixWithdrawSearchViewModel.IsEnabledMessageCompanion(this.FlutterError).ColorUtils();
            this.IsEnabledMessage = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixWithdrawSearchViewModel$onStateSelected$1$invokeSuspend$$inlined$runOn$1(coroutineScope, PixWithdrawSearchViewModel.ColorUtils(this.FlutterError), null, this.FlutterError, this.ColorUtils), this);
            if (obj == coroutine_suspended) {
                int i4 = WakelockPlusApiCompanion + 79;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return coroutine_suspended;
                }
                obj2.hashCode();
                throw null;
            }
        }
        Object value = ((Result) obj).getValue();
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = this.FlutterError;
        if (Result.m1879isSuccessimpl(value)) {
            MutableLiveData<List<PixWithdrawCityVO>> mutableLiveDataToggleMessage = pixWithdrawSearchViewModel.ToggleMessage();
            int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            mutableLiveDataToggleMessage.setValue(((IPixWithdrawSearchUIModel) PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1467274926, iIsEnabledMessageCompanion, new Object[]{pixWithdrawSearchViewModel}, -1467274924, iIsEnabledMessageCompanion2)).IsEnabledMessageCompanion((List) value));
        }
        Throwable thM1875exceptionOrNullimpl = Result.m1875exceptionOrNullimpl(value);
        if (thM1875exceptionOrNullimpl != null) {
            thM1875exceptionOrNullimpl.printStackTrace();
        }
        Unit unit = Unit.INSTANCE;
        int i5 = WakelockPlusApiCompanion + 49;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return unit;
        }
        obj2.hashCode();
        throw null;
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixWithdrawSearchViewModel$onStateSelected$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = IsEnabledMessageCompanion + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Unit> continuation2 = continuation;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(coroutineScope2, continuation2);
            obj.hashCode();
            throw null;
        }
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope2, continuation2);
        int i3 = IsEnabledMessageCompanion + 117;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return objIsEnabledMessageCompanion;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawSearchViewModel$onStateSelected$1 pixWithdrawSearchViewModel$onStateSelected$1 = new PixWithdrawSearchViewModel$onStateSelected$1(this.FlutterError, this.ColorUtils, continuation);
        pixWithdrawSearchViewModel$onStateSelected$1.ColorUtilsCompanion = obj;
        PixWithdrawSearchViewModel$onStateSelected$1 pixWithdrawSearchViewModel$onStateSelected$12 = pixWithdrawSearchViewModel$onStateSelected$1;
        int i2 = WakelockPlusApiCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchViewModel$onStateSelected$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawSearchViewModel$onStateSelected$1(PixWithdrawSearchViewModel pixWithdrawSearchViewModel, PixWithdrawStateVO pixWithdrawStateVO, Continuation<? super PixWithdrawSearchViewModel$onStateSelected$1> continuation) {
        super(2, continuation);
        this.FlutterError = pixWithdrawSearchViewModel;
        this.ColorUtils = pixWithdrawStateVO;
    }
}
