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
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B9\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016R\u0017\u0010\u0019\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0017\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/CardElevation;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(FFFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "FlutterError", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "ColorUtilsCompanion", "ColorUtils", "ToggleMessage", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CardElevation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final float FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final float ToggleMessageCompanion;

    private CardElevation(float f, float f2, float f3, float f4, float f5, float f6) {
        this.IsEnabledMessageCompanion = f;
        this.ToggleMessageCompanion = f2;
        this.ColorUtils = f3;
        this.IsEnabledMessage = f4;
        this.ColorUtilsCompanion = f5;
        this.FlutterError = f6;
    }

    public final State<Dp> IsEnabledMessage(boolean z, InteractionSource interactionSource, Composer composer, int i) {
        float f;
        composer.IsEnabledMessage(-1763481333);
        composer.IsEnabledMessage(-1409178619);
        if (interactionSource == null) {
            composer.IsEnabledMessage(-1409178567);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Dp.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion), null, 2, null);
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            composer.Messages_gKt();
            composer.Messages_gKt();
            return (MutableState) objICustomTabsCallback_Parcel;
        }
        composer.Messages_gKt();
        int i2 = (i & 112) | (i & 14) | (i & 896);
        composer.IsEnabledMessage(-1421890746);
        composer.IsEnabledMessage(-748208142);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = SnapshotStateKt.FlutterError();
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objICustomTabsCallback_Parcel2;
        composer.Messages_gKt();
        composer.IsEnabledMessage(-748208053);
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.IsEnabledMessageCompanion(interactionSource)) || (i2 & 48) == 32;
        Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
        if (z2 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = (Function2) new CardElevation$animateElevation$1$1(interactionSource, snapshotStateList, null);
            composer.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(interactionSource, (Function2) objICustomTabsCallback_Parcel3, composer);
        Interaction interaction = (Interaction) CollectionsKt.lastOrNull((List) snapshotStateList);
        if (!z) {
            f = this.FlutterError;
        } else if (interaction instanceof PressInteraction.Press) {
            f = this.ToggleMessageCompanion;
        } else if (interaction instanceof HoverInteraction.Enter) {
            f = this.IsEnabledMessage;
        } else if (interaction instanceof FocusInteraction.Focus) {
            f = this.ColorUtils;
        } else {
            f = interaction instanceof DragInteraction.Start ? this.ColorUtilsCompanion : this.IsEnabledMessageCompanion;
        }
        float f2 = f;
        composer.IsEnabledMessage(-748206009);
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
        composer.IsEnabledMessage(-748205925);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(animatable);
        boolean zFlutterError = composer.FlutterError(f2);
        boolean z3 = (((i2 & 14) ^ 6) > 4 && composer.FlutterError(z)) || (i2 & 6) == 4;
        boolean z4 = (((i2 & 896) ^ 384) > 256 && composer.IsEnabledMessageCompanion(this)) || (i2 & 384) == 256;
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(interaction);
        Object objICustomTabsCallback_Parcel5 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage | zFlutterError | z3 | z4 | zIsEnabledMessage2) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel5 = (Function2) new CardElevation$animateElevation$2$1(animatable, f2, z, this, interaction, null);
            composer.FlutterError(objICustomTabsCallback_Parcel5);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(dpIsEnabledMessageCompanion2, (Function2) objICustomTabsCallback_Parcel5, composer);
        State<Dp> state = animatable.ColorUtils;
        composer.Messages_gKt();
        composer.Messages_gKt();
        return state;
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof CardElevation)) {
            return false;
        }
        CardElevation cardElevation = (CardElevation) p0;
        return Dp.ColorUtils(this.IsEnabledMessageCompanion, cardElevation.IsEnabledMessageCompanion) && Dp.ColorUtils(this.ToggleMessageCompanion, cardElevation.ToggleMessageCompanion) && Dp.ColorUtils(this.ColorUtils, cardElevation.ColorUtils) && Dp.ColorUtils(this.IsEnabledMessage, cardElevation.IsEnabledMessage) && Dp.ColorUtils(this.FlutterError, cardElevation.FlutterError);
    }

    public final int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.IsEnabledMessageCompanion);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.ToggleMessageCompanion);
        int iIsEnabledMessage3 = Dp.IsEnabledMessage(this.ColorUtils);
        return (((((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + iIsEnabledMessage3) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessage)) * 31) + Dp.IsEnabledMessage(this.FlutterError);
    }

    public /* synthetic */ CardElevation(float f, float f2, float f3, float f4, float f5, float f6, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5, f6);
    }
}
