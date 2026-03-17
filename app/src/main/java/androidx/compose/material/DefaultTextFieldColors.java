package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u00ad\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003¢\u0006\u0002\u0010\u0018J\u001b\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010\u001dJ\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001e\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010!H\u0096\u0002J\b\u0010\"\u001a\u00020#H\u0016J+\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0017¢\u0006\u0002\u0010'J+\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0017¢\u0006\u0002\u0010'J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010*J+\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0017¢\u0006\u0002\u0010'J\u001b\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010\u001dJ\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010\u001dJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001cH\u0017¢\u0006\u0002\u0010*J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020&H\u0017¢\u0006\u0002\u0010'R\u0016\u0010\u0011\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\n\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0014\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0017\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u000f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\t\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0015\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\r\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0010\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0012\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u000b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u000e\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u0016\u0010\u0013\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006+²\u0006\n\u0010,\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010,\u001a\u00020\u001cX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/DefaultTextFieldColors;", "Landroidx/compose/material/TextFieldColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "(JJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "Landroidx/compose/runtime/State;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "isError", "equals", "other", "", "hashCode", "", "indicatorColor", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "labelColor", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material_release", "focused"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultTextFieldColors implements TextFieldColors {
    private final long ArtificialStackFrames;
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final long CoroutineDebuggingKt;
    private final long FlutterError;
    private final long ICustomTabsCallback;
    private final long ICustomTabsCallbackDefault;
    private final long ICustomTabsService;
    private final long IsEnabledMessage;
    private final long IsEnabledMessageCompanion;
    private final long Messages_gKt;
    private final long ToggleMessage;
    private final long ToggleMessageCompanion;
    private final long WakelockPlusApi;
    private final long WakelockPlusApiCodec;
    private final long WakelockPlusApiCompanion;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final long WakelockPlusApiCompanioncodec2;
    private final long _BOUNDARY;
    private final long _CREATION;

    private DefaultTextFieldColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21) {
        this._BOUNDARY = j;
        this.WakelockPlusApiCompanion = j2;
        this.IsEnabledMessageCompanion = j3;
        this.ToggleMessage = j4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = j5;
        this.CoroutineDebuggingKt = j6;
        this.Messages_gKt = j7;
        this.FlutterError = j8;
        this.ICustomTabsCallback = j9;
        this.ColorUtilsCompanion = j10;
        this.WakelockPlusApiCodec = j11;
        this._CREATION = j12;
        this.WakelockPlusApi = j13;
        this.WakelockPlusApiCompanioncodec2 = j14;
        this.IsEnabledMessage = j15;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = j16;
        this.ICustomTabsService = j17;
        this.ColorUtils = j18;
        this.ArtificialStackFrames = j19;
        this.ICustomTabsCallbackDefault = j20;
        this.ToggleMessageCompanion = j21;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(1016171324);
        if (z) {
            j = z2 ? this.WakelockPlusApiCodec : this.ICustomTabsCallback;
        } else {
            j = this.ColorUtilsCompanion;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> ColorUtils(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(-1519634405);
        if (z) {
            j = z2 ? this.WakelockPlusApiCodec : this.ICustomTabsCallback;
        } else {
            j = this.ColorUtilsCompanion;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, boolean z2, InteractionSource interactionSource, Composer composer) {
        long j;
        composer.IsEnabledMessage(1383318157);
        if (z) {
            j = z2 ? this.WakelockPlusApiCompanioncodec2 : this._CREATION;
        } else {
            j = this.WakelockPlusApi;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        long j;
        State<Color> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(998675979);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        if (!z) {
            j = this.FlutterError;
        } else if (z2) {
            j = this.Messages_gKt;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 : this.CoroutineDebuggingKt;
        }
        long j2 = j;
        if (z) {
            composer.IsEnabledMessage(-2054188841);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j2, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(-2054188736);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), composer, 0);
            composer.Messages_gKt();
        }
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1423938813);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(this.IsEnabledMessage), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessage(boolean z, Composer composer) {
        composer.IsEnabledMessage(264799724);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.ICustomTabsCallbackDefault : this.ToggleMessageCompanion), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> ColorUtilsCompanion(boolean z, boolean z2, InteractionSource interactionSource, Composer composer) {
        long j;
        composer.IsEnabledMessage(727091888);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, 0);
        if (!z) {
            j = this.ColorUtils;
        } else if (z2) {
            j = this.ArtificialStackFrames;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.WakelockPlusApiCompanionExternalSyntheticLambda1 : this.ICustomTabsService;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, Composer composer) {
        composer.IsEnabledMessage(9804418);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this._BOUNDARY : this.WakelockPlusApiCompanion), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, Composer composer) {
        composer.IsEnabledMessage(-1446422485);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.ToggleMessage : this.IsEnabledMessageCompanion), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        DefaultTextFieldColors defaultTextFieldColors = (DefaultTextFieldColors) other;
        return Color.ColorUtils(this._BOUNDARY, defaultTextFieldColors._BOUNDARY) && Color.ColorUtils(this.WakelockPlusApiCompanion, defaultTextFieldColors.WakelockPlusApiCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, defaultTextFieldColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.ToggleMessage, defaultTextFieldColors.ToggleMessage) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, defaultTextFieldColors.WakelockPlusApiCompanionExternalSyntheticLambda0) && Color.ColorUtils(this.CoroutineDebuggingKt, defaultTextFieldColors.CoroutineDebuggingKt) && Color.ColorUtils(this.Messages_gKt, defaultTextFieldColors.Messages_gKt) && Color.ColorUtils(this.FlutterError, defaultTextFieldColors.FlutterError) && Color.ColorUtils(this.ICustomTabsCallback, defaultTextFieldColors.ICustomTabsCallback) && Color.ColorUtils(this.ColorUtilsCompanion, defaultTextFieldColors.ColorUtilsCompanion) && Color.ColorUtils(this.WakelockPlusApiCodec, defaultTextFieldColors.WakelockPlusApiCodec) && Color.ColorUtils(this._CREATION, defaultTextFieldColors._CREATION) && Color.ColorUtils(this.WakelockPlusApi, defaultTextFieldColors.WakelockPlusApi) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, defaultTextFieldColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this.IsEnabledMessage, defaultTextFieldColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, defaultTextFieldColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.ICustomTabsService, defaultTextFieldColors.ICustomTabsService) && Color.ColorUtils(this.ColorUtils, defaultTextFieldColors.ColorUtils) && Color.ColorUtils(this.ArtificialStackFrames, defaultTextFieldColors.ArtificialStackFrames) && Color.ColorUtils(this.ICustomTabsCallbackDefault, defaultTextFieldColors.ICustomTabsCallbackDefault) && Color.ColorUtils(this.ToggleMessageCompanion, defaultTextFieldColors.ToggleMessageCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._BOUNDARY);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.CoroutineDebuggingKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda011 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        int iWakelockPlusApiCompanionExternalSyntheticLambda012 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._CREATION);
        int iWakelockPlusApiCompanionExternalSyntheticLambda013 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda014 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        int iWakelockPlusApiCompanionExternalSyntheticLambda015 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda016 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda017 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsService);
        int iWakelockPlusApiCompanionExternalSyntheticLambda018 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda019 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames);
        return (((((((((((((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda011) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda012) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda013) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda014) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda015) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda016) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda017) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda018) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda019) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackDefault)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
    }

    public /* synthetic */ DefaultTextFieldColors(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, byte b) {
        this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21);
    }
}
