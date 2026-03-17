package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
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
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {684}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class MouseWheelScrollNode$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ScrollingLogic ColorUtils;
    int FlutterError;
    final /* synthetic */ long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.MouseWheelScrollNode$1$1$2$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long ColorUtils;
        int FlutterError;
        private /* synthetic */ Object IsEnabledMessage;
        final /* synthetic */ ScrollingLogic IsEnabledMessageCompanion;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.FlutterError == 0) {
                ResultKt.throwOnFailure(obj);
                ScrollScope scrollScope = (ScrollScope) this.IsEnabledMessage;
                ScrollingLogic scrollingLogic = this.IsEnabledMessageCompanion;
                long j = this.ColorUtils;
                NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
                scrollingLogic.ColorUtilsCompanion(scrollScope, j, NestedScrollSource.Companion.IsEnabledMessageCompanion());
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.IsEnabledMessageCompanion, this.ColorUtils, continuation);
            anonymousClass1.IsEnabledMessage = obj;
            return anonymousClass1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(ScrollingLogic scrollingLogic, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.IsEnabledMessageCompanion = scrollingLogic;
            this.ColorUtils = j;
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.FlutterError = 1;
            if (this.ColorUtils.WakelockPlusApi.ColorUtilsCompanion(MutatePriority.UserInput, new AnonymousClass1(this.ColorUtils, this.IsEnabledMessageCompanion, null), this) == coroutine_suspended) {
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
        return ((MouseWheelScrollNode$1$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MouseWheelScrollNode$1$1$2$1$1(this.ColorUtils, this.IsEnabledMessageCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MouseWheelScrollNode$1$1$2$1$1(ScrollingLogic scrollingLogic, long j, Continuation<? super MouseWheelScrollNode$1$1$2$1$1> continuation) {
        super(2, continuation);
        this.ColorUtils = scrollingLogic;
        this.IsEnabledMessageCompanion = j;
    }
}
