package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.DragInteraction;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tJ#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0003¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001e\u0010\u0018J\u001d\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H\u0000ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!R\u0019\u0010\b\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0007\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0019\u0010\u0005\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0019\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0019\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0011\u0010\u000b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\"²\u0006\f\u0010#\u001a\u0004\u0018\u00010$X\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/material3/SelectableChipElevation;", "", "elevation", "Landroidx/compose/ui/unit/Dp;", "pressedElevation", "focusedElevation", "hoveredElevation", "draggedElevation", "disabledElevation", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getDisabledElevation-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "getDraggedElevation-D9Ej5fM", "getElevation-D9Ej5fM", "getFocusedElevation-D9Ej5fM", "getHoveredElevation-D9Ej5fM", "getPressedElevation-D9Ej5fM", "animateElevation", "Landroidx/compose/runtime/State;", "enabled", "", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "equals", "other", "hashCode", "", "shadowElevation", "shadowElevation$material3_release", "tonalElevation", "tonalElevation-u2uoSUM$material3_release", "(Z)F", "material3_release", "lastInteraction", "Landroidx/compose/foundation/interaction/Interaction;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectableChipElevation {
    private final float ColorUtils;
    private final float ColorUtilsCompanion;
    final float FlutterError;
    private final float IsEnabledMessage;
    final float IsEnabledMessageCompanion;
    private final float ToggleMessage;

    private SelectableChipElevation(float f, float f2, float f3, float f4, float f5, float f6) {
        this.IsEnabledMessageCompanion = f;
        this.ToggleMessage = f2;
        this.ColorUtilsCompanion = f3;
        this.ColorUtils = f4;
        this.IsEnabledMessage = f5;
        this.FlutterError = f6;
    }

    public final State<Dp> IsEnabledMessage(boolean z, InteractionSource interactionSource, Composer composer, int i) {
        composer.IsEnabledMessage(-1888175651);
        State<Dp> stateIsEnabledMessageCompanion = IsEnabledMessageCompanion(z, interactionSource, composer, (i & 112) | (i & 14) | (i & 896));
        composer.Messages_gKt();
        return stateIsEnabledMessageCompanion;
    }

    private final State<Dp> IsEnabledMessageCompanion(boolean z, InteractionSource interactionSource, Composer composer, int i) {
        float f;
        composer.IsEnabledMessage(664514136);
        composer.IsEnabledMessage(-699454882);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt.FlutterError();
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-699454804);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel2;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-699454714);
        boolean z2 = (((i & 112) ^ 48) > 32 && composer.IsEnabledMessageCompanion(interactionSource)) || (i & 48) == 32;
        Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
        if (z2 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = (Function2) new SelectableChipElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composer.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(interactionSource, (Function2) objICustomTabsCallback_Parcel3, composer);
        Interaction interaction = (Interaction) CollectionsKt.lastOrNull((List) snapshotStateList);
        if (!z) {
            f = this.FlutterError;
        } else if (interaction instanceof PressInteraction.Press) {
            f = this.ToggleMessage;
        } else if (interaction instanceof HoverInteraction.Enter) {
            f = this.ColorUtils;
        } else if (interaction instanceof FocusInteraction.Focus) {
            f = this.ColorUtilsCompanion;
        } else {
            f = interaction instanceof DragInteraction.Start ? this.IsEnabledMessage : this.IsEnabledMessageCompanion;
        }
        float f2 = f;
        composer.IsEnabledMessage(-699452729);
        Object objICustomTabsCallback_Parcel4 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
            Dp dpIsEnabledMessageCompanion = Dp.IsEnabledMessageCompanion(f2);
            Dp.Companion companion = Dp.INSTANCE;
            objICustomTabsCallback_Parcel4 = new Animatable(dpIsEnabledMessageCompanion, VectorConvertersKt.ColorUtils(), null, null, 12, null);
            composer.FlutterError(objICustomTabsCallback_Parcel4);
        }
        Animatable animatable = (Animatable) objICustomTabsCallback_Parcel4;
        composer.Messages_gKt();
        Dp dpIsEnabledMessageCompanion2 = Dp.IsEnabledMessageCompanion(f2);
        composer.IsEnabledMessage(-699452645);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(animatable);
        boolean zFlutterError = composer.FlutterError(f2);
        boolean z3 = (((i & 14) ^ 6) > 4 && composer.FlutterError(z)) || (i & 6) == 4;
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(interaction);
        Object objICustomTabsCallback_Parcel5 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage | zFlutterError | z3 | zIsEnabledMessage2) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel5 = (Function2) new SelectableChipElevation$animateElevation$2$1(animatable, f2, z, interaction, mutableState, null);
            composer.FlutterError(objICustomTabsCallback_Parcel5);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(dpIsEnabledMessageCompanion2, (Function2) objICustomTabsCallback_Parcel5, composer);
        State<Dp> state = animatable.ColorUtils;
        composer.Messages_gKt();
        return state;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof SelectableChipElevation)) {
            return false;
        }
        SelectableChipElevation selectableChipElevation = (SelectableChipElevation) other;
        return Dp.ColorUtils(this.IsEnabledMessageCompanion, selectableChipElevation.IsEnabledMessageCompanion) && Dp.ColorUtils(this.ToggleMessage, selectableChipElevation.ToggleMessage) && Dp.ColorUtils(this.ColorUtilsCompanion, selectableChipElevation.ColorUtilsCompanion) && Dp.ColorUtils(this.ColorUtils, selectableChipElevation.ColorUtils) && Dp.ColorUtils(this.FlutterError, selectableChipElevation.FlutterError);
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.ToggleMessage);
        int iIsEnabledMessage3 = Dp.IsEnabledMessage(this.ColorUtilsCompanion);
        return (((((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + iIsEnabledMessage3) * 31) + Dp.IsEnabledMessage(this.ColorUtils)) * 31) + Dp.IsEnabledMessage(this.FlutterError);
    }

    public static final /* synthetic */ Interaction ColorUtils(MutableState mutableState) {
        return (Interaction) mutableState.getIsEnabledMessage();
    }

    public /* synthetic */ SelectableChipElevation(float f, float f2, float f3, float f4, float f5, float f6, byte b) {
        this(f, f2, f3, f4, f5, f6);
    }
}
