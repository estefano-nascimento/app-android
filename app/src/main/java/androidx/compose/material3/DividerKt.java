package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a0\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a0\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a0\u0010\f\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Divider", "", "modifier", "Landroidx/compose/ui/Modifier;", "thickness", "Landroidx/compose/ui/unit/Dp;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "Divider-9IZ8Weo", "(Landroidx/compose/ui/Modifier;FJLandroidx/compose/runtime/Composer;II)V", "HorizontalDivider", "HorizontalDivider-9IZ8Weo", "VerticalDivider", "VerticalDivider-9IZ8Weo", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DividerKt {
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(androidx.compose.ui.Modifier r7, final float r8, final long r9, androidx.compose.runtime.Composer r11, final int r12, final int r13) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DividerKt.IsEnabledMessage(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(androidx.compose.ui.Modifier r7, final float r8, final long r9, androidx.compose.runtime.Composer r11, final int r12, final int r13) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DividerKt.FlutterError(androidx.compose.ui.Modifier, float, long, androidx.compose.runtime.Composer, int, int):void");
    }

    @Deprecated(message = "Renamed to HorizontalDivider", replaceWith = @ReplaceWith(expression = "HorizontalDivider(modifier, thickness, color)", imports = {}))
    public static final void ColorUtils(Modifier modifier, float f, long j, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(1562471785);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.FlutterError(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerFlutterError.IsEnabledMessageCompanion(j)) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                if (i4 != 0) {
                    modifier = Modifier.INSTANCE;
                }
                if (i5 != 0) {
                    DividerDefaults dividerDefaults = DividerDefaults.INSTANCE;
                    f = DividerDefaults.ColorUtilsCompanion();
                }
                if ((i2 & 4) != 0) {
                    DividerDefaults dividerDefaults2 = DividerDefaults.INSTANCE;
                    j = DividerDefaults.FlutterError(composerFlutterError);
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                int i6 = i2 & 4;
            }
            composerFlutterError.ColorUtilsCompanion();
            composerFlutterError.IsEnabledMessage(1232937226);
            Dp.Companion companion = Dp.INSTANCE;
            float fFlutterError = Dp.ColorUtils(f, Dp.Companion.FlutterError()) ? Dp.FlutterError(1.0f / ((Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).getColorUtilsCompanion()) : f;
            composerFlutterError.Messages_gKt();
            BoxKt.ColorUtilsCompanion(BackgroundKt.IsEnabledMessage(SizeKt.IsEnabledMessageCompanion(modifier.FlutterError(SizeKt.ColorUtils), fFlutterError), j, RectangleShapeKt.ColorUtilsCompanion()), composerFlutterError, 0);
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
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DividerKt$Divider$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DividerKt.ColorUtils(modifier2, f2, j2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }
}
