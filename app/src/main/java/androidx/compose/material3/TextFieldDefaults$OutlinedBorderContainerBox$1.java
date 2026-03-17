package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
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
final class TextFieldDefaults$OutlinedBorderContainerBox$1 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ float ColorUtilsCompanion;
    final /* synthetic */ int FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;
    final /* synthetic */ TextFieldColors IsEnabledMessageCompanion;
    final /* synthetic */ TextFieldDefaults Messages_gKt;
    final /* synthetic */ boolean ToggleMessage;
    final /* synthetic */ float ToggleMessageCompanion;
    final /* synthetic */ InteractionSource WakelockPlusApi;
    final /* synthetic */ Shape WakelockPlusApiCompanion;

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Unit invoke(Composer composer, Integer num) {
        int i;
        int i2;
        int i3;
        TextFieldColors textFieldColors;
        InteractionSource interactionSource;
        Shape shape;
        float f;
        float f2;
        TextFieldDefaults textFieldDefaults = this.Messages_gKt;
        boolean z = this.IsEnabledMessage;
        boolean z2 = this.ToggleMessage;
        InteractionSource interactionSource2 = this.WakelockPlusApi;
        TextFieldColors textFieldColors2 = this.IsEnabledMessageCompanion;
        Shape shapeColorUtilsCompanion = this.WakelockPlusApiCompanion;
        float fColorUtilsCompanion = this.ColorUtilsCompanion;
        float fIsEnabledMessageCompanion = this.ToggleMessageCompanion;
        int iIsEnabledMessageCompanion = RecomposeScopeImplKt.IsEnabledMessageCompanion(this.ColorUtils | 1);
        int i4 = this.FlutterError;
        Composer composerFlutterError = composer.FlutterError(-1998946250);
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
            i |= composerFlutterError.IsEnabledMessageCompanion(interactionSource2) ? 256 : 128;
        }
        if ((i4 & 8) != 0) {
            i |= 3072;
        } else if ((iIsEnabledMessageCompanion & 3072) == 0) {
            i |= composerFlutterError.IsEnabledMessageCompanion(textFieldColors2) ? 2048 : 1024;
        }
        if ((iIsEnabledMessageCompanion & 24576) == 0) {
            i |= ((i4 & 16) == 0 && composerFlutterError.IsEnabledMessageCompanion(shapeColorUtilsCompanion)) ? 16384 : 8192;
        }
        int i5 = i4 & 32;
        int i6 = 196608;
        if (i5 != 0) {
            i |= i6;
        } else if ((196608 & iIsEnabledMessageCompanion) == 0) {
            i6 = composerFlutterError.FlutterError(fColorUtilsCompanion) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
            i |= i6;
        }
        int i7 = i4 & 64;
        int i8 = 1572864;
        if (i7 != 0) {
            i |= i8;
        } else if ((1572864 & iIsEnabledMessageCompanion) == 0) {
            i8 = composerFlutterError.FlutterError(fIsEnabledMessageCompanion) ? 1048576 : 524288;
            i |= i8;
        }
        if ((599187 & i) == 599186 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
            shape = shapeColorUtilsCompanion;
            f = fColorUtilsCompanion;
            f2 = fIsEnabledMessageCompanion;
            i2 = i4;
            i3 = iIsEnabledMessageCompanion;
            textFieldColors = textFieldColors2;
            interactionSource = interactionSource2;
        } else {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((iIsEnabledMessageCompanion & 1) == 0 || composerFlutterError._CREATION()) {
                if ((i4 & 16) != 0) {
                    OutlinedTextFieldTokens outlinedTextFieldTokens = OutlinedTextFieldTokens.INSTANCE;
                    shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(OutlinedTextFieldTokens.ColorUtilsCompanion(), composerFlutterError);
                    i &= -57345;
                }
                if (i5 != 0) {
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.FlutterError;
                    fColorUtilsCompanion = OutlinedTextFieldDefaults.ColorUtilsCompanion();
                }
                if (i7 != 0) {
                    OutlinedTextFieldDefaults outlinedTextFieldDefaults2 = OutlinedTextFieldDefaults.FlutterError;
                    fIsEnabledMessageCompanion = OutlinedTextFieldDefaults.IsEnabledMessageCompanion();
                }
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i4 & 16) != 0) {
                    i &= -57345;
                }
            }
            Shape shape2 = shapeColorUtilsCompanion;
            float f3 = fColorUtilsCompanion;
            float f4 = fIsEnabledMessageCompanion;
            composerFlutterError.ColorUtilsCompanion();
            i2 = i4;
            i3 = iIsEnabledMessageCompanion;
            textFieldColors = textFieldColors2;
            interactionSource = interactionSource2;
            OutlinedTextFieldDefaults.FlutterError.IsEnabledMessage(z, z2, interactionSource2, textFieldColors2, shape2, f3, f4, composerFlutterError, (i & 14) | 12582912 | (i & 112) | (i & 896) | (i & 7168) | (57344 & i) | (458752 & i) | (3670016 & i), 0);
            shape = shape2;
            f = f3;
            f2 = f4;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new TextFieldDefaults$OutlinedBorderContainerBox$1(textFieldDefaults, z, z2, interactionSource, textFieldColors, shape, f, f2, i3, i2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private TextFieldDefaults$OutlinedBorderContainerBox$1(TextFieldDefaults textFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, int i, int i2) {
        super(2);
        this.Messages_gKt = textFieldDefaults;
        this.IsEnabledMessage = z;
        this.ToggleMessage = z2;
        this.WakelockPlusApi = interactionSource;
        this.IsEnabledMessageCompanion = textFieldColors;
        this.WakelockPlusApiCompanion = shape;
        this.ColorUtilsCompanion = f;
        this.ToggleMessageCompanion = f2;
        this.ColorUtils = i;
        this.FlutterError = i2;
    }
}
