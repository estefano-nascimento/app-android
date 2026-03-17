package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.platform.AndroidTypeface;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "Landroidx/compose/ui/text/font/FontFamilyTypefaceAdapter;", "<init>", "()V", "Landroidx/compose/ui/text/font/TypefaceRequest;", "p0", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "p1", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceResult$Immutable;", "", "p2", "", "p3", "Landroidx/compose/ui/text/font/TypefaceResult;", "ColorUtilsCompanion", "(Landroidx/compose/ui/text/font/TypefaceRequest;)Landroidx/compose/ui/text/font/TypefaceResult;", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/font/PlatformTypefaces;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PlatformFontFamilyTypefaceAdapter implements FontFamilyTypefaceAdapter {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final PlatformTypefaces ColorUtils = PlatformTypefaces_androidKt.FlutterError();

    public final TypefaceResult ColorUtilsCompanion(TypefaceRequest typefaceRequest) {
        android.graphics.Typeface typefaceIsEnabledMessageCompanion;
        FontFamily isEnabledMessageCompanion = typefaceRequest.getIsEnabledMessageCompanion();
        if (isEnabledMessageCompanion == null || (isEnabledMessageCompanion instanceof DefaultFontFamily)) {
            typefaceIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion());
        } else if (isEnabledMessageCompanion instanceof GenericFontFamily) {
            typefaceIsEnabledMessageCompanion = this.ColorUtils.FlutterError((GenericFontFamily) typefaceRequest.getIsEnabledMessageCompanion(), typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion());
        } else {
            if (!(isEnabledMessageCompanion instanceof LoadedFontFamily)) {
                return null;
            }
            Typeface isEnabledMessageCompanion2 = ((LoadedFontFamily) typefaceRequest.getIsEnabledMessageCompanion()).getIsEnabledMessageCompanion();
            Intrinsics.checkNotNull(isEnabledMessageCompanion2, "");
            typefaceIsEnabledMessageCompanion = ((AndroidTypeface) isEnabledMessageCompanion2).ColorUtilsCompanion(typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion(), typefaceRequest.getColorUtils());
        }
        return new TypefaceResult.Immutable(typefaceIsEnabledMessageCompanion, false, 2, null);
    }
}
