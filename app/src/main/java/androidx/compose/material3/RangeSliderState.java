package androidx.compose.material3;

import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0014\n\u0002\b\b\u0018\u00002\u00020\u0001BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u000e¢\u0006\u0006\"\u0004\b\u0013\u0010\u0014R+\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018\"\u0004\b\u0019\u0010\u0014R\u001e\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028G@GX\u0086\u000e¢\u0006\u0006\"\u0004\b\u000f\u0010\u0014R+\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0017\u001a\u0004\b\u000f\u0010\u0018\"\u0004\b\u001a\u0010\u0014R\u0014\u0010\u000f\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00028AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018R+\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018\"\u0004\b\u0016\u0010\u0014R&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u001c8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000e8A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b\u000f\u0010$R+\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0011\u0010\u0018\"\u0004\b\u0011\u0010\u0014R+\u0010%\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018\"\u0004\b\u0015\u0010\u0014R$\u0010'\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\b\u0018\u00010\u001c8\u0001@\u0001X\u0081\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\"\u0010*\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010(\u001a\u0004\b\u001d\u0010)R+\u0010+\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001f\u0010\u0014R+\u0010,\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0017\u001a\u0004\b%\u0010\u0018\"\u0004\b\u001b\u0010\u0014R+\u0010-\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0017\u001a\u0004\b*\u0010\u0018\"\u0004\b\u001d\u0010\u0014R\u001a\u00100\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b'\u0010/R\u001a\u00104\u001a\u0002018\u0001X\u0081\u0004¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b+\u00103R+\u00107\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00058A@AX\u0081\u008e\u0002¢\u0006\u0012\n\u0004\b'\u00105\u001a\u0004\b,\u0010/\"\u0004\b\u0015\u00106R \u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b7\u00109"}, d2 = {"Landroidx/compose/material3/RangeSliderState;", "", "", "p0", "p1", "", "p2", "Lkotlin/Function0;", "", "p3", "Lkotlin/ranges/ClosedFloatingPointRange;", "p4", "<init>", "(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "", "FlutterError", "(ZF)V", "ColorUtils", "(FFF)F", "IsEnabledMessageCompanion", "(F)V", "ColorUtilsCompanion", "IsEnabledMessage", "Landroidx/compose/runtime/MutableFloatState;", "()F", "ToggleMessageCompanion", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lkotlin/Function1;", "ToggleMessage", "Lkotlin/jvm/functions/Function1;", "Messages_gKt", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/runtime/MutableState;", "_BOUNDARY", "()Z", "(Z)V", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/material3/SliderRange;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCodec", "ICustomTabsCallbackDefault", "I", "()I", "_CREATION", "", "[F", "()[F", "CoroutineDebuggingKt", "Landroidx/compose/runtime/MutableIntState;", "(I)V", "ICustomTabsCallback", "Lkotlin/ranges/ClosedFloatingPointRange;", "()Lkotlin/ranges/ClosedFloatingPointRange;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class RangeSliderState {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final int _CREATION;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Function1<? super SliderRange, Unit> WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApi;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutableFloatState ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutableFloatState IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Function0<Unit> ArtificialStackFrames;
    private final Function1<Boolean, Unit> ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final float[] CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final MutableState Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableFloatState ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final MutableIntState ICustomTabsCallback;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableFloatState WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final ClosedFloatingPointRange<Float> _BOUNDARY;

    public RangeSliderState(float f, float f2, int i, Function0<Unit> function0, ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this._CREATION = i;
        this.ArtificialStackFrames = function0;
        this._BOUNDARY = closedFloatingPointRange;
        this.IsEnabledMessage = PrimitiveSnapshotStateKt.ColorUtils(f);
        this.ColorUtils = PrimitiveSnapshotStateKt.ColorUtils(f2);
        this.CoroutineDebuggingKt = SliderKt.ColorUtilsCompanion(i);
        this.ICustomTabsCallbackDefault = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.WakelockPlusApi = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.ICustomTabsCallback = SnapshotIntStateKt.ColorUtils(0);
        this.WakelockPlusApiCodec = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.Messages_gKt = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
        this.ToggleMessage = new Function1<Boolean, Unit>() { // from class: androidx.compose.material3.RangeSliderState$gestureEndAction$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Boolean bool) {
                FlutterError(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void FlutterError(boolean z) {
                Function0<Unit> function0ToggleMessage = this.IsEnabledMessageCompanion.ToggleMessage();
                if (function0ToggleMessage != null) {
                    function0ToggleMessage.invoke();
                }
            }

            {
                super(1);
            }
        };
        this.WakelockPlusApiCompanion = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
        this.WakelockPlusApiCompanioncodec2 = PrimitiveSnapshotStateKt.ColorUtils(0.0f);
    }

    public /* synthetic */ RangeSliderState(float f, float f2, int i, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0.0f : f, (i2 & 2) != 0 ? 1.0f : f2, (i2 & 4) != 0 ? 0 : i, (i2 & 8) != 0 ? null : function0, (i2 & 16) != 0 ? RangesKt.rangeTo(0.0f, 1.0f) : closedFloatingPointRange);
    }

    final float FlutterError() {
        return this.IsEnabledMessage.IsEnabledMessageCompanion();
    }

    final float IsEnabledMessageCompanion() {
        return this.ColorUtils.IsEnabledMessageCompanion();
    }

    public final void FlutterError(float f) {
        WakelockPlusApiCompanion(SliderKt.ColorUtilsCompanion(RangesKt.coerceIn(f, this._BOUNDARY.getStart().floatValue(), IsEnabledMessageCompanion()), this.CoroutineDebuggingKt, this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue()));
    }

    public final float ArtificialStackFrames() {
        return this.ICustomTabsCallbackDefault.IsEnabledMessageCompanion();
    }

    public final float WakelockPlusApiCompanion() {
        return this.WakelockPlusApi.IsEnabledMessageCompanion();
    }

    public final int WakelockPlusApiCodec() {
        return this.ICustomTabsCallback.IsEnabledMessageCompanion();
    }

    public final float WakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    public final float WakelockPlusApi() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean _BOUNDARY() {
        return ((Boolean) this.Messages_gKt.getIsEnabledMessage()).booleanValue();
    }

    final float ColorUtils() {
        return this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
    }

    final float IsEnabledMessage() {
        return this.WakelockPlusApiCompanioncodec2.IsEnabledMessageCompanion();
    }

    public final void FlutterError(boolean p0, float p1) {
        long jColorUtilsCompanion;
        if (p0) {
            WakelockPlusApi(WakelockPlusApiCompanioncodec2() + p1);
            Messages_gKt(ColorUtils(IsEnabledMessage(), ColorUtils(), IsEnabledMessageCompanion()));
            float fWakelockPlusApi = WakelockPlusApi();
            jColorUtilsCompanion = SliderKt.ColorUtilsCompanion(SliderKt.ColorUtilsCompanion(RangesKt.coerceIn(WakelockPlusApiCompanioncodec2(), IsEnabledMessage(), fWakelockPlusApi), this.CoroutineDebuggingKt, IsEnabledMessage(), ColorUtils()), fWakelockPlusApi);
        } else {
            Messages_gKt(WakelockPlusApi() + p1);
            WakelockPlusApi(ColorUtils(IsEnabledMessage(), ColorUtils(), FlutterError()));
            float fWakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2();
            jColorUtilsCompanion = SliderKt.ColorUtilsCompanion(fWakelockPlusApiCompanioncodec2, SliderKt.ColorUtilsCompanion(RangesKt.coerceIn(WakelockPlusApi(), fWakelockPlusApiCompanioncodec2, ColorUtils()), this.CoroutineDebuggingKt, IsEnabledMessage(), ColorUtils()));
        }
        long jColorUtilsCompanion2 = SliderKt.ColorUtilsCompanion(IsEnabledMessage(), ColorUtils(), jColorUtilsCompanion, this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue());
        if (SliderRange.IsEnabledMessage(jColorUtilsCompanion2, SliderKt.ColorUtilsCompanion(FlutterError(), IsEnabledMessageCompanion()))) {
            return;
        }
        Function1<? super SliderRange, Unit> function1 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (function1 == null) {
            FlutterError(SliderRange.ColorUtils(jColorUtilsCompanion2));
            IsEnabledMessageCompanion(SliderRange.ColorUtilsCompanion(jColorUtilsCompanion2));
        } else if (function1 != null) {
            function1.invoke(SliderRange.IsEnabledMessage(jColorUtilsCompanion2));
        }
    }

    public final float ToggleMessageCompanion() {
        return SliderKt.IsEnabledMessageCompanion(this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue(), FlutterError());
    }

    public final float ColorUtilsCompanion() {
        return SliderKt.IsEnabledMessageCompanion(this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue(), IsEnabledMessageCompanion());
    }

    final float ColorUtils(float p0, float p1, float p2) {
        return SliderKt.ColorUtilsCompanion(this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue(), p2, p0, p1);
    }

    private final void WakelockPlusApiCompanion(float f) {
        this.IsEnabledMessage.IsEnabledMessage(f);
    }

    private final void ToggleMessageCompanion(float f) {
        this.ColorUtils.IsEnabledMessage(f);
    }

    public final void ToggleMessage(float f) {
        this.ICustomTabsCallbackDefault.IsEnabledMessage(f);
    }

    public final void IsEnabledMessage(float f) {
        this.WakelockPlusApi.IsEnabledMessage(f);
    }

    public final void ColorUtilsCompanion(int i) {
        this.ICustomTabsCallback.IsEnabledMessageCompanion(i);
    }

    public final void WakelockPlusApi(float f) {
        this.WakelockPlusApiCodec.IsEnabledMessage(f);
    }

    public final void Messages_gKt(float f) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(f);
    }

    public final void FlutterError(boolean z) {
        this.Messages_gKt.IsEnabledMessage(Boolean.valueOf(z));
    }

    final void ColorUtils(float f) {
        this.WakelockPlusApiCompanion.IsEnabledMessage(f);
    }

    final void ColorUtilsCompanion(float f) {
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(f);
    }

    public final void IsEnabledMessageCompanion(float f) {
        ToggleMessageCompanion(SliderKt.ColorUtilsCompanion(RangesKt.coerceIn(f, FlutterError(), this._BOUNDARY.getEndInclusive().floatValue()), this.CoroutineDebuggingKt, this._BOUNDARY.getStart().floatValue(), this._BOUNDARY.getEndInclusive().floatValue()));
    }

    public final ClosedFloatingPointRange<Float> ICustomTabsCallback() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final float[] getCoroutineDebuggingKt() {
        return this.CoroutineDebuggingKt;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final int get_CREATION() {
        return this._CREATION;
    }

    public final Function0<Unit> ToggleMessage() {
        return this.ArtificialStackFrames;
    }

    public final Function1<Boolean, Unit> Messages_gKt() {
        return this.ToggleMessage;
    }

    public RangeSliderState() {
        this(0.0f, 0.0f, 0, null, null, 31, null);
    }
}
