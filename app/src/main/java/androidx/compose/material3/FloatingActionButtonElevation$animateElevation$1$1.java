package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FloatingActionButton.kt", FlutterError = "androidx.compose.material3.FloatingActionButtonElevation$animateElevation$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {509}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class FloatingActionButtonElevation$animateElevation$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ FloatingActionButtonElevationAnimatable ColorUtilsCompanion;
    final /* synthetic */ FloatingActionButtonElevation FlutterError;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = this.ColorUtilsCompanion;
            float f = this.FlutterError.ColorUtils;
            float f2 = this.FlutterError.FlutterError;
            float f3 = this.FlutterError.IsEnabledMessage;
            float f4 = this.FlutterError.IsEnabledMessageCompanion;
            this.IsEnabledMessage = 1;
            floatingActionButtonElevationAnimatable.FlutterError = f;
            floatingActionButtonElevationAnimatable.ToggleMessageCompanion = f2;
            floatingActionButtonElevationAnimatable.ColorUtils = f3;
            floatingActionButtonElevationAnimatable.IsEnabledMessage = f4;
            Object objColorUtilsCompanion = floatingActionButtonElevationAnimatable.ColorUtilsCompanion(this);
            if (objColorUtilsCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objColorUtilsCompanion = Unit.INSTANCE;
            }
            if (objColorUtilsCompanion == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((FloatingActionButtonElevation$animateElevation$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FloatingActionButtonElevation$animateElevation$1$1(this.ColorUtilsCompanion, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FloatingActionButtonElevation$animateElevation$1$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, FloatingActionButtonElevation floatingActionButtonElevation, Continuation<? super FloatingActionButtonElevation$animateElevation$1$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = floatingActionButtonElevationAnimatable;
        this.FlutterError = floatingActionButtonElevation;
    }
}
