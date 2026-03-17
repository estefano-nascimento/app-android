package androidx.compose.ui.text.font;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = LinkHeader.Rel.PreLoad, ColorUtilsCompanion = "FontFamilyResolver.kt", FlutterError = "androidx.compose.ui.text.font.FontFamilyResolverImpl", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {45}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", TtmlNode.ATTR_TTS_FONT_FAMILY})
final class FontFamilyResolverImpl$preload$1 extends ContinuationImpl {
    Object ColorUtils;
    final /* synthetic */ FontFamilyResolverImpl ColorUtilsCompanion;
    /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.FlutterError = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ColorUtilsCompanion.IsEnabledMessageCompanion(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontFamilyResolverImpl$preload$1(FontFamilyResolverImpl fontFamilyResolverImpl, Continuation<? super FontFamilyResolverImpl$preload$1> continuation) {
        super(continuation);
        this.ColorUtilsCompanion = fontFamilyResolverImpl;
    }
}
