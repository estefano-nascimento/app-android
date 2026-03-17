package br.com.xpinc.pix.withdraw.search.domain.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.financecomponenents.ScreenState;
import br.com.xpinc.pix.withdraw.search.domain.presentation.model.PixWithdrawStateVO;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {2, 0, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawSearchViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchViewModel$loadStates$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {107}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixWithdrawSearchViewModel$loadStates$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ PixWithdrawSearchViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.FlutterError;
            CoroutineDispatcher coroutineDispatcherColorUtils = PixWithdrawSearchViewModel.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion).ColorUtils();
            this.IsEnabledMessage = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixWithdrawSearchViewModel$loadStates$1$invokeSuspend$$inlined$runOn$1(coroutineScope, PixWithdrawSearchViewModel.ColorUtils(this.IsEnabledMessageCompanion), null, this.IsEnabledMessageCompanion), this);
            if (obj == coroutine_suspended) {
                int i3 = ColorUtilsCompanion + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = ColorUtilsCompanion + 37;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            ResultKt.throwOnFailure(obj);
        }
        Object value = ((Result) obj).getValue();
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel = this.IsEnabledMessageCompanion;
        if (Result.m1879isSuccessimpl(value)) {
            MutableLiveData<List<PixWithdrawStateVO>> mutableLiveDataToggleMessageCompanion = pixWithdrawSearchViewModel.ToggleMessageCompanion();
            int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion2 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            mutableLiveDataToggleMessageCompanion.setValue(((IPixWithdrawSearchUIModel) PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), 1467274926, iIsEnabledMessageCompanion, new Object[]{pixWithdrawSearchViewModel}, -1467274924, iIsEnabledMessageCompanion2)).ColorUtils((List) value));
            int iIsEnabledMessageCompanion3 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion4 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            ((MutableLiveData) PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -237748326, iIsEnabledMessageCompanion3, new Object[]{pixWithdrawSearchViewModel}, 237748329, iIsEnabledMessageCompanion4)).setValue(ScreenState.ColorUtilsCompanion);
        }
        PixWithdrawSearchViewModel pixWithdrawSearchViewModel2 = this.IsEnabledMessageCompanion;
        if (Result.m1875exceptionOrNullimpl(value) != null) {
            pixWithdrawSearchViewModel2.WakelockPlusApi().setValue(Boxing.boxInt(0));
            int iIsEnabledMessageCompanion5 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            int iIsEnabledMessageCompanion6 = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            ((MutableLiveData) PixWithdrawSearchViewModel.ColorUtils(StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), -237748326, iIsEnabledMessageCompanion5, new Object[]{pixWithdrawSearchViewModel2}, 237748329, iIsEnabledMessageCompanion6)).setValue(ScreenState.IsEnabledMessageCompanion);
        }
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessageCompanion(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixWithdrawSearchViewModel$loadStates$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessageCompanion = IsEnabledMessageCompanion(coroutineScope, continuation);
        int i4 = ColorUtilsCompanion + 75;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessageCompanion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawSearchViewModel$loadStates$1 pixWithdrawSearchViewModel$loadStates$1 = new PixWithdrawSearchViewModel$loadStates$1(this.IsEnabledMessageCompanion, continuation);
        pixWithdrawSearchViewModel$loadStates$1.FlutterError = obj;
        PixWithdrawSearchViewModel$loadStates$1 pixWithdrawSearchViewModel$loadStates$12 = pixWithdrawSearchViewModel$loadStates$1;
        int i2 = ColorUtils + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return pixWithdrawSearchViewModel$loadStates$12;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawSearchViewModel$loadStates$1(PixWithdrawSearchViewModel pixWithdrawSearchViewModel, Continuation<? super PixWithdrawSearchViewModel$loadStates$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = pixWithdrawSearchViewModel;
    }
}
