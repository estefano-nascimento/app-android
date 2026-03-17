package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.state.ToggleableState;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0017\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0017\u0010\u001a\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018R\u0017\u0010\u001c\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001b\u0010\u0018R\u0017\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001d\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0017\u0010\u001f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001f\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R\u0017\u0010!\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b \u0010\u0018\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultCheckboxColors;", "Landroidx/compose/material/CheckboxColors;", "Landroidx/compose/ui/graphics/Color;", "p0", "p1", "p2", "p3", "p4", "p5", "p6", "p7", "p8", "p9", "p10", "<init>", "(JJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/ui/state/ToggleableState;", "Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "(ZLandroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "IsEnabledMessage", "FlutterError", "(Landroidx/compose/ui/state/ToggleableState;Landroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "J", "ColorUtilsCompanion", "ColorUtils", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "Messages_gKt", "WakelockPlusApi", "ToggleMessage", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultCheckboxColors implements CheckboxColors {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final long IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final long FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;
    private final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final long ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long ToggleMessageCompanion;
    private final long ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final long WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final long Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final long WakelockPlusApi;

    private DefaultCheckboxColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
        this.IsEnabledMessage = j;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j2;
        this.IsEnabledMessageCompanion = j3;
        this.WakelockPlusApi = j4;
        this.ColorUtils = j5;
        this.Messages_gKt = j6;
        this.ToggleMessageCompanion = j7;
        this.ColorUtilsCompanion = j8;
        this.ToggleMessage = j9;
        this.FlutterError = j10;
        this.WakelockPlusApiCompanion = j11;
    }

    @Override // androidx.compose.material.CheckboxColors
    public final State<Color> FlutterError(ToggleableState toggleableState, Composer composer) {
        composer.IsEnabledMessage(544656267);
        State<Color> stateColorUtilsCompanion = SingleValueAnimationKt.ColorUtilsCompanion(toggleableState == ToggleableState.Off ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 : this.IsEnabledMessage, AnimationSpecKt.ColorUtilsCompanion(toggleableState == ToggleableState.Off ? 100 : 50, 0, (Easing) null, 6), null, composer, 0, 12);
        composer.Messages_gKt();
        return stateColorUtilsCompanion;
    }

    @Override // androidx.compose.material.CheckboxColors
    public final State<Color> IsEnabledMessage(boolean z, ToggleableState toggleableState, Composer composer) {
        long j;
        State<Color> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(840901029);
        if (z) {
            int i = WhenMappings.$EnumSwitchMapping$0[toggleableState.ordinal()];
            if (i == 1 || i == 2) {
                j = this.IsEnabledMessageCompanion;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j = this.WakelockPlusApi;
            }
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[toggleableState.ordinal()];
            if (i2 == 1) {
                j = this.ColorUtils;
            } else if (i2 == 2) {
                j = this.ToggleMessageCompanion;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j = this.Messages_gKt;
            }
        }
        long j2 = j;
        if (z) {
            composer.IsEnabledMessage(-2010643468);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j2, AnimationSpecKt.ColorUtilsCompanion(toggleableState == ToggleableState.Off ? 100 : 50, 0, (Easing) null, 6), null, composer, 0, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-2010643282);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), composer, 0);
            composer.Messages_gKt();
        }
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.CheckboxColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, ToggleableState toggleableState, Composer composer) {
        long j;
        State<Color> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(-1568341342);
        if (z) {
            int i = WhenMappings.$EnumSwitchMapping$0[toggleableState.ordinal()];
            if (i == 1 || i == 2) {
                j = this.ColorUtilsCompanion;
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j = this.ToggleMessage;
            }
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[toggleableState.ordinal()];
            if (i2 == 1) {
                j = this.FlutterError;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                j = this.FlutterError;
            } else {
                j = this.WakelockPlusApiCompanion;
            }
        }
        long j2 = j;
        if (z) {
            composer.IsEnabledMessage(-796405227);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j2, AnimationSpecKt.ColorUtilsCompanion(toggleableState == ToggleableState.Off ? 100 : 50, 0, (Easing) null, 6), null, composer, 0, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-796405041);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), composer, 0);
            composer.Messages_gKt();
        }
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[ToggleableState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleableState.Indeterminate.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleableState.Off.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ DefaultCheckboxColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11);
    }
}
