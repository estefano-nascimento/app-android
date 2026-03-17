package androidx.compose.ui.text.font;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \f2\u00020\u0001:\u0002\f\rR\u0017\u0010\u0005\u001a\u00020\u00028WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0017\u0010\u0003\u001a\u00020\u00068'X¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\b8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nø\u0001\u0001\u0082\u0002\n\n\u0002\b!\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/Font;", "", "Landroidx/compose/ui/text/font/FontLoadingStrategy;", "IsEnabledMessageCompanion", "()I", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontStyle;", "ColorUtils", "Landroidx/compose/ui/text/font/FontWeight;", "FlutterError", "()Landroidx/compose/ui/text/font/FontWeight;", "IsEnabledMessage", "Companion", "ResourceLoader"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface Font {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.ColorUtils;

    @Deprecated(message = "Replaced with FontFamily.Resolver during the introduction of async fonts, all usages should be replaced. Custom subclasses can be converted into a FontFamily.Resolver by calling createFontFamilyResolver(myFontFamilyResolver, context)")
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/Font$ResourceLoader;", "", "Landroidx/compose/ui/text/font/Font;", "p0", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/Font;)Ljava/lang/Object;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ResourceLoader {
        @Deprecated(message = "Replaced by FontFamily.Resolver, this method should not be called", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.resolve(font, )", imports = {}))
        Object ColorUtilsCompanion(Font p0);
    }

    /* JADX INFO: renamed from: ColorUtils */
    int getColorUtils();

    /* JADX INFO: renamed from: FlutterError */
    FontWeight getColorUtilsCompanion();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    int getColorUtils();

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/text/font/Font$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtils = new Companion();

        private Companion() {
        }
    }
}
