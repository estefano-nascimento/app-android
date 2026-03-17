package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.SuspendAnimationKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\u008a@"}, d2 = {"Landroidx/compose/material3/AnchoredDragScope;", "Landroidx/compose/material3/DraggableAnchors;", "Landroidx/compose/material3/DrawerValue;", "anchors", "latestTarget", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "NavigationDrawer.kt", FlutterError = "androidx.compose.material3.DrawerState$animateTo$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {246}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DrawerState$animateTo$3 extends SuspendLambda implements Function4<AnchoredDragScope, DraggableAnchors<DrawerValue>, DrawerValue, Continuation<? super Unit>, Object> {
    final /* synthetic */ float ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    int FlutterError;
    final /* synthetic */ AnimationSpec<Float> IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;
    final /* synthetic */ DrawerState WakelockPlusApi;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final AnchoredDragScope anchoredDragScope = (AnchoredDragScope) this.WakelockPlusApiCompanion;
            float fColorUtilsCompanion = ((DraggableAnchors) this.ColorUtilsCompanion).ColorUtilsCompanion((DrawerValue) this.IsEnabledMessageCompanion);
            if (!Float.isNaN(fColorUtilsCompanion)) {
                final Ref.FloatRef floatRef = new Ref.FloatRef();
                floatRef.element = Float.isNaN(this.WakelockPlusApi.ColorUtils.WakelockPlusApiCompanion()) ? 0.0f : this.WakelockPlusApi.ColorUtils.WakelockPlusApiCompanion();
                this.WakelockPlusApiCompanion = null;
                this.ColorUtilsCompanion = null;
                this.FlutterError = 1;
                if (SuspendAnimationKt.IsEnabledMessageCompanion(floatRef.element, fColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage, new Function2<Float, Float, Unit>() { // from class: androidx.compose.material3.DrawerState$animateTo$3.1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Float f, Float f2) {
                        IsEnabledMessage(f.floatValue(), f2.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(float f, float f2) {
                        anchoredDragScope.IsEnabledMessage(f, f2);
                        floatRef.element = f;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }
                }, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function4
    public final /* synthetic */ Object invoke(AnchoredDragScope anchoredDragScope, DraggableAnchors<DrawerValue> draggableAnchors, DrawerValue drawerValue, Continuation<? super Unit> continuation) {
        DrawerState$animateTo$3 drawerState$animateTo$3 = new DrawerState$animateTo$3(this.WakelockPlusApi, this.ColorUtils, this.IsEnabledMessage, continuation);
        drawerState$animateTo$3.WakelockPlusApiCompanion = anchoredDragScope;
        drawerState$animateTo$3.ColorUtilsCompanion = draggableAnchors;
        drawerState$animateTo$3.IsEnabledMessageCompanion = drawerValue;
        return drawerState$animateTo$3.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DrawerState$animateTo$3(DrawerState drawerState, float f, AnimationSpec<Float> animationSpec, Continuation<? super DrawerState$animateTo$3> continuation) {
        super(4, continuation);
        this.WakelockPlusApi = drawerState;
        this.ColorUtils = f;
        this.IsEnabledMessage = animationSpec;
    }
}
