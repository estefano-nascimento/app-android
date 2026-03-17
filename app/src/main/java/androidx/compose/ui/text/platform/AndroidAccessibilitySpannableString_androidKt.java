package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TtsAnnotation;
import androidx.compose.ui.text.UrlAnnotation;
import androidx.compose.ui.text.font.AndroidFontUtils_androidKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
import androidx.compose.ui.text.platform.extensions.SpannableExtensions_androidKt;
import androidx.compose.ui.text.platform.extensions.TtsAnnotationExtensions_androidKt;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/ui/unit/Density;", "p0", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p1", "Landroidx/compose/ui/text/platform/URLSpanCache;", "p2", "Landroid/text/SpannableString;", "FlutterError", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/text/platform/URLSpanCache;)Landroid/text/SpannableString;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AndroidAccessibilitySpannableString_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final SpannableString FlutterError(AnnotatedString annotatedString, Density density, FontFamily.Resolver resolver, URLSpanCache uRLSpanCache) {
        ArrayList arrayListEmptyList;
        int i;
        ArrayList arrayListEmptyList2;
        int iColorUtilsCompanion;
        int iFlutterError;
        SpannableString spannableString = new SpannableString(annotatedString.getColorUtils());
        List<AnnotatedString.Range<SpanStyle>> listFlutterError = annotatedString.FlutterError();
        if (listFlutterError != null) {
            int size = listFlutterError.size();
            int i2 = 0;
            while (i2 < size) {
                AnnotatedString.Range<SpanStyle> range = listFlutterError.get(i2);
                SpanStyle spanStyle = range.IsEnabledMessageCompanion;
                int i3 = range.ColorUtils;
                int i4 = range.FlutterError;
                SpanStyle spanStyleFlutterError = SpanStyle.FlutterError(spanStyle);
                SpannableString spannableString2 = spannableString;
                SpannableExtensions_androidKt.IsEnabledMessage(spannableString2, spanStyleFlutterError.WakelockPlusApiCodec.getIsEnabledMessageCompanion(), i3, i4);
                List<AnnotatedString.Range<SpanStyle>> list = listFlutterError;
                SpannableExtensions_androidKt.ColorUtilsCompanion(spannableString2, spanStyleFlutterError.getWakelockPlusApi(), density, i3, i4);
                if (spanStyleFlutterError.getToggleMessageCompanion() != null || spanStyleFlutterError.getWakelockPlusApiCompanion() != null) {
                    FontWeight toggleMessageCompanion = spanStyleFlutterError.getToggleMessageCompanion();
                    if (toggleMessageCompanion == null) {
                        FontWeight.Companion companion = FontWeight.INSTANCE;
                        toggleMessageCompanion = FontWeight.Companion.IsEnabledMessageCompanion();
                    }
                    FontStyle wakelockPlusApiCompanion = spanStyleFlutterError.getWakelockPlusApiCompanion();
                    if (wakelockPlusApiCompanion == null) {
                        FontStyle.Companion companion2 = FontStyle.INSTANCE;
                        iColorUtilsCompanion = FontStyle.Companion.ColorUtilsCompanion();
                    } else {
                        iColorUtilsCompanion = wakelockPlusApiCompanion.ColorUtils;
                    }
                    spannableString.setSpan(new StyleSpan(AndroidFontUtils_androidKt.ColorUtilsCompanion(toggleMessageCompanion, iColorUtilsCompanion)), i3, i4, 33);
                }
                if (spanStyleFlutterError.getIsEnabledMessage() != null) {
                    if (spanStyleFlutterError.getIsEnabledMessage() instanceof GenericFontFamily) {
                        spannableString.setSpan(new TypefaceSpan(((GenericFontFamily) spanStyleFlutterError.getIsEnabledMessage()).getColorUtils()), i3, i4, 33);
                    } else if (Build.VERSION.SDK_INT >= 28) {
                        FontFamily isEnabledMessage = spanStyleFlutterError.getIsEnabledMessage();
                        FontSynthesis toggleMessage = spanStyleFlutterError.getToggleMessage();
                        if (toggleMessage == null) {
                            FontSynthesis.Companion companion3 = FontSynthesis.INSTANCE;
                            iFlutterError = FontSynthesis.Companion.FlutterError();
                        } else {
                            iFlutterError = toggleMessage.ColorUtils;
                        }
                        Object isEnabledMessage2 = FontFamily.Resolver.CC.FlutterError(resolver, isEnabledMessage, null, 0, iFlutterError, 6).getIsEnabledMessage();
                        Intrinsics.checkNotNull(isEnabledMessage2, "");
                        spannableString.setSpan(Api28Impl.INSTANCE.ColorUtilsCompanion((Typeface) isEnabledMessage2), i3, i4, 33);
                    }
                }
                if (spanStyleFlutterError.getWakelockPlusApiCompanionExternalSyntheticLambda1() != null) {
                    TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = spanStyleFlutterError.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                    TextDecoration.Companion companion4 = TextDecoration.INSTANCE;
                    TextDecoration textDecorationFlutterError = TextDecoration.Companion.FlutterError();
                    int i5 = wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion;
                    if ((textDecorationFlutterError.IsEnabledMessageCompanion | i5) == i5) {
                        spannableString.setSpan(new UnderlineSpan(), i3, i4, 33);
                    }
                    TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda12 = spanStyleFlutterError.getWakelockPlusApiCompanionExternalSyntheticLambda1();
                    TextDecoration.Companion companion5 = TextDecoration.INSTANCE;
                    TextDecoration textDecorationIsEnabledMessageCompanion = TextDecoration.Companion.IsEnabledMessageCompanion();
                    int i6 = wakelockPlusApiCompanionExternalSyntheticLambda12.IsEnabledMessageCompanion;
                    if ((textDecorationIsEnabledMessageCompanion.IsEnabledMessageCompanion | i6) == i6) {
                        spannableString.setSpan(new StrikethroughSpan(), i3, i4, 33);
                    }
                }
                if (spanStyleFlutterError.get_BOUNDARY() != null) {
                    spannableString.setSpan(new ScaleXSpan(spanStyleFlutterError.get_BOUNDARY().getFlutterError()), i3, i4, 33);
                }
                SpannableExtensions_androidKt.ColorUtilsCompanion(spannableString2, spanStyleFlutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0(), i3, i4);
                SpannableExtensions_androidKt.ColorUtilsCompanion(spannableString2, spanStyleFlutterError.getIsEnabledMessageCompanion(), i3, i4);
                i2++;
                listFlutterError = list;
            }
        }
        int length = annotatedString.length();
        List<AnnotatedString.Range<? extends Object>> list2 = annotatedString.ColorUtilsCompanion;
        if (list2 == null) {
            arrayListEmptyList = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList = new ArrayList(list2.size());
            int size2 = list2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                AnnotatedString.Range<? extends Object> range2 = list2.get(i7);
                AnnotatedString.Range<? extends Object> range3 = range2;
                if ((range3.ColorUtilsCompanion() instanceof TtsAnnotation) && AnnotatedStringKt.ColorUtilsCompanion(0, length, range3.getColorUtils(), range3.getFlutterError())) {
                    arrayList.add(range2);
                }
            }
            arrayListEmptyList = arrayList;
        }
        Intrinsics.checkNotNull(arrayListEmptyList, "");
        int size3 = arrayListEmptyList.size();
        for (int i8 = 0; i8 < size3; i8++) {
            AnnotatedString.Range range4 = (AnnotatedString.Range) arrayListEmptyList.get(i8);
            TtsAnnotation ttsAnnotation = (TtsAnnotation) range4.IsEnabledMessageCompanion;
            spannableString.setSpan(TtsAnnotationExtensions_androidKt.ColorUtils(ttsAnnotation), range4.ColorUtils, range4.FlutterError, 33);
        }
        int length2 = annotatedString.length();
        List<AnnotatedString.Range<? extends Object>> list3 = annotatedString.ColorUtilsCompanion;
        if (list3 == null) {
            i = 0;
            arrayListEmptyList2 = CollectionsKt.emptyList();
        } else {
            ArrayList arrayList2 = new ArrayList(list3.size());
            int size4 = list3.size();
            for (int i9 = 0; i9 < size4; i9++) {
                AnnotatedString.Range<? extends Object> range5 = list3.get(i9);
                AnnotatedString.Range<? extends Object> range6 = range5;
                if ((range6.ColorUtilsCompanion() instanceof UrlAnnotation) && AnnotatedStringKt.ColorUtilsCompanion(0, length2, range6.getColorUtils(), range6.getFlutterError())) {
                    arrayList2.add(range5);
                }
            }
            i = 0;
            arrayListEmptyList2 = arrayList2;
        }
        Intrinsics.checkNotNull(arrayListEmptyList2, "");
        int size5 = arrayListEmptyList2.size();
        while (i < size5) {
            AnnotatedString.Range range7 = (AnnotatedString.Range) arrayListEmptyList2.get(i);
            UrlAnnotation urlAnnotation = (UrlAnnotation) range7.IsEnabledMessageCompanion;
            int i10 = range7.ColorUtils;
            int i11 = range7.FlutterError;
            WeakHashMap<UrlAnnotation, URLSpan> weakHashMap = uRLSpanCache.IsEnabledMessage;
            URLSpan uRLSpan = weakHashMap.get(urlAnnotation);
            if (uRLSpan == null) {
                uRLSpan = new URLSpan(urlAnnotation.getIsEnabledMessage());
                weakHashMap.put(urlAnnotation, uRLSpan);
            }
            spannableString.setSpan(uRLSpan, i10, i11, 33);
            i++;
        }
        return spannableString;
    }
}
