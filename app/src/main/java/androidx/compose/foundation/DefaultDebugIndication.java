package androidx.compose.foundation;

import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.HoverInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteractionKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication;", "Landroidx/compose/foundation/Indication;", "<init>", "()V", "Landroidx/compose/foundation/interaction/InteractionSource;", "p0", "Landroidx/compose/foundation/IndicationInstance;", "ColorUtils", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/IndicationInstance;", "DefaultDebugIndicationInstance"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultDebugIndication implements Indication {
    public static final DefaultDebugIndication INSTANCE = new DefaultDebugIndication();

    private DefaultDebugIndication() {
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u00020\n*\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000e"}, d2 = {"Landroidx/compose/foundation/DefaultDebugIndication$DefaultDebugIndicationInstance;", "Landroidx/compose/foundation/IndicationInstance;", "Landroidx/compose/runtime/State;", "", "p0", "p1", "p2", "<init>", "(Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/State;)V", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "FlutterError", "Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class DefaultDebugIndicationInstance implements IndicationInstance {
        private final State<Boolean> ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final State<Boolean> IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final State<Boolean> ColorUtils;

        public DefaultDebugIndicationInstance(State<Boolean> state, State<Boolean> state2, State<Boolean> state3) {
            this.ColorUtilsCompanion = state;
            this.ColorUtils = state2;
            this.IsEnabledMessageCompanion = state3;
        }

        @Override // androidx.compose.foundation.IndicationInstance
        public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
            contentDrawScope.FlutterError();
            if (this.ColorUtilsCompanion.getIsEnabledMessage().booleanValue()) {
                Color.Companion companion = Color.INSTANCE;
                DrawScope.CC.FlutterError(contentDrawScope, Color.FlutterError(Color.Companion.IsEnabledMessageCompanion(), 0.3f), 0L, contentDrawScope.ToggleMessageCompanion(), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 122);
            } else if (this.ColorUtils.getIsEnabledMessage().booleanValue() || this.IsEnabledMessageCompanion.getIsEnabledMessage().booleanValue()) {
                Color.Companion companion2 = Color.INSTANCE;
                DrawScope.CC.FlutterError(contentDrawScope, Color.FlutterError(Color.Companion.IsEnabledMessageCompanion(), 0.1f), 0L, contentDrawScope.ToggleMessageCompanion(), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 122);
            }
        }
    }

    @Override // androidx.compose.foundation.Indication
    public final IndicationInstance ColorUtils(InteractionSource interactionSource, Composer composer) {
        composer.IsEnabledMessage(1683566979);
        State<Boolean> stateColorUtils = PressInteractionKt.ColorUtils(interactionSource, composer, 0);
        State<Boolean> stateFlutterError = HoverInteractionKt.FlutterError(interactionSource, composer, 0);
        State<Boolean> stateColorUtils2 = FocusInteractionKt.ColorUtils(interactionSource, composer, 0);
        composer.IsEnabledMessage(1157296644);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(interactionSource);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new DefaultDebugIndicationInstance(stateColorUtils, stateFlutterError, stateColorUtils2);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (DefaultDebugIndicationInstance) objICustomTabsCallback_Parcel;
    }
}
