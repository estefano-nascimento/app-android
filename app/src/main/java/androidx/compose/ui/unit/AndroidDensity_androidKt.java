package androidx.compose.ui.unit;

import android.content.Context;
import androidx.compose.ui.unit.fontscaling.FontScaleConverterFactory;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/content/Context;", "p0", "Landroidx/compose/ui/unit/Density;", "IsEnabledMessageCompanion", "(Landroid/content/Context;)Landroidx/compose/ui/unit/Density;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidDensity_androidKt {
    public static final Density IsEnabledMessageCompanion(Context context) {
        LinearFontScaleConverter linearFontScaleConverterIsEnabledMessage;
        float f = context.getResources().getConfiguration().fontScale;
        if (FontScalingKt.ColorUtils()) {
            linearFontScaleConverterIsEnabledMessage = new LinearFontScaleConverter(f);
        } else {
            FontScaleConverterFactory fontScaleConverterFactory = FontScaleConverterFactory.INSTANCE;
            linearFontScaleConverterIsEnabledMessage = FontScaleConverterFactory.IsEnabledMessage(f);
            if (linearFontScaleConverterIsEnabledMessage == null) {
                linearFontScaleConverterIsEnabledMessage = new LinearFontScaleConverter(f);
            }
        }
        return new DensityWithConverter(context.getResources().getDisplayMetrics().density, f, linearFontScaleConverterIsEnabledMessage);
    }
}
