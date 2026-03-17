package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowInsetsConnection.android.kt", FlutterError = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class WindowInsetsNestedScrollConnection$fling$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ WindowInsetsAnimationController FlutterError;
    final /* synthetic */ float IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    final /* synthetic */ WindowInsetsNestedScrollConnection ToggleMessage;
    int ToggleMessageCompanion;
    private /* synthetic */ Object WakelockPlusApi;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowInsetsConnection.android.kt", FlutterError = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$3$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {374}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int ColorUtils;
        final /* synthetic */ int ColorUtilsCompanion;
        final /* synthetic */ float FlutterError;
        final /* synthetic */ boolean IsEnabledMessage;
        final /* synthetic */ WindowInsetsAnimationController IsEnabledMessageCompanion;
        final /* synthetic */ WindowInsetsNestedScrollConnection ToggleMessageCompanion;
        int WakelockPlusApiCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.WakelockPlusApiCompanion;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Animatable animatableFlutterError = AnimatableKt.FlutterError(this.ColorUtilsCompanion);
                Float fBoxFloat = Boxing.boxFloat(this.ColorUtils);
                Float fBoxFloat2 = Boxing.boxFloat(this.FlutterError);
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.ToggleMessageCompanion;
                this.WakelockPlusApiCompanion = 1;
                if (Animatable.FlutterError(animatableFlutterError, fBoxFloat, null, fBoxFloat2, new Function1<Animatable<Float, AnimationVector1D>, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.3.1.1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Animatable<Float, AnimationVector1D> animatable) {
                        IsEnabledMessageCompanion(animatable);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(Animatable<Float, AnimationVector1D> animatable) {
                        WindowInsetsNestedScrollConnection.ColorUtils(windowInsetsNestedScrollConnection, ((Number) animatable.ColorUtils.getIsEnabledMessage()).floatValue());
                    }

                    {
                        super(1);
                    }
                }, this, 2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.IsEnabledMessageCompanion.finish(this.IsEnabledMessage);
            this.ToggleMessageCompanion.IsEnabledMessageCompanion = null;
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.ColorUtilsCompanion, this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ToggleMessageCompanion, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, int i2, float f, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.ColorUtilsCompanion = i;
            this.ColorUtils = i2;
            this.FlutterError = f;
            this.IsEnabledMessageCompanion = windowInsetsAnimationController;
            this.IsEnabledMessage = z;
            this.ToggleMessageCompanion = windowInsetsNestedScrollConnection;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.ToggleMessageCompanion == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.WakelockPlusApi;
            this.ToggleMessage.IsEnabledMessage = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, this.ToggleMessage, null), 3, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WindowInsetsNestedScrollConnection$fling$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WindowInsetsNestedScrollConnection$fling$3 windowInsetsNestedScrollConnection$fling$3 = new WindowInsetsNestedScrollConnection$fling$3(this.ToggleMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils, continuation);
        windowInsetsNestedScrollConnection$fling$3.WakelockPlusApi = obj;
        return windowInsetsNestedScrollConnection$fling$3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$3(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, int i, int i2, float f, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, Continuation<? super WindowInsetsNestedScrollConnection$fling$3> continuation) {
        super(2, continuation);
        this.ToggleMessage = windowInsetsNestedScrollConnection;
        this.ColorUtilsCompanion = i;
        this.IsEnabledMessageCompanion = i2;
        this.IsEnabledMessage = f;
        this.FlutterError = windowInsetsAnimationController;
        this.ColorUtils = z;
    }
}
