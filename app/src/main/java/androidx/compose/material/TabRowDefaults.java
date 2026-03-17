package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u0017\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0016J\u0012\u0010\u001a\u001a\u00020\u0011*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0019\u0010\u0005\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u000b\u0010\bR\u0019\u0010\f\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\r\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u0006X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0006X\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material/TabRowDefaults;", "", "()V", "DividerOpacity", "", "DividerThickness", "Landroidx/compose/ui/unit/Dp;", "getDividerThickness-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "IndicatorHeight", "getIndicatorHeight-D9Ej5fM", "ScrollableTabRowPadding", "getScrollableTabRowPadding-D9Ej5fM", "Divider", "", "modifier", "Landroidx/compose/ui/Modifier;", "thickness", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "Divider-9IZ8Weo", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "Indicator", "height", "Indicator-9IZ8Weo", "tabIndicatorOffset", "currentTabPosition", "Landroidx/compose/material/TabPosition;", "material_release", "currentTabWidth", "indicatorOffset"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TabRowDefaults {
    public static final TabRowDefaults ColorUtilsCompanion = new TabRowDefaults();
    private static final float ColorUtils = Dp.FlutterError(1.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(2.0f);
    private static final float FlutterError = Dp.FlutterError(52.0f);

    private TabRowDefaults() {
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(androidx.compose.ui.Modifier r17, float r18, long r19, androidx.compose.runtime.Composer r21, final int r22, final int r23) {
        /*
            Method dump skipped, instruction units count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material.TabRowDefaults.ColorUtilsCompanion(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public final void IsEnabledMessage(Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(1499002201);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= ((i2 & 2) == 0 && composerFlutterError.FlutterError(f)) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= ((i2 & 4) == 0 && composerFlutterError.IsEnabledMessageCompanion(j)) ? 256 : 128;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(this) ? 2048 : 1024;
        }
        if ((i3 & 5851) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if ((i2 & 2) != 0) {
                    f = IsEnabledMessage;
                }
                if ((i2 & 4) != 0) {
                    j = ((Color) composerFlutterError.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
            }
            composerFlutterError.ColorUtilsCompanion();
            BoxKt.ColorUtilsCompanion(BackgroundKt.IsEnabledMessage(SizeKt.IsEnabledMessageCompanion(modifier.FlutterError(SizeKt.ColorUtils), f), j, RectangleShapeKt.ColorUtilsCompanion()), composerFlutterError, 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Modifier modifier2 = modifier;
        final float f2 = f;
        final long j2 = j;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.TabRowDefaults$Indicator$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.WakelockPlusApiCompanion.IsEnabledMessage(modifier2, f2, j2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static Modifier IsEnabledMessage(Modifier modifier, final TabPosition tabPosition) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.material.TabRowDefaults$tabIndicatorOffset$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                ColorUtils(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "tabIndicatorOffset";
                inspectorInfo.IsEnabledMessage = tabPosition;
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.material.TabRowDefaults$tabIndicatorOffset$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return FlutterError(modifier2, composer, num.intValue());
            }

            public final Modifier FlutterError(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(-398757863);
                State<Dp> stateColorUtilsCompanion = AnimateAsStateKt.ColorUtilsCompanion(tabPosition.getIsEnabledMessage(), AnimationSpecKt.ColorUtilsCompanion(250, 0, EasingKt.IsEnabledMessageCompanion(), 2), null, composer, 0, 12);
                State<Dp> stateColorUtilsCompanion2 = AnimateAsStateKt.ColorUtilsCompanion(tabPosition.getFlutterError(), AnimationSpecKt.ColorUtilsCompanion(250, 0, EasingKt.IsEnabledMessageCompanion(), 2), null, composer, 0, 12);
                Modifier modifierFlutterError = modifier2.FlutterError(SizeKt.ColorUtils);
                Alignment.Companion companion = Alignment.INSTANCE;
                Modifier modifierWakelockPlusApiCompanion = SizeKt.WakelockPlusApiCompanion(OffsetKt.FlutterError(SizeKt.FlutterError(modifierFlutterError, Alignment.Companion.IsEnabledMessage(), 2), stateColorUtilsCompanion2.getIsEnabledMessage().FlutterError, 0.0f, 2), stateColorUtilsCompanion.getIsEnabledMessage().FlutterError);
                composer.Messages_gKt();
                return modifierWakelockPlusApiCompanion;
            }

            {
                super(3);
            }
        });
    }

    public static float IsEnabledMessageCompanion() {
        return FlutterError;
    }

    public static float ColorUtilsCompanion() {
        return IsEnabledMessage;
    }
}
