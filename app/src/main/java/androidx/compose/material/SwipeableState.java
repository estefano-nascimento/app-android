package androidx.compose.material;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableKt;
import androidx.compose.foundation.gestures.DraggableState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.dynatrace.android.compose.SwipeableComposeCallback;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u0000 A*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001AB:\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0019\b\u0002\u0010\n\u001a\u0013\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ&\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0005¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u000e\u0010\u0012J8\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00132\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0013H\u0080@¢\u0006\u0004\b\u000e\u0010\u0014J\u0018\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017RC\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00132\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u00138A@AX\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050 8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0018R+\u0010\u0010\u001a\u0013\u0012\t\u0012\u00078\u0000¢\u0006\u0002\b\b\u0012\u0004\u0012\u00020\t0\u00078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0015\u0010$R+\u0010\u001d\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u00008G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0018\u001a\u0004\b\u001d\u0010&\"\u0004\b\u0015\u0010'R\u001a\u0010!\u001a\u00020(8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b%\u0010+R+\u0010)\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\t8G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0018\u001a\u0004\b-\u0010.\"\u0004\b\u000e\u0010/R&\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0013008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010%\u001a\u00020\u00058\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000e\u00103R\u0016\u0010,\u001a\u00020\u00058\u0001@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u001c\u00103R\u0014\u0010-\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0014\u00105\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u0010\u0017R/\u00101\u001a\u0004\u0018\u0001062\b\u0010\u0003\u001a\u0004\u0018\u0001068A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0018\u001a\u0004\b)\u00107\"\u0004\b\u001c\u00108R\u0011\u00104\u001a\u00028\u00008G¢\u0006\u0006\u001a\u0004\b!\u0010&RO\u0010<\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005092\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005098A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010\u0018\u001a\u0004\b\"\u0010:\"\u0004\b\u0015\u0010;R+\u0010@\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00058A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010\u0017\u001a\u0004\b1\u0010>\"\u0004\b\u000e\u0010?"}, d2 = {"Landroidx/compose/material/SwipeableState;", "T", "", "p0", "Landroidx/compose/animation/core/AnimationSpec;", "", "p1", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "", "p2", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationSpec;Lkotlin/jvm/functions/Function1;)V", "", "ColorUtils", "(FLandroidx/compose/animation/core/AnimationSpec;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessage", "(F)F", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "(Ljava/util/Map;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtilsCompanion", "Landroidx/compose/runtime/MutableFloatState;", "Landroidx/compose/runtime/MutableFloatState;", "Landroidx/compose/runtime/MutableState;", "()Ljava/util/Map;", "IsEnabledMessageCompanion", "(Ljava/util/Map;)V", "FlutterError", "ToggleMessage", "Landroidx/compose/animation/core/AnimationSpec;", "()Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/runtime/MutableState;", "ToggleMessageCompanion", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "WakelockPlusApiCompanion", "()Ljava/lang/Object;", "(Ljava/lang/Object;)V", "Landroidx/compose/foundation/gestures/DraggableState;", "Messages_gKt", "Landroidx/compose/foundation/gestures/DraggableState;", "()Landroidx/compose/foundation/gestures/DraggableState;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "()Z", "(Z)V", "Lkotlinx/coroutines/flow/Flow;", "ArtificialStackFrames", "Lkotlinx/coroutines/flow/Flow;", CoreConstants.Wrapper.Type.FLUTTER, "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "Landroidx/compose/material/ResistanceConfig;", "()Landroidx/compose/material/ResistanceConfig;", "(Landroidx/compose/material/ResistanceConfig;)V", "Lkotlin/Function2;", "()Lkotlin/jvm/functions/Function2;", "(Lkotlin/jvm/functions/Function2;)V", "ICustomTabsCallbackDefault", "ICustomTabsCallback", "()F", "(F)V", "_BOUNDARY", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class SwipeableState<T> {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Flow<Map<Float, T>> WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils */
    float WakelockPlusApiCompanion;
    final MutableFloatState ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError */
    float WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final MutableFloatState _BOUNDARY;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final MutableFloatState WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final DraggableState ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final AnimationSpec<Float> ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableState<Float> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function1<T, Boolean> IsEnabledMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final MutableState ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableState ICustomTabsCallbackDefault;

    /* JADX WARN: Multi-variable type inference failed */
    public SwipeableState(T t, AnimationSpec<Float> animationSpec, Function1<? super T, Boolean> function1) {
        this.ColorUtils = animationSpec;
        this.IsEnabledMessage = function1;
        this.ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(t, null, 2, null);
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.WakelockPlusApiCompanioncodec2 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.WakelockPlusApiCodec = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ColorUtilsCompanion = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(MapsKt.emptyMap(), null, 2, null);
        final Flow flowColorUtilsCompanion = SnapshotStateKt.ColorUtilsCompanion(new Function0<Map<Float, ? extends T>>(this) { // from class: androidx.compose.material.SwipeableState$latestNonEmptyAnchorsFlow$1
            final /* synthetic */ SwipeableState<T> IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Map<Float, T> invoke() {
                return this.IsEnabledMessage.IsEnabledMessage();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.IsEnabledMessage = this;
            }
        });
        this.WakelockPlusApi = FlowKt.IsEnabledMessageCompanion(new Flow<Map<Float, ? extends T>>() { // from class: androidx.compose.material.SwipeableState$special$$inlined$filter$1
            @Override // kotlinx.coroutines.flow.Flow
            public final Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowColorUtilsCompanion.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: androidx.compose.material.SwipeableState$special$$inlined$filter$1$2, reason: invalid class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", CoreConstants.Wrapper.Type.REACT_NATIVE, "p0", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $IsEnabledMessageCompanion;

                /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof androidx.compose.material.SwipeableState$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L14
                        r0 = r6
                        androidx.compose.material.SwipeableState$special$$inlined$filter$1$2$1 r0 = (androidx.compose.material.SwipeableState$special$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.ColorUtils
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r1 = r1 & r2
                        if (r1 == 0) goto L14
                        int r6 = r0.ColorUtils
                        int r6 = r6 + r2
                        r0.ColorUtils = r6
                        goto L19
                    L14:
                        androidx.compose.material.SwipeableState$special$$inlined$filter$1$2$1 r0 = new androidx.compose.material.SwipeableState$special$$inlined$filter$1$2$1
                        r0.<init>(r6)
                    L19:
                        java.lang.Object r6 = r0.FlutterError
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.ColorUtils
                        r3 = 1
                        if (r2 == 0) goto L32
                        if (r2 != r3) goto L2a
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L4d
                    L2a:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L32:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.FlowCollector r6 = r4.$IsEnabledMessageCompanion
                        r2 = r0
                        kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                        r2 = r5
                        java.util.Map r2 = (java.util.Map) r2
                        boolean r2 = r2.isEmpty()
                        r2 = r2 ^ r3
                        if (r2 == 0) goto L4d
                        r0.ColorUtils = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L4d
                        return r1
                    L4d:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SwipeableState$special$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }

                /* JADX INFO: renamed from: androidx.compose.material.SwipeableState$special$$inlined$filter$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(ColorUtils = "emit", ColorUtilsCompanion = "Swipeable.kt", FlutterError = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {223}, ToggleMessage = {}, ToggleMessageCompanion = {})
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int ColorUtils;
                    /* synthetic */ Object FlutterError;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.FlutterError = obj;
                        this.ColorUtils |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$IsEnabledMessageCompanion = flowCollector;
                }
            }
        }, 1);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Float.NEGATIVE_INFINITY;
        this.WakelockPlusApiCompanion = Float.POSITIVE_INFINITY;
        this.ICustomTabsCallbackDefault = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new Function2<Float, Float, Float>() { // from class: androidx.compose.material.SwipeableState$thresholds$2
            public final Float FlutterError(float f, float f2) {
                return Float.valueOf(0.0f);
            }

            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Float invoke(Float f, Float f2) {
                return FlutterError(f.floatValue(), f2.floatValue());
            }
        }, null, 2, null);
        this._BOUNDARY = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ArtificialStackFrames = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.ToggleMessageCompanion = DraggableKt.IsEnabledMessageCompanion(new Function1<Float, Unit>(this) { // from class: androidx.compose.material.SwipeableState$draggableState$1
            final /* synthetic */ SwipeableState<T> IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Float f) {
                FlutterError(f.floatValue());
                return Unit.INSTANCE;
            }

            public final void FlutterError(float f) {
                float fIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.ColorUtilsCompanion.IsEnabledMessageCompanion() + f;
                float fCoerceIn = RangesKt.coerceIn(fIsEnabledMessageCompanion, this.IsEnabledMessageCompanion.WakelockPlusApiCompanionExternalSyntheticLambda0, this.IsEnabledMessageCompanion.WakelockPlusApiCompanion);
                float f2 = fIsEnabledMessageCompanion - fCoerceIn;
                ResistanceConfig resistanceConfigMessages_gKt = this.IsEnabledMessageCompanion.Messages_gKt();
                float fSin = 0.0f;
                if (resistanceConfigMessages_gKt != null) {
                    float f3 = f2 < 0.0f ? resistanceConfigMessages_gKt.IsEnabledMessageCompanion : resistanceConfigMessages_gKt.ColorUtils;
                    if (f3 != 0.0f) {
                        fSin = (resistanceConfigMessages_gKt.IsEnabledMessage / f3) * ((float) Math.sin((RangesKt.coerceIn(f2 / resistanceConfigMessages_gKt.IsEnabledMessage, -1.0f, 1.0f) * 3.1415927f) / 2.0f));
                    }
                }
                this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2.IsEnabledMessage(fCoerceIn + fSin);
                ((SwipeableState) this.IsEnabledMessageCompanion).WakelockPlusApiCodec.IsEnabledMessage(f2);
                this.IsEnabledMessageCompanion.ColorUtilsCompanion.IsEnabledMessage(fIsEnabledMessageCompanion);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.IsEnabledMessageCompanion = this;
            }
        });
    }

    /* JADX INFO: renamed from: androidx.compose.material.SwipeableState$1 */
    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "p0", "", "IsEnabledMessage", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class AnonymousClass1 extends Lambda implements Function1<T, Boolean> {
        public static final AnonymousClass1 IsEnabledMessageCompanion = ;

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final Boolean invoke(T t) {
            return Boolean.TRUE;
        }

        AnonymousClass1() {
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SwipeableState(Object obj, AnimationSpec animationSpec, AnonymousClass1 anonymousClass1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            SwipeableDefaults swipeableDefaults = SwipeableDefaults.INSTANCE;
            animationSpec = SwipeableDefaults.ColorUtilsCompanion();
        }
        this(obj, animationSpec, (i & 4) != 0 ? AnonymousClass1.IsEnabledMessageCompanion : anonymousClass1);
    }

    public final T ToggleMessage() {
        return this.ToggleMessage.getIsEnabledMessage();
    }

    public final boolean WakelockPlusApiCompanioncodec2() {
        return ((Boolean) this.Messages_gKt.getIsEnabledMessage()).booleanValue();
    }

    public final Map<Float, T> IsEnabledMessage() {
        return (Map) this.FlutterError.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0219 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x021a  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.compose.material.SwipeableState] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.compose.material.SwipeableState] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.compose.material.SwipeableState] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [androidx.compose.material.SwipeableState, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18, types: [androidx.compose.material.SwipeableState] */
    /* JADX WARN: Type inference failed for: r2v20, types: [androidx.compose.material.SwipeableState] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v0, types: [androidx.compose.material.SwipeableState, androidx.compose.material.SwipeableState<T>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(java.util.Map<java.lang.Float, ? extends T> r10, java.util.Map<java.lang.Float, ? extends T> r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.SwipeableState.ColorUtils(java.util.Map, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Function2<Float, Float, Float> WakelockPlusApi() {
        return (Function2) this.ICustomTabsCallbackDefault.getIsEnabledMessage();
    }

    public final float ArtificialStackFrames() {
        return this._BOUNDARY.IsEnabledMessageCompanion();
    }

    public final ResistanceConfig Messages_gKt() {
        return (ResistanceConfig) this.ArtificialStackFrames.getIsEnabledMessage();
    }

    public final Object ColorUtilsCompanion(float f, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtilsCompanion(MutatePriority.Default, new SwipeableState$snapInternalToOffset$2(f, this, null), continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    public final Object ColorUtils(float f, AnimationSpec<Float> animationSpec, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ToggleMessageCompanion.ColorUtilsCompanion(MutatePriority.Default, new SwipeableState$animateInternalToOffset$2(this, f, animationSpec, null), continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    public final T ToggleMessageCompanion() {
        float fFlutterError;
        Float fIsEnabledMessage = this.IsEnabledMessageCompanion.getIsEnabledMessage();
        if (fIsEnabledMessage != null) {
            fFlutterError = fIsEnabledMessage.floatValue();
        } else {
            float fFloatValue = this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage().floatValue();
            Float fColorUtils = SwipeableKt.ColorUtils(IsEnabledMessage(), ToggleMessage());
            if (fColorUtils == null) {
                fColorUtils = this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage();
            }
            fFlutterError = SwipeableKt.FlutterError(fFloatValue, fColorUtils.floatValue(), IsEnabledMessage().keySet(), WakelockPlusApi(), 0.0f, Float.POSITIVE_INFINITY);
        }
        T t = IsEnabledMessage().get(Float.valueOf(fFlutterError));
        return t == null ? ToggleMessage() : t;
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(SwipeableState swipeableState, Object obj, Continuation continuation) {
        Object objCollect = swipeableState.WakelockPlusApi.collect(new SwipeableState$animateTo$2(obj, swipeableState, swipeableState.ColorUtils), continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    public final Object ColorUtils(final float f, Continuation<? super Unit> continuation) {
        try {
            Object objCollect = this.WakelockPlusApi.collect(new FlowCollector(this) { // from class: androidx.compose.material.SwipeableState$performFling$2
                final /* synthetic */ SwipeableState<T> IsEnabledMessageCompanion;

                @Override // kotlinx.coroutines.flow.FlowCollector
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Object emit(Map<Float, ? extends T> map, Continuation<? super Unit> continuation2) {
                    Float fColorUtils = SwipeableKt.ColorUtils(map, this.IsEnabledMessageCompanion.ToggleMessage());
                    Intrinsics.checkNotNull(fColorUtils);
                    float fFloatValue = fColorUtils.floatValue();
                    T t = map.get(Boxing.boxFloat(SwipeableKt.FlutterError(this.IsEnabledMessageCompanion.WakelockPlusApiCompanioncodec2.getIsEnabledMessage().floatValue(), fFloatValue, map.keySet(), this.IsEnabledMessageCompanion.WakelockPlusApi(), f, this.IsEnabledMessageCompanion.ArtificialStackFrames())));
                    if (t != null && this.IsEnabledMessageCompanion.ColorUtilsCompanion().invoke(t).booleanValue()) {
                        Object objIsEnabledMessageCompanion = SwipeableState.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, t, continuation2);
                        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
                    }
                    SwipeableState<T> swipeableState = this.IsEnabledMessageCompanion;
                    Object objColorUtils = swipeableState.ColorUtils(fFloatValue, (AnimationSpec<Float>) swipeableState.IsEnabledMessageCompanion(), (Continuation<? super Unit>) continuation2);
                    return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : Unit.INSTANCE;
                }

                {
                    this.IsEnabledMessageCompanion = this;
                }
            }, continuation);
            if (objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objCollect;
            }
            return Unit.INSTANCE;
        } finally {
            SwipeableComposeCallback.INSTANCE.enterAction(this, true);
        }
    }

    public final float IsEnabledMessage(float p0) {
        float fCoerceIn = RangesKt.coerceIn(this.ColorUtilsCompanion.IsEnabledMessageCompanion() + p0, this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanion) - this.ColorUtilsCompanion.IsEnabledMessageCompanion();
        if (Math.abs(fCoerceIn) > 0.0f) {
            this.ToggleMessageCompanion.ColorUtilsCompanion(fCoerceIn);
        }
        return fCoerceIn;
    }

    public final void ColorUtilsCompanion(T t) {
        this.ToggleMessage.IsEnabledMessage(t);
    }

    public final void ColorUtils(boolean z) {
        this.Messages_gKt.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void IsEnabledMessageCompanion(Map<Float, ? extends T> map) {
        this.FlutterError.IsEnabledMessage(map);
    }

    public final void ColorUtilsCompanion(Function2<? super Float, ? super Float, Float> function2) {
        this.ICustomTabsCallbackDefault.IsEnabledMessage(function2);
    }

    public final void ColorUtils(float f) {
        this._BOUNDARY.IsEnabledMessage(f);
    }

    public final void FlutterError(ResistanceConfig resistanceConfig) {
        this.ArtificialStackFrames.IsEnabledMessage(resistanceConfig);
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final DraggableState getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    public final Function1<T, Boolean> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    public final AnimationSpec<Float> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }
}
