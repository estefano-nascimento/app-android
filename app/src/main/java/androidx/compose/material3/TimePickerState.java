package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimatableKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.MutatorMutex$mutate$2;
import androidx.compose.material3.Selection;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001dB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010G\u001a\u00020HH\u0080@¢\u0006\u0004\bI\u0010JJ\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0003H\u0002J\u0015\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u0003H\u0000¢\u0006\u0002\bMJ%\u0010N\u001a\u00020H2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u0013H\u0000¢\u0006\u0002\bRJ\u0010\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u0013H\u0002J0\u0010U\u001a\u00020H2\u0006\u0010O\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010Q\u001a\u00020\u00132\u0006\u0010V\u001a\u00020\u0006H\u0080@¢\u0006\u0004\bW\u0010XJ\u0015\u0010Y\u001a\u00020H2\u0006\u0010\u0017\u001a\u00020\u0003H\u0000¢\u0006\u0002\bZJ\u0015\u0010[\u001a\u00020H2\u0006\u00101\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\\J\u000e\u0010]\u001a\u00020HH\u0086@¢\u0006\u0002\u0010JJ\"\u0010^\u001a\u00020H2\u0006\u0010L\u001a\u00020\u00132\b\b\u0002\u0010_\u001a\u00020\u0006H\u0080@¢\u0006\u0004\b`\u0010aJ\f\u0010b\u001a\u00020\u0003*\u00020\u0013H\u0002J\f\u0010c\u001a\u00020\u0003*\u00020\u0013H\u0002R1\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u001a\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0019R\u0011\u0010#\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u001b\u0010%\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010$R+\u0010(\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0010\u001a\u0004\b)\u0010$\"\u0004\b*\u0010+R+\u0010-\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00068@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0010\u001a\u0004\b.\u0010$\"\u0004\b/\u0010+R\u0011\u00101\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b2\u0010\u0019R+\u00103\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010 \u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010\u001eR\u000e\u00107\u001a\u000208X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010:\u001a\u0002092\u0006\u0010\b\u001a\u0002098@@@X\u0080\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b>\u0010\u0010\u001a\u0004\b;\u0010\u0019\"\u0004\b<\u0010=R!\u0010?\u001a\u00020@8@X\u0080\u0084\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bB\u0010'\u001a\u0004\bA\u0010\fR\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00030D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006e"}, d2 = {"Landroidx/compose/material3/TimePickerState;", "", "initialHour", "", "initialMinute", "is24Hour", "", "(IIZ)V", "<set-?>", "Landroidx/compose/ui/unit/IntOffset;", TtmlNode.CENTER, "getCenter-nOcc-ac$material3_release", "()J", "setCenter--gyyYBs$material3_release", "(J)V", "center$delegate", "Landroidx/compose/runtime/MutableState;", "currentAngle", "Landroidx/compose/animation/core/Animatable;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "getCurrentAngle$material3_release", "()Landroidx/compose/animation/core/Animatable;", "hour", "getHour", "()I", "hourAngle", "getHourAngle$material3_release", "()F", "setHourAngle$material3_release", "(F)V", "hourAngle$delegate", "Landroidx/compose/runtime/MutableFloatState;", "hourForDisplay", "getHourForDisplay$material3_release", "is24hour", "()Z", "isAfternoon", "isAfternoon$delegate", "Landroidx/compose/runtime/State;", "isAfternoonToggle", "isAfternoonToggle$material3_release", "setAfternoonToggle$material3_release", "(Z)V", "isAfternoonToggle$delegate", "isInnerCircle", "isInnerCircle$material3_release", "setInnerCircle$material3_release", "isInnerCircle$delegate", "minute", "getMinute", "minuteAngle", "getMinuteAngle$material3_release", "setMinuteAngle$material3_release", "minuteAngle$delegate", "mutex", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/material3/Selection;", "selection", "getSelection-JiIwxys$material3_release", "setSelection-iHAOin8$material3_release", "(I)V", "selection$delegate", "selectorPos", "Landroidx/compose/ui/unit/DpOffset;", "getSelectorPos-RKDOV3M$material3_release", "selectorPos$delegate", "values", "", "getValues$material3_release", "()Ljava/util/List;", "animateToCurrent", "", "animateToCurrent$material3_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isSelected", "value", "isSelected$material3_release", "moveSelector", "x", "y", "maxDist", "moveSelector$material3_release", "offsetHour", "angle", "onTap", "autoSwitchToMinute", "onTap$material3_release", "(FFFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setHour", "setHour$material3_release", "setMinute", "setMinute$material3_release", "settle", "update", "fromTap", "update$material3_release", "(FZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toHour", "toMinute", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimePickerState {
    public static final Companion IsEnabledMessage = new Companion(null);
    private final State ArtificialStackFrames;
    private final boolean ColorUtils;
    private final Animatable<Float, AnimationVector1D> ColorUtilsCompanion;
    private final MutableFloatState FlutterError;
    private final MutableState IsEnabledMessageCompanion;
    private final State Messages_gKt;
    private final MutableState ToggleMessage;
    private final MutableState ToggleMessageCompanion;
    private final MutatorMutex WakelockPlusApi;
    private final MutableState WakelockPlusApiCodec;
    private final MutableFloatState WakelockPlusApiCompanion;

    public static final /* synthetic */ float ColorUtils(float f) {
        float f2 = f + 1.5707964f;
        return f2 < 0.0f ? f2 + 6.2831855f : f2;
    }

    public TimePickerState(int i, int i2, final boolean z) {
        if (i < 0 || i >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range".toString());
        }
        if (i2 < 0 || i2 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range".toString());
        }
        this.ColorUtils = z;
        this.ArtificialStackFrames = SnapshotStateKt.IsEnabledMessageCompanion(SnapshotStateKt.WakelockPlusApiCompanion(), new Function0<DpOffset>() { // from class: androidx.compose.material3.TimePickerState$selectorPos$2
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DpOffset invoke() {
                return DpOffset.ColorUtilsCompanion(ColorUtilsCompanion());
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final long ColorUtilsCompanion() {
                /*
                    r5 = this;
                    androidx.compose.material3.TimePickerState r0 = r5.ColorUtils
                    boolean r0 = r0.ToggleMessage()
                    androidx.compose.material3.tokens.TimePickerTokens r1 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
                    float r1 = androidx.compose.material3.tokens.TimePickerTokens.ToggleMessage()
                    r2 = 1073741824(0x40000000, float:2.0)
                    float r1 = r1 / r2
                    float r1 = androidx.compose.ui.unit.Dp.FlutterError(r1)
                    boolean r3 = r2
                    if (r3 == 0) goto L30
                    if (r0 == 0) goto L30
                    androidx.compose.material3.TimePickerState r0 = r5.ColorUtils
                    int r0 = r0.ToggleMessageCompanion()
                    androidx.compose.material3.Selection$Companion r3 = androidx.compose.material3.Selection.INSTANCE
                    int r3 = androidx.compose.material3.Selection.Companion.ColorUtilsCompanion()
                    boolean r0 = androidx.compose.material3.Selection.ColorUtils(r0, r3)
                    if (r0 == 0) goto L30
                    float r0 = androidx.compose.material3.TimePickerKt.ColorUtilsCompanion()
                    goto L34
                L30:
                    float r0 = androidx.compose.material3.TimePickerKt.ColorUtils()
                L34:
                    float r0 = r0 - r1
                    float r0 = androidx.compose.ui.unit.Dp.FlutterError(r0)
                    float r0 = r0 + r1
                    float r0 = androidx.compose.ui.unit.Dp.FlutterError(r0)
                    androidx.compose.material3.TimePickerState r1 = r5.ColorUtils
                    androidx.compose.animation.core.Animatable r1 = r1.IsEnabledMessageCompanion()
                    androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r1 = r1.ColorUtils
                    java.lang.Object r1 = r1.getIsEnabledMessage()
                    java.lang.Number r1 = (java.lang.Number) r1
                    float r1 = r1.floatValue()
                    double r3 = (double) r1
                    double r3 = java.lang.Math.cos(r3)
                    float r1 = (float) r3
                    float r1 = r1 * r0
                    float r1 = androidx.compose.ui.unit.Dp.FlutterError(r1)
                    androidx.compose.material3.tokens.TimePickerTokens r3 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
                    float r3 = androidx.compose.material3.tokens.TimePickerTokens.IsEnabledMessageCompanion()
                    float r3 = r3 / r2
                    float r3 = androidx.compose.ui.unit.Dp.FlutterError(r3)
                    float r1 = r1 + r3
                    float r1 = androidx.compose.ui.unit.Dp.FlutterError(r1)
                    androidx.compose.material3.TimePickerState r3 = r5.ColorUtils
                    androidx.compose.animation.core.Animatable r3 = r3.IsEnabledMessageCompanion()
                    androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r3 = r3.ColorUtils
                    java.lang.Object r3 = r3.getIsEnabledMessage()
                    java.lang.Number r3 = (java.lang.Number) r3
                    float r3 = r3.floatValue()
                    double r3 = (double) r3
                    double r3 = java.lang.Math.sin(r3)
                    float r3 = (float) r3
                    float r0 = r0 * r3
                    float r0 = androidx.compose.ui.unit.Dp.FlutterError(r0)
                    androidx.compose.material3.tokens.TimePickerTokens r3 = androidx.compose.material3.tokens.TimePickerTokens.INSTANCE
                    float r3 = androidx.compose.material3.tokens.TimePickerTokens.IsEnabledMessageCompanion()
                    float r3 = r3 / r2
                    float r2 = androidx.compose.ui.unit.Dp.FlutterError(r3)
                    float r0 = r0 + r2
                    float r0 = androidx.compose.ui.unit.Dp.FlutterError(r0)
                    long r0 = androidx.compose.ui.unit.DpKt.IsEnabledMessageCompanion(r1, r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState$selectorPos$2.ColorUtilsCompanion():long");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        IntOffset.Companion companion = IntOffset.INSTANCE;
        this.IsEnabledMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntOffset.IsEnabledMessage(IntOffset.Companion.FlutterError()), null, 2, null);
        Selection.Companion companion2 = Selection.INSTANCE;
        this.WakelockPlusApiCodec = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Selection.ColorUtils(Selection.Companion.ColorUtilsCompanion()), null, 2, null);
        this.ToggleMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.valueOf(i >= 12 && !z), null, 2, null);
        this.ToggleMessageCompanion = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.valueOf(i >= 12), null, 2, null);
        this.FlutterError = PrimitiveSnapshotStateKt.ColorUtils(((i % 12) * 0.5235988f) - 1.5707964f);
        this.WakelockPlusApiCompanion = PrimitiveSnapshotStateKt.ColorUtils((i2 * 0.10471976f) - 1.5707964f);
        this.WakelockPlusApi = new MutatorMutex();
        this.Messages_gKt = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.material3.TimePickerState$isAfternoon$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf((this.ColorUtils.getColorUtils() && this.ColorUtils.ToggleMessage()) || this.ColorUtils.Messages_gKt());
            }

            {
                super(0);
            }
        });
        this.ColorUtilsCompanion = AnimatableKt.FlutterError(ColorUtilsCompanion());
    }

    public final void ColorUtilsCompanion(long j) {
        this.IsEnabledMessageCompanion.IsEnabledMessage(IntOffset.IsEnabledMessage(j));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long FlutterError() {
        return ((IntOffset) this.IsEnabledMessageCompanion.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    public final void IsEnabledMessage(int i) {
        this.WakelockPlusApiCodec.IsEnabledMessage(Selection.ColorUtils(i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int ToggleMessageCompanion() {
        return ((Selection) this.WakelockPlusApiCodec.getIsEnabledMessage()).ColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Messages_gKt() {
        return ((Boolean) this.ToggleMessage.getIsEnabledMessage()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean ToggleMessage() {
        return ((Boolean) this.ToggleMessageCompanion.getIsEnabledMessage()).booleanValue();
    }

    public final float ColorUtilsCompanion() {
        return this.FlutterError.IsEnabledMessageCompanion();
    }

    public final float ColorUtils() {
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    public final void ColorUtils(int i) {
        FlutterError(i >= 12);
        WakelockPlusApi(((i % 12) * 0.5235988f) - 1.5707964f);
    }

    public final void FlutterError(float f, float f2, float f3) {
        int iToggleMessageCompanion = ToggleMessageCompanion();
        Selection.Companion companion = Selection.INSTANCE;
        if (Selection.ColorUtils(iToggleMessageCompanion, Selection.Companion.ColorUtilsCompanion()) && this.ColorUtils) {
            FlutterError(TimePickerKt.FlutterError(f, f2, IntOffset.ColorUtilsCompanion(FlutterError()), IntOffset.ToggleMessageCompanion(FlutterError())) < f3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object FlutterError(float f, boolean z, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(MutatePriority.UserInput, this.WakelockPlusApi, new TimePickerState$update$2(this, f, z, null), null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.TimePickerState$animateToCurrent$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.TimePickerState$animateToCurrent$1 r0 = (androidx.compose.material3.TimePickerState$animateToCurrent$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessage
            int r10 = r10 + r2
            r0.IsEnabledMessage = r10
            goto L19
        L14:
            androidx.compose.material3.TimePickerState$animateToCurrent$1 r0 = new androidx.compose.material3.TimePickerState$animateToCurrent$1
            r0.<init>(r9, r10)
        L19:
            r6 = r0
            java.lang.Object r10 = r6.ColorUtilsCompanion
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.IsEnabledMessage
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L41
            if (r1 == r3) goto L37
            if (r1 != r2) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lbc
        L2f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L37:
            float r1 = r6.ColorUtils
            java.lang.Object r3 = r6.IsEnabledMessageCompanion
            androidx.compose.material3.TimePickerState r3 = (androidx.compose.material3.TimePickerState) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L96
        L41:
            kotlin.ResultKt.throwOnFailure(r10)
            int r10 = r9.ToggleMessageCompanion()
            androidx.compose.material3.Selection$Companion r1 = androidx.compose.material3.Selection.INSTANCE
            int r1 = androidx.compose.material3.Selection.Companion.ColorUtilsCompanion()
            boolean r10 = androidx.compose.material3.Selection.ColorUtils(r10, r1)
            if (r10 == 0) goto L61
            float r10 = r9.ColorUtils()
            float r1 = r9.ColorUtilsCompanion()
            kotlin.Pair r10 = androidx.compose.material3.TimePickerKt.ColorUtils(r10, r1)
            goto L6d
        L61:
            float r10 = r9.ColorUtilsCompanion()
            float r1 = r9.ColorUtils()
            kotlin.Pair r10 = androidx.compose.material3.TimePickerKt.ColorUtils(r10, r1)
        L6d:
            java.lang.Object r1 = r10.component1()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            java.lang.Object r10 = r10.component2()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r4 = r9.ColorUtilsCompanion
            java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r6.IsEnabledMessageCompanion = r9
            r6.ColorUtils = r10
            r6.IsEnabledMessage = r3
            java.lang.Object r1 = r4.ColorUtils(r1, r6)
            if (r1 != r0) goto L94
            return r0
        L94:
            r3 = r9
            r1 = r10
        L96:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10 = r3.ColorUtilsCompanion
            java.lang.Float r3 = kotlin.coroutines.jvm.internal.Boxing.boxFloat(r1)
            r1 = 0
            r4 = 6
            r5 = 200(0xc8, float:2.8E-43)
            r7 = 0
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.ColorUtilsCompanion(r5, r1, r7, r4)
            r4 = r1
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r6.IsEnabledMessageCompanion = r7
            r6.IsEnabledMessage = r2
            r5 = 0
            r8 = 12
            r1 = r10
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r7
            r7 = r8
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.FlutterError(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto Lbc
            return r0
        Lbc:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    final int IsEnabledMessageCompanion(int i) {
        if (this.ColorUtils) {
            return i % 24;
        }
        if (i % 12 == 0) {
            return 12;
        }
        return IsEnabledMessage() ? i - 12 : i;
    }

    static int ColorUtilsCompanion(float f) {
        return ((int) ((((double) f) + 1.8325957218792777d) / 0.5235987901687622d)) % 12;
    }

    static int FlutterError(float f) {
        return ((int) ((((double) f) + 1.6231562058117728d) / 0.10471975803375244d)) % 60;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object FlutterError(kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof androidx.compose.material3.TimePickerState$settle$1
            if (r0 == 0) goto L14
            r0 = r10
            androidx.compose.material3.TimePickerState$settle$1 r0 = (androidx.compose.material3.TimePickerState$settle$1) r0
            int r1 = r0.IsEnabledMessageCompanion
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r10 = r0.IsEnabledMessageCompanion
            int r10 = r10 + r2
            r0.IsEnabledMessageCompanion = r10
            goto L19
        L14:
            androidx.compose.material3.TimePickerState$settle$1 r0 = new androidx.compose.material3.TimePickerState$settle$1
            r0.<init>(r9, r10)
        L19:
            r6 = r0
            java.lang.Object r10 = r6.FlutterError
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.IsEnabledMessageCompanion
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 == r3) goto L36
            if (r1 != r2) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto L97
        L2e:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L36:
            java.lang.Object r1 = r6.ColorUtils
            kotlin.Pair r1 = (kotlin.Pair) r1
            java.lang.Object r3 = r6.ColorUtilsCompanion
            androidx.compose.material3.TimePickerState r3 = (androidx.compose.material3.TimePickerState) r3
            kotlin.ResultKt.throwOnFailure(r10)
            goto L6f
        L42:
            kotlin.ResultKt.throwOnFailure(r10)
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10 = r9.ColorUtilsCompanion
            androidx.compose.animation.core.AnimationState<T, V extends androidx.compose.animation.core.AnimationVector> r10 = r10.ColorUtils
            java.lang.Object r10 = r10.getIsEnabledMessage()
            java.lang.Number r10 = (java.lang.Number) r10
            float r10 = r10.floatValue()
            float r1 = r9.ColorUtils()
            kotlin.Pair r1 = androidx.compose.material3.TimePickerKt.ColorUtils(r10, r1)
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10 = r9.ColorUtilsCompanion
            java.lang.Object r4 = r1.getFirst()
            r6.ColorUtilsCompanion = r9
            r6.ColorUtils = r1
            r6.IsEnabledMessageCompanion = r3
            java.lang.Object r10 = r10.ColorUtils(r4, r6)
            if (r10 != r0) goto L6e
            return r0
        L6e:
            r3 = r9
        L6f:
            androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> r10 = r3.ColorUtilsCompanion
            java.lang.Object r3 = r1.getSecond()
            r1 = 0
            r4 = 6
            r5 = 200(0xc8, float:2.8E-43)
            r7 = 0
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.animation.core.AnimationSpecKt.ColorUtilsCompanion(r5, r1, r7, r4)
            r4 = r1
            androidx.compose.animation.core.AnimationSpec r4 = (androidx.compose.animation.core.AnimationSpec) r4
            r6.ColorUtilsCompanion = r7
            r6.ColorUtils = r7
            r6.IsEnabledMessageCompanion = r2
            r5 = 0
            r8 = 12
            r1 = r10
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r7
            r7 = r8
            java.lang.Object r10 = androidx.compose.animation.core.Animatable.FlutterError(r1, r2, r3, r4, r5, r6, r7)
            if (r10 != r0) goto L97
            return r0
        L97:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState.FlutterError(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0101 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(float r11, float r12, float r13, boolean r14, kotlin.coroutines.Continuation<? super kotlin.Unit> r15) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerState.ColorUtils(float, float, float, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/material3/TimePickerState$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final long WakelockPlusApiCompanion() {
        return ((DpOffset) this.ArtificialStackFrames.getIsEnabledMessage()).ColorUtils;
    }

    public final void ColorUtils(boolean z) {
        this.ToggleMessage.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void FlutterError(boolean z) {
        this.ToggleMessageCompanion.IsEnabledMessage(Boolean.valueOf(z));
    }

    public final void WakelockPlusApi(float f) {
        this.FlutterError.IsEnabledMessage(f);
    }

    public final void ToggleMessageCompanion(float f) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(f);
    }

    final boolean IsEnabledMessage() {
        return ((Boolean) this.Messages_gKt.getIsEnabledMessage()).booleanValue();
    }

    public static final /* synthetic */ int IsEnabledMessageCompanion(float f) {
        return ((int) ((((double) f) + 1.8325957218792777d) / 0.5235987901687622d)) % 12;
    }

    public static final /* synthetic */ int IsEnabledMessage(float f) {
        return ((int) ((((double) f) + 1.6231562058117728d) / 0.10471975803375244d)) % 60;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final boolean getColorUtils() {
        return this.ColorUtils;
    }

    public final Animatable<Float, AnimationVector1D> IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }
}
