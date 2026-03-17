package androidx.compose.ui.res;

import android.content.res.Resources;
import androidx.compose.ui.graphics.ImageBitmap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"", "p0", "Landroid/content/res/Resources;", "p1", "", "p2", "Landroidx/compose/ui/graphics/ImageBitmap;", "IsEnabledMessageCompanion", "(Ljava/lang/CharSequence;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/ImageBitmap;", "Landroidx/compose/ui/graphics/painter/Painter;", "ColorUtilsCompanion", "(ILandroidx/compose/runtime/Composer;)Landroidx/compose/ui/graphics/painter/Painter;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PainterResources_androidKt {
    /* JADX WARN: Removed duplicated region for block: B:19:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.graphics.painter.Painter ColorUtilsCompanion(int r14, androidx.compose.runtime.Composer r15) throws org.xmlpull.v1.XmlPullParserException {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.res.PainterResources_androidKt.ColorUtilsCompanion(int, androidx.compose.runtime.Composer):androidx.compose.ui.graphics.painter.Painter");
    }

    private static final ImageBitmap IsEnabledMessageCompanion(CharSequence charSequence, Resources resources, int i) {
        try {
            ImageBitmap.Companion companion = ImageBitmap.INSTANCE;
            return ImageResources_androidKt.ColorUtils(resources, i);
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder("Error attempting to load resource: ");
            sb.append((Object) charSequence);
            throw new ResourceResolutionException(sb.toString(), e);
        }
    }
}
