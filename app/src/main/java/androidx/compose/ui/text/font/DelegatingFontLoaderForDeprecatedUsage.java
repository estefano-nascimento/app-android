package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.Font;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\f\u001a\u00020\u00048\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\r8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000e"}, d2 = {"Landroidx/compose/ui/text/font/DelegatingFontLoaderForDeprecatedUsage;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "Landroidx/compose/ui/text/font/Font;", "p0", "", "FlutterError", "(Landroidx/compose/ui/text/font/Font;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ColorUtils", "(Landroidx/compose/ui/text/font/Font;)Ljava/lang/Object;", "ColorUtilsCompanion", "Ljava/lang/Object;", "()Ljava/lang/Object;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DelegatingFontLoaderForDeprecatedUsage implements PlatformFontLoader {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Font.ResourceLoader IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Object IsEnabledMessage;

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public final Object ColorUtils(Font p0) {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    public final Object FlutterError(Font font, Continuation<Object> continuation) {
        return this.IsEnabledMessageCompanion.ColorUtilsCompanion(font);
    }

    @Override // androidx.compose.ui.text.font.PlatformFontLoader
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final Object getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
