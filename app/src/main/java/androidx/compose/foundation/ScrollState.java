package androidx.compose.foundation;

import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.runtime.snapshots.Snapshot;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 &2\u00020\u0001:\u0001&B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJA\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\t2'\u0010\u0010\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\n¢\u0006\u0002\b\u000fH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0019\u001a\u00020\u00188WX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001b\u0010\u0011\u001a\u00020\u00188WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0017\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u001c8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0015\u0010\u001fR\u0014\u0010!\u001a\u00020\u00188WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u001e\u0010\"\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@AX\u0086\u000e¢\u0006\u0006\"\u0004\b\u0011\u0010\u0005R\u0014\u0010 \u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010#R+\u0010$\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@CX\u0087\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b\u0011\u0010%\"\u0004\b\u0007\u0010\u0005R%\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028F@AX\u0087\u008e\u0002¢\u0006\f\n\u0004\b \u0010\u0014\"\u0004\b\u0017\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/ScrollState;", "Landroidx/compose/foundation/gestures/ScrollableState;", "", "p0", "<init>", "(I)V", "", "IsEnabledMessage", "(F)F", "Landroidx/compose/foundation/MutatePriority;", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/ScrollScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "p1", "ColorUtilsCompanion", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/MutableIntState;", "Landroidx/compose/runtime/MutableIntState;", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "", "FlutterError", "Landroidx/compose/runtime/State;", "()Z", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "WakelockPlusApi", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "ToggleMessage", "WakelockPlusApiCompanion", "Messages_gKt", "Landroidx/compose/foundation/gestures/ScrollableState;", "ToggleMessageCompanion", "()I", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScrollState implements ScrollableState {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private float ColorUtils;
    private final MutableIntState ToggleMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Saver<ScrollState, ?> ColorUtilsCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, ScrollState, Integer>() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(SaverScope saverScope, ScrollState scrollState) {
            return Integer.valueOf(scrollState.ColorUtilsCompanion());
        }
    }, new Function1<Integer, ScrollState>() { // from class: androidx.compose.foundation.ScrollState$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ ScrollState invoke(Integer num) {
            return ColorUtilsCompanion(num.intValue());
        }

        public final ScrollState ColorUtilsCompanion(int i) {
            return new ScrollState(i);
        }
    });

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableIntState WakelockPlusApi = SnapshotIntStateKt.ColorUtils(0);

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableInteractionSource IsEnabledMessage = InteractionSourceKt.FlutterError();

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public MutableIntState IsEnabledMessageCompanion = SnapshotIntStateKt.ColorUtils(Integer.MAX_VALUE);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ScrollableState ToggleMessage = ScrollableStateKt.FlutterError(new Function1<Float, Float>() { // from class: androidx.compose.foundation.ScrollState$scrollableState$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Float invoke(Float f) {
            return ColorUtilsCompanion(f.floatValue());
        }

        public final Float ColorUtilsCompanion(float f) {
            float fColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion() + f + this.ColorUtils.ColorUtils;
            float fCoerceIn = RangesKt.coerceIn(fColorUtilsCompanion, 0.0f, this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
            boolean z = fColorUtilsCompanion == fCoerceIn;
            float fColorUtilsCompanion2 = fCoerceIn - this.ColorUtils.ColorUtilsCompanion();
            int iRoundToInt = MathKt.roundToInt(fColorUtilsCompanion2);
            ScrollState scrollState = this.ColorUtils;
            scrollState.IsEnabledMessage(scrollState.ColorUtilsCompanion() + iRoundToInt);
            this.ColorUtils.ColorUtils = fColorUtilsCompanion2 - iRoundToInt;
            if (!z) {
                f = fColorUtilsCompanion2;
            }
            return Float.valueOf(f);
        }

        {
            super(1);
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final State ColorUtilsCompanion = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.foundation.ScrollState$canScrollForward$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(this.ColorUtilsCompanion.ColorUtilsCompanion() < this.ColorUtilsCompanion.IsEnabledMessageCompanion.IsEnabledMessageCompanion());
        }

        {
            super(0);
        }
    });
    private final State FlutterError = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.foundation.ScrollState$canScrollBackward$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(this.ColorUtils.ColorUtilsCompanion() > 0);
        }

        {
            super(0);
        }
    });

    public ScrollState(int i) {
        this.ToggleMessageCompanion = SnapshotIntStateKt.ColorUtils(i);
    }

    public final int ColorUtilsCompanion() {
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion();
    }

    public final void ColorUtilsCompanion(int i) {
        this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(i);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                if (ColorUtilsCompanion() > i) {
                    IsEnabledMessage(i);
                }
                Unit unit = Unit.INSTANCE;
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } finally {
            snapshotFlutterError.ColorUtilsCompanion();
        }
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objColorUtilsCompanion = this.ToggleMessage.ColorUtilsCompanion(mutatePriority, function2, continuation);
        return objColorUtilsCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtilsCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final float IsEnabledMessage(float p0) {
        return this.ToggleMessage.IsEnabledMessage(p0);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ToggleMessage() {
        return this.ToggleMessage.ToggleMessage();
    }

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/ScrollState$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/ScrollState;", "ColorUtilsCompanion", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/saveable/Saver;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<ScrollState, ?> IsEnabledMessageCompanion() {
            return ScrollState.ColorUtilsCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessage(int i) {
        this.ToggleMessageCompanion.IsEnabledMessageCompanion(i);
    }

    public final void ColorUtils(int i) {
        this.WakelockPlusApi.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean ColorUtils() {
        return ((Boolean) this.ColorUtilsCompanion.getIsEnabledMessage()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.ScrollableState
    public final boolean FlutterError() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final MutableInteractionSource getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
