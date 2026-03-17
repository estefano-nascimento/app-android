package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.AnimationVector2D;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u0010R+\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118G@CX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0014\u0010\u0016R+\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00118G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0017\u0010\u0016R+\u0010\u001f\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00070\u0019¢\u0006\u0002\b\u001b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u000e\u0010\u001eR\u0019\u0010\n\u001a\u00020\u00068\u0007@\u0007X\u0087\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001f\u0010 R.\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00068G@CX\u0087\u008e\u0002ø\u0001\u0001¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\u001f\u0010\"\"\u0004\b\u0014\u0010\tR \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020$0#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f8\u0006@\u0007X\u0087\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u000fR\u0019\u0010\u0012\u001a\u00020\u00068\u0007@\u0007X\u0087\fø\u0001\u0001¢\u0006\u0006\n\u0004\b\n\u0010 R+\u0010,\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\r8G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b\b\u0010*\"\u0004\b\u001f\u0010+R \u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020-0#8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010&\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation;", "", "Lkotlinx/coroutines/CoroutineScope;", "p0", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "Landroidx/compose/ui/unit/IntOffset;", "", "IsEnabledMessage", "(J)V", "ToggleMessage", "()V", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "ColorUtils", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "Lkotlinx/coroutines/CoroutineScope;", "", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/MutableState;", "ColorUtilsCompanion", "()Z", "(Z)V", "FlutterError", "Messages_gKt", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "IsEnabledMessageCompanion", "J", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()J", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector2D;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/animation/core/Animatable;", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/MutableFloatState;", "()F", "(F)V", "ArtificialStackFrames", "Landroidx/compose/animation/core/AnimationVector1D;", "WakelockPlusApiCodec", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutAnimation {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int FlutterError = 8;
    private static final long WakelockPlusApi = IntOffsetKt.ColorUtilsCompanion(Integer.MAX_VALUE, Integer.MAX_VALUE);
    public FiniteAnimationSpec<Float> ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public FiniteAnimationSpec<IntOffset> WakelockPlusApi;
    public final CoroutineScope IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public long ToggleMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final MutableState ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    public long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function1<GraphicsLayerScope, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Animatable<Float, AnimationVector1D> WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableFloatState ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final Animatable<IntOffset, AnimationVector2D> Messages_gKt;

    public LazyLayoutAnimation(CoroutineScope coroutineScope) {
        this.IsEnabledMessage = coroutineScope;
        Boolean bool = Boolean.FALSE;
        this.ColorUtilsCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        this.FlutterError = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(bool, null, 2, null);
        long j = WakelockPlusApi;
        this.WakelockPlusApiCompanion = j;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        IntOffset intOffsetIsEnabledMessage = IntOffset.IsEnabledMessage(IntOffset.Companion.FlutterError());
        IntOffset.Companion companion2 = IntOffset.INSTANCE;
        this.Messages_gKt = new Animatable<>(intOffsetIsEnabledMessage, VectorConvertersKt.ToggleMessage(), null, null, 12, null);
        Float fValueOf = Float.valueOf(1.0f);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new Animatable<>(fValueOf, VectorConvertersKt.ToggleMessageCompanion(), null, null, 12, null);
        IntOffset.Companion companion3 = IntOffset.INSTANCE;
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntOffset.IsEnabledMessage(IntOffset.Companion.FlutterError()), null, 2, null);
        this.ArtificialStackFrames = PrimitiveSnapshotStateKt.ColorUtils(1.0f);
        this.IsEnabledMessageCompanion = new Function1<GraphicsLayerScope, Unit>() { // from class: androidx.compose.foundation.lazy.layout.LazyLayoutAnimation$layerBlock$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(GraphicsLayerScope graphicsLayerScope) {
                IsEnabledMessageCompanion(graphicsLayerScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(GraphicsLayerScope graphicsLayerScope) {
                graphicsLayerScope.WakelockPlusApiCompanion(this.FlutterError.IsEnabledMessage());
            }

            {
                super(1);
            }
        };
        this.ToggleMessage = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Messages_gKt() {
        return ((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtilsCompanion(long j) {
        this.ToggleMessageCompanion.IsEnabledMessage(IntOffset.IsEnabledMessage(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long IsEnabledMessageCompanion() {
        return ((IntOffset) this.ToggleMessageCompanion.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    public final float IsEnabledMessage() {
        return this.ArtificialStackFrames.IsEnabledMessageCompanion();
    }

    public final void IsEnabledMessage(long p0) {
        FiniteAnimationSpec<IntOffset> finiteAnimationSpec = this.WakelockPlusApi;
        if (finiteAnimationSpec == null) {
            return;
        }
        long jIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        long jColorUtilsCompanion = IntOffsetKt.ColorUtilsCompanion(IntOffset.ColorUtilsCompanion(jIsEnabledMessageCompanion) - IntOffset.ColorUtilsCompanion(p0), IntOffset.ToggleMessageCompanion(jIsEnabledMessageCompanion) - IntOffset.ToggleMessageCompanion(p0));
        ColorUtilsCompanion(jColorUtilsCompanion);
        FlutterError(true);
        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessage, null, null, new LazyLayoutAnimation$animatePlacementDelta$1(this, finiteAnimationSpec, jColorUtilsCompanion, null), 3, null);
    }

    public final void ToggleMessage() {
        if (Messages_gKt()) {
            FlutterError(false);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessage, null, null, new LazyLayoutAnimation$stopAnimations$1(this, null), 3, null);
        }
        if (ColorUtilsCompanion()) {
            ColorUtilsCompanion(false);
            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(this.IsEnabledMessage, null, null, new LazyLayoutAnimation$stopAnimations$2(this, null), 3, null);
        }
        IntOffset.Companion companion = IntOffset.INSTANCE;
        ColorUtilsCompanion(IntOffset.Companion.FlutterError());
        this.WakelockPlusApiCompanion = WakelockPlusApi;
        IsEnabledMessageCompanion(1.0f);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\t\u001a\u00020\u00048\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimation$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/unit/IntOffset;", "WakelockPlusApi", "J", "FlutterError", "()J", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static long FlutterError() {
            return LazyLayoutAnimation.WakelockPlusApi;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void FlutterError(boolean z) {
        this.ColorUtilsCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void ColorUtilsCompanion(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void IsEnabledMessageCompanion(float f) {
        this.ArtificialStackFrames.IsEnabledMessage(f);
    }

    public final Function1<GraphicsLayerScope, Unit> ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
