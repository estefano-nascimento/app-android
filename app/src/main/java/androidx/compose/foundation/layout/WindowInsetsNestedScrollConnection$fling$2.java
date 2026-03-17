package androidx.compose.foundation.layout;

import android.view.WindowInsetsAnimationController;
import androidx.compose.animation.core.SuspendAnimationKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowInsetsConnection.android.kt", FlutterError = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {364}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class WindowInsetsNestedScrollConnection$fling$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ WindowInsetsAnimationController ColorUtilsCompanion;
    final /* synthetic */ Ref.FloatRef FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ float IsEnabledMessageCompanion;
    final /* synthetic */ int Messages_gKt;
    final /* synthetic */ boolean ToggleMessage;
    int ToggleMessageCompanion;
    final /* synthetic */ SplineBasedFloatDecayAnimationSpec WakelockPlusApi;
    final /* synthetic */ WindowInsetsNestedScrollConnection WakelockPlusApiCompanion;
    private /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "WindowInsetsConnection.android.kt", FlutterError = "androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$fling$2$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {348}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WindowInsetsAnimationController ColorUtils;
        final /* synthetic */ Ref.FloatRef ColorUtilsCompanion;
        final /* synthetic */ int FlutterError;
        final /* synthetic */ float IsEnabledMessage;
        final /* synthetic */ int IsEnabledMessageCompanion;
        final /* synthetic */ SplineBasedFloatDecayAnimationSpec Messages_gKt;
        final /* synthetic */ boolean ToggleMessage;
        final /* synthetic */ int ToggleMessageCompanion;
        int WakelockPlusApi;
        final /* synthetic */ WindowInsetsNestedScrollConnection WakelockPlusApiCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.WakelockPlusApi;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                float f = this.IsEnabledMessageCompanion;
                float f2 = this.IsEnabledMessage;
                SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec = this.Messages_gKt;
                final int i2 = this.FlutterError;
                final int i3 = this.ToggleMessageCompanion;
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = this.WakelockPlusApiCompanion;
                final Ref.FloatRef floatRef = this.ColorUtilsCompanion;
                final WindowInsetsAnimationController windowInsetsAnimationController = this.ColorUtils;
                final boolean z = this.ToggleMessage;
                this.WakelockPlusApi = 1;
                if (SuspendAnimationKt.ColorUtilsCompanion(f, f2, splineBasedFloatDecayAnimationSpec, new Function2<Float, Float, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.fling.2.1.1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Float f3, Float f4) {
                        ColorUtils(f3.floatValue(), f4.floatValue());
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(float f3, float f4) {
                        float f5 = i2;
                        if (f3 <= i3 && f5 <= f3) {
                            WindowInsetsNestedScrollConnection.ColorUtils(windowInsetsNestedScrollConnection, f3);
                            return;
                        }
                        floatRef.element = f4;
                        windowInsetsAnimationController.finish(z);
                        windowInsetsNestedScrollConnection.IsEnabledMessageCompanion = null;
                        Job job = windowInsetsNestedScrollConnection.IsEnabledMessage;
                        if (job != null) {
                            job.cancel((CancellationException) new WindowInsetsAnimationCancelledException());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }
                }, this) == coroutine_suspended) {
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
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.Messages_gKt, this.FlutterError, this.ToggleMessageCompanion, this.WakelockPlusApiCompanion, this.ColorUtilsCompanion, this.ColorUtils, this.ToggleMessage, continuation);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, float f, SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec, int i2, int i3, WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = i;
            this.IsEnabledMessage = f;
            this.Messages_gKt = splineBasedFloatDecayAnimationSpec;
            this.FlutterError = i2;
            this.ToggleMessageCompanion = i3;
            this.WakelockPlusApiCompanion = windowInsetsNestedScrollConnection;
            this.ColorUtilsCompanion = floatRef;
            this.ColorUtils = windowInsetsAnimationController;
            this.ToggleMessage = z;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ToggleMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanion.IsEnabledMessage = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(this.ColorUtils, this.IsEnabledMessageCompanion, this.WakelockPlusApi, this.IsEnabledMessage, this.Messages_gKt, this.WakelockPlusApiCompanion, this.FlutterError, this.ColorUtilsCompanion, this.ToggleMessage, null), 3, null);
            Job job = this.WakelockPlusApiCompanion.IsEnabledMessage;
            if (job != null) {
                this.ToggleMessageCompanion = 1;
                if (job.join(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.WakelockPlusApiCompanion.IsEnabledMessage = null;
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WindowInsetsNestedScrollConnection$fling$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WindowInsetsNestedScrollConnection$fling$2 windowInsetsNestedScrollConnection$fling$2 = new WindowInsetsNestedScrollConnection$fling$2(this.WakelockPlusApiCompanion, this.ColorUtils, this.IsEnabledMessageCompanion, this.WakelockPlusApi, this.IsEnabledMessage, this.Messages_gKt, this.FlutterError, this.ColorUtilsCompanion, this.ToggleMessage, continuation);
        windowInsetsNestedScrollConnection$fling$2.WakelockPlusApiCompanionExternalSyntheticLambda0 = obj;
        return windowInsetsNestedScrollConnection$fling$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WindowInsetsNestedScrollConnection$fling$2(WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection, int i, float f, SplineBasedFloatDecayAnimationSpec splineBasedFloatDecayAnimationSpec, int i2, int i3, Ref.FloatRef floatRef, WindowInsetsAnimationController windowInsetsAnimationController, boolean z, Continuation<? super WindowInsetsNestedScrollConnection$fling$2> continuation) {
        super(2, continuation);
        this.WakelockPlusApiCompanion = windowInsetsNestedScrollConnection;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = f;
        this.WakelockPlusApi = splineBasedFloatDecayAnimationSpec;
        this.IsEnabledMessage = i2;
        this.Messages_gKt = i3;
        this.FlutterError = floatRef;
        this.ColorUtilsCompanion = windowInsetsAnimationController;
        this.ToggleMessage = z;
    }
}
