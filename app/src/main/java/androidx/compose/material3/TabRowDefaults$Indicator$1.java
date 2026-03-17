package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.tokens.PrimaryNavigationTabTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.RectangleShapeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TabRowDefaults$Indicator$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ long ColorUtils;
    final /* synthetic */ int ColorUtilsCompanion;
    final /* synthetic */ float FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ Modifier IsEnabledMessageCompanion;
    final /* synthetic */ TabRowDefaults WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        int i;
        TabRowDefaults tabRowDefaults = this.WakelockPlusApiCompanion;
        Modifier.Companion companion = this.IsEnabledMessageCompanion;
        float fColorUtilsCompanion = this.FlutterError;
        long jColorUtilsCompanion = this.ColorUtils;
        int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(this.IsEnabledMessage | 1);
        int i2 = this.ColorUtilsCompanion;
        Composer composerFlutterError = composer.FlutterError(1454716052);
        int i3 = i2 & 1;
        if (i3 != 0) {
            i = iIsEnabledMessageCompanion | 6;
        } else if ((iIsEnabledMessageCompanion & 6) == 0) {
            i = (composerFlutterError.IsEnabledMessageCompanion(companion) ? 4 : 2) | iIsEnabledMessageCompanion;
        } else {
            i = iIsEnabledMessageCompanion;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i |= 48;
        } else if ((iIsEnabledMessageCompanion & 48) == 0) {
            i |= composerFlutterError.FlutterError(fColorUtilsCompanion) ? 32 : 16;
        }
        if ((iIsEnabledMessageCompanion & 384) == 0) {
            i |= ((i2 & 4) == 0 && composerFlutterError.IsEnabledMessageCompanion(jColorUtilsCompanion)) ? 256 : 128;
        }
        if ((i & 147) == 146 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((iIsEnabledMessageCompanion & 1) == 0 || composerFlutterError._CREATION()) {
                if (i3 != 0) {
                    companion = Modifier.INSTANCE;
                }
                if (i4 != 0) {
                    PrimaryNavigationTabTokens primaryNavigationTabTokens = PrimaryNavigationTabTokens.INSTANCE;
                    fColorUtilsCompanion = PrimaryNavigationTabTokens.ColorUtilsCompanion();
                }
                if ((i2 & 4) != 0) {
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composerFlutterError);
                    PrimaryNavigationTabTokens primaryNavigationTabTokens2 = PrimaryNavigationTabTokens.INSTANCE;
                    jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, PrimaryNavigationTabTokens.FlutterError());
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
            }
            composerFlutterError.ColorUtilsCompanion();
            BoxKt.ColorUtilsCompanion(BackgroundKt.IsEnabledMessage(SizeKt.IsEnabledMessageCompanion(companion.FlutterError(SizeKt.ColorUtils), fColorUtilsCompanion), jColorUtilsCompanion, RectangleShapeKt.ColorUtilsCompanion()), composerFlutterError, 0);
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        }
        long j = jColorUtilsCompanion;
        Modifier modifier = companion;
        float f = fColorUtilsCompanion;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new TabRowDefaults$Indicator$1(tabRowDefaults, modifier, f, j, iIsEnabledMessageCompanion, i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TabRowDefaults$Indicator$1(TabRowDefaults tabRowDefaults, Modifier modifier, float f, long j, int i, int i2) {
        super(2);
        this.WakelockPlusApiCompanion = tabRowDefaults;
        this.IsEnabledMessageCompanion = modifier;
        this.FlutterError = f;
        this.ColorUtils = j;
        this.IsEnabledMessage = i;
        this.ColorUtilsCompanion = i2;
    }
}
