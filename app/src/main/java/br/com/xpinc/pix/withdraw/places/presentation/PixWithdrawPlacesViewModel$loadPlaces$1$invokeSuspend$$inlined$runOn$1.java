package br.com.xpinc.pix.withdraw.places.presentation;

import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.pix.withdraw.places.domain.interactor.IPixWithdrawPlacesInteractor;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "PixWithdrawPlacesViewModel.kt", FlutterError = "br.com.xpinc.pix.withdraw.places.presentation.PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {24}, ToggleMessage = {}, ToggleMessageCompanion = {})
public final class PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawPlaces>>>, Object> {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    final /* synthetic */ IReporter ColorUtils;
    int FlutterError;
    final /* synthetic */ PixWithdrawPlacesViewModel IsEnabledMessage;
    final /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM1872constructorimpl;
        int i = 2 % 2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.FlutterError;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                Result.Companion companion = Result.INSTANCE;
                PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 = this;
                Object[] objArr = {this.IsEnabledMessage};
                IPixWithdrawPlacesInteractor iPixWithdrawPlacesInteractor = (IPixWithdrawPlacesInteractor) PixWithdrawPlacesViewModel.FlutterError(RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), -879896393, 879896394, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), objArr);
                String query = PixWithdrawPlacesViewModel.FlutterError(this.IsEnabledMessage).getQuery();
                boolean zIsPixChangeSelected = PixWithdrawPlacesViewModel.FlutterError(this.IsEnabledMessage).isPixChangeSelected();
                boolean zIsPixWithdrawSelected = PixWithdrawPlacesViewModel.FlutterError(this.IsEnabledMessage).isPixWithdrawSelected();
                String state = PixWithdrawPlacesViewModel.FlutterError(this.IsEnabledMessage).getState();
                String city = PixWithdrawPlacesViewModel.FlutterError(this.IsEnabledMessage).getCity();
                this.FlutterError = 1;
                obj = iPixWithdrawPlacesInteractor.ColorUtilsCompanion(query, zIsPixWithdrawSelected, zIsPixChangeSelected, state, city, this);
                if (obj == coroutine_suspended) {
                    int i3 = ColorUtilsCompanion;
                    int i4 = i3 + 113;
                    ToggleMessage = i4 % 128;
                    int i5 = i4 % 2;
                    int i6 = i3 + 15;
                    ToggleMessage = i6 % 128;
                    int i7 = i6 % 2;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i8 = ColorUtilsCompanion + 41;
                ToggleMessage = i8 % 128;
                if (i8 % 2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    int i9 = 87 / 0;
                } else {
                    ResultKt.throwOnFailure(obj);
                }
            }
            objM1872constructorimpl = Result.m1872constructorimpl(obj);
        } catch (Throwable th) {
            IReporter iReporter = this.ColorUtils;
            if (iReporter != null) {
                iReporter.FlutterError(th);
            }
            Result.Companion companion2 = Result.INSTANCE;
            objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
        }
        Result resultM1871boximpl = Result.m1871boximpl(objM1872constructorimpl);
        int i10 = ToggleMessage + 81;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return resultM1871boximpl;
    }

    private Object ColorUtils(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawPlaces>>> continuation) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 = (PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1) create(coroutineScope, continuation);
        if (i3 == 0) {
            return pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(Unit.INSTANCE);
        }
        int i4 = 27 / 0;
        return pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends List<? extends PixWithdrawPlaces>>> continuation) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 111;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(coroutineScope, continuation);
        int i4 = ToggleMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        int i = 2 % 2;
        PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1 = new PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1(this.IsEnabledMessageCompanion, this.ColorUtils, continuation, this.IsEnabledMessage);
        int i2 = ColorUtilsCompanion + 57;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return pixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1;
        }
        throw null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PixWithdrawPlacesViewModel$loadPlaces$1$invokeSuspend$$inlined$runOn$1(Object obj, IReporter iReporter, Continuation continuation, PixWithdrawPlacesViewModel pixWithdrawPlacesViewModel) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils = iReporter;
        this.IsEnabledMessage = pixWithdrawPlacesViewModel;
    }
}
