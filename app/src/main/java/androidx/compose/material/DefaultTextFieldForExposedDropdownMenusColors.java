package androidx.compose.material;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material.TextFieldColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0003¢\u0006\u0002\u0010\u0019J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001f\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0096\u0002J\b\u0010#\u001a\u00020$H\u0016J+\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0017¢\u0006\u0002\u0010(J+\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010*\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0017¢\u0006\u0002\u0010(J#\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010+J\u001b\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001eJ\u001b\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010\u001eJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0017¢\u0006\u0002\u0010+J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0017¢\u0006\u0002\u0010(R\u0016\u0010\u0012\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0005\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\n\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0015\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0018\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0004\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0010\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0006\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\t\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0016\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\r\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0011\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0007\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0013\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u000f\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0017\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0002\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u000e\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\b\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001aR\u0016\u0010\u0014\u001a\u00020\u0003X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,²\u0006\n\u0010-\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u001dX\u008a\u0084\u0002²\u0006\n\u0010-\u001a\u00020\u001dX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/DefaultTextFieldForExposedDropdownMenusColors;", "Landroidx/compose/material/TextFieldColors;", "textColor", "Landroidx/compose/ui/graphics/Color;", "disabledTextColor", "cursorColor", "errorCursorColor", "focusedIndicatorColor", "unfocusedIndicatorColor", "errorIndicatorColor", "disabledIndicatorColor", "leadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "trailingIconColor", "focusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "placeholderColor", "disabledPlaceholderColor", "(JJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "Landroidx/compose/runtime/State;", "enabled", "", "(ZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "isError", "equals", "other", "", "hashCode", "", "indicatorColor", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "labelColor", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "(ZZLandroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "material_release", "focused"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultTextFieldForExposedDropdownMenusColors implements TextFieldColors {
    private final long ArtificialStackFrames;
    private final long ColorUtils;
    private final long ColorUtilsCompanion;
    private final long CoroutineDebuggingKt;
    private final long FlutterError;
    private final long ICustomTabsCallback;
    private final long ICustomTabsCallbackDefault;
    private final long ICustomTabsCallbackStubProxy;
    private final long ICustomTabsServiceDefault;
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

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, boolean z2, Composer composer) {
        long j;
        composer.IsEnabledMessage(1834640354);
        if (z) {
            j = z2 ? this.WakelockPlusApiCodec : this.CoroutineDebuggingKt;
        } else {
            j = this.IsEnabledMessage;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, boolean z2, InteractionSource interactionSource, Composer composer) {
        long j;
        composer.IsEnabledMessage(1172839089);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, 0);
        if (!z) {
            j = this.Messages_gKt;
        } else if (z2) {
            j = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this._CREATION : this.ICustomTabsCallbackDefault;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, InteractionSource interactionSource, Composer composer, int i) {
        long j;
        State<Color> stateIsEnabledMessageCompanion;
        composer.IsEnabledMessage(-1956761869);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, (i >> 6) & 14);
        if (!z) {
            j = this.IsEnabledMessageCompanion;
        } else if (z2) {
            j = this.ToggleMessageCompanion;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.ArtificialStackFrames : this.ICustomTabsServiceDefault;
        }
        long j2 = j;
        if (z) {
            composer.IsEnabledMessage(182315157);
            stateIsEnabledMessageCompanion = SingleValueAnimationKt.ColorUtilsCompanion(j2, AnimationSpecKt.ColorUtilsCompanion(ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS, 0, (Easing) null, 6), null, composer, 48, 12);
            composer.Messages_gKt();
        } else {
            composer.IsEnabledMessage(182315262);
            stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j2), composer, 0);
            composer.Messages_gKt();
        }
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(Composer composer) {
        composer.IsEnabledMessage(-1206593285);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(this.ColorUtilsCompanion), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessage(boolean z, Composer composer) {
        composer.IsEnabledMessage(1682014002);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this._BOUNDARY : this.WakelockPlusApiCompanion), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> ColorUtilsCompanion(boolean z, boolean z2, InteractionSource interactionSource, Composer composer) {
        long j;
        composer.IsEnabledMessage(-1110039826);
        State<Boolean> stateColorUtils = FocusInteractionKt.ColorUtils(interactionSource, composer, 0);
        if (!z) {
            j = this.ColorUtils;
        } else if (z2) {
            j = this.WakelockPlusApiCompanioncodec2;
        } else {
            j = stateColorUtils.getIsEnabledMessage().booleanValue() ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 : this.ICustomTabsCallbackStubProxy;
        }
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(j), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> IsEnabledMessageCompanion(boolean z, Composer composer) {
        composer.IsEnabledMessage(-855386788);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.ICustomTabsCallback : this.ToggleMessage), composer, 0);
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material.TextFieldColors
    public final State<Color> FlutterError(boolean z, Composer composer) {
        composer.IsEnabledMessage(603205843);
        State<Color> stateIsEnabledMessageCompanion = SnapshotStateKt.IsEnabledMessageCompanion(Color.ColorUtilsCompanion(z ? this.WakelockPlusApi : this.FlutterError), composer, 0);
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
        DefaultTextFieldForExposedDropdownMenusColors defaultTextFieldForExposedDropdownMenusColors = (DefaultTextFieldForExposedDropdownMenusColors) other;
        return Color.ColorUtils(this.ICustomTabsCallback, defaultTextFieldForExposedDropdownMenusColors.ICustomTabsCallback) && Color.ColorUtils(this.ToggleMessage, defaultTextFieldForExposedDropdownMenusColors.ToggleMessage) && Color.ColorUtils(this.FlutterError, defaultTextFieldForExposedDropdownMenusColors.FlutterError) && Color.ColorUtils(this.WakelockPlusApi, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApi) && Color.ColorUtils(this.ArtificialStackFrames, defaultTextFieldForExposedDropdownMenusColors.ArtificialStackFrames) && Color.ColorUtils(this.ICustomTabsServiceDefault, defaultTextFieldForExposedDropdownMenusColors.ICustomTabsServiceDefault) && Color.ColorUtils(this.ToggleMessageCompanion, defaultTextFieldForExposedDropdownMenusColors.ToggleMessageCompanion) && Color.ColorUtils(this.IsEnabledMessageCompanion, defaultTextFieldForExposedDropdownMenusColors.IsEnabledMessageCompanion) && Color.ColorUtils(this.CoroutineDebuggingKt, defaultTextFieldForExposedDropdownMenusColors.CoroutineDebuggingKt) && Color.ColorUtils(this.IsEnabledMessage, defaultTextFieldForExposedDropdownMenusColors.IsEnabledMessage) && Color.ColorUtils(this.WakelockPlusApiCodec, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApiCodec) && Color.ColorUtils(this.ICustomTabsCallbackDefault, defaultTextFieldForExposedDropdownMenusColors.ICustomTabsCallbackDefault) && Color.ColorUtils(this._CREATION, defaultTextFieldForExposedDropdownMenusColors._CREATION) && Color.ColorUtils(this.Messages_gKt, defaultTextFieldForExposedDropdownMenusColors.Messages_gKt) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApiCompanionExternalSyntheticLambda1) && Color.ColorUtils(this.ColorUtilsCompanion, defaultTextFieldForExposedDropdownMenusColors.ColorUtilsCompanion) && Color.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApiCompanionExternalSyntheticLambda0) && Color.ColorUtils(this.ICustomTabsCallbackStubProxy, defaultTextFieldForExposedDropdownMenusColors.ICustomTabsCallbackStubProxy) && Color.ColorUtils(this.ColorUtils, defaultTextFieldForExposedDropdownMenusColors.ColorUtils) && Color.ColorUtils(this.WakelockPlusApiCompanioncodec2, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApiCompanioncodec2) && Color.ColorUtils(this._BOUNDARY, defaultTextFieldForExposedDropdownMenusColors._BOUNDARY) && Color.ColorUtils(this.WakelockPlusApiCompanion, defaultTextFieldForExposedDropdownMenusColors.WakelockPlusApiCompanion);
    }

    public final int hashCode() {
        int iWakelockPlusApiCompanionExternalSyntheticLambda0 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallback);
        int iWakelockPlusApiCompanionExternalSyntheticLambda02 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda03 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.FlutterError);
        int iWakelockPlusApiCompanionExternalSyntheticLambda04 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApi);
        int iWakelockPlusApiCompanionExternalSyntheticLambda05 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ArtificialStackFrames);
        int iWakelockPlusApiCompanionExternalSyntheticLambda06 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsServiceDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda07 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ToggleMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda08 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessageCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda09 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.CoroutineDebuggingKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda010 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.IsEnabledMessage);
        int iWakelockPlusApiCompanionExternalSyntheticLambda011 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCodec);
        int iWakelockPlusApiCompanionExternalSyntheticLambda012 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackDefault);
        int iWakelockPlusApiCompanionExternalSyntheticLambda013 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._CREATION);
        int iWakelockPlusApiCompanionExternalSyntheticLambda014 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.Messages_gKt);
        int iWakelockPlusApiCompanionExternalSyntheticLambda015 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
        int iWakelockPlusApiCompanionExternalSyntheticLambda016 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
        int iWakelockPlusApiCompanionExternalSyntheticLambda017 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        int iWakelockPlusApiCompanionExternalSyntheticLambda018 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ICustomTabsCallbackStubProxy);
        int iWakelockPlusApiCompanionExternalSyntheticLambda019 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtils);
        int iWakelockPlusApiCompanionExternalSyntheticLambda020 = Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanioncodec2);
        return (((((((((((((((((((((((((((((((((((((((((iWakelockPlusApiCompanionExternalSyntheticLambda0 * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda02) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda03) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda04) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda05) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda06) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda07) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda08) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda09) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda010) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda011) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda012) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda013) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda014) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda015) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda016) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda017) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda018) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda019) * 31) + iWakelockPlusApiCompanionExternalSyntheticLambda020) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this._BOUNDARY)) * 31) + Color.WakelockPlusApiCompanionExternalSyntheticLambda0(this.WakelockPlusApiCompanion);
    }

    @Override // androidx.compose.material.TextFieldColors
    public final /* synthetic */ State ColorUtils(boolean z, boolean z2, Composer composer) {
        return TextFieldColors.CC.IsEnabledMessageCompanion(this, z, z2, composer, 0);
    }
}
