package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0007\u0010\nR\u0011\u0010\t\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\n"}, d2 = {"Landroidx/compose/material/ContentAlpha;", "", "<init>", "()V", "", "p0", "p1", "ColorUtils", "(FFLandroidx/compose/runtime/Composer;)F", "FlutterError", "(Landroidx/compose/runtime/Composer;)F", "IsEnabledMessage", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ContentAlpha {
    public static final ContentAlpha INSTANCE = new ContentAlpha();

    private ContentAlpha() {
    }

    public static float ColorUtils(Composer composer) {
        composer.IsEnabledMessage(629162431);
        float fColorUtils = ColorUtils(1.0f, 0.87f, composer);
        composer.Messages_gKt();
        return fColorUtils;
    }

    public static float ColorUtilsCompanion(Composer composer) {
        composer.IsEnabledMessage(1999054879);
        float fColorUtils = ColorUtils(0.74f, 0.6f, composer);
        composer.Messages_gKt();
        return fColorUtils;
    }

    public static float FlutterError(Composer composer) {
        composer.IsEnabledMessage(621183615);
        float fColorUtils = ColorUtils(0.38f, 0.38f, composer);
        composer.Messages_gKt();
        return fColorUtils;
    }

    private static float ColorUtils(float f, float f2, Composer composer) {
        composer.IsEnabledMessage(-1528360391);
        long j = ((Color) composer.IsEnabledMessage((CompositionLocal) ContentColorKt.ColorUtils())).Messages_gKt;
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        if (!MaterialTheme.FlutterError(composer).ArtificialStackFrames() ? ColorKt.ColorUtils(j) >= 0.5d : ColorKt.ColorUtils(j) <= 0.5d) {
            f = f2;
        }
        composer.Messages_gKt();
        return f;
    }
}
