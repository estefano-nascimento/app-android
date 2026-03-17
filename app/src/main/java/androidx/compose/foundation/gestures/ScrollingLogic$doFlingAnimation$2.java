package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Scrollable.kt", FlutterError = "androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {844}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ScrollingLogic$doFlingAnimation$2 extends SuspendLambda implements Function2<ScrollScope, Continuation<? super Unit>, Object> {
    long ColorUtils;
    Object ColorUtilsCompanion;
    final /* synthetic */ Ref.LongRef FlutterError;
    Object IsEnabledMessage;
    final /* synthetic */ long IsEnabledMessageCompanion;
    final /* synthetic */ ScrollingLogic ToggleMessageCompanion;
    int WakelockPlusApi;
    private /* synthetic */ Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ScrollingLogic scrollingLogic;
        Ref.LongRef longRef;
        ScrollingLogic scrollingLogic2;
        long j;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.WakelockPlusApi;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final ScrollScope scrollScope = (ScrollScope) this.WakelockPlusApiCompanion;
            final ScrollingLogic scrollingLogic3 = this.ToggleMessageCompanion;
            final Function1<Offset, Offset> function1 = new Function1<Offset, Offset>() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$outerScopeScroll$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Offset invoke(Offset offset) {
                    return Offset.ColorUtilsCompanion(FlutterError(offset.ColorUtils));
                }

                public final long FlutterError(long j2) {
                    ScrollingLogic scrollingLogic4 = scrollingLogic3;
                    ScrollScope scrollScope2 = scrollScope;
                    if (scrollingLogic4.ToggleMessageCompanion) {
                        j2 = Offset.IsEnabledMessageCompanion(j2, -1.0f);
                    }
                    NestedScrollSource.Companion companion = NestedScrollSource.INSTANCE;
                    long jColorUtilsCompanion = scrollingLogic4.ColorUtilsCompanion(scrollScope2, j2, NestedScrollSource.Companion.FlutterError());
                    return scrollingLogic4.ToggleMessageCompanion ? Offset.IsEnabledMessageCompanion(jColorUtilsCompanion, -1.0f) : jColorUtilsCompanion;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            final ScrollingLogic scrollingLogic4 = this.ToggleMessageCompanion;
            ScrollScope scrollScope2 = new ScrollScope() { // from class: androidx.compose.foundation.gestures.ScrollingLogic$doFlingAnimation$2$scope$1
                @Override // androidx.compose.foundation.gestures.ScrollScope
                public final float IsEnabledMessageCompanion(float p0) {
                    ScrollingLogic scrollingLogic5 = scrollingLogic4;
                    long j2 = function1.invoke(Offset.ColorUtilsCompanion(scrollingLogic5.IsEnabledMessageCompanion(p0))).ColorUtils;
                    return scrollingLogic5.IsEnabledMessageCompanion == Orientation.Horizontal ? Offset.ToggleMessage(j2) : Offset.Messages_gKt(j2);
                }
            };
            scrollingLogic = this.ToggleMessageCompanion;
            longRef = this.FlutterError;
            long j2 = this.IsEnabledMessageCompanion;
            FlingBehavior flingBehavior = scrollingLogic.IsEnabledMessage;
            long j3 = longRef.element;
            ScrollScope scrollScope3 = scrollScope2;
            float fIsEnabledMessageCompanion = scrollingLogic.IsEnabledMessageCompanion == Orientation.Horizontal ? Velocity.IsEnabledMessageCompanion(j2) : Velocity.IsEnabledMessage(j2);
            if (scrollingLogic.ToggleMessageCompanion) {
                fIsEnabledMessageCompanion *= -1.0f;
            }
            this.WakelockPlusApiCompanion = scrollingLogic;
            this.IsEnabledMessage = scrollingLogic;
            this.ColorUtilsCompanion = longRef;
            this.ColorUtils = j3;
            this.WakelockPlusApi = 1;
            obj = flingBehavior.IsEnabledMessageCompanion(scrollScope3, fIsEnabledMessageCompanion, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            scrollingLogic2 = scrollingLogic;
            j = j3;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = this.ColorUtils;
            longRef = (Ref.LongRef) this.ColorUtilsCompanion;
            scrollingLogic = (ScrollingLogic) this.IsEnabledMessage;
            scrollingLogic2 = (ScrollingLogic) this.WakelockPlusApiCompanion;
            ResultKt.throwOnFailure(obj);
        }
        float fFloatValue = ((Number) obj).floatValue();
        if (scrollingLogic2.ToggleMessageCompanion) {
            fFloatValue *= -1.0f;
        }
        longRef.element = scrollingLogic.IsEnabledMessageCompanion == Orientation.Horizontal ? Velocity.ColorUtils(j, fFloatValue, 0.0f, 2) : Velocity.ColorUtils(j, 0.0f, fFloatValue, 1);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(ScrollScope scrollScope, Continuation<? super Unit> continuation) {
        return ((ScrollingLogic$doFlingAnimation$2) create(scrollScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ScrollingLogic$doFlingAnimation$2 scrollingLogic$doFlingAnimation$2 = new ScrollingLogic$doFlingAnimation$2(this.ToggleMessageCompanion, this.FlutterError, this.IsEnabledMessageCompanion, continuation);
        scrollingLogic$doFlingAnimation$2.WakelockPlusApiCompanion = obj;
        return scrollingLogic$doFlingAnimation$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ScrollingLogic$doFlingAnimation$2(ScrollingLogic scrollingLogic, Ref.LongRef longRef, long j, Continuation<? super ScrollingLogic$doFlingAnimation$2> continuation) {
        super(2, continuation);
        this.ToggleMessageCompanion = scrollingLogic;
        this.FlutterError = longRef;
        this.IsEnabledMessageCompanion = j;
    }
}
