package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.FontVariation;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001:\u0001\u0010R\u001a\u0010\u0007\u001a\u00020\u00028\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFont;", "Landroidx/compose/ui/text/font/Font;", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "FlutterError", "I", "IsEnabledMessageCompanion", "()I", "ColorUtils", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "()Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "ColorUtilsCompanion", "()Landroidx/compose/ui/text/font/FontVariation$Settings;", "TypefaceLoader"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AndroidFont implements Font {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FontVariation.Settings IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final int ColorUtils;
    private final TypefaceLoader IsEnabledMessage;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\"\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFont$TypefaceLoader;", "", "Landroid/content/Context;", "p0", "Landroidx/compose/ui/text/font/AndroidFont;", "p1", "Landroid/graphics/Typeface;", "FlutterError", "()Ljava/lang/Object;", "(Landroid/content/Context;Landroidx/compose/ui/text/font/AndroidFont;)Landroid/graphics/Typeface;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface TypefaceLoader {
        android.graphics.Typeface FlutterError(Context p0, AndroidFont p1);

        Object FlutterError();
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final FontVariation.Settings getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final TypefaceLoader getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
