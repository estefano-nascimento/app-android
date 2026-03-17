package androidx.compose.ui.text.font;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.fonts.FontVariationAxis;
import android.os.ParcelFileDescriptor;
import androidx.compose.ui.text.font.FontVariation;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.core.app.NotificationCompat$$ExternalSyntheticApiModelOutline0;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0010\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00122\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0013J#\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceBuilderCompat;", "", "<init>", "()V", "Landroid/content/res/AssetManager;", "p0", "", "p1", "Landroid/content/Context;", "p2", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "p3", "Landroid/graphics/Typeface;", "IsEnabledMessageCompanion", "(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "Ljava/io/File;", "ColorUtils", "(Ljava/io/File;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "Landroid/os/ParcelFileDescriptor;", "(Landroid/os/ParcelFileDescriptor;Landroid/content/Context;Landroidx/compose/ui/text/font/FontVariation$Settings;)Landroid/graphics/Typeface;", "", "Landroid/graphics/fonts/FontVariationAxis;", "gz_", "(Landroidx/compose/ui/text/font/FontVariation$Settings;Landroid/content/Context;)[Landroid/graphics/fonts/FontVariationAxis;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TypefaceBuilderCompat {
    public static final TypefaceBuilderCompat INSTANCE = new TypefaceBuilderCompat();

    private TypefaceBuilderCompat() {
    }

    public final android.graphics.Typeface IsEnabledMessageCompanion(AssetManager p0, String p1, Context p2, FontVariation.Settings p3) {
        if (p2 == null) {
            return null;
        }
        return NotificationCompat$$ExternalSyntheticApiModelOutline0.gL_(p0, p1).setFontVariationSettings(gz_(p3, p2)).build();
    }

    public final android.graphics.Typeface ColorUtils(File p0, Context p1, FontVariation.Settings p2) {
        if (p1 == null) {
            return null;
        }
        return NotificationCompat$$ExternalSyntheticApiModelOutline0.gN_(p0).setFontVariationSettings(gz_(p2, p1)).build();
    }

    public final android.graphics.Typeface ColorUtils(ParcelFileDescriptor p0, Context p1, FontVariation.Settings p2) {
        if (p1 == null) {
            return null;
        }
        NotificationCompat$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion();
        return NotificationCompat$$ExternalSyntheticApiModelOutline0.gO_(p0.getFileDescriptor()).setFontVariationSettings(gz_(p2, p1)).build();
    }

    private final FontVariationAxis[] gz_(FontVariation.Settings settings, Context context) {
        Density densityColorUtilsCompanion;
        if (context != null) {
            densityColorUtilsCompanion = AndroidDensity_androidKt.IsEnabledMessageCompanion(context);
        } else if (!settings.getIsEnabledMessage()) {
            densityColorUtilsCompanion = DensityKt.ColorUtilsCompanion(1.0f, 1.0f);
        } else {
            throw new IllegalStateException("Required density, but not provided");
        }
        List<FontVariation.Setting> listIsEnabledMessageCompanion = settings.IsEnabledMessageCompanion();
        ArrayList arrayList = new ArrayList(listIsEnabledMessageCompanion.size());
        int size = listIsEnabledMessageCompanion.size();
        for (int i = 0; i < size; i++) {
            FontVariation.Setting setting = listIsEnabledMessageCompanion.get(i);
            NotificationCompat$$ExternalSyntheticApiModelOutline0.ColorUtils();
            arrayList.add(NotificationCompat$$ExternalSyntheticApiModelOutline0.gQ_(setting.getColorUtils(), setting.ColorUtilsCompanion(densityColorUtilsCompanion)));
        }
        return (FontVariationAxis[]) arrayList.toArray(new FontVariationAxis[0]);
    }
}
