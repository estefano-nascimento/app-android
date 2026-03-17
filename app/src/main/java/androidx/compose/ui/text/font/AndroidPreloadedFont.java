package androidx.compose.ui.text.font;

import android.content.Context;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b0\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H ¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u000b8\u0007ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0010\u0010\u0013\u0082\u0001\u0003\u0014\u0015\u0016\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "Landroidx/compose/ui/text/font/AndroidFont;", "Landroid/content/Context;", "p0", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "", "IsEnabledMessage", "Z", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/FontStyle;", "I", "ColorUtils", "()I", "Landroid/graphics/Typeface;", "FlutterError", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontWeight;", "()Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/AndroidAssetFont;", "Landroidx/compose/ui/text/font/AndroidFileDescriptorFont;", "Landroidx/compose/ui/text/font/AndroidFileFont;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class AndroidPreloadedFont extends AndroidFont {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public android.graphics.Typeface FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FontWeight ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final int ColorUtils;

    public abstract android.graphics.Typeface ColorUtilsCompanion(Context p0);

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final FontWeight getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // androidx.compose.ui.text.font.Font
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
