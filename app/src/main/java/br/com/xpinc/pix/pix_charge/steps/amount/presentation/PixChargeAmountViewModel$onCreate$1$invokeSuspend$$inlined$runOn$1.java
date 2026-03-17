package br.com.xpinc.pix.pix_charge.steps.amount.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.IPixChargeAmountInteractor;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.model.PixKeyDropdownItem;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixChargeAmountViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_charge.steps.amount.presentation.PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PixKeyDropdownItem>>>, Object> {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    final /* synthetic */ PixChargeAmountViewModel ColorUtils;
    final /* synthetic */ Object ColorUtilsCompanion;
    final /* synthetic */ IReporter FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 = this;
                IPixChargeAmountInteractor iPixChargeAmountInteractorFlutterError = PixChargeAmountViewModel.FlutterError(this.ColorUtils);
                this.IsEnabledMessage = 1;
                obj = iPixChargeAmountInteractorFlutterError.IsEnabledMessageCompanion(this);
                if (obj == coroutine_suspended) {
                    int i3 = IsEnabledMessageCompanion + 19;
                    ToggleMessage = i3 % 128;
                    int i4 = i3 % 2;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = ToggleMessage + 111;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                ResultKt.throwOnFailure(obj);
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
        } catch (Throwable th) {
            IReporter iReporter = this.FlutterError;
            if (iReporter != null) {
                iReporter.FlutterError(th);
                int i7 = ToggleMessage + 41;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        return Result.m1871boximpl(objM1872constructorimpl);
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixKeyDropdownItem>>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 = (PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(unit);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Object objInvokeSuspend = pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(unit);
        int i4 = IsEnabledMessageCompanion + 107;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixKeyDropdownItem>>> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ToggleMessage = i2 % 128;
        CoroutineScope coroutineScope2 = coroutineScope;
        Continuation<? super Result<? extends List<? extends PixKeyDropdownItem>>> continuation2 = continuation;
        if (i2 % 2 != 0) {
            return ColorUtils(coroutineScope2, continuation2);
        }
        ColorUtils(coroutineScope2, continuation2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1 = new PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1(this.ColorUtilsCompanion, this.FlutterError, continuation, this.ColorUtils);
        int i2 = IsEnabledMessageCompanion + 99;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixChargeAmountViewModel$onCreate$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixChargeAmountViewModel pixChargeAmountViewModel) {
        super(2, continuation);
        this.ColorUtilsCompanion = obj;
        this.FlutterError = iReporter;
        this.ColorUtils = pixChargeAmountViewModel;
    }
}
