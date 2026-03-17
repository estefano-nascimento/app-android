package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutModifierKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0001\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/OverscrollEffect;", "IsEnabledMessage", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/OverscrollEffect;", "Landroidx/compose/ui/Modifier;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidOverscroll_androidKt {
    private static final Modifier IsEnabledMessageCompanion;

    public static final OverscrollEffect IsEnabledMessage(Composer composer) {
        NoOpOverscrollEffect noOpOverscrollEffect;
        composer.IsEnabledMessage(-1476348564);
        Context context = (Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion());
        OverscrollConfiguration overscrollConfiguration = (OverscrollConfiguration) composer.IsEnabledMessage((CompositionLocal) OverscrollConfiguration_androidKt.IsEnabledMessageCompanion());
        if (overscrollConfiguration != null) {
            composer.IsEnabledMessage(511388516);
            boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(context);
            boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(overscrollConfiguration);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new AndroidEdgeEffectOverscrollEffect(context, overscrollConfiguration);
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            noOpOverscrollEffect = (OverscrollEffect) objICustomTabsCallback_Parcel;
        } else {
            noOpOverscrollEffect = NoOpOverscrollEffect.INSTANCE;
        }
        composer.Messages_gKt();
        return noOpOverscrollEffect;
    }

    static {
        Modifier.Companion companionIsEnabledMessage;
        if (Build.VERSION.SDK_INT >= 31) {
            companionIsEnabledMessage = LayoutModifierKt.IsEnabledMessage(LayoutModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$1
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ MeasureResult invoke(MeasureScope measureScope, Measurable measurable, Constraints constraints) {
                    return FlutterError(measureScope, measurable, constraints.IsEnabledMessage);
                }

                public final MeasureResult FlutterError(MeasureScope measureScope, Measurable measurable, long j) {
                    final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
                    final int iColorUtils = measureScope.ColorUtils(Dp.FlutterError(ClipScrollableContainerKt.ColorUtilsCompanion() * 2.0f));
                    return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.WakelockPlusApiCompanioncodec2() - iColorUtils, placeableColorUtilsCompanion.ToggleMessage() - iColorUtils, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            IsEnabledMessage(placementScope);
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage(Placeable.PlacementScope placementScope) {
                            Placeable placeable = placeableColorUtilsCompanion;
                            Placeable.PlacementScope.IsEnabledMessage(placeable, ((-iColorUtils) / 2) - ((placeable.Messages_gKt - placeableColorUtilsCompanion.WakelockPlusApiCompanioncodec2()) / 2), ((-iColorUtils) / 2) - ((placeableColorUtilsCompanion.IsEnabledMessage - placeableColorUtilsCompanion.ToggleMessage()) / 2), null, 12);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    });
                }
            }), new Function3<MeasureScope, Measurable, Constraints, MeasureResult>() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ MeasureResult invoke(MeasureScope measureScope, Measurable measurable, Constraints constraints) {
                    return ColorUtils(measureScope, measurable, constraints.IsEnabledMessage);
                }

                public final MeasureResult ColorUtils(MeasureScope measureScope, Measurable measurable, long j) {
                    final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(j);
                    final int iColorUtils = measureScope.ColorUtils(Dp.FlutterError(ClipScrollableContainerKt.ColorUtilsCompanion() * 2.0f));
                    return measureScope.IsEnabledMessage(placeableColorUtilsCompanion.Messages_gKt + iColorUtils, placeableColorUtilsCompanion.IsEnabledMessage + iColorUtils, MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.AndroidOverscroll_androidKt$StretchOverscrollNonClippingLayer$2.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                            ColorUtils(placementScope);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtils(Placeable.PlacementScope placementScope) {
                            Placeable placeable = placeableColorUtilsCompanion;
                            int i = iColorUtils / 2;
                            Placeable.PlacementScope.IsEnabledMessage(placeable, i, i, 0.0f);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    });
                }
            });
        } else {
            companionIsEnabledMessage = Modifier.INSTANCE;
        }
        IsEnabledMessageCompanion = companionIsEnabledMessage;
    }
}
