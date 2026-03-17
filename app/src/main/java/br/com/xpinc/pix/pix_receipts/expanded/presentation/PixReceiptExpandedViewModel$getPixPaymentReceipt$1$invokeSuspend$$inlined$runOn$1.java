package br.com.xpinc.pix.pix_receipts.expanded.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_receipts.base.domain.IPixReceiptInteractor;
import br.com.xpinc.pix.pix_receipts.base.domain.model.PixReceipt;
import com.adobe.marketing.mobile.internal.CoreConstants;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixReceiptExpandedViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends PixReceipt>>, Object> {
    private static int ColorUtils = 0;
    private static int WakelockPlusApi = 1;
    final /* synthetic */ PixReceiptExpandedViewModel ColorUtilsCompanion;
    final /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ IReporter IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        try {
            if (i2 != 0) {
                int i3 = WakelockPlusApi + 119;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 = this;
                IPixReceiptInteractor iPixReceiptInteractorColorUtils = PixReceiptExpandedViewModel.ColorUtils(this.ColorUtilsCompanion);
                String strFlutterError = PixReceiptExpandedViewModel.FlutterError(this.ColorUtilsCompanion);
                this.IsEnabledMessage = 1;
                obj = iPixReceiptInteractorColorUtils.ColorUtilsCompanion(strFlutterError, this);
                if (obj == coroutine_suspended) {
                    int i5 = ColorUtils + 63;
                    WakelockPlusApi = i5 % 128;
                    int i6 = i5 % 2;
                    return coroutine_suspended;
                }
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
        } catch (Throwable th) {
            IReporter iReporter = this.IsEnabledMessageCompanion;
            if (iReporter != null) {
                iReporter.FlutterError(th);
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m1871boximpl(objM1872constructorimpl);
    }

    private Object ColorUtilsCompanion(CoroutineScope coroutineScope, Continuation<? super Result<? extends PixReceipt>> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 = (PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation);
        if (i3 == 0) {
            return pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(Unit.INSTANCE);
        }
        int i4 = 92 / 0;
        return pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends PixReceipt>> continuation) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 61;
        ColorUtils = i2 % 128;
        Object obj = null;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Result<? extends PixReceipt>> continuation2 = continuation;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(coroutineScope2, continuation2);
            obj.hashCode();
            throw null;
        }
        Object objColorUtilsCompanion = ColorUtilsCompanion(coroutineScope2, continuation2);
        int i3 = ColorUtils + 57;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return objColorUtilsCompanion;
        }
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1 = new PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1(this.FlutterError, this.IsEnabledMessageCompanion, continuation, this.ColorUtilsCompanion);
        int i2 = ColorUtils + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 77 / 0;
        }
        return pixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixReceiptExpandedViewModel$getPixPaymentReceipt$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixReceiptExpandedViewModel pixReceiptExpandedViewModel) {
        super(2, continuation);
        this.FlutterError = obj;
        this.IsEnabledMessageCompanion = iReporter;
        this.ColorUtilsCompanion = pixReceiptExpandedViewModel;
    }
}
