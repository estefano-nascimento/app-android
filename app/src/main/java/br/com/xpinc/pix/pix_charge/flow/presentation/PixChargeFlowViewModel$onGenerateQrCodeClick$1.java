package br.com.xpinc.pix.pix_charge.flow.presentation;

import androidx.view.MutableLiveData;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.pix_charge.flow.domain.model.QrCodeData;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModelState;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixChargeFlowViewModel.kt", FlutterError = "br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowViewModel$onGenerateQrCodeClick$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {85}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixChargeFlowViewModel$onGenerateQrCodeClick$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private /* synthetic */ Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ PixChargeFlowViewModel IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableLiveData<Integer> mutableLiveDataColorUtilsCompanion;
        Integer numBoxInt;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.ColorUtilsCompanion;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.ColorUtils;
            this.IsEnabledMessageCompanion.ColorUtilsCompanion().setValue(Boxing.boxInt(2));
            CoroutineDispatcher coroutineDispatcherColorUtils = PixChargeFlowViewModel.ColorUtils(this.IsEnabledMessageCompanion).ColorUtils();
            Object[] objArr = {this.IsEnabledMessageCompanion};
            int iColorUtils = d.g.ColorUtils();
            int iColorUtils2 = d.g.ColorUtils();
            this.ColorUtilsCompanion = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixChargeFlowViewModel$onGenerateQrCodeClick$1$invokeSuspend$$inlined$runOn$1(coroutineScope, (IReporter) PixChargeFlowViewModel.FlutterError(d.g.ColorUtils(), iColorUtils2, objArr, -2119260499, d.g.ColorUtils(), 2119260499, iColorUtils), null, this.IsEnabledMessageCompanion), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = FlutterError + 119;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                ResultKt.throwOnFailure(obj);
                int i4 = 57 / 0;
            } else {
                ResultKt.throwOnFailure(obj);
            }
        }
        Object value = ((Result) obj).getValue();
        PixChargeFlowViewModel pixChargeFlowViewModel = this.IsEnabledMessageCompanion;
        if (Result.m1879isSuccessimpl(value)) {
            pixChargeFlowViewModel.IsEnabledMessageCompanion().setValue(new PixChargeFlowViewModelState.OnGenerateQrCodeSuccess((QrCodeData) value));
            int i5 = IsEnabledMessage + 125;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 4 / 2;
            }
        }
        PixChargeFlowViewModel pixChargeFlowViewModel2 = this.IsEnabledMessageCompanion;
        if (Result.m1875exceptionOrNullimpl(value) != null) {
            int i7 = FlutterError + 27;
            IsEnabledMessage = i7 % 128;
            if (i7 % 2 != 0) {
                pixChargeFlowViewModel2.IsEnabledMessageCompanion().setValue(PixChargeFlowViewModelState.OnGenerateQrCodeError.INSTANCE);
                mutableLiveDataColorUtilsCompanion = pixChargeFlowViewModel2.ColorUtilsCompanion();
                numBoxInt = Boxing.boxInt(0);
            } else {
                pixChargeFlowViewModel2.IsEnabledMessageCompanion().setValue(PixChargeFlowViewModelState.OnGenerateQrCodeError.INSTANCE);
                mutableLiveDataColorUtilsCompanion = pixChargeFlowViewModel2.ColorUtilsCompanion();
                numBoxInt = Boxing.boxInt(1);
            }
            mutableLiveDataColorUtilsCompanion.setValue(numBoxInt);
        }
        return Unit.INSTANCE;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixChargeFlowViewModel$onGenerateQrCodeClick$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return objInvokeSuspend;
        }
        throw null;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(coroutineScope, continuation);
        int i4 = IsEnabledMessage + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 89 / 0;
        }
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixChargeFlowViewModel$onGenerateQrCodeClick$1 pixChargeFlowViewModel$onGenerateQrCodeClick$1 = new PixChargeFlowViewModel$onGenerateQrCodeClick$1(this.IsEnabledMessageCompanion, continuation);
        pixChargeFlowViewModel$onGenerateQrCodeClick$1.ColorUtils = obj;
        PixChargeFlowViewModel$onGenerateQrCodeClick$1 pixChargeFlowViewModel$onGenerateQrCodeClick$12 = pixChargeFlowViewModel$onGenerateQrCodeClick$1;
        int i2 = FlutterError + 39;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeFlowViewModel$onGenerateQrCodeClick$12;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixChargeFlowViewModel$onGenerateQrCodeClick$1(PixChargeFlowViewModel pixChargeFlowViewModel, Continuation<? super PixChargeFlowViewModel$onGenerateQrCodeClick$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = pixChargeFlowViewModel;
    }
}
