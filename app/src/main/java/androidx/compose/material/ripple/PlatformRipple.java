package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJF\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/ripple/PlatformRipple;", "Landroidx/compose/material/ripple/Ripple;", "", "p0", "Landroidx/compose/ui/unit/Dp;", "p1", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "p2", "<init>", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "p3", "Landroidx/compose/material/ripple/RippleAlpha;", "p4", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "ColorUtils", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformRipple extends Ripple {
    private PlatformRipple(boolean z, float f, State<Color> state) {
        super(z, f, state, null);
    }

    @Override // androidx.compose.material.ripple.Ripple
    public final RippleIndicationInstance ColorUtils(InteractionSource interactionSource, boolean z, float f, State<Color> state, State<RippleAlpha> state2, Composer composer, int i) {
        composer.IsEnabledMessage(331259447);
        composer.IsEnabledMessage(-1737891121);
        Object objIsEnabledMessage = composer.IsEnabledMessage((CompositionLocal<Object>) AndroidCompositionLocals_androidKt.ToggleMessage());
        while (!(objIsEnabledMessage instanceof ViewGroup)) {
            ViewParent parent = ((View) objIsEnabledMessage).getParent();
            if (!(parent instanceof View)) {
                StringBuilder sb = new StringBuilder("Couldn't find a valid parent for ");
                sb.append(objIsEnabledMessage);
                sb.append(". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?");
                throw new IllegalArgumentException(sb.toString().toString());
            }
            objIsEnabledMessage = parent;
        }
        ViewGroup viewGroup = (ViewGroup) objIsEnabledMessage;
        composer.Messages_gKt();
        composer.IsEnabledMessage(1643267293);
        if (viewGroup.isInEditMode()) {
            composer.IsEnabledMessage(511388516);
            boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(interactionSource);
            boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(this);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new CommonRippleIndicationInstance(z, f, state, state2, null);
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            composer.Messages_gKt();
            composer.Messages_gKt();
            return (CommonRippleIndicationInstance) objICustomTabsCallback_Parcel;
        }
        composer.Messages_gKt();
        composer.IsEnabledMessage(1618982084);
        boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(interactionSource);
        boolean zIsEnabledMessageCompanion4 = composer.IsEnabledMessageCompanion(this);
        boolean zIsEnabledMessageCompanion5 = composer.IsEnabledMessageCompanion(viewGroup);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            Object androidRippleIndicationInstance = new AndroidRippleIndicationInstance(z, f, state, state2, viewGroup, null);
            composer.FlutterError(androidRippleIndicationInstance);
            objICustomTabsCallback_Parcel2 = androidRippleIndicationInstance;
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (AndroidRippleIndicationInstance) objICustomTabsCallback_Parcel2;
    }

    public /* synthetic */ PlatformRipple(boolean z, float f, State state, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, f, state);
    }
}
