package androidx.compose.foundation.gestures;

import androidx.compose.ui.unit.Velocity;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Landroidx/compose/ui/unit/Velocity;", "velocity", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.DraggableKt$draggable$5", IsEnabledMessage = {}, IsEnabledMessageCompanion = {DatastoreTestTrace.FirestoreV1Action.MATCHING_DOCUMENTS_FIELD_NUMBER}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DraggableKt$draggable$5 extends SuspendLambda implements Function3<CoroutineScope, Velocity, Continuation<? super Unit>, Object> {
    final /* synthetic */ Orientation ColorUtils;
    int ColorUtilsCompanion;
    /* synthetic */ long FlutterError;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.IsEnabledMessage;
            long j = this.FlutterError;
            Function3<CoroutineScope, Float, Continuation<? super Unit>, Object> function3 = this.IsEnabledMessageCompanion;
            Float fBoxFloat = Boxing.boxFloat(DraggableKt.FlutterError(j, this.ColorUtils));
            this.ColorUtilsCompanion = 1;
            if (function3.invoke(coroutineScope, fBoxFloat, this) == coroutine_suspended) {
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

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Velocity velocity, Continuation<? super Unit> continuation) {
        long j = velocity.IsEnabledMessage;
        DraggableKt$draggable$5 draggableKt$draggable$5 = new DraggableKt$draggable$5(this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
        draggableKt$draggable$5.IsEnabledMessage = coroutineScope;
        draggableKt$draggable$5.FlutterError = j;
        return draggableKt$draggable$5.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DraggableKt$draggable$5(Function3<? super CoroutineScope, ? super Float, ? super Continuation<? super Unit>, ? extends Object> function3, Orientation orientation, Continuation<? super DraggableKt$draggable$5> continuation) {
        super(3, continuation);
        this.IsEnabledMessageCompanion = function3;
        this.ColorUtils = orientation;
    }
}
