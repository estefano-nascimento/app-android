package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\r\u0010\u0016\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0012J\u000f\u0010\u0018\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\r\u0010\u0019\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u0012J\u000f\u0010\u001a\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0012J\r\u0010\u001c\u001a\u00020\u0000¢\u0006\u0004\b\u001c\u0010\u0012J\r\u0010\u001d\u001a\u00020\u0000¢\u0006\u0004\b\u001d\u0010\u0012J\r\u0010\u001e\u001a\u00020\u0000¢\u0006\u0004\b\u001e\u0010\u0012J\r\u0010\u001f\u001a\u00020\u0000¢\u0006\u0004\b\u001f\u0010\u0012J\r\u0010 \u001a\u00020\u0000¢\u0006\u0004\b \u0010\u0012J\r\u0010!\u001a\u00020\u0000¢\u0006\u0004\b!\u0010\u0012J\r\u0010\"\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010\u0012J\r\u0010#\u001a\u00020\u0000¢\u0006\u0004\b#\u0010\u0012J\r\u0010$\u001a\u00020\u0000¢\u0006\u0004\b$\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u000f*\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010%R\u0017\u0010\u0014\u001a\u00020&8\u0007¢\u0006\f\n\u0004\b\u0013\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0013\u001a\u00020*8\u0007@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0010\u0010+R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010,R\u0014\u0010(\u001a\u00020-8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010.R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u00100R\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u00101\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelection;", "", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "p0", "Landroidx/compose/ui/text/TextLayoutResult;", "p1", "", "p2", "Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelectionState;", "p3", "<init>", "(Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextLayoutResult;FLandroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelectionState;)V", "", "ColorUtils", "()Z", "", "ColorUtilsCompanion", "(I)I", "()Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelection;", "FlutterError", "IsEnabledMessageCompanion", "_CREATION", "ToggleMessage", "ICustomTabsCallbackDefault", "_BOUNDARY", "WakelockPlusApiCompanion", "ICustomTabsServiceDefault", "Messages_gKt", "ToggleMessageCompanion", "WakelockPlusApi", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda0", "ArtificialStackFrames", "CoroutineDebuggingKt", "ICustomTabsCallback", "(Landroidx/compose/ui/text/TextLayoutResult;I)I", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "IsEnabledMessage", "()Landroidx/compose/foundation/text2/input/TextFieldCharSequence;", "Landroidx/compose/ui/text/TextRange;", "J", "Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "", "Ljava/lang/String;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/foundation/text2/input/internal/TextFieldPreparedSelectionState;", CoreConstants.Wrapper.Type.FLUTTER, "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextFieldPreparedSelection {
    public static final int IsEnabledMessage = 8;
    final TextLayoutResult ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    long FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextFieldCharSequence IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String IsEnabledMessage;
    private final TextFieldPreparedSelectionState Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final TransformedTextFieldState ColorUtilsCompanion;
    private final float WakelockPlusApi;

    public TextFieldPreparedSelection(TransformedTextFieldState transformedTextFieldState, TextLayoutResult textLayoutResult, float f, TextFieldPreparedSelectionState textFieldPreparedSelectionState) {
        this.ColorUtilsCompanion = transformedTextFieldState;
        this.ColorUtils = textLayoutResult;
        this.WakelockPlusApi = f;
        this.Messages_gKt = textFieldPreparedSelectionState;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                TextFieldCharSequence textFieldCharSequenceColorUtils = transformedTextFieldState.ColorUtils();
                snapshotFlutterError.ColorUtilsCompanion();
                this.IsEnabledMessageCompanion = textFieldCharSequenceColorUtils;
                this.FlutterError = textFieldCharSequenceColorUtils.getColorUtilsCompanion();
                this.IsEnabledMessage = textFieldCharSequenceColorUtils.toString();
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } catch (Throwable th) {
            snapshotFlutterError.ColorUtilsCompanion();
            throw th;
        }
    }

    final int ColorUtilsCompanion(int p0) {
        Rect rectIsEnabledMessageCompanion = this.ColorUtils.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(this.IsEnabledMessageCompanion.getColorUtilsCompanion()));
        float f = this.WakelockPlusApi * p0;
        Rect rect = new Rect(rectIsEnabledMessageCompanion.ColorUtils + 0.0f, rectIsEnabledMessageCompanion.FlutterError + f, rectIsEnabledMessageCompanion.IsEnabledMessageCompanion + 0.0f, rectIsEnabledMessageCompanion.IsEnabledMessage + f);
        float fToggleMessageCompanion = this.ColorUtils.FlutterError.ToggleMessageCompanion(this.ColorUtils.FlutterError.ColorUtils(rect.getFlutterError()));
        if (Math.abs(rect.getFlutterError() - fToggleMessageCompanion) <= Math.abs(rect.getIsEnabledMessage() - fToggleMessageCompanion)) {
            return this.ColorUtils.FlutterError.FlutterError(OffsetKt.ColorUtils(rect.ColorUtils, rect.IsEnabledMessage));
        }
        return this.ColorUtils.FlutterError.FlutterError(OffsetKt.ColorUtils(rect.ColorUtils, rect.FlutterError));
    }

    final boolean ColorUtils() {
        return this.ColorUtils.FlutterError.WakelockPlusApiCompanioncodec2(TextRange.IsEnabledMessage(this.FlutterError)) == ResolvedTextDirection.Ltr;
    }

    static /* synthetic */ int ColorUtils(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult) {
        for (int iIsEnabledMessage = TextRange.IsEnabledMessage(textFieldPreparedSelection.FlutterError); iIsEnabledMessage < textFieldPreparedSelection.IsEnabledMessageCompanion.length(); iIsEnabledMessage++) {
            long jWakelockPlusApiCodec = textLayoutResult.FlutterError.WakelockPlusApiCodec(RangesKt.coerceAtMost(iIsEnabledMessage, textFieldPreparedSelection.IsEnabledMessage.length() - 1));
            if (TextRange.IsEnabledMessage(jWakelockPlusApiCodec) > iIsEnabledMessage) {
                return TextRange.IsEnabledMessage(jWakelockPlusApiCodec);
            }
        }
        return textFieldPreparedSelection.IsEnabledMessageCompanion.length();
    }

    static /* synthetic */ int IsEnabledMessage(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult) {
        for (int iIsEnabledMessage = TextRange.IsEnabledMessage(textFieldPreparedSelection.FlutterError); iIsEnabledMessage > 0; iIsEnabledMessage--) {
            long jWakelockPlusApiCodec = textLayoutResult.FlutterError.WakelockPlusApiCodec(RangesKt.coerceAtMost(iIsEnabledMessage, textFieldPreparedSelection.IsEnabledMessage.length() - 1));
            if (TextRange.Messages_gKt(jWakelockPlusApiCodec) < iIsEnabledMessage) {
                return TextRange.Messages_gKt(jWakelockPlusApiCodec);
            }
        }
        return 0;
    }

    static /* synthetic */ int ColorUtilsCompanion(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult) {
        return textLayoutResult.FlutterError.Messages_gKt(textLayoutResult.FlutterError.WakelockPlusApiCompanion(TextRange.ToggleMessageCompanion(textFieldPreparedSelection.FlutterError)));
    }

    static /* synthetic */ int FlutterError(TextFieldPreparedSelection textFieldPreparedSelection, TextLayoutResult textLayoutResult) {
        return textLayoutResult.FlutterError.FlutterError(textLayoutResult.FlutterError.WakelockPlusApiCompanion(TextRange.ToggleMessage(textFieldPreparedSelection.FlutterError)), true);
    }

    private final int FlutterError(TextLayoutResult textLayoutResult, int i) {
        int iIsEnabledMessage = TextRange.IsEnabledMessage(this.FlutterError);
        if (Float.isNaN(this.Messages_gKt.FlutterError)) {
            this.Messages_gKt.FlutterError = textLayoutResult.FlutterError.IsEnabledMessageCompanion(iIsEnabledMessage).getColorUtils();
        }
        int iWakelockPlusApiCompanion = textLayoutResult.FlutterError.WakelockPlusApiCompanion(iIsEnabledMessage) + i;
        if (iWakelockPlusApiCompanion < 0) {
            return 0;
        }
        if (iWakelockPlusApiCompanion >= textLayoutResult.FlutterError.getFlutterError()) {
            return this.IsEnabledMessage.length();
        }
        float fToggleMessageCompanion = textLayoutResult.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion);
        float f = this.Messages_gKt.FlutterError;
        if ((!ColorUtils() || f < textLayoutResult.FlutterError.ToggleMessage(iWakelockPlusApiCompanion)) && (ColorUtils() || f > textLayoutResult.FlutterError.WakelockPlusApi(iWakelockPlusApiCompanion))) {
            return textLayoutResult.FlutterError.FlutterError(OffsetKt.ColorUtils(f, fToggleMessageCompanion - 1.0f));
        }
        return textLayoutResult.FlutterError.FlutterError(iWakelockPlusApiCompanion, true);
    }

    private final TextFieldPreparedSelection _CREATION() {
        int iFlutterError;
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0 && (iFlutterError = StringHelpers_androidKt.FlutterError(this.IsEnabledMessage, TextRange.IsEnabledMessage(this.FlutterError))) != -1) {
            this.FlutterError = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        return this;
    }

    private final TextFieldPreparedSelection ICustomTabsCallbackDefault() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iColorUtils = ColorUtils(this, this.ColorUtils);
            this.FlutterError = TextRangeKt.FlutterError(iColorUtils, iColorUtils);
        }
        return this;
    }

    private final TextFieldPreparedSelection _BOUNDARY() {
        int iColorUtils;
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0 && (iColorUtils = StringHelpers_androidKt.ColorUtils(this.IsEnabledMessage, TextRange.IsEnabledMessage(this.FlutterError))) != -1) {
            this.FlutterError = TextRangeKt.FlutterError(iColorUtils, iColorUtils);
        }
        return this;
    }

    private final TextFieldPreparedSelection ICustomTabsServiceDefault() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iIsEnabledMessage = IsEnabledMessage(this, this.ColorUtils);
            this.FlutterError = TextRangeKt.FlutterError(iIsEnabledMessage, iIsEnabledMessage);
        }
        return this;
    }

    public final TextFieldPreparedSelection ColorUtilsCompanion() {
        if (this.IsEnabledMessage.length() > 0) {
            int iFlutterError = FlutterError(this.ColorUtils, 1);
            this.FlutterError = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        return this;
    }

    public final TextFieldPreparedSelection FlutterError() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                _BOUNDARY();
            } else {
                _CREATION();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection IsEnabledMessageCompanion() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                ICustomTabsServiceDefault();
            } else {
                ICustomTabsCallbackDefault();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection ToggleMessage() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iFlutterError = StringHelpersKt.FlutterError(this.IsEnabledMessage, TextRange.ToggleMessage(this.FlutterError));
            if (iFlutterError == TextRange.ToggleMessage(this.FlutterError) && iFlutterError != this.IsEnabledMessage.length()) {
                iFlutterError = StringHelpersKt.FlutterError(this.IsEnabledMessage, iFlutterError + 1);
            }
            this.FlutterError = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApiCompanion() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iIsEnabledMessage = StringHelpersKt.IsEnabledMessage(this.IsEnabledMessage, TextRange.ToggleMessageCompanion(this.FlutterError));
            if (iIsEnabledMessage == TextRange.ToggleMessageCompanion(this.FlutterError) && iIsEnabledMessage != 0) {
                iIsEnabledMessage = StringHelpersKt.IsEnabledMessage(this.IsEnabledMessage, iIsEnabledMessage - 1);
            }
            this.FlutterError = TextRangeKt.FlutterError(iIsEnabledMessage, iIsEnabledMessage);
        }
        return this;
    }

    public final TextFieldPreparedSelection Messages_gKt() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                _CREATION();
            } else {
                _BOUNDARY();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection ToggleMessageCompanion() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                ICustomTabsCallbackDefault();
            } else {
                ICustomTabsServiceDefault();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApi() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int length = this.IsEnabledMessage.length();
            this.FlutterError = TextRangeKt.FlutterError(length, length);
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApiCompanioncodec2() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            this.FlutterError = TextRangeKt.FlutterError(0, 0);
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApiCompanionExternalSyntheticLambda1() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iFlutterError = FlutterError(this, this.ColorUtils);
            this.FlutterError = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApiCodec() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                ArtificialStackFrames();
            } else {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            if (ColorUtils()) {
                WakelockPlusApiCompanionExternalSyntheticLambda1();
            } else {
                ArtificialStackFrames();
            }
        }
        return this;
    }

    public final TextFieldPreparedSelection ArtificialStackFrames() {
        this.Messages_gKt.FlutterError = Float.NaN;
        if (this.IsEnabledMessage.length() > 0) {
            int iColorUtilsCompanion = ColorUtilsCompanion(this, this.ColorUtils);
            this.FlutterError = TextRangeKt.FlutterError(iColorUtilsCompanion, iColorUtilsCompanion);
        }
        return this;
    }

    public final TextFieldPreparedSelection CoroutineDebuggingKt() {
        if (this.IsEnabledMessage.length() > 0) {
            int iFlutterError = FlutterError(this.ColorUtils, -1);
            this.FlutterError = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        return this;
    }

    public final TextFieldPreparedSelection ICustomTabsCallback() {
        if (this.IsEnabledMessage.length() > 0) {
            this.FlutterError = TextRangeKt.FlutterError(TextRange.Messages_gKt(this.IsEnabledMessageCompanion.getColorUtilsCompanion()), TextRange.IsEnabledMessage(this.FlutterError));
        }
        return this;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TextFieldCharSequence getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
