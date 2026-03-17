package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.financecomponenents.success.base.BaseExpandedReceiptState;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixReceiptExpandedViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel$getPixPaymentReceipt$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {87}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixReceiptExpandedViewModel$getPixPaymentReceipt$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private /* synthetic */ Object ColorUtils;
    final /* synthetic */ PixReceiptExpandedViewModel FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<Integer> mutableLiveDataWakelockPlusApi;
        int i = 2;
        int i2 = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0 ? i3 != 1 : i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtils;
            this.FlutterError.WakelockPlusApi().setValue(Boxing.boxInt(1));
            CoroutineDispatcher coroutineDispatcherColorUtils = PixReceiptExpandedViewModel.IsEnabledMessage(this.FlutterError).ColorUtils();
            this.IsEnabledMessage = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1(coroutineScope, PixReceiptExpandedViewModel.ColorUtilsCompanion(this.FlutterError), null, this.FlutterError), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Object value = ((Result) obj).getValue();
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel = this.FlutterError;
        if (Result.m1879isSuccessimpl(value)) {
            pixReceiptExpandedViewModel.ToggleMessage().setValue(new BaseExpandedReceiptState.PopulateView(PixReceiptExpandedViewModel.IsEnabledMessageCompanion(pixReceiptExpandedViewModel).ColorUtilsCompanion((PixReceipt) value)));
            pixReceiptExpandedViewModel.WakelockPlusApi().setValue(Boxing.boxInt(0));
        }
        PixReceiptExpandedViewModel pixReceiptExpandedViewModel2 = this.FlutterError;
        if (Result.m1875exceptionOrNullimpl(value) != null) {
            int i5 = ColorUtilsCompanion + 89;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                mutableLiveDataWakelockPlusApi = pixReceiptExpandedViewModel2.WakelockPlusApi();
                i = 5;
            } else {
                mutableLiveDataWakelockPlusApi = pixReceiptExpandedViewModel2.WakelockPlusApi();
            }
            mutableLiveDataWakelockPlusApi.setValue(Boxing.boxInt(i));
        }
        return Unit.INSTANCE;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixReceiptExpandedViewModel$getPixPaymentReceipt$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(coroutineScope, continuation);
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 56 / 0;
        }
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixReceiptExpandedViewModel$getPixPaymentReceipt$1 pixReceiptExpandedViewModel$getPixPaymentReceipt$1 = new PixReceiptExpandedViewModel$getPixPaymentReceipt$1(this.FlutterError, continuation);
        pixReceiptExpandedViewModel$getPixPaymentReceipt$1.ColorUtils = obj;
        PixReceiptExpandedViewModel$getPixPaymentReceipt$1 pixReceiptExpandedViewModel$getPixPaymentReceipt$12 = pixReceiptExpandedViewModel$getPixPaymentReceipt$1;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pixReceiptExpandedViewModel$getPixPaymentReceipt$12;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixReceiptExpandedViewModel$getPixPaymentReceipt$1(PixReceiptExpandedViewModel pixReceiptExpandedViewModel, Continuation<? super PixReceiptExpandedViewModel$getPixPaymentReceipt$1> continuation) {
        super(2, continuation);
        this.FlutterError = pixReceiptExpandedViewModel;
    }
}
