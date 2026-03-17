package br.com.xpinc.pix.withdraw.places.presentation;

import br.com.xpinc.financecomponenents.ScreenState;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawPlacesViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel$loadPlaces$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {62}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PixWithdrawPlacesViewModel$loadPlaces$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    final /* synthetic */ PixWithdrawPlacesViewModel ColorUtilsCompanion;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.IsEnabledMessage;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessageCompanion;
            CoroutineDispatcher coroutineDispatcherColorUtils = PixWithdrawPlacesViewModel.IsEnabledMessage(this.ColorUtilsCompanion).ColorUtils();
            this.IsEnabledMessage = 1;
            obj = BuildersKt.IsEnabledMessageCompanion(coroutineDispatcherColorUtils, new PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1(coroutineScope, PixWithdrawPlacesViewModel.IsEnabledMessageCompanion(this.ColorUtilsCompanion), null, this.ColorUtilsCompanion), this);
            if (obj == coroutine_suspended) {
                int i3 = FlutterError + 13;
                int i4 = i3 % 128;
                ColorUtils = i4;
                if (i3 % 2 == 0) {
                    int i5 = 77 / 0;
                }
                int i6 = i4 + 81;
                FlutterError = i6 % 128;
                if (i6 % 2 == 0) {
                    return coroutine_suspended;
                }
                throw null;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Object value = ((Result) obj).getValue();
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel = this.ColorUtilsCompanion;
        if (Result.m1879isSuccessimpl(value)) {
            int i7 = FlutterError + 99;
            ColorUtils = i7 % 128;
            if (i7 % 2 == 0) {
                pixWithdrawPlacesViewModel.FlutterError().setValue(ScreenState.ColorUtilsCompanion);
                pixWithdrawPlacesViewModel.ColorUtilsCompanion().setValue(PixWithdrawPlacesViewModel.ColorUtilsCompanion(pixWithdrawPlacesViewModel).ColorUtilsCompanion((List) value));
                throw null;
            }
            pixWithdrawPlacesViewModel.FlutterError().setValue(ScreenState.ColorUtilsCompanion);
            pixWithdrawPlacesViewModel.ColorUtilsCompanion().setValue(PixWithdrawPlacesViewModel.ColorUtilsCompanion(pixWithdrawPlacesViewModel).ColorUtilsCompanion((List) value));
        }
        PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel2 = this.ColorUtilsCompanion;
        if (Result.m1875exceptionOrNullimpl(value) != null) {
            pixWithdrawPlacesViewModel2.FlutterError().setValue(ScreenState.IsEnabledMessageCompanion);
        }
        return Unit.INSTANCE;
    }

    private Object IsEnabledMessage(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objInvokeSuspend = ((PixWithdrawPlacesViewModel$loadPlaces$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        int i4 = ColorUtils + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return objInvokeSuspend;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = IsEnabledMessage(coroutineScope, continuation);
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return objIsEnabledMessage;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawPlacesViewModel$loadPlaces$1 pixWithdrawPlacesViewModel$loadPlaces$1 = new PixWithdrawPlacesViewModel$loadPlaces$1(this.ColorUtilsCompanion, continuation);
        pixWithdrawPlacesViewModel$loadPlaces$1.IsEnabledMessageCompanion = obj;
        PixWithdrawPlacesViewModel$loadPlaces$1 pixWithdrawPlacesViewModel$loadPlaces$12 = pixWithdrawPlacesViewModel$loadPlaces$1;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawPlacesViewModel$loadPlaces$12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PixWithdrawPlacesViewModel$loadPlaces$1(PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel, Continuation<? super PixWithdrawPlacesViewModel$loadPlaces$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = pixWithdrawPlacesViewModel;
    }
}
