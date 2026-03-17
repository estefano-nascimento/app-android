package androidx.compose.ui.text.font;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceResult;", "", "p0", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/font/TypefaceResult;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class FontFamilyResolverImpl$resolve$result$1 extends Lambda implements Function1<Function1<? super TypefaceResult, ? extends Unit>, TypefaceResult> {
    final /* synthetic */ TypefaceRequest $ColorUtilsCompanion;
    final /* synthetic */ FontFamilyResolverImpl FlutterError;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
    public final TypefaceResult invoke(Function1<? super TypefaceResult, Unit> function1) {
        TypefaceResult typefaceResultFlutterError = this.FlutterError.IsEnabledMessage.FlutterError(this.$ColorUtilsCompanion, this.FlutterError.getIsEnabledMessageCompanion(), function1, this.FlutterError.ColorUtilsCompanion);
        if (typefaceResultFlutterError == null) {
            PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter = this.FlutterError.ColorUtils;
            TypefaceRequest typefaceRequest = this.$ColorUtilsCompanion;
            this.FlutterError.getIsEnabledMessageCompanion();
            Function1 unused = this.FlutterError.ColorUtilsCompanion;
            typefaceResultFlutterError = platformFontFamilyTypefaceAdapter.ColorUtilsCompanion(typefaceRequest);
            if (typefaceResultFlutterError == null) {
                throw new IllegalStateException("Could not load font");
            }
        }
        return typefaceResultFlutterError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FontFamilyResolverImpl$resolve$result$1(FontFamilyResolverImpl fontFamilyResolverImpl, TypefaceRequest typefaceRequest) {
        super(1);
        this.FlutterError = fontFamilyResolverImpl;
        this.$ColorUtilsCompanion = typefaceRequest;
    }
}
