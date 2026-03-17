package androidx.compose.material;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.VectorConvertersKt;
import androidx.compose.foundation.interaction.FocusInteraction;
import androidx.compose.foundation.interaction.HoverInteraction;
import androidx.compose.foundation.interaction.Interaction;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.interaction.PressInteraction;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0017\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material/DefaultButtonElevation;", "Landroidx/compose/material/ButtonElevation;", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "p4", "<init>", "(FFFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/runtime/State;", "ColorUtils", "(ZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "FlutterError", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DefaultButtonElevation implements ButtonElevation {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final float FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final float IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final float ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtilsCompanion;

    private DefaultButtonElevation(float f, float f2, float f3, float f4, float f5) {
        this.ColorUtils = f;
        this.IsEnabledMessageCompanion = f2;
        this.FlutterError = f3;
        this.ColorUtilsCompanion = f4;
        this.IsEnabledMessage = f5;
    }

    @Override // androidx.compose.material.ButtonElevation
    public final State<Dp> ColorUtils(boolean z, InteractionSource interactionSource, Composer composer, int i) {
        float f;
        composer.IsEnabledMessage(-1588756907);
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = SnapshotStateKt.FlutterError();
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        SnapshotStateList snapshotStateList = (SnapshotStateList) objICustomTabsCallback_Parcel;
        composer.IsEnabledMessage(1621959150);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(interactionSource);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(snapshotStateList);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function2) new DefaultButtonElevation$elevation$1$1(interactionSource, snapshotStateList, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(interactionSource, (Function2) objICustomTabsCallback_Parcel2, composer);
        Interaction interaction = (Interaction) CollectionsKt.lastOrNull((List) snapshotStateList);
        if (!z) {
            f = this.FlutterError;
        } else if (interaction instanceof PressInteraction.Press) {
            f = this.IsEnabledMessageCompanion;
        } else if (interaction instanceof HoverInteraction.Enter) {
            f = this.ColorUtilsCompanion;
        } else {
            f = interaction instanceof FocusInteraction.Focus ? this.IsEnabledMessage : this.ColorUtils;
        }
        float f2 = f;
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            Dp dpIsEnabledMessageCompanion = Dp.IsEnabledMessageCompanion(f2);
            Dp.Companion companion = Dp.INSTANCE;
            objICustomTabsCallback_Parcel3 = new Animatable(dpIsEnabledMessageCompanion, VectorConvertersKt.ColorUtils(), null, null, 12, null);
            composer.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composer.Messages_gKt();
        Animatable animatable = (Animatable) objICustomTabsCallback_Parcel3;
        EffectsKt.FlutterError(Dp.IsEnabledMessageCompanion(f2), new DefaultButtonElevation$elevation$2(animatable, f2, z, this, interaction, null), composer);
        State<Dp> state = animatable.ColorUtils;
        composer.Messages_gKt();
        return state;
    }

    public /* synthetic */ DefaultButtonElevation(float f, float f2, float f3, float f4, float f5, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4, f5);
    }
}
