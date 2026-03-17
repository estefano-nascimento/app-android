package androidx.compose.foundation;

import androidx.compose.foundation.AbstractClickableNode;
import androidx.compose.foundation.gestures.PressGestureScope;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.semantics.Role;
import com.dynatrace.android.compose.ClickableComposeCallback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001al\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007ø\u0001\u0000¢\u0006\u0002\b\u0010\u001aT\u0010\u0011\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003ø\u0001\u0000¢\u0006\u0002\b\u0015\u001aB\u0010\u0011\u001a\u00020\u0012*\u00020\u00122\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003ø\u0001\u0000¢\u0006\u0002\b\u0016\u001a\u0086\u0001\u0010\u0017\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007ø\u0001\u0000¢\u0006\u0002\b\u0018\u001at\u0010\u0017\u001a\u00020\u0012*\u00020\u00122\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0007ø\u0001\u0000¢\u0006\u0002\b\u0019\u001a\u009e\u0001\u0010\u001a\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\t\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u001c2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000ø\u0001\u0000¢\u0006\u0002\b$\u001a=\u0010%\u001a\u00020\u0004*\u00020&2\u0006\u0010'\u001a\u00020#2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\f0\u0003H\u0082@ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, d2 = {"CombinedClickableNode", "Landroidx/compose/foundation/CombinedClickableNode;", "onClick", "Lkotlin/Function0;", "", "onLongClickLabel", "", "onLongClick", "onDoubleClick", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "enabled", "", "onClickLabel", "role", "Landroidx/compose/ui/semantics/Role;", "CombinedClickableNode-xpl5gLE", "clickable", "Landroidx/compose/ui/Modifier;", "indication", "Landroidx/compose/foundation/Indication;", "clickable-O2vRcR0", "clickable-XHw0xAI", "combinedClickable", "combinedClickable-XVZzFYc", "combinedClickable-cJG_KMw", "genericClickableWithoutGesture", "indicationScope", "Lkotlinx/coroutines/CoroutineScope;", "currentKeyPressInteractions", "", "Landroidx/compose/ui/input/key/Key;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "keyClickOffset", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/geometry/Offset;", "genericClickableWithoutGesture-Kqv-Bsg", "handlePressInteraction", "Landroidx/compose/foundation/gestures/PressGestureScope;", "pressPoint", "interactionData", "Landroidx/compose/foundation/AbstractClickableNode$InteractionData;", "delayPressInteraction", "handlePressInteraction-EPk0efs", "(Landroidx/compose/foundation/gestures/PressGestureScope;JLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/foundation/AbstractClickableNode$InteractionData;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ClickableKt {
    public static /* synthetic */ Modifier IsEnabledMessage(Modifier modifier, MutableInteractionSource mutableInteractionSource, Indication indication, boolean z, Role role, Function0 function0, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            role = null;
        }
        return ColorUtilsCompanion(modifier, mutableInteractionSource, indication, z2, null, role, function0);
    }

    public static final Modifier ColorUtilsCompanion(Modifier modifier, final MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z, final String str, final Role role, Function0<Unit> function0) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        Function0<Unit> clickableComposeCallback = function0 != null ? new ClickableComposeCallback(function0, role, "click", null) : function0;
        if (InspectableValueKt.ColorUtils()) {
            final Function0<Unit> function02 = clickableComposeCallback;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ClickableKt$clickable-O2vRcR0$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    IsEnabledMessageCompanion(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "clickable";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("indication", indication));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClickLabel", str));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", role));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClick", function02));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, FocusableKt.IsEnabledMessage(HoverableKt.IsEnabledMessageCompanion(IndicationKt.ColorUtilsCompanion(Modifier.INSTANCE, mutableInteractionSource, indication), mutableInteractionSource, z), z, mutableInteractionSource).FlutterError(new ClickableElement(mutableInteractionSource, z, str, role, clickableComposeCallback, null)));
    }

    public static final Modifier IsEnabledMessage(Modifier modifier, final MutableInteractionSource mutableInteractionSource, final Indication indication, final boolean z, final String str, final Role role, final String str2, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Function0<Unit> clickableComposeCallback = function0 != null ? new ClickableComposeCallback(function0, role, "long click", defaultConstructorMarker) : function0;
        Function0<Unit> clickableComposeCallback2 = function02 != null ? new ClickableComposeCallback(function02, role, "double click", defaultConstructorMarker) : function02;
        Function0<Unit> clickableComposeCallback3 = function03 != null ? new ClickableComposeCallback(function03, role, "click", defaultConstructorMarker) : function03;
        if (InspectableValueKt.ColorUtils()) {
            final Function0<Unit> function04 = clickableComposeCallback3;
            final Function0<Unit> function05 = clickableComposeCallback2;
            final Function0<Unit> function06 = clickableComposeCallback;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.ClickableKt$combinedClickable-XVZzFYc$$inlined$debugInspectorInfo$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    IsEnabledMessage(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "combinedClickable";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("indication", indication));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClickLabel", str));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", role));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClick", function04));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onDoubleClick", function05));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onLongClick", function06));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onLongClickLabel", str2));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        return InspectableValueKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, FocusableKt.IsEnabledMessage(HoverableKt.IsEnabledMessageCompanion(IndicationKt.ColorUtilsCompanion(Modifier.INSTANCE, mutableInteractionSource, indication), mutableInteractionSource, z), z, mutableInteractionSource).FlutterError(new CombinedClickableElement(mutableInteractionSource, z, str, role, clickableComposeCallback3, str2, clickableComposeCallback, clickableComposeCallback2, null)));
    }

    public static final /* synthetic */ Object FlutterError(PressGestureScope pressGestureScope, long j, MutableInteractionSource mutableInteractionSource, AbstractClickableNode.InteractionData interactionData, Function0 function0, Continuation continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new ClickableKt$handlePressInteraction$2(pressGestureScope, j, mutableInteractionSource, interactionData, function0, null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    public static /* synthetic */ Modifier FlutterError(Modifier modifier, final Function0 function0) {
        Function1<InspectorInfo, Unit> function1IsEnabledMessageCompanion;
        final boolean z = true;
        final String str = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        if (InspectableValueKt.ColorUtils()) {
            final byte b4 = b3 == true ? 1 : 0;
            function1IsEnabledMessageCompanion = new Function1<InspectorInfo, Unit>(z, str, b4, function0) { // from class: androidx.compose.foundation.ClickableKt$clickable-XHw0xAI$$inlined$debugInspectorInfo$1
                final /* synthetic */ Function0 $IsEnabledMessage;
                final /* synthetic */ boolean $ColorUtils = true;
                final /* synthetic */ String $IsEnabledMessageCompanion = null;
                final /* synthetic */ Role $ColorUtilsCompanion = null;

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                    IsEnabledMessage(inspectorInfo);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                    inspectorInfo.ColorUtilsCompanion = "clickable";
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(this.$ColorUtils)));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClickLabel", this.$IsEnabledMessageCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("role", this.$ColorUtilsCompanion));
                    inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("onClick", this.$IsEnabledMessage));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.$IsEnabledMessage = function0;
                }
            };
        } else {
            function1IsEnabledMessageCompanion = InspectableValueKt.IsEnabledMessageCompanion();
        }
        final byte b5 = b2 == true ? 1 : 0;
        final byte b6 = b == true ? 1 : 0;
        return ComposedModifierKt.ColorUtilsCompanion(modifier, function1IsEnabledMessageCompanion, new Function3<Modifier, Composer, Integer, Modifier>(z, b5, b6, function0) { // from class: androidx.compose.foundation.ClickableKt$clickable$2
            final /* synthetic */ Function0<Unit> $FlutterError;
            final /* synthetic */ boolean $ColorUtilsCompanion = true;
            final /* synthetic */ String $IsEnabledMessageCompanion = null;
            final /* synthetic */ Role $IsEnabledMessage = null;

            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return IsEnabledMessageCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier IsEnabledMessageCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-756081143);
                Modifier.Companion companion = Modifier.INSTANCE;
                Indication indication = (Indication) composer.IsEnabledMessage((CompositionLocal) IndicationKt.IsEnabledMessageCompanion());
                composer.IsEnabledMessage(-492369756);
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                Modifier modifierColorUtilsCompanion = ClickableKt.ColorUtilsCompanion(companion, (MutableInteractionSource) objICustomTabsCallback_Parcel, indication, this.$ColorUtilsCompanion, this.$IsEnabledMessageCompanion, this.$IsEnabledMessage, this.$FlutterError);
                composer.Messages_gKt();
                return modifierColorUtilsCompanion;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
                this.$FlutterError = function0;
            }
        });
    }
}
