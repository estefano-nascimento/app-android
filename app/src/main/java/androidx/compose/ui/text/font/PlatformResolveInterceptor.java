package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.PlatformResolveInterceptor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011J\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\tJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0001\u0082\u0002\r\n\u0005\b¡\u001e0\u0001\n\u0004\b!0\u0001¨\u0006\u0012À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "", "interceptFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", TtmlNode.ATTR_TTS_FONT_FAMILY, "interceptFontStyle", "Landroidx/compose/ui/text/font/FontStyle;", TtmlNode.ATTR_TTS_FONT_STYLE, "interceptFontStyle-T2F_aPo", "(I)I", "interceptFontSynthesis", "Landroidx/compose/ui/text/font/FontSynthesis;", "fontSynthesis", "interceptFontSynthesis-Mscr08Y", "interceptFontWeight", "Landroidx/compose/ui/text/font/FontWeight;", TtmlNode.ATTR_TTS_FONT_WEIGHT, "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface PlatformResolveInterceptor {
    public static final Companion ColorUtils = Companion.FlutterError;

    /* JADX INFO: renamed from: androidx.compose.ui.text.font.PlatformResolveInterceptor$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static int FlutterError(int i) {
            return i;
        }

        public static FontFamily FlutterError(FontFamily fontFamily) {
            return fontFamily;
        }

        public static int IsEnabledMessage(int i) {
            return i;
        }

        public static FontWeight IsEnabledMessageCompanion(FontWeight fontWeight) {
            return fontWeight;
        }
    }

    int ColorUtils(int i);

    int FlutterError(int i);

    FontWeight FlutterError(FontWeight fontWeight);

    FontFamily IsEnabledMessageCompanion(FontFamily fontFamily);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007"}, d2 = {"Landroidx/compose/ui/text/font/PlatformResolveInterceptor$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "IsEnabledMessage", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "()Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion FlutterError = new Companion();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private static final PlatformResolveInterceptor FlutterError = new PlatformResolveInterceptor() { // from class: androidx.compose.ui.text.font.PlatformResolveInterceptor$Companion$Default$1
            @Override // androidx.compose.ui.text.font.PlatformResolveInterceptor
            public final /* synthetic */ FontWeight FlutterError(FontWeight fontWeight) {
                return PlatformResolveInterceptor.CC.IsEnabledMessageCompanion(fontWeight);
            }

            @Override // androidx.compose.ui.text.font.PlatformResolveInterceptor
            public final /* synthetic */ int ColorUtils(int i) {
                return PlatformResolveInterceptor.CC.IsEnabledMessage(i);
            }

            @Override // androidx.compose.ui.text.font.PlatformResolveInterceptor
            public final /* synthetic */ int FlutterError(int i) {
                return PlatformResolveInterceptor.CC.FlutterError(i);
            }

            @Override // androidx.compose.ui.text.font.PlatformResolveInterceptor
            public final /* synthetic */ FontFamily IsEnabledMessageCompanion(FontFamily fontFamily) {
                return PlatformResolveInterceptor.CC.FlutterError(fontFamily);
            }
        };

        private Companion() {
        }

        public static PlatformResolveInterceptor IsEnabledMessage() {
            return FlutterError;
        }
    }
}
