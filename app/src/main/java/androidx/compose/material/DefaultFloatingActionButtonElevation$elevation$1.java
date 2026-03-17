package androidx.compose.material;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "FloatingActionButton.kt", FlutterError = "androidx.compose.material.DefaultFloatingActionButtonElevation$elevation$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {281}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DefaultFloatingActionButtonElevation$elevation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DefaultFloatingActionButtonElevation ColorUtils;
    int FlutterError;
    final /* synthetic */ FloatingActionButtonElevationAnimatable IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = this.IsEnabledMessage;
            float f = this.ColorUtils.ColorUtils;
            float f2 = this.ColorUtils.ColorUtilsCompanion;
            float f3 = this.ColorUtils.IsEnabledMessageCompanion;
            float f4 = this.ColorUtils.FlutterError;
            this.FlutterError = 1;
            floatingActionButtonElevationAnimatable.IsEnabledMessage = f;
            floatingActionButtonElevationAnimatable.WakelockPlusApiCompanion = f2;
            floatingActionButtonElevationAnimatable.FlutterError = f3;
            floatingActionButtonElevationAnimatable.ColorUtilsCompanion = f4;
            Object objIsEnabledMessage = floatingActionButtonElevationAnimatable.IsEnabledMessage(this);
            if (objIsEnabledMessage != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objIsEnabledMessage = Unit.INSTANCE;
            }
            if (objIsEnabledMessage == coroutine_suspended) {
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
        return ((DefaultFloatingActionButtonElevation$elevation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultFloatingActionButtonElevation$elevation$1(this.IsEnabledMessage, this.ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DefaultFloatingActionButtonElevation$elevation$1(FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable, DefaultFloatingActionButtonElevation defaultFloatingActionButtonElevation, Continuation<? super DefaultFloatingActionButtonElevation$elevation$1> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = floatingActionButtonElevationAnimatable;
        this.ColorUtils = defaultFloatingActionButtonElevation;
    }
}
