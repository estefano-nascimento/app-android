package androidx.compose.ui.text.input;

import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidMatrixConversions_androidKt;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.input.pointer.PositionCalculator;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0015R\u0014\u0010\u001f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0017\u0010\f\u001a\u00020 8\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010#\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u0017R\u0018\u0010\u0010\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010(\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\"\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010,R\u0018\u0010!\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010/\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/input/CursorAnchorInfoController;", "", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "p0", "Landroidx/compose/ui/text/input/InputMethodManager;", "p1", "<init>", "(Landroidx/compose/ui/input/pointer/PositionCalculator;Landroidx/compose/ui/text/input/InputMethodManager;)V", "", "ColorUtilsCompanion", "()V", "Landroid/graphics/Matrix;", "WakelockPlusApiCompanioncodec2", "Landroid/graphics/Matrix;", "FlutterError", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroid/view/inputmethod/CursorAnchorInfo$Builder;", "IsEnabledMessage", "Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/geometry/Rect;", "", "Z", "ColorUtils", "ToggleMessage", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanion", "WakelockPlusApiCodec", "Landroidx/compose/ui/text/input/InputMethodManager;", "WakelockPlusApi", "Landroidx/compose/ui/graphics/Matrix;", "_BOUNDARY", "[F", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/input/OffsetMapping;", "Landroidx/compose/ui/text/input/OffsetMapping;", "CoroutineDebuggingKt", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "ArtificialStackFrames", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/text/input/TextFieldValue;", "Landroidx/compose/ui/text/input/TextFieldValue;", "ICustomTabsCallback", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/TextLayoutResult;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CursorAnchorInfoController {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    TextFieldValue ICustomTabsCallback;
    boolean ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    boolean ToggleMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final PositionCalculator ArtificialStackFrames;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean ToggleMessageCompanion;
    Rect IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    Rect WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final InputMethodManager WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    OffsetMapping WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    TextLayoutResult _BOUNDARY;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Function1<? super Matrix, Unit> WakelockPlusApiCodec = new Function1<Matrix, Unit>() { // from class: androidx.compose.ui.text.input.CursorAnchorInfoController$textFieldToRootTransform$1
        public final void ColorUtils(float[] fArr) {
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Matrix matrix) {
            ColorUtils(matrix.IsEnabledMessage);
            return Unit.INSTANCE;
        }
    };

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final CursorAnchorInfo.Builder IsEnabledMessage = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final float[] WakelockPlusApiCompanioncodec2 = Matrix.IsEnabledMessage();

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final android.graphics.Matrix FlutterError = new android.graphics.Matrix();

    public CursorAnchorInfoController(PositionCalculator positionCalculator, InputMethodManager inputMethodManager) {
        this.ArtificialStackFrames = positionCalculator;
        this.WakelockPlusApi = inputMethodManager;
    }

    final void ColorUtilsCompanion() {
        if (this.WakelockPlusApi.IsEnabledMessageCompanion()) {
            this.WakelockPlusApiCodec.invoke(Matrix.IsEnabledMessageCompanion(this.WakelockPlusApiCompanioncodec2));
            this.ArtificialStackFrames.ColorUtils(this.WakelockPlusApiCompanioncodec2);
            AndroidMatrixConversions_androidKt.ColorUtils(this.FlutterError, this.WakelockPlusApiCompanioncodec2);
            InputMethodManager inputMethodManager = this.WakelockPlusApi;
            CursorAnchorInfo.Builder builder = this.IsEnabledMessage;
            TextFieldValue textFieldValue = this.ICustomTabsCallback;
            Intrinsics.checkNotNull(textFieldValue);
            OffsetMapping offsetMapping = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            Intrinsics.checkNotNull(offsetMapping);
            TextLayoutResult textLayoutResult = this._BOUNDARY;
            Intrinsics.checkNotNull(textLayoutResult);
            android.graphics.Matrix matrix = this.FlutterError;
            Rect rect = this.WakelockPlusApiCompanion;
            Intrinsics.checkNotNull(rect);
            Rect rect2 = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(rect2);
            inputMethodManager.IsEnabledMessage(CursorAnchorInfoBuilder_androidKt.ColorUtilsCompanion(builder, textFieldValue, offsetMapping, textLayoutResult, matrix, rect, rect2, this.ToggleMessageCompanion, this.ColorUtils, this.ToggleMessage, this.Messages_gKt));
            this.ColorUtilsCompanion = false;
        }
    }
}
