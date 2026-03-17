package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.font.Font;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\r8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u000f8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0010"}, d2 = {"Landroidx/compose/ui/text/font/DelegatingFontLoaderForBridgeUsage;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "Landroidx/compose/ui/text/font/Font;", "p0", "", "FlutterError", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "(Landroidx/compose/ui/text/font/Font;)Ljava/lang/Object;", "Ljava/lang/Object;", "ColorUtilsCompanion", "()Ljava/lang/Object;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "Landroid/content/Context;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DelegatingFontLoaderForBridgeUsage implements PlatformFontLoader {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Object IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Font.ResourceLoader FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public final Object ColorUtils(Font p0) {
        if (!(p0 instanceof AndroidFont)) {
            return this.FlutterError.ColorUtilsCompanion(p0);
        }
        AndroidFont androidFont = (AndroidFont) p0;
        return androidFont.getIsEnabledMessage().FlutterError(this.ColorUtils, androidFont);
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public final Object FlutterError(Font font, Continuation<Object> continuation) {
        return font instanceof AndroidFont ? ((AndroidFont) font).getIsEnabledMessage().FlutterError() : this.FlutterError.ColorUtilsCompanion(font);
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Object getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
