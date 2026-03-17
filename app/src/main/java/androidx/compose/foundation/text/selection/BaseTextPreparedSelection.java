package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.StringHelpersKt;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text.selection.BaseTextPreparedSelection;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u000b\b \u0018\u0000 1*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002:\u00011B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\r\u0010\u0015\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0013J\r\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0013J\u000f\u0010\u0018\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0013J\u000f\u0010\u0019\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0019\u0010\u0013J\r\u0010\u001a\u001a\u00028\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u000f\u0010\u001b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u0013J\r\u0010\u001c\u001a\u00028\u0000¢\u0006\u0004\b\u001c\u0010\u0013J\r\u0010\u001d\u001a\u00028\u0000¢\u0006\u0004\b\u001d\u0010\u0013J\r\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u0013J\r\u0010\u001f\u001a\u00028\u0000¢\u0006\u0004\b\u001f\u0010\u0013J\r\u0010 \u001a\u00028\u0000¢\u0006\u0004\b \u0010\u0013J\r\u0010!\u001a\u00028\u0000¢\u0006\u0004\b!\u0010\u0013J\r\u0010\"\u001a\u00028\u0000¢\u0006\u0004\b\"\u0010\u0013J\r\u0010#\u001a\u00028\u0000¢\u0006\u0004\b#\u0010\u0013J\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010\u0013J\r\u0010%\u001a\u00028\u0000¢\u0006\u0004\b%\u0010\u0013J\u001b\u0010\u0012\u001a\u00020&*\u00020\u00072\u0006\u0010\u0004\u001a\u00020&H\u0002¢\u0006\u0004\b\u0012\u0010'R\u0016\u0010\u0014\u001a\u00020\u00038\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b(\u0010)R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\u0006\n\u0004\b\u0012\u0010*R\u0017\u0010(\u001a\u00020\t8\u0007¢\u0006\f\n\u0004\b\u0014\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010.R\u0014\u0010,\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010)R\u0019\u0010\u0017\u001a\u00020\u00058\u0007@\u0006X\u0087\fø\u0001\u0000¢\u0006\u0006\n\u0004\b,\u0010.R\u001a\u0010\u001a\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010/\u001a\u0004\b(\u00100\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "T", "", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextRange;", "p1", "Landroidx/compose/ui/text/TextLayoutResult;", "p2", "Landroidx/compose/ui/text/input/OffsetMapping;", "p3", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "p4", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;JLandroidx/compose/ui/text/TextLayoutResult;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtilsCompanion", "()Landroidx/compose/foundation/text/selection/BaseTextPreparedSelection;", "IsEnabledMessage", "WakelockPlusApiCompanion", "ICustomTabsCallbackDefault", "ToggleMessageCompanion", "_BOUNDARY", "ICustomTabsServiceDefault", "Messages_gKt", "ICustomTabsCallback_Parcel", "ToggleMessage", "WakelockPlusApi", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanionExternalSyntheticLambda0", "WakelockPlusApiCompanioncodec2", "WakelockPlusApiCodec", "_CREATION", "ICustomTabsCallback", "CoroutineDebuggingKt", "", "(Landroidx/compose/ui/text/TextLayoutResult;I)I", "FlutterError", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/ui/text/input/OffsetMapping;", "ColorUtils", "()Landroidx/compose/ui/text/input/OffsetMapping;", "J", "Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "()Landroidx/compose/foundation/text/selection/TextPreparedSelectionState;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseTextPreparedSelection<T extends BaseTextPreparedSelection<T>> {
    public static final int IsEnabledMessageCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public long ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final TextLayoutResult IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public AnnotatedString IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final OffsetMapping FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final long ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final AnnotatedString ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final TextPreparedSelectionState Messages_gKt;

    private BaseTextPreparedSelection(AnnotatedString annotatedString, long j, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState) {
        this.ColorUtils = annotatedString;
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessageCompanion = textLayoutResult;
        this.FlutterError = offsetMapping;
        this.Messages_gKt = textPreparedSelectionState;
        this.ToggleMessageCompanion = j;
        this.IsEnabledMessage = annotatedString;
    }

    public final boolean IsEnabledMessageCompanion() {
        TextLayoutResult textLayoutResult = this.IsEnabledMessageCompanion;
        return (textLayoutResult != null ? textLayoutResult.FlutterError.WakelockPlusApiCompanioncodec2(this.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(this.ToggleMessageCompanion))) : null) != ResolvedTextDirection.Rtl;
    }

    public static /* synthetic */ int FlutterError(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult) {
        for (int iIsEnabledMessageCompanion = baseTextPreparedSelection.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(baseTextPreparedSelection.ToggleMessageCompanion)); iIsEnabledMessageCompanion < baseTextPreparedSelection.ColorUtils.length(); iIsEnabledMessageCompanion++) {
            long jWakelockPlusApiCodec = textLayoutResult.FlutterError.WakelockPlusApiCodec(RangesKt.coerceAtMost(iIsEnabledMessageCompanion, baseTextPreparedSelection.IsEnabledMessage.getColorUtils().length() - 1));
            if (TextRange.IsEnabledMessage(jWakelockPlusApiCodec) > iIsEnabledMessageCompanion) {
                return baseTextPreparedSelection.FlutterError.IsEnabledMessage(TextRange.IsEnabledMessage(jWakelockPlusApiCodec));
            }
        }
        return baseTextPreparedSelection.ColorUtils.length();
    }

    public static /* synthetic */ int IsEnabledMessageCompanion(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult) {
        for (int iIsEnabledMessageCompanion = baseTextPreparedSelection.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(baseTextPreparedSelection.ToggleMessageCompanion)); iIsEnabledMessageCompanion > 0; iIsEnabledMessageCompanion--) {
            long jWakelockPlusApiCodec = textLayoutResult.FlutterError.WakelockPlusApiCodec(RangesKt.coerceAtMost(iIsEnabledMessageCompanion, baseTextPreparedSelection.IsEnabledMessage.getColorUtils().length() - 1));
            if (TextRange.Messages_gKt(jWakelockPlusApiCodec) < iIsEnabledMessageCompanion) {
                return baseTextPreparedSelection.FlutterError.IsEnabledMessage(TextRange.Messages_gKt(jWakelockPlusApiCodec));
            }
        }
        return 0;
    }

    public static /* synthetic */ int ColorUtils(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult) {
        return baseTextPreparedSelection.FlutterError.IsEnabledMessage(textLayoutResult.FlutterError.Messages_gKt(textLayoutResult.FlutterError.WakelockPlusApiCompanion(baseTextPreparedSelection.FlutterError.IsEnabledMessageCompanion(TextRange.ToggleMessageCompanion(baseTextPreparedSelection.ToggleMessageCompanion)))));
    }

    public static /* synthetic */ int IsEnabledMessage(BaseTextPreparedSelection baseTextPreparedSelection, TextLayoutResult textLayoutResult) {
        return baseTextPreparedSelection.FlutterError.IsEnabledMessage(textLayoutResult.FlutterError.FlutterError(textLayoutResult.FlutterError.WakelockPlusApiCompanion(baseTextPreparedSelection.FlutterError.IsEnabledMessageCompanion(TextRange.ToggleMessage(baseTextPreparedSelection.ToggleMessageCompanion))), true));
    }

    private final int ColorUtilsCompanion(TextLayoutResult textLayoutResult, int i) {
        int iIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(TextRange.IsEnabledMessage(this.ToggleMessageCompanion));
        if (this.Messages_gKt.FlutterError == null) {
            this.Messages_gKt.FlutterError = Float.valueOf(textLayoutResult.FlutterError.IsEnabledMessageCompanion(iIsEnabledMessageCompanion).getColorUtils());
        }
        int iWakelockPlusApiCompanion = textLayoutResult.FlutterError.WakelockPlusApiCompanion(iIsEnabledMessageCompanion) + i;
        if (iWakelockPlusApiCompanion < 0) {
            return 0;
        }
        if (iWakelockPlusApiCompanion >= textLayoutResult.FlutterError.getFlutterError()) {
            return this.IsEnabledMessage.getColorUtils().length();
        }
        float fToggleMessageCompanion = textLayoutResult.FlutterError.ToggleMessageCompanion(iWakelockPlusApiCompanion);
        Float f = this.Messages_gKt.FlutterError;
        Intrinsics.checkNotNull(f);
        Float f2 = f;
        float fFloatValue = f2.floatValue();
        if ((!IsEnabledMessageCompanion() || fFloatValue < textLayoutResult.FlutterError.ToggleMessage(iWakelockPlusApiCompanion)) && (IsEnabledMessageCompanion() || fFloatValue > textLayoutResult.FlutterError.WakelockPlusApi(iWakelockPlusApiCompanion))) {
            return this.FlutterError.IsEnabledMessage(textLayoutResult.FlutterError.FlutterError(OffsetKt.ColorUtils(f2.floatValue(), fToggleMessageCompanion - 1.0f)));
        }
        return textLayoutResult.FlutterError.FlutterError(iWakelockPlusApiCompanion, true);
    }

    public final T IsEnabledMessage() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                ICustomTabsServiceDefault();
            } else {
                ICustomTabsCallbackDefault();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T ToggleMessage() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                ICustomTabsCallbackDefault();
            } else {
                ICustomTabsServiceDefault();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    private final T ICustomTabsServiceDefault() {
        int iColorUtils;
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0 && (iColorUtils = StringHelpers_androidKt.ColorUtils(this.IsEnabledMessage.getColorUtils(), TextRange.IsEnabledMessage(this.ToggleMessageCompanion))) != -1) {
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iColorUtils, iColorUtils);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    private final T ICustomTabsCallbackDefault() {
        int iFlutterError;
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0 && (iFlutterError = StringHelpers_androidKt.FlutterError(this.IsEnabledMessage.getColorUtils(), TextRange.IsEnabledMessage(this.ToggleMessageCompanion))) != -1) {
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApiCompanionExternalSyntheticLambda1() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(0, 0);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T ArtificialStackFrames() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            int length = this.IsEnabledMessage.getColorUtils().length();
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(length, length);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApiCompanion() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                ICustomTabsCallback_Parcel();
            } else {
                _BOUNDARY();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApi() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                _BOUNDARY();
            } else {
                ICustomTabsCallback_Parcel();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    private final T _BOUNDARY() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            TextLayoutResult textLayoutResult = this.IsEnabledMessageCompanion;
            Integer numValueOf = textLayoutResult != null ? Integer.valueOf(FlutterError(this, textLayoutResult)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                this.ToggleMessageCompanion = TextRangeKt.FlutterError(iIntValue, iIntValue);
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    private final T ICustomTabsCallback_Parcel() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            TextLayoutResult textLayoutResult = this.IsEnabledMessageCompanion;
            Integer numValueOf = textLayoutResult != null ? Integer.valueOf(IsEnabledMessageCompanion(this, textLayoutResult)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                this.ToggleMessageCompanion = TextRangeKt.FlutterError(iIntValue, iIntValue);
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T Messages_gKt() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            int iIsEnabledMessage = StringHelpersKt.IsEnabledMessage(this.IsEnabledMessage.getColorUtils(), TextRange.ToggleMessageCompanion(this.ToggleMessageCompanion));
            if (iIsEnabledMessage == TextRange.ToggleMessageCompanion(this.ToggleMessageCompanion) && iIsEnabledMessage != 0) {
                iIsEnabledMessage = StringHelpersKt.IsEnabledMessage(this.IsEnabledMessage.getColorUtils(), iIsEnabledMessage - 1);
            }
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iIsEnabledMessage, iIsEnabledMessage);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T ToggleMessageCompanion() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            int iFlutterError = StringHelpersKt.FlutterError(this.IsEnabledMessage.getColorUtils(), TextRange.ToggleMessage(this.ToggleMessageCompanion));
            if (iFlutterError == TextRange.ToggleMessage(this.ToggleMessageCompanion) && iFlutterError != this.IsEnabledMessage.getColorUtils().length()) {
                iFlutterError = StringHelpersKt.FlutterError(this.IsEnabledMessage.getColorUtils(), iFlutterError + 1);
            }
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iFlutterError, iFlutterError);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T ICustomTabsCallback() {
        TextLayoutResult textLayoutResult;
        if (this.IsEnabledMessage.getColorUtils().length() > 0 && (textLayoutResult = this.IsEnabledMessageCompanion) != null) {
            int iColorUtilsCompanion = ColorUtilsCompanion(textLayoutResult, -1);
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iColorUtilsCompanion, iColorUtilsCompanion);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T ColorUtilsCompanion() {
        TextLayoutResult textLayoutResult;
        if (this.IsEnabledMessage.getColorUtils().length() > 0 && (textLayoutResult = this.IsEnabledMessageCompanion) != null) {
            int iColorUtilsCompanion = ColorUtilsCompanion(textLayoutResult, 1);
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(iColorUtilsCompanion, iColorUtilsCompanion);
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T _CREATION() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            TextLayoutResult textLayoutResult = this.IsEnabledMessageCompanion;
            Integer numValueOf = textLayoutResult != null ? Integer.valueOf(ColorUtils(this, textLayoutResult)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                this.ToggleMessageCompanion = TextRangeKt.FlutterError(iIntValue, iIntValue);
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApiCompanionExternalSyntheticLambda0() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            TextLayoutResult textLayoutResult = this.IsEnabledMessageCompanion;
            Integer numValueOf = textLayoutResult != null ? Integer.valueOf(IsEnabledMessage(this, textLayoutResult)) : null;
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                this.ToggleMessageCompanion = TextRangeKt.FlutterError(iIntValue, iIntValue);
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApiCompanioncodec2() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                _CREATION();
            } else {
                WakelockPlusApiCompanionExternalSyntheticLambda0();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T WakelockPlusApiCodec() {
        getMessages_gKt().FlutterError = null;
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            if (IsEnabledMessageCompanion()) {
                WakelockPlusApiCompanionExternalSyntheticLambda0();
            } else {
                _CREATION();
            }
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    public final T CoroutineDebuggingKt() {
        if (this.IsEnabledMessage.getColorUtils().length() > 0) {
            this.ToggleMessageCompanion = TextRangeKt.FlutterError(TextRange.Messages_gKt(this.ColorUtilsCompanion), TextRange.IsEnabledMessage(this.ToggleMessageCompanion));
        }
        Intrinsics.checkNotNull(this, "");
        return this;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final TextPreparedSelectionState getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final OffsetMapping getFlutterError() {
        return this.FlutterError;
    }

    public /* synthetic */ BaseTextPreparedSelection(AnnotatedString annotatedString, long j, TextLayoutResult textLayoutResult, OffsetMapping offsetMapping, TextPreparedSelectionState textPreparedSelectionState, DefaultConstructorMarker defaultConstructorMarker) {
        this(annotatedString, j, textLayoutResult, offsetMapping, textPreparedSelectionState);
    }
}
