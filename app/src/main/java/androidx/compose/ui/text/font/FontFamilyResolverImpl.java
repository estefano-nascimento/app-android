package androidx.compose.ui.text.font;

import androidx.compose.runtime.State;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.PlatformResolveInterceptor;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0005\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u0014H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00160\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u001e\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u001a\u0010\u0010\u001a\u00020\u00028\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\u001b\u0010\"R\u0014\u0010\u0017\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#R\u0014\u0010&\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontFamilyResolverImpl;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "p0", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "p1", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "p2", "Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "p3", "Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "p4", "<init>", "(Landroidx/compose/ui/text/font/PlatformFontLoader;Landroidx/compose/ui/text/font/PlatformResolveInterceptor;Landroidx/compose/ui/text/font/TypefaceRequestCache;Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;)V", "Landroidx/compose/ui/text/font/FontFamily;", "", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontStyle;", "Landroidx/compose/ui/text/font/FontSynthesis;", "Landroidx/compose/runtime/State;", "", "FlutterError", "(Landroidx/compose/ui/text/font/FontFamily;Landroidx/compose/ui/text/font/FontWeight;II)Landroidx/compose/runtime/State;", "Lkotlin/Function1;", "Landroidx/compose/ui/text/font/TypefaceRequest;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "ColorUtilsCompanion", "ColorUtils", "Landroidx/compose/ui/text/font/FontListFontFamilyTypefaceAdapter;", "Landroidx/compose/ui/text/font/PlatformFontFamilyTypefaceAdapter;", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "()Landroidx/compose/ui/text/font/PlatformFontLoader;", "Landroidx/compose/ui/text/font/PlatformResolveInterceptor;", "Messages_gKt", "Landroidx/compose/ui/text/font/TypefaceRequestCache;", "ToggleMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class FontFamilyResolverImpl implements FontFamily.Resolver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FontListFontFamilyTypefaceAdapter IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final PlatformResolveInterceptor FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final PlatformFontFamilyTypefaceAdapter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Function1<TypefaceRequest, Object> ColorUtilsCompanion;
    private final PlatformFontLoader IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final TypefaceRequestCache ToggleMessage;

    private FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, PlatformResolveInterceptor platformResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter) {
        this.IsEnabledMessageCompanion = platformFontLoader;
        this.FlutterError = platformResolveInterceptor;
        this.ToggleMessage = typefaceRequestCache;
        this.IsEnabledMessage = fontListFontFamilyTypefaceAdapter;
        this.ColorUtils = platformFontFamilyTypefaceAdapter;
        this.ColorUtilsCompanion = new Function1<TypefaceRequest, Object>() { // from class: androidx.compose.ui.text.font.FontFamilyResolverImpl$createDefaultTypeface$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Object invoke(TypefaceRequest typefaceRequest) {
                FontFamilyResolverImpl fontFamilyResolverImpl = this.IsEnabledMessageCompanion;
                TypefaceRequest typefaceRequestIsEnabledMessage = TypefaceRequest.IsEnabledMessage(typefaceRequest);
                return fontFamilyResolverImpl.ToggleMessage.FlutterError(typefaceRequestIsEnabledMessage, new FontFamilyResolverImpl$resolve$result$1(fontFamilyResolverImpl, typefaceRequestIsEnabledMessage)).getIsEnabledMessage();
            }

            {
                super(1);
            }
        };
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FontFamilyResolverImpl(PlatformFontLoader platformFontLoader, PlatformResolveInterceptor platformResolveInterceptor, TypefaceRequestCache typefaceRequestCache, FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter, PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            PlatformResolveInterceptor.Companion companion = PlatformResolveInterceptor.ColorUtils;
            platformResolveInterceptor = PlatformResolveInterceptor.Companion.IsEnabledMessage();
        }
        this(platformFontLoader, platformResolveInterceptor, (i & 4) != 0 ? FontFamilyResolverKt.ColorUtils() : typefaceRequestCache, (i & 8) != 0 ? new FontListFontFamilyTypefaceAdapter(FontFamilyResolverKt.ColorUtilsCompanion(), null, 2, 0 == true ? 1 : 0) : fontListFontFamilyTypefaceAdapter, (i & 16) != 0 ? new PlatformFontFamilyTypefaceAdapter() : platformFontFamilyTypefaceAdapter);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.text.font.FontFamilyResolverImpl.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.text.font.FontFamily.Resolver
    public final State<Object> FlutterError(FontFamily p0, FontWeight p1, int p2, int p3) {
        TypefaceRequest typefaceRequest = new TypefaceRequest(this.FlutterError.IsEnabledMessageCompanion(p0), this.FlutterError.FlutterError(p1), this.FlutterError.FlutterError(p2), this.FlutterError.ColorUtils(p3), this.IsEnabledMessageCompanion.getFlutterError(), null);
        return this.ToggleMessage.FlutterError(typefaceRequest, new FontFamilyResolverImpl$resolve$result$1(this, typefaceRequest));
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final PlatformFontLoader getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
