package androidx.compose.ui.text.font;

import android.content.Context;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001J\u001b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0010¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Landroidx/compose/ui/text/font/AndroidFileDescriptorFont;", "Landroidx/compose/ui/text/font/AndroidPreloadedFont;", "Landroid/content/Context;", "p0", "Landroid/graphics/Typeface;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/graphics/Typeface;", "", "toString", "()Ljava/lang/String;", "Landroid/os/ParcelFileDescriptor;", "ColorUtils", "Landroid/os/ParcelFileDescriptor;", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidFileDescriptorFont extends AndroidPreloadedFont {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ParcelFileDescriptor IsEnabledMessage;

    @Override // androidx.compose.ui.text.font.AndroidPreloadedFont
    public final android.graphics.Typeface ColorUtilsCompanion(Context p0) {
        if (Build.VERSION.SDK_INT >= 26) {
            return TypefaceBuilderCompat.INSTANCE.ColorUtils(this.IsEnabledMessage, p0, getIsEnabledMessageCompanion());
        }
        throw new IllegalArgumentException("Cannot create font from file descriptor for SDK < 26");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Font(fileDescriptor=");
        sb.append(this.IsEnabledMessage);
        sb.append(", weight=");
        sb.append(getColorUtilsCompanion());
        sb.append(", style=");
        sb.append((Object) FontStyle.IsEnabledMessage(getColorUtils()));
        sb.append(')');
        return sb.toString();
    }
}
