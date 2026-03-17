package androidx.compose.ui.unit;

import androidx.compose.ui.unit.TextUnitType;
import androidx.compose.ui.unit.fontscaling.FontScaleConverter;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H&ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H&ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/FontScaling;", "", "Landroidx/compose/ui/unit/TextUnit;", "Landroidx/compose/ui/unit/Dp;", "b_", "(J)F", "FlutterError", "(F)J", "", "ColorUtilsCompanion", "()F"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface FontScaling {

    /* JADX INFO: loaded from: classes6.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion */
    float getIsEnabledMessage();

    long FlutterError(float f);

    float b_(long j);

    /* JADX INFO: renamed from: androidx.compose.ui.unit.FontScaling$-CC */
    public final /* synthetic */ class CC {
        public static long ColorUtilsCompanion(FontScaling fontScaling, float f) {
            FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.INSTANCE;
            if (!FontScaleConverterFactory.FlutterError(fontScaling.getIsEnabledMessage()) || FontScalingKt.ColorUtils()) {
                return TextUnitKt.ColorUtilsCompanion(f / fontScaling.getIsEnabledMessage());
            }
            FontScaleConverterFactory fontScaleConverterFactory2 = FontScaleConverterFactory.INSTANCE;
            FontScaleConverter fontScaleConverterIsEnabledMessage = FontScaleConverterFactory.IsEnabledMessage(fontScaling.getIsEnabledMessage());
            return TextUnitKt.ColorUtilsCompanion(fontScaleConverterIsEnabledMessage != null ? fontScaleConverterIsEnabledMessage.ColorUtils(f) : f / fontScaling.getIsEnabledMessage());
        }

        public static float IsEnabledMessageCompanion(FontScaling fontScaling, long j) {
            long jColorUtilsCompanion = TextUnit.ColorUtilsCompanion(j);
            TextUnitType.Companion companion = TextUnitType.INSTANCE;
            if (!TextUnitType.IsEnabledMessage(jColorUtilsCompanion, TextUnitType.Companion.IsEnabledMessage())) {
                throw new IllegalStateException("Only Sp can convert to Px".toString());
            }
            FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.INSTANCE;
            if (!FontScaleConverterFactory.FlutterError(fontScaling.getIsEnabledMessage()) || FontScalingKt.ColorUtils()) {
                return Dp.FlutterError(TextUnit.IsEnabledMessage(j) * fontScaling.getIsEnabledMessage());
            }
            FontScaleConverterFactory fontScaleConverterFactory2 = FontScaleConverterFactory.INSTANCE;
            FontScaleConverter fontScaleConverterIsEnabledMessage = FontScaleConverterFactory.IsEnabledMessage(fontScaling.getIsEnabledMessage());
            float fIsEnabledMessage = TextUnit.IsEnabledMessage(j);
            return Dp.FlutterError(fontScaleConverterIsEnabledMessage == null ? fIsEnabledMessage * fontScaling.getIsEnabledMessage() : fontScaleConverterIsEnabledMessage.IsEnabledMessage(fIsEnabledMessage));
        }
    }
}
