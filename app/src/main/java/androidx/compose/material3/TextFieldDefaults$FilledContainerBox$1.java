package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.graphics.Shape;
import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldDefaults$FilledContainerBox$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ boolean ColorUtilsCompanion;
    final /* synthetic */ InteractionSource FlutterError;
    final /* synthetic */ int IsEnabledMessage;
    final /* synthetic */ TextFieldColors IsEnabledMessageCompanion;
    final /* synthetic */ Shape Messages_gKt;
    final /* synthetic */ boolean ToggleMessage;
    final /* synthetic */ TextFieldDefaults WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        int i;
        int i2;
        int i3;
        Shape shape;
        TextFieldDefaults textFieldDefaults = this.WakelockPlusApiCompanion;
        boolean z = this.ColorUtilsCompanion;
        boolean z2 = this.ToggleMessage;
        InteractionSource interactionSource = this.FlutterError;
        TextFieldColors textFieldColors = this.IsEnabledMessageCompanion;
        Shape shapeColorUtilsCompanion = this.Messages_gKt;
        int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(this.ColorUtils | 1);
        int i4 = this.IsEnabledMessage;
        Composer composerFlutterError = composer.FlutterError(-1358797526);
        if ((i4 & 1) != 0) {
            i = iIsEnabledMessageCompanion | 6;
        } else if ((iIsEnabledMessageCompanion & 6) == 0) {
            i = (composerFlutterError.FlutterError(z) ? 4 : 2) | iIsEnabledMessageCompanion;
        } else {
            i = iIsEnabledMessageCompanion;
        }
        if ((i4 & 2) != 0) {
            i |= 48;
        } else if ((iIsEnabledMessageCompanion & 48) == 0) {
            i |= composerFlutterError.FlutterError(z2) ? 32 : 16;
        }
        if ((i4 & 4) != 0) {
            i |= 384;
        } else if ((iIsEnabledMessageCompanion & 384) == 0) {
            i |= composerFlutterError.IsEnabledMessageCompanion(interactionSource) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i |= 3072;
        } else if ((iIsEnabledMessageCompanion & 3072) == 0) {
            i |= composerFlutterError.IsEnabledMessageCompanion(textFieldColors) ? 2048 : 1024;
        }
        if ((iIsEnabledMessageCompanion & 24576) == 0) {
            i |= ((i4 & 16) == 0 && composerFlutterError.IsEnabledMessageCompanion(shapeColorUtilsCompanion)) ? 16384 : 8192;
        }
        if ((i4 & 32) != 0) {
            i |= 196608;
        } else if ((iIsEnabledMessageCompanion & 196608) == 0) {
            i |= composerFlutterError.IsEnabledMessageCompanion(textFieldDefaults) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i) == 74898 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
            shape = shapeColorUtilsCompanion;
            i2 = i4;
            i3 = iIsEnabledMessageCompanion;
        } else {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((iIsEnabledMessageCompanion & 1) == 0 || composerFlutterError._CREATION()) {
                if ((i4 & 16) != 0) {
                    shapeColorUtilsCompanion = TextFieldDefaults.ColorUtilsCompanion(composerFlutterError);
                    i &= -57345;
                }
                Shape shape2 = shapeColorUtilsCompanion;
                composerFlutterError.ColorUtilsCompanion();
                i2 = i4;
                i3 = iIsEnabledMessageCompanion;
                textFieldDefaults.FlutterError(z, z2, interactionSource, textFieldColors, shape2, composerFlutterError, (i & 14) | (i & 112) | (i & 896) | (i & 7168) | (57344 & i) | (i & 458752), 0);
                shape = shape2;
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i4 & 16) != 0) {
                    i &= -57345;
                }
                Shape shape22 = shapeColorUtilsCompanion;
                composerFlutterError.ColorUtilsCompanion();
                i2 = i4;
                i3 = iIsEnabledMessageCompanion;
                textFieldDefaults.FlutterError(z, z2, interactionSource, textFieldColors, shape22, composerFlutterError, (i & 14) | (i & 112) | (i & 896) | (i & 7168) | (57344 & i) | (i & 458752), 0);
                shape = shape22;
            }
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new TextFieldDefaults$FilledContainerBox$1(textFieldDefaults, z, z2, interactionSource, textFieldColors, shape, i3, i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TextFieldDefaults$FilledContainerBox$1(TextFieldDefaults textFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, int i, int i2) {
        super(2);
        this.WakelockPlusApiCompanion = textFieldDefaults;
        this.ColorUtilsCompanion = z;
        this.ToggleMessage = z2;
        this.FlutterError = interactionSource;
        this.IsEnabledMessageCompanion = textFieldColors;
        this.Messages_gKt = shape;
        this.ColorUtils = i;
        this.IsEnabledMessage = i2;
    }
}
