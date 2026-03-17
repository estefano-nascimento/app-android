package androidx.compose.ui.text;

import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.Locale;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.unit.TextUnitType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aK\u0010\t\u001a\u00020\b\"\u0014\b\u0000\u0010\u0001*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000\"\u0004\b\u0001\u0010\u0002\"\u0004\b\u0002\u0010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\"&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00008\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\".\u0010\u0013\u001a\u001c\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00120\u0011\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e\"(\u0010\u000f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\b0\u0012\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000e\" \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e\" \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u000e\" \u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u000e\" \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u000e\" \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u000e\" \u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u000e\"&\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\b0\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\u001f\u0010\u0010\" \u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u000e\"&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\b0\u00008\u0001X\u0081\u0004¢\u0006\f\n\u0004\b%\u0010\u000e\u001a\u0004\b&\u0010\u0010\" \u0010)\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010\u000e\" \u0010(\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b#\u0010\u000e\" \u0010\"\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b)\u0010\u000e\" \u0010.\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010\u000e\" \u0010-\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u0010\u000e\" \u00102\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b1\u0010\u000e\" \u0010&\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\b0\u00008\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u0010\u000e\"$\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\b0\u0000*\u0002048AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0010\"$\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\b0\u0000*\u0002058AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0010\"$\u00108\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\b0\u0000*\u0002078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010\"$\u0010:\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\b0\u0000*\u0002098AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0010\"$\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u0000*\u00020;8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0010\"$\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\b0\u0000*\u00020=8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0010\"$\u0010@\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\b0\u0000*\u00020?8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b(\u0010\u0010\"$\u0010B\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\u0000*\u00020A8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u0010\"$\u0010D\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\b0\u0000*\u00020C8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0010\"$\u0010F\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\b0\u0000*\u00020E8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0010\"$\u0010H\u001a\u000e\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\b0\u0000*\u00020G8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\u0010\"$\u0010J\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\b0\u0000*\u00020I8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/saveable/Saver;", "T", "Original", "Saveable", "p0", "p1", "Landroidx/compose/runtime/saveable/SaverScope;", "p2", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Landroidx/compose/runtime/saveable/Saver;Landroidx/compose/runtime/saveable/SaverScope;)Ljava/lang/Object;", "ColorUtils", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/ui/text/AnnotatedString;", "Landroidx/compose/runtime/saveable/Saver;", "IsEnabledMessage", "()Landroidx/compose/runtime/saveable/Saver;", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/text/style/BaselineShift;", "Landroidx/compose/ui/graphics/Color;", "FlutterError", "Landroidx/compose/ui/text/font/FontWeight;", "ToggleMessageCompanion", "ToggleMessage", "Landroidx/compose/ui/text/intl/LocaleList;", "Messages_gKt", "Landroidx/compose/ui/text/intl/Locale;", "WakelockPlusApi", "Landroidx/compose/ui/geometry/Offset;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/ParagraphStyle;", "Landroidx/compose/ui/graphics/Shadow;", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/SpanStyle;", "WakelockPlusApiCompanioncodec2", "CoroutineDebuggingKt", "Landroidx/compose/ui/text/style/TextDecoration;", "WakelockPlusApiCodec", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/text/style/TextGeometricTransform;", "Landroidx/compose/ui/text/style/TextIndent;", "Landroidx/compose/ui/text/TextRange;", "_BOUNDARY", "ICustomTabsCallback", "Landroidx/compose/ui/unit/TextUnit;", "Landroidx/compose/ui/text/UrlAnnotation;", "_CREATION", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/text/VerbatimTtsAnnotation;", "Landroidx/compose/ui/geometry/Offset$Companion;", "Landroidx/compose/ui/graphics/Color$Companion;", "ICustomTabsService", "Landroidx/compose/ui/graphics/Shadow$Companion;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/text/TextRange$Companion;", "ICustomTabsCallback_Parcel", "Landroidx/compose/ui/text/font/FontWeight$Companion;", "ICustomTabsCallbackStub", "Landroidx/compose/ui/text/intl/Locale$Companion;", "ICustomTabsCallbackStubProxy", "Landroidx/compose/ui/text/intl/LocaleList$Companion;", "IEngagementSignalsCallback", "Landroidx/compose/ui/text/style/BaselineShift$Companion;", "ICustomTabsServiceStubProxy", "Landroidx/compose/ui/text/style/TextDecoration$Companion;", "IEngagementSignalsCallbackDefault", "Landroidx/compose/ui/text/style/TextGeometricTransform$Companion;", "ICustomTabsServiceStub", "Landroidx/compose/ui/text/style/TextIndent$Companion;", "ICustomTabsService_Parcel", "Landroidx/compose/ui/unit/TextUnit$Companion;", "IEngagementSignalsCallbackStub"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SaversKt {
    private static final Saver<AnnotatedString, Object> ColorUtils = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, AnnotatedString, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, AnnotatedString annotatedString) {
            Object[] objArr = new Object[4];
            objArr[0] = SaversKt.ColorUtils(annotatedString.getColorUtils());
            List<AnnotatedString.Range<SpanStyle>> listEmptyList = annotatedString.IsEnabledMessageCompanion;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            objArr[1] = SaversKt.ColorUtilsCompanion(listEmptyList, SaversKt.IsEnabledMessage, saverScope);
            List<AnnotatedString.Range<ParagraphStyle>> listEmptyList2 = annotatedString.FlutterError;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            objArr[2] = SaversKt.ColorUtilsCompanion(listEmptyList2, SaversKt.IsEnabledMessage, saverScope);
            objArr[3] = SaversKt.ColorUtilsCompanion(annotatedString.ColorUtils(), SaversKt.IsEnabledMessage, saverScope);
            return CollectionsKt.arrayListOf(objArr);
        }
    }, new Function1<Object, AnnotatedString>() { // from class: androidx.compose.ui.text.SaversKt$AnnotatedStringSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final AnnotatedString invoke(Object obj) {
            List list;
            List list2;
            Intrinsics.checkNotNull(obj, "");
            List list3 = (List) obj;
            Object obj2 = list3.get(1);
            Saver saver = SaversKt.IsEnabledMessage;
            Boolean bool = Boolean.FALSE;
            List list4 = null;
            List list5 = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : (List) saver.ColorUtils(obj2);
            Object obj3 = list3.get(2);
            List list6 = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : (List) SaversKt.IsEnabledMessage.ColorUtils(obj3);
            Object obj4 = list3.get(0);
            String str = obj4 != null ? (String) obj4 : null;
            Intrinsics.checkNotNull(str);
            if (list5 != null) {
                List list7 = list5;
                if (list7.isEmpty()) {
                    list7 = null;
                }
                list = list7;
            } else {
                list = null;
            }
            if (list6 != null) {
                List list8 = list6;
                if (list8.isEmpty()) {
                    list8 = null;
                }
                list2 = list8;
            } else {
                list2 = null;
            }
            Object obj5 = list3.get(3);
            Saver saver2 = SaversKt.IsEnabledMessage;
            if (!Intrinsics.areEqual(obj5, bool) && obj5 != null) {
                list4 = (List) saver2.ColorUtils(obj5);
            }
            return new AnnotatedString(str, list, list2, list4);
        }
    });
    private static final Saver<List<AnnotatedString.Range<? extends Object>>, Object> IsEnabledMessage = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, List<? extends AnnotatedString.Range<? extends Object>>, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, List<? extends AnnotatedString.Range<? extends Object>> list) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(SaversKt.ColorUtilsCompanion(list.get(i), SaversKt.ColorUtilsCompanion, saverScope));
            }
            return arrayList;
        }
    }, new Function1<Object, List<? extends AnnotatedString.Range<? extends Object>>>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeListSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final List<AnnotatedString.Range<? extends Object>> invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                ArrayList arrayList2 = arrayList;
                AnnotatedString.Range range = (Intrinsics.areEqual(obj2, Boolean.FALSE) || obj2 == null) ? null : (AnnotatedString.Range) SaversKt.ColorUtilsCompanion.ColorUtils(obj2);
                Intrinsics.checkNotNull(range);
                arrayList2.add(range);
            }
            return arrayList;
        }
    });
    private static final Saver<AnnotatedString.Range<? extends Object>, Object> ColorUtilsCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, AnnotatedString.Range<? extends Object>, Object>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, AnnotatedString.Range<? extends Object> range) {
            AnnotationType annotationType;
            Object objColorUtilsCompanion;
            Object objColorUtilsCompanion2 = range.ColorUtilsCompanion();
            if (objColorUtilsCompanion2 instanceof ParagraphStyle) {
                annotationType = AnnotationType.Paragraph;
            } else if (objColorUtilsCompanion2 instanceof SpanStyle) {
                annotationType = AnnotationType.Span;
            } else if (objColorUtilsCompanion2 instanceof VerbatimTtsAnnotation) {
                annotationType = AnnotationType.VerbatimTts;
            } else {
                annotationType = objColorUtilsCompanion2 instanceof UrlAnnotation ? AnnotationType.Url : AnnotationType.String;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[annotationType.ordinal()];
            if (i == 1) {
                Object objColorUtilsCompanion3 = range.ColorUtilsCompanion();
                Intrinsics.checkNotNull(objColorUtilsCompanion3, "");
                objColorUtilsCompanion = SaversKt.ColorUtilsCompanion((ParagraphStyle) objColorUtilsCompanion3, SaversKt.WakelockPlusApiCompanion(), saverScope);
            } else if (i == 2) {
                Object objColorUtilsCompanion4 = range.ColorUtilsCompanion();
                Intrinsics.checkNotNull(objColorUtilsCompanion4, "");
                objColorUtilsCompanion = SaversKt.ColorUtilsCompanion((SpanStyle) objColorUtilsCompanion4, SaversKt.CoroutineDebuggingKt(), saverScope);
            } else if (i == 3) {
                Object objColorUtilsCompanion5 = range.ColorUtilsCompanion();
                Intrinsics.checkNotNull(objColorUtilsCompanion5, "");
                objColorUtilsCompanion = SaversKt.ColorUtilsCompanion((VerbatimTtsAnnotation) objColorUtilsCompanion5, SaversKt.ICustomTabsCallbackDefault, saverScope);
            } else if (i == 4) {
                Object objColorUtilsCompanion6 = range.ColorUtilsCompanion();
                Intrinsics.checkNotNull(objColorUtilsCompanion6, "");
                objColorUtilsCompanion = SaversKt.ColorUtilsCompanion((UrlAnnotation) objColorUtilsCompanion6, SaversKt._CREATION, saverScope);
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                objColorUtilsCompanion = SaversKt.ColorUtils(range.ColorUtilsCompanion());
            }
            return CollectionsKt.arrayListOf(SaversKt.ColorUtils(annotationType), objColorUtilsCompanion, SaversKt.ColorUtils(Integer.valueOf(range.getColorUtils())), SaversKt.ColorUtils(Integer.valueOf(range.getFlutterError())), SaversKt.ColorUtils(range.getIsEnabledMessage()));
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnnotationType.values().length];
                try {
                    iArr[AnnotationType.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnnotationType.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnnotationType.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnnotationType.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnnotationType.String.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    }, new Function1<Object, AnnotatedString.Range<? extends Object>>() { // from class: androidx.compose.ui.text.SaversKt$AnnotationRangeSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final AnnotatedString.Range<? extends Object> invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            AnnotationType annotationType = obj2 != null ? (AnnotationType) obj2 : null;
            Intrinsics.checkNotNull(annotationType);
            Object obj3 = list.get(2);
            Integer num = obj3 != null ? (Integer) obj3 : null;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Object obj4 = list.get(3);
            Integer num2 = obj4 != null ? (Integer) obj4 : null;
            Intrinsics.checkNotNull(num2);
            int iIntValue2 = num2.intValue();
            Object obj5 = list.get(4);
            String str = obj5 != null ? (String) obj5 : null;
            Intrinsics.checkNotNull(str);
            int i = WhenMappings.$EnumSwitchMapping$0[annotationType.ordinal()];
            if (i == 1) {
                Object obj6 = list.get(1);
                Saver<ParagraphStyle, Object> saverWakelockPlusApiCompanion = SaversKt.WakelockPlusApiCompanion();
                if (!Intrinsics.areEqual(obj6, bool) && obj6 != null) {
                    paragraphStyleColorUtils = saverWakelockPlusApiCompanion.ColorUtils(obj6);
                }
                Intrinsics.checkNotNull(paragraphStyleColorUtils);
                return new AnnotatedString.Range<>(paragraphStyleColorUtils, iIntValue, iIntValue2, str);
            }
            if (i == 2) {
                Object obj7 = list.get(1);
                Saver<SpanStyle, Object> saverCoroutineDebuggingKt = SaversKt.CoroutineDebuggingKt();
                if (!Intrinsics.areEqual(obj7, bool) && obj7 != null) {
                    paragraphStyleColorUtils = saverCoroutineDebuggingKt.ColorUtils(obj7);
                }
                Intrinsics.checkNotNull(paragraphStyleColorUtils);
                return new AnnotatedString.Range<>(paragraphStyleColorUtils, iIntValue, iIntValue2, str);
            }
            if (i == 3) {
                Object obj8 = list.get(1);
                Saver saver = SaversKt.ICustomTabsCallbackDefault;
                if (!Intrinsics.areEqual(obj8, bool) && obj8 != null) {
                    paragraphStyleColorUtils = (VerbatimTtsAnnotation) saver.ColorUtils(obj8);
                }
                Intrinsics.checkNotNull(paragraphStyleColorUtils);
                return new AnnotatedString.Range<>(paragraphStyleColorUtils, iIntValue, iIntValue2, str);
            }
            if (i != 4) {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                Object obj9 = list.get(1);
                paragraphStyleColorUtils = obj9 != null ? (String) obj9 : null;
                Intrinsics.checkNotNull(paragraphStyleColorUtils);
                return new AnnotatedString.Range<>(paragraphStyleColorUtils, iIntValue, iIntValue2, str);
            }
            Object obj10 = list.get(1);
            Saver saver2 = SaversKt._CREATION;
            if (!Intrinsics.areEqual(obj10, bool) && obj10 != null) {
                paragraphStyleColorUtils = (UrlAnnotation) saver2.ColorUtils(obj10);
            }
            Intrinsics.checkNotNull(paragraphStyleColorUtils);
            return new AnnotatedString.Range<>(paragraphStyleColorUtils, iIntValue, iIntValue2, str);
        }

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AnnotationType.values().length];
                try {
                    iArr[AnnotationType.Paragraph.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AnnotationType.Span.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AnnotationType.VerbatimTts.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AnnotationType.Url.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AnnotationType.String.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    });
    private static final Saver<VerbatimTtsAnnotation, Object> ICustomTabsCallbackDefault = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, VerbatimTtsAnnotation, Object>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, VerbatimTtsAnnotation verbatimTtsAnnotation) {
            return SaversKt.ColorUtils(verbatimTtsAnnotation.getIsEnabledMessageCompanion());
        }
    }, new Function1<Object, VerbatimTtsAnnotation>() { // from class: androidx.compose.ui.text.SaversKt$VerbatimTtsAnnotationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final VerbatimTtsAnnotation invoke(Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.checkNotNull(str);
            return new VerbatimTtsAnnotation(str);
        }
    });
    private static final Saver<UrlAnnotation, Object> _CREATION = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, UrlAnnotation, Object>() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, UrlAnnotation urlAnnotation) {
            return SaversKt.ColorUtils(urlAnnotation.getIsEnabledMessage());
        }
    }, new Function1<Object, UrlAnnotation>() { // from class: androidx.compose.ui.text.SaversKt$UrlAnnotationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final UrlAnnotation invoke(Object obj) {
            String str = obj != null ? (String) obj : null;
            Intrinsics.checkNotNull(str);
            return new UrlAnnotation(str);
        }
    });
    private static final Saver<ParagraphStyle, Object> ToggleMessage = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, ParagraphStyle, Object>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, ParagraphStyle paragraphStyle) {
            Object objColorUtils = SaversKt.ColorUtils(TextAlign.IsEnabledMessageCompanion(paragraphStyle.getToggleMessageCompanion()));
            Object objColorUtils2 = SaversKt.ColorUtils(TextDirection.ColorUtils(paragraphStyle.getWakelockPlusApiCompanion()));
            TextUnit textUnitIsEnabledMessageCompanion = TextUnit.IsEnabledMessageCompanion(paragraphStyle.getColorUtilsCompanion());
            TextUnit.Companion companion = TextUnit.INSTANCE;
            Object objColorUtilsCompanion = SaversKt.ColorUtilsCompanion(textUnitIsEnabledMessageCompanion, SaversKt.ICustomTabsCallbackDefault(), saverScope);
            TextIndent messages_gKt = paragraphStyle.getMessages_gKt();
            TextIndent.Companion companion2 = TextIndent.INSTANCE;
            return CollectionsKt.arrayListOf(objColorUtils, objColorUtils2, objColorUtilsCompanion, SaversKt.ColorUtilsCompanion(messages_gKt, SaversKt.ICustomTabsCallback(), saverScope));
        }
    }, new Function1<Object, ParagraphStyle>() { // from class: androidx.compose.ui.text.SaversKt$ParagraphStyleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final ParagraphStyle invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            TextIndent textIndentColorUtils = null;
            TextAlign textAlign = obj2 != null ? (TextAlign) obj2 : null;
            Intrinsics.checkNotNull(textAlign);
            int i = textAlign.IsEnabledMessage;
            Object obj3 = list.get(1);
            TextDirection textDirection = obj3 != null ? (TextDirection) obj3 : null;
            Intrinsics.checkNotNull(textDirection);
            int i2 = textDirection.FlutterError;
            Object obj4 = list.get(2);
            TextUnit.Companion companion = TextUnit.INSTANCE;
            TextUnit textUnitColorUtils = (Intrinsics.areEqual(obj4, bool) || obj4 == null) ? null : SaversKt.ICustomTabsCallbackDefault().ColorUtils(obj4);
            Intrinsics.checkNotNull(textUnitColorUtils);
            long j = textUnitColorUtils.FlutterError;
            Object obj5 = list.get(3);
            TextIndent.Companion companion2 = TextIndent.INSTANCE;
            Saver<TextIndent, Object> saverICustomTabsCallback = SaversKt.ICustomTabsCallback();
            if (!Intrinsics.areEqual(obj5, bool) && obj5 != null) {
                textIndentColorUtils = saverICustomTabsCallback.ColorUtils(obj5);
            }
            return new ParagraphStyle(i, i2, j, textIndentColorUtils, null, null, 0, 0, null, 496, null);
        }
    });
    private static final Saver<SpanStyle, Object> WakelockPlusApiCompanioncodec2 = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, SpanStyle, Object>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, SpanStyle spanStyle) {
            Color colorColorUtilsCompanion = Color.ColorUtilsCompanion(spanStyle.WakelockPlusApiCodec.getIsEnabledMessageCompanion());
            Color.Companion companion = Color.INSTANCE;
            Object objColorUtilsCompanion = SaversKt.ColorUtilsCompanion(colorColorUtilsCompanion, SaversKt.ToggleMessage(), saverScope);
            TextUnit textUnitIsEnabledMessageCompanion = TextUnit.IsEnabledMessageCompanion(spanStyle.getWakelockPlusApi());
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            Object objColorUtilsCompanion2 = SaversKt.ColorUtilsCompanion(textUnitIsEnabledMessageCompanion, SaversKt.ICustomTabsCallbackDefault(), saverScope);
            FontWeight toggleMessageCompanion = spanStyle.getToggleMessageCompanion();
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            Object objColorUtilsCompanion3 = SaversKt.ColorUtilsCompanion(toggleMessageCompanion, SaversKt.WakelockPlusApiCompanionExternalSyntheticLambda0(), saverScope);
            Object objColorUtils = SaversKt.ColorUtils(spanStyle.getWakelockPlusApiCompanion());
            Object objColorUtils2 = SaversKt.ColorUtils(spanStyle.getToggleMessage());
            Object objColorUtils3 = SaversKt.ColorUtils(-1);
            Object objColorUtils4 = SaversKt.ColorUtils(spanStyle.getFlutterError());
            TextUnit textUnitIsEnabledMessageCompanion2 = TextUnit.IsEnabledMessageCompanion(spanStyle.getMessages_gKt());
            TextUnit.Companion companion4 = TextUnit.INSTANCE;
            Object objColorUtilsCompanion4 = SaversKt.ColorUtilsCompanion(textUnitIsEnabledMessageCompanion2, SaversKt.ICustomTabsCallbackDefault(), saverScope);
            BaselineShift colorUtils = spanStyle.getColorUtils();
            BaselineShift.Companion companion5 = BaselineShift.INSTANCE;
            Object objColorUtilsCompanion5 = SaversKt.ColorUtilsCompanion(colorUtils, SaversKt.ArtificialStackFrames(), saverScope);
            TextGeometricTransform _boundary = spanStyle.get_BOUNDARY();
            TextGeometricTransform.Companion companion6 = TextGeometricTransform.INSTANCE;
            Object objColorUtilsCompanion6 = SaversKt.ColorUtilsCompanion(_boundary, SaversKt._CREATION(), saverScope);
            LocaleList wakelockPlusApiCompanionExternalSyntheticLambda0 = spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            LocaleList.Companion companion7 = LocaleList.INSTANCE;
            Object objColorUtilsCompanion7 = SaversKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SaversKt.WakelockPlusApiCodec(), saverScope);
            Color colorColorUtilsCompanion2 = Color.ColorUtilsCompanion(spanStyle.getIsEnabledMessageCompanion());
            Color.Companion companion8 = Color.INSTANCE;
            Object objColorUtilsCompanion8 = SaversKt.ColorUtilsCompanion(colorColorUtilsCompanion2, SaversKt.ToggleMessage(), saverScope);
            TextDecoration wakelockPlusApiCompanionExternalSyntheticLambda1 = spanStyle.getWakelockPlusApiCompanionExternalSyntheticLambda1();
            TextDecoration.Companion companion9 = TextDecoration.INSTANCE;
            Object objColorUtilsCompanion9 = SaversKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda1, SaversKt.WakelockPlusApiCompanionExternalSyntheticLambda1(), saverScope);
            Shadow wakelockPlusApiCompanioncodec2 = spanStyle.getWakelockPlusApiCompanioncodec2();
            Shadow.Companion companion10 = Shadow.INSTANCE;
            return CollectionsKt.arrayListOf(objColorUtilsCompanion, objColorUtilsCompanion2, objColorUtilsCompanion3, objColorUtils, objColorUtils2, objColorUtils3, objColorUtils4, objColorUtilsCompanion4, objColorUtilsCompanion5, objColorUtilsCompanion6, objColorUtilsCompanion7, objColorUtilsCompanion8, objColorUtilsCompanion9, SaversKt.ColorUtilsCompanion(wakelockPlusApiCompanioncodec2, SaversKt.ToggleMessageCompanion(), saverScope));
        }
    }, new Function1<Object, SpanStyle>() { // from class: androidx.compose.ui.text.SaversKt$SpanStyleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final SpanStyle invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            Color.Companion companion = Color.INSTANCE;
            Shadow shadowColorUtils = null;
            Color colorColorUtils = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : SaversKt.ToggleMessage().ColorUtils(obj2);
            Intrinsics.checkNotNull(colorColorUtils);
            long j = colorColorUtils.Messages_gKt;
            Object obj3 = list.get(1);
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            TextUnit textUnitColorUtils = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : SaversKt.ICustomTabsCallbackDefault().ColorUtils(obj3);
            Intrinsics.checkNotNull(textUnitColorUtils);
            long j2 = textUnitColorUtils.FlutterError;
            Object obj4 = list.get(2);
            FontWeight.Companion companion3 = FontWeight.INSTANCE;
            FontWeight fontWeightColorUtils = (Intrinsics.areEqual(obj4, bool) || obj4 == null) ? null : SaversKt.WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils(obj4);
            Object obj5 = list.get(3);
            FontStyle fontStyle = obj5 != null ? (FontStyle) obj5 : null;
            Object obj6 = list.get(4);
            FontSynthesis fontSynthesis = obj6 != null ? (FontSynthesis) obj6 : null;
            Object obj7 = list.get(6);
            String str = obj7 != null ? (String) obj7 : null;
            Object obj8 = list.get(7);
            TextUnit.Companion companion4 = TextUnit.INSTANCE;
            TextUnit textUnitColorUtils2 = (Intrinsics.areEqual(obj8, bool) || obj8 == null) ? null : SaversKt.ICustomTabsCallbackDefault().ColorUtils(obj8);
            Intrinsics.checkNotNull(textUnitColorUtils2);
            long j3 = textUnitColorUtils2.FlutterError;
            Object obj9 = list.get(8);
            BaselineShift.Companion companion5 = BaselineShift.INSTANCE;
            BaselineShift baselineShiftColorUtils = (Intrinsics.areEqual(obj9, bool) || obj9 == null) ? null : SaversKt.ArtificialStackFrames().ColorUtils(obj9);
            Object obj10 = list.get(9);
            TextGeometricTransform.Companion companion6 = TextGeometricTransform.INSTANCE;
            TextGeometricTransform textGeometricTransformColorUtils = (Intrinsics.areEqual(obj10, bool) || obj10 == null) ? null : SaversKt._CREATION().ColorUtils(obj10);
            Object obj11 = list.get(10);
            LocaleList.Companion companion7 = LocaleList.INSTANCE;
            LocaleList localeListColorUtils = (Intrinsics.areEqual(obj11, bool) || obj11 == null) ? null : SaversKt.WakelockPlusApiCodec().ColorUtils(obj11);
            Object obj12 = list.get(11);
            Color.Companion companion8 = Color.INSTANCE;
            Color colorColorUtils2 = (Intrinsics.areEqual(obj12, bool) || obj12 == null) ? null : SaversKt.ToggleMessage().ColorUtils(obj12);
            Intrinsics.checkNotNull(colorColorUtils2);
            String str2 = str;
            long j4 = colorColorUtils2.Messages_gKt;
            Object obj13 = list.get(12);
            TextDecoration.Companion companion9 = TextDecoration.INSTANCE;
            TextDecoration textDecorationColorUtils = (Intrinsics.areEqual(obj13, bool) || obj13 == null) ? null : SaversKt.WakelockPlusApiCompanionExternalSyntheticLambda1().ColorUtils(obj13);
            Object obj14 = list.get(13);
            Shadow.Companion companion10 = Shadow.INSTANCE;
            Saver<Shadow, Object> saverToggleMessageCompanion = SaversKt.ToggleMessageCompanion();
            if (!Intrinsics.areEqual(obj14, bool) && obj14 != null) {
                shadowColorUtils = saverToggleMessageCompanion.ColorUtils(obj14);
            }
            return new SpanStyle(j, j2, fontWeightColorUtils, fontStyle, fontSynthesis, null, str2, j3, baselineShiftColorUtils, textGeometricTransformColorUtils, localeListColorUtils, j4, textDecorationColorUtils, shadowColorUtils, null, null, 49184, null);
        }
    });
    private static final Saver<TextDecoration, Object> WakelockPlusApiCodec = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextDecoration, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextDecoration textDecoration) {
            return Integer.valueOf(textDecoration.getIsEnabledMessageCompanion());
        }
    }, new Function1<Object, TextDecoration>() { // from class: androidx.compose.ui.text.SaversKt$TextDecorationSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final TextDecoration invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            return new TextDecoration(((Integer) obj).intValue());
        }
    });
    private static final Saver<TextGeometricTransform, Object> WakelockPlusApiCompanionExternalSyntheticLambda0 = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextGeometricTransform, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextGeometricTransform textGeometricTransform) {
            return CollectionsKt.arrayListOf(Float.valueOf(textGeometricTransform.getFlutterError()), Float.valueOf(textGeometricTransform.getColorUtilsCompanion()));
        }
    }, new Function1<Object, TextGeometricTransform>() { // from class: androidx.compose.ui.text.SaversKt$TextGeometricTransformSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final TextGeometricTransform invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            return new TextGeometricTransform(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
    });
    private static final Saver<TextIndent, Object> WakelockPlusApiCompanionExternalSyntheticLambda1 = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextIndent, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, TextIndent textIndent) {
            TextUnit textUnitIsEnabledMessageCompanion = TextUnit.IsEnabledMessageCompanion(textIndent.getIsEnabledMessage());
            TextUnit.Companion companion = TextUnit.INSTANCE;
            Object objColorUtilsCompanion = SaversKt.ColorUtilsCompanion(textUnitIsEnabledMessageCompanion, SaversKt.ICustomTabsCallbackDefault(), saverScope);
            TextUnit textUnitIsEnabledMessageCompanion2 = TextUnit.IsEnabledMessageCompanion(textIndent.getIsEnabledMessageCompanion());
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            return CollectionsKt.arrayListOf(objColorUtilsCompanion, SaversKt.ColorUtilsCompanion(textUnitIsEnabledMessageCompanion2, SaversKt.ICustomTabsCallbackDefault(), saverScope));
        }
    }, new Function1<Object, TextIndent>() { // from class: androidx.compose.ui.text.SaversKt$TextIndentSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final TextIndent invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            TextUnit.Companion companion = TextUnit.INSTANCE;
            TextUnit textUnitColorUtils = null;
            TextUnit textUnitColorUtils2 = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : SaversKt.ICustomTabsCallbackDefault().ColorUtils(obj2);
            Intrinsics.checkNotNull(textUnitColorUtils2);
            long j = textUnitColorUtils2.FlutterError;
            Object obj3 = list.get(1);
            TextUnit.Companion companion2 = TextUnit.INSTANCE;
            Saver<TextUnit, Object> saverICustomTabsCallbackDefault = SaversKt.ICustomTabsCallbackDefault();
            if (!Intrinsics.areEqual(obj3, bool) && obj3 != null) {
                textUnitColorUtils = saverICustomTabsCallbackDefault.ColorUtils(obj3);
            }
            Intrinsics.checkNotNull(textUnitColorUtils);
            return new TextIndent(j, textUnitColorUtils.FlutterError, null);
        }
    });
    private static final Saver<FontWeight, Object> ToggleMessageCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, FontWeight, Object>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, FontWeight fontWeight) {
            return Integer.valueOf(fontWeight.getFlutterError());
        }
    }, new Function1<Object, FontWeight>() { // from class: androidx.compose.ui.text.SaversKt$FontWeightSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final FontWeight invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            return new FontWeight(((Integer) obj).intValue());
        }
    });
    private static final Saver<BaselineShift, Object> IsEnabledMessageCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, BaselineShift, Object>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SaverScope saverScope, BaselineShift baselineShift) {
            return FlutterError(saverScope, baselineShift.IsEnabledMessageCompanion);
        }

        public final Object FlutterError(SaverScope saverScope, float f) {
            return Float.valueOf(f);
        }
    }, new Function1<Object, BaselineShift>() { // from class: androidx.compose.ui.text.SaversKt$BaselineShiftSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final BaselineShift invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            return BaselineShift.IsEnabledMessageCompanion(BaselineShift.FlutterError(((Float) obj).floatValue()));
        }
    });
    private static final Saver<TextRange, Object> _BOUNDARY = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextRange, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SaverScope saverScope, TextRange textRange) {
            return FlutterError(saverScope, textRange.Messages_gKt);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object FlutterError(SaverScope saverScope, long j) {
            return CollectionsKt.arrayListOf(SaversKt.ColorUtils(Integer.valueOf(TextRange.Messages_gKt(j))), SaversKt.ColorUtils(Integer.valueOf(TextRange.IsEnabledMessage(j))));
        }
    }, new Function1<Object, TextRange>() { // from class: androidx.compose.ui.text.SaversKt$TextRangeSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final TextRange invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Integer num = obj2 != null ? (Integer) obj2 : null;
            Intrinsics.checkNotNull(num);
            int iIntValue = num.intValue();
            Object obj3 = list.get(1);
            Integer num2 = obj3 != null ? (Integer) obj3 : null;
            Intrinsics.checkNotNull(num2);
            return TextRange.ColorUtilsCompanion(TextRangeKt.FlutterError(iIntValue, num2.intValue()));
        }
    });
    private static final Saver<Shadow, Object> ArtificialStackFrames = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, Shadow, Object>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, Shadow shadow) {
            Color colorColorUtilsCompanion = Color.ColorUtilsCompanion(shadow.getColorUtilsCompanion());
            Color.Companion companion = Color.INSTANCE;
            Object objColorUtilsCompanion = SaversKt.ColorUtilsCompanion(colorColorUtilsCompanion, SaversKt.ToggleMessage(), saverScope);
            Offset offsetColorUtilsCompanion = Offset.ColorUtilsCompanion(shadow.getIsEnabledMessage());
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            return CollectionsKt.arrayListOf(objColorUtilsCompanion, SaversKt.ColorUtilsCompanion(offsetColorUtilsCompanion, SaversKt.WakelockPlusApi(), saverScope), SaversKt.ColorUtils(Float.valueOf(shadow.getIsEnabledMessageCompanion())));
        }
    }, new Function1<Object, Shadow>() { // from class: androidx.compose.ui.text.SaversKt$ShadowSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Shadow invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Boolean bool = Boolean.FALSE;
            Object obj2 = list.get(0);
            Color.Companion companion = Color.INSTANCE;
            Color colorColorUtils = (Intrinsics.areEqual(obj2, bool) || obj2 == null) ? null : SaversKt.ToggleMessage().ColorUtils(obj2);
            Intrinsics.checkNotNull(colorColorUtils);
            long j = colorColorUtils.Messages_gKt;
            Object obj3 = list.get(1);
            Offset.Companion companion2 = Offset.ColorUtilsCompanion;
            Offset offsetColorUtils = (Intrinsics.areEqual(obj3, bool) || obj3 == null) ? null : SaversKt.WakelockPlusApi().ColorUtils(obj3);
            Intrinsics.checkNotNull(offsetColorUtils);
            long j2 = offsetColorUtils.ColorUtils;
            Object obj4 = list.get(2);
            Float f = obj4 != null ? (Float) obj4 : null;
            Intrinsics.checkNotNull(f);
            return new Shadow(j, j2, f.floatValue(), null);
        }
    });
    private static final Saver<Color, Object> FlutterError = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, Color, Object>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SaverScope saverScope, Color color) {
            return IsEnabledMessageCompanion(saverScope, color.Messages_gKt);
        }

        public final Object IsEnabledMessageCompanion(SaverScope saverScope, long j) {
            return ULong.m2044boximpl(j);
        }
    }, new Function1<Object, Color>() { // from class: androidx.compose.ui.text.SaversKt$ColorSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Color invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            return Color.ColorUtilsCompanion(Color.ToggleMessageCompanion(((ULong) obj).getData()));
        }
    });
    private static final Saver<TextUnit, Object> ICustomTabsCallback = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, TextUnit, Object>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SaverScope saverScope, TextUnit textUnit) {
            return IsEnabledMessageCompanion(saverScope, textUnit.FlutterError);
        }

        public final Object IsEnabledMessageCompanion(SaverScope saverScope, long j) {
            return CollectionsKt.arrayListOf(SaversKt.ColorUtils(Float.valueOf(TextUnit.IsEnabledMessage(j))), SaversKt.ColorUtils(TextUnitType.IsEnabledMessage(TextUnit.ColorUtilsCompanion(j))));
        }
    }, new Function1<Object, TextUnit>() { // from class: androidx.compose.ui.text.SaversKt$TextUnitSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final TextUnit invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f = obj2 != null ? (Float) obj2 : null;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Object obj3 = list.get(1);
            TextUnitType textUnitType = obj3 != null ? (TextUnitType) obj3 : null;
            Intrinsics.checkNotNull(textUnitType);
            return TextUnit.IsEnabledMessageCompanion(TextUnitKt.IsEnabledMessage(fFloatValue, textUnitType.FlutterError));
        }
    });
    private static final Saver<Offset, Object> WakelockPlusApiCompanion = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, Offset, Object>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SaverScope saverScope, Offset offset) {
            return ColorUtils(saverScope, offset.ColorUtils);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object ColorUtils(SaverScope saverScope, long j) {
            Offset.Companion companion = Offset.ColorUtilsCompanion;
            return Offset.FlutterError(j, Offset.Companion.ColorUtilsCompanion()) ? Boolean.FALSE : CollectionsKt.arrayListOf(SaversKt.ColorUtils(Float.valueOf(Offset.ToggleMessage(j))), SaversKt.ColorUtils(Float.valueOf(Offset.Messages_gKt(j))));
        }
    }, new Function1<Object, Offset>() { // from class: androidx.compose.ui.text.SaversKt$OffsetSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Offset invoke(Object obj) {
            if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                return Offset.ColorUtilsCompanion(Offset.Companion.ColorUtilsCompanion());
            }
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            Object obj2 = list.get(0);
            Float f = obj2 != null ? (Float) obj2 : null;
            Intrinsics.checkNotNull(f);
            float fFloatValue = f.floatValue();
            Object obj3 = list.get(1);
            Float f2 = obj3 != null ? (Float) obj3 : null;
            Intrinsics.checkNotNull(f2);
            return Offset.ColorUtilsCompanion(OffsetKt.ColorUtils(fFloatValue, f2.floatValue()));
        }
    });
    private static final Saver<LocaleList, Object> Messages_gKt = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, LocaleList, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, LocaleList localeList) {
            List<Locale> listColorUtils = localeList.ColorUtils();
            ArrayList arrayList = new ArrayList(listColorUtils.size());
            int size = listColorUtils.size();
            for (int i = 0; i < size; i++) {
                Locale locale = listColorUtils.get(i);
                Locale.Companion companion = Locale.INSTANCE;
                arrayList.add(SaversKt.ColorUtilsCompanion(locale, SaversKt.WakelockPlusApiCompanioncodec2(), saverScope));
            }
            return arrayList;
        }
    }, new Function1<Object, LocaleList>() { // from class: androidx.compose.ui.text.SaversKt$LocaleListSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final LocaleList invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                ArrayList arrayList2 = arrayList;
                Locale.Companion companion = Locale.INSTANCE;
                Locale localeColorUtils = (Intrinsics.areEqual(obj2, Boolean.FALSE) || obj2 == null) ? null : SaversKt.WakelockPlusApiCompanioncodec2().ColorUtils(obj2);
                Intrinsics.checkNotNull(localeColorUtils);
                arrayList2.add(localeColorUtils);
            }
            return new LocaleList(arrayList);
        }
    });
    private static final Saver<Locale, Object> WakelockPlusApi = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, Locale, Object>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Object invoke(SaverScope saverScope, Locale locale) {
            return locale.IsEnabledMessageCompanion.FlutterError();
        }
    }, new Function1<Object, Locale>() { // from class: androidx.compose.ui.text.SaversKt$LocaleSaver$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Locale invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "");
            return new Locale((String) obj);
        }
    });

    public static final <T> T ColorUtils(T t) {
        return t;
    }

    public static final <T extends Saver<Original, Saveable>, Original, Saveable> Object ColorUtilsCompanion(Original original, T t, SaverScope saverScope) {
        Object objColorUtils;
        return (original == null || (objColorUtils = t.ColorUtils(saverScope, original)) == null) ? Boolean.FALSE : objColorUtils;
    }

    public static final Saver<SpanStyle, Object> CoroutineDebuggingKt() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static final Saver<TextUnit, Object> ICustomTabsCallbackDefault() {
        return ICustomTabsCallback;
    }

    public static final Saver<TextIndent, Object> ICustomTabsCallback() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static final Saver<TextGeometricTransform, Object> _CREATION() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static final Saver<TextDecoration, Object> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return WakelockPlusApiCodec;
    }

    public static final Saver<BaselineShift, Object> ArtificialStackFrames() {
        return IsEnabledMessageCompanion;
    }

    public static final Saver<LocaleList, Object> WakelockPlusApiCodec() {
        return Messages_gKt;
    }

    public static final Saver<Locale, Object> WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApi;
    }

    public static final Saver<FontWeight, Object> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return ToggleMessageCompanion;
    }

    public static final Saver<TextRange, Object> Messages_gKt() {
        return _BOUNDARY;
    }

    public static final Saver<Shadow, Object> ToggleMessageCompanion() {
        return ArtificialStackFrames;
    }

    public static final Saver<Color, Object> ToggleMessage() {
        return FlutterError;
    }

    public static final Saver<Offset, Object> WakelockPlusApi() {
        return WakelockPlusApiCompanion;
    }

    public static final Saver<ParagraphStyle, Object> WakelockPlusApiCompanion() {
        return ToggleMessage;
    }

    public static final Saver<AnnotatedString, Object> IsEnabledMessage() {
        return ColorUtils;
    }
}
