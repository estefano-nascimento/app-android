package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B)\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0014\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonElevation;", "", "Landroidx/compose/ui/unit/Dp;", "p0", "p1", "p2", "p3", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "Landroidx/compose/foundation/interaction/InteractionSource;", "Landroidx/compose/runtime/State;", "IsEnabledMessage", "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/runtime/State;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "ColorUtils", "IsEnabledMessageCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class FloatingActionButtonElevation {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final float ColorUtils;
    private final float FlutterError;
    private final float IsEnabledMessage;
    private final float IsEnabledMessageCompanion;

    private FloatingActionButtonElevation(float f, float f2, float f3, float f4) {
        this.ColorUtils = f;
        this.FlutterError = f2;
        this.IsEnabledMessageCompanion = f3;
        this.IsEnabledMessage = f4;
    }

    public final State<Dp> IsEnabledMessage(InteractionSource interactionSource, Composer composer, int i) {
        composer.IsEnabledMessage(-424810125);
        int i2 = (i & 14) | (i & 112);
        composer.IsEnabledMessage(-1845106002);
        composer.IsEnabledMessage(1849274698);
        int i3 = (i2 & 14) ^ 6;
        boolean z = (i3 > 4 && composer.IsEnabledMessageCompanion(interactionSource)) || (i2 & 6) == 4;
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (z || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new FloatingActionButtonElevationAnimatable(this.ColorUtils, this.FlutterError, this.IsEnabledMessage, this.IsEnabledMessageCompanion, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        FloatingActionButtonElevationAnimatable floatingActionButtonElevationAnimatable = (FloatingActionButtonElevationAnimatable) objICustomTabsCallback_Parcel;
        composer.Messages_gKt();
        composer.IsEnabledMessage(1849275046);
        boolean zIsEnabledMessage = composer.IsEnabledMessage(floatingActionButtonElevationAnimatable);
        boolean z2 = (((i2 & 112) ^ 48) > 32 && composer.IsEnabledMessageCompanion(this)) || (i2 & 48) == 32;
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage | z2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function2) new FloatingActionButtonElevation$animateElevation$1$1(floatingActionButtonElevationAnimatable, this, null);
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(this, (Function2) objICustomTabsCallback_Parcel2, composer);
        composer.IsEnabledMessage(1849275366);
        boolean z3 = (i3 > 4 && composer.IsEnabledMessageCompanion(interactionSource)) || (i2 & 6) == 4;
        boolean zIsEnabledMessage2 = composer.IsEnabledMessage(floatingActionButtonElevationAnimatable);
        Object objICustomTabsCallback_Parcel3 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessage2 | z3) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel3 = (Function2) new FloatingActionButtonElevation$animateElevation$2$1(interactionSource, floatingActionButtonElevationAnimatable, null);
            composer.FlutterError(objICustomTabsCallback_Parcel3);
        }
        composer.Messages_gKt();
        EffectsKt.FlutterError(interactionSource, (Function2) objICustomTabsCallback_Parcel3, composer);
        State<Dp> state = floatingActionButtonElevationAnimatable.IsEnabledMessageCompanion.ColorUtils;
        composer.Messages_gKt();
        composer.Messages_gKt();
        return state;
    }

    public boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 == null || !(p0 instanceof FloatingActionButtonElevation)) {
            return false;
        }
        FloatingActionButtonElevation floatingActionButtonElevation = (FloatingActionButtonElevation) p0;
        if (Dp.ColorUtils(this.ColorUtils, floatingActionButtonElevation.ColorUtils) && Dp.ColorUtils(this.FlutterError, floatingActionButtonElevation.FlutterError) && Dp.ColorUtils(this.IsEnabledMessageCompanion, floatingActionButtonElevation.IsEnabledMessageCompanion)) {
            return Dp.ColorUtils(this.IsEnabledMessage, floatingActionButtonElevation.IsEnabledMessage);
        }
        return false;
    }

    public int hashCode() {
        int iIsEnabledMessage = Dp.IsEnabledMessage(this.ColorUtils);
        int iIsEnabledMessage2 = Dp.IsEnabledMessage(this.FlutterError);
        return (((((iIsEnabledMessage * 31) + iIsEnabledMessage2) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessageCompanion)) * 31) + Dp.IsEnabledMessage(this.IsEnabledMessage);
    }

    public /* synthetic */ FloatingActionButtonElevation(float f, float f2, float f3, float f4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, f3, f4);
    }
}
