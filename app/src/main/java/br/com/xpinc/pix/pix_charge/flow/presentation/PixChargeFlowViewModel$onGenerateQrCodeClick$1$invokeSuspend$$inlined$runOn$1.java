package br.com.xpinc.pix.pix_charge.flow.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.flow.domain.IPixChargeFlowInteractor;
import br.com.xpinc.pix.pix_charge.flow.domain.model.GenerateQrCodeRequest;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixChargeFlowViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends QrCodeData>>, Object> {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    final /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ PixChargeFlowViewModel IsEnabledMessage;
    final /* synthetic */ IReporter IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtilsCompanion;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 = this;
                IPixChargeFlowInteractor iPixChargeFlowInteractor = (IPixChargeFlowInteractor) PixChargeFlowViewModel.FlutterError(d.g.ColorUtils(), d.g.ColorUtils(), new Object[]{this.IsEnabledMessage}, -240928716, d.g.ColorUtils(), 240928717, d.g.ColorUtils());
                GenerateQrCodeRequest generateQrCodeRequestIsEnabledMessage = PixChargeFlowViewModel.IsEnabledMessage(this.IsEnabledMessage);
                this.ColorUtilsCompanion = 1;
                obj = iPixChargeFlowInteractor.ColorUtils(generateQrCodeRequestIsEnabledMessage, this);
                if (obj == coroutine_suspended) {
                    int i3 = FlutterError + 17;
                    Messages_gKt = i3 % 128;
                    int i4 = i3 % 2;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i5 = FlutterError + 111;
                Messages_gKt = i5 % 128;
                int i6 = i5 % 2;
                ResultKt.throwOnFailure(obj);
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
            int i7 = Messages_gKt + 3;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        } catch (Throwable th) {
            IReporter iReporter = this.IsEnabledMessageCompanion;
            if (iReporter != null) {
                iReporter.FlutterError(th);
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Result resultM1871boximpl = Result.m1871boximpl(objM1872constructorimpl);
        int i9 = FlutterError + 75;
        Messages_gKt = i9 % 128;
        int i10 = i9 % 2;
        return resultM1871boximpl;
    }

    private Object FlutterError(CoroutineScope coroutineScope, Continuation<? super Result<? extends QrCodeData>> continuation) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 = (PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(unit);
            throw null;
        }
        Object objInvokeSuspend = pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(unit);
        int i4 = FlutterError + 47;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return objInvokeSuspend;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends QrCodeData>> continuation) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(coroutineScope, continuation);
        int i4 = Messages_gKt + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1 = new PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1(this.ColorUtils, this.IsEnabledMessageCompanion, continuation, this.IsEnabledMessage);
        int i2 = Messages_gKt + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixChargeFlowViewModel pixChargeFlowViewModel) {
        super(2, continuation);
        this.ColorUtils = obj;
        this.IsEnabledMessageCompanion = iReporter;
        this.IsEnabledMessage = pixChargeFlowViewModel;
    }
}
