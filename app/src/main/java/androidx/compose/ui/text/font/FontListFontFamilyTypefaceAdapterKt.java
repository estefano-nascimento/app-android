package androidx.compose.ui.text.font;

import androidx.compose.ui.text.font.AsyncTypefaceCache;
import androidx.compose.ui.text.font.FontLoadingStrategy;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aY\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u0012\u0004\u0012\u00020\t0\u000b*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\r"}, d2 = {"", "Landroidx/compose/ui/text/font/Font;", "Landroidx/compose/ui/text/font/TypefaceRequest;", "p0", "Landroidx/compose/ui/text/font/AsyncTypefaceCache;", "p1", "Landroidx/compose/ui/text/font/PlatformFontLoader;", "p2", "Lkotlin/Function1;", "", "p3", "Lkotlin/Pair;", "FlutterError", "(Ljava/util/List;Landroidx/compose/ui/text/font/TypefaceRequest;Landroidx/compose/ui/text/font/AsyncTypefaceCache;Landroidx/compose/ui/text/font/PlatformFontLoader;Lkotlin/jvm/functions/Function1;)Lkotlin/Pair;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FontListFontFamilyTypefaceAdapterKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Pair<List<Font>, Object> FlutterError(List<? extends Font> list, TypefaceRequest typefaceRequest, AsyncTypefaceCache asyncTypefaceCache, PlatformFontLoader platformFontLoader, Function1<? super TypefaceRequest, ? extends Object> function1) {
        Object obj;
        Object objM1872constructorimpl;
        Object obj2;
        int size = list.size();
        List listMutableListOf = null;
        for (int i = 0; i < size; i++) {
            Font font = list.get(i);
            int colorUtils = font.getColorUtils();
            FontLoadingStrategy.Companion companion = FontLoadingStrategy.INSTANCE;
            if (!FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.ColorUtilsCompanion())) {
                FontLoadingStrategy.Companion companion2 = FontLoadingStrategy.INSTANCE;
                if (!FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.IsEnabledMessageCompanion())) {
                    FontLoadingStrategy.Companion companion3 = FontLoadingStrategy.INSTANCE;
                    if (FontLoadingStrategy.ColorUtilsCompanion(colorUtils, FontLoadingStrategy.Companion.IsEnabledMessage())) {
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResultIsEnabledMessage = asyncTypefaceCache.IsEnabledMessage(font, platformFontLoader);
                        if (asyncTypefaceResultIsEnabledMessage != null) {
                            if (!AsyncTypefaceCache.AsyncTypefaceResult.IsEnabledMessageCompanion(asyncTypefaceResultIsEnabledMessage.ColorUtils) && asyncTypefaceResultIsEnabledMessage.ColorUtils != null) {
                                return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.IsEnabledMessage(typefaceRequest.getColorUtils(), asyncTypefaceResultIsEnabledMessage.ColorUtils, font, typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion()));
                            }
                        } else if (listMutableListOf == null) {
                            listMutableListOf = CollectionsKt.mutableListOf(font);
                        } else {
                            listMutableListOf.add(font);
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("Unknown font type ");
                        sb.append(font);
                        throw new IllegalStateException(sb.toString());
                    }
                } else {
                    synchronized (asyncTypefaceCache.ColorUtilsCompanion) {
                        AsyncTypefaceCache.Key key = new AsyncTypefaceCache.Key(font, platformFontLoader.getFlutterError());
                        AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.IsEnabledMessage.IsEnabledMessage(key);
                        if (asyncTypefaceResult == null) {
                            asyncTypefaceResult = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.ColorUtils.IsEnabledMessage(key);
                        }
                        if (asyncTypefaceResult == null) {
                            Unit unit = Unit.INSTANCE;
                            try {
                                Result.Companion companion4 = Result.INSTANCE;
                                objM1872constructorimpl = Result.m1872constructorimpl(platformFontLoader.ColorUtils(font));
                            } catch (Throwable th) {
                                Result.Companion companion5 = Result.INSTANCE;
                                objM1872constructorimpl = Result.m1872constructorimpl(ResultKt.createFailure(th));
                            }
                            obj2 = Result.m1878isFailureimpl(objM1872constructorimpl) ? null : objM1872constructorimpl;
                            AsyncTypefaceCache.IsEnabledMessageCompanion(asyncTypefaceCache, font, platformFontLoader, obj2);
                        } else {
                            obj2 = asyncTypefaceResult.ColorUtils;
                        }
                    }
                    if (obj2 != null) {
                        return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.IsEnabledMessage(typefaceRequest.getColorUtils(), obj2, font, typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion()));
                    }
                }
            } else {
                synchronized (asyncTypefaceCache.ColorUtilsCompanion) {
                    AsyncTypefaceCache.Key key2 = new AsyncTypefaceCache.Key(font, platformFontLoader.getFlutterError());
                    AsyncTypefaceCache.AsyncTypefaceResult asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.IsEnabledMessage.IsEnabledMessage(key2);
                    if (asyncTypefaceResult2 == null) {
                        asyncTypefaceResult2 = (AsyncTypefaceCache.AsyncTypefaceResult) asyncTypefaceCache.ColorUtils.IsEnabledMessage(key2);
                    }
                    if (asyncTypefaceResult2 == null) {
                        Unit unit2 = Unit.INSTANCE;
                        try {
                            Object objColorUtils = platformFontLoader.ColorUtils(font);
                            AsyncTypefaceCache.IsEnabledMessageCompanion(asyncTypefaceCache, font, platformFontLoader, objColorUtils);
                            obj = objColorUtils;
                        } catch (Exception e) {
                            StringBuilder sb2 = new StringBuilder("Unable to load font ");
                            sb2.append(font);
                            throw new IllegalStateException(sb2.toString(), e);
                        }
                    } else {
                        obj = asyncTypefaceResult2.ColorUtils;
                    }
                }
                if (obj == null) {
                    StringBuilder sb3 = new StringBuilder("Unable to load font ");
                    sb3.append(font);
                    throw new IllegalStateException(sb3.toString());
                }
                return TuplesKt.to(listMutableListOf, FontSynthesis_androidKt.IsEnabledMessage(typefaceRequest.getColorUtils(), obj, font, typefaceRequest.getFlutterError(), typefaceRequest.getColorUtilsCompanion()));
            }
        }
        return TuplesKt.to(listMutableListOf, function1.invoke(typefaceRequest));
    }
}
