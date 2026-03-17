package androidx.compose.ui.text;

import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.style.TextDirection;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u00148WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0015R \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00068\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u0019\u001a\u00020\u001b8WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u001b\u0010\u001c\u001a\u00020\u001b8WX\u0097\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR&\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001f\u0010\u001a"}, d2 = {"Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "Landroidx/compose/ui/text/AnnotatedString;", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/Placeholder;", "p2", "Landroidx/compose/ui/unit/Density;", "p3", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p4", "<init>", "(Landroidx/compose/ui/text/AnnotatedString;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "ColorUtils", "Landroidx/compose/ui/text/AnnotatedString;", "FlutterError", "()Landroidx/compose/ui/text/AnnotatedString;", "", "()Z", "Landroidx/compose/ui/text/ParagraphIntrinsicInfo;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtilsCompanion", "()Ljava/util/List;", "", "IsEnabledMessageCompanion", "Lkotlin/Lazy;", "()F", "ToggleMessageCompanion", "Messages_gKt"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiParagraphIntrinsics implements ParagraphIntrinsics {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AnnotatedString FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<Placeholder>> Messages_gKt;
    private final List<ParagraphIntrinsicInfo> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$minIntrinsicWidth$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo;
            ParagraphIntrinsics isEnabledMessageCompanion;
            List<ParagraphIntrinsicInfo> listColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
            if (listColorUtilsCompanion.isEmpty()) {
                paragraphIntrinsicInfo = null;
            } else {
                ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = listColorUtilsCompanion.get(0);
                float fIsEnabledMessage = paragraphIntrinsicInfo2.getIsEnabledMessageCompanion().IsEnabledMessage();
                int lastIndex = CollectionsKt.getLastIndex(listColorUtilsCompanion);
                if (lastIndex > 0) {
                    int i = 1;
                    while (true) {
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = listColorUtilsCompanion.get(i);
                        float fIsEnabledMessage2 = paragraphIntrinsicInfo3.getIsEnabledMessageCompanion().IsEnabledMessage();
                        if (Float.compare(fIsEnabledMessage, fIsEnabledMessage2) < 0) {
                            paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                            fIsEnabledMessage = fIsEnabledMessage2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
            return Float.valueOf((paragraphIntrinsicInfo4 == null || (isEnabledMessageCompanion = paragraphIntrinsicInfo4.getIsEnabledMessageCompanion()) == null) ? 0.0f : isEnabledMessageCompanion.IsEnabledMessage());
        }

        {
            super(0);
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Float>() { // from class: androidx.compose.ui.text.MultiParagraphIntrinsics$maxIntrinsicWidth$2
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Float invoke() {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo;
            ParagraphIntrinsics isEnabledMessageCompanion;
            List<ParagraphIntrinsicInfo> listColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion();
            if (listColorUtilsCompanion.isEmpty()) {
                paragraphIntrinsicInfo = null;
            } else {
                ParagraphIntrinsicInfo paragraphIntrinsicInfo2 = listColorUtilsCompanion.get(0);
                float fIsEnabledMessageCompanion = paragraphIntrinsicInfo2.getIsEnabledMessageCompanion().IsEnabledMessageCompanion();
                int lastIndex = CollectionsKt.getLastIndex(listColorUtilsCompanion);
                if (lastIndex > 0) {
                    int i = 1;
                    while (true) {
                        ParagraphIntrinsicInfo paragraphIntrinsicInfo3 = listColorUtilsCompanion.get(i);
                        float fIsEnabledMessageCompanion2 = paragraphIntrinsicInfo3.getIsEnabledMessageCompanion().IsEnabledMessageCompanion();
                        if (Float.compare(fIsEnabledMessageCompanion, fIsEnabledMessageCompanion2) < 0) {
                            paragraphIntrinsicInfo2 = paragraphIntrinsicInfo3;
                            fIsEnabledMessageCompanion = fIsEnabledMessageCompanion2;
                        }
                        if (i == lastIndex) {
                            break;
                        }
                        i++;
                    }
                }
                paragraphIntrinsicInfo = paragraphIntrinsicInfo2;
            }
            ParagraphIntrinsicInfo paragraphIntrinsicInfo4 = paragraphIntrinsicInfo;
            return Float.valueOf((paragraphIntrinsicInfo4 == null || (isEnabledMessageCompanion = paragraphIntrinsicInfo4.getIsEnabledMessageCompanion()) == null) ? 0.0f : isEnabledMessageCompanion.IsEnabledMessageCompanion());
        }

        {
            super(0);
        }
    });

    public MultiParagraphIntrinsics(AnnotatedString annotatedString, TextStyle textStyle, List<AnnotatedString.Range<Placeholder>> list, Density density, FontFamily.Resolver resolver) {
        this.FlutterError = annotatedString;
        this.Messages_gKt = list;
        ParagraphStyle paragraphStyle = textStyle.ColorUtilsCompanion;
        List<AnnotatedString.Range<ParagraphStyle>> listColorUtils = AnnotatedStringKt.ColorUtils(annotatedString, paragraphStyle);
        ArrayList arrayList = new ArrayList(listColorUtils.size());
        int size = listColorUtils.size();
        for (int i = 0; i < size; i++) {
            ArrayList arrayList2 = arrayList;
            AnnotatedString.Range<ParagraphStyle> range = listColorUtils.get(i);
            AnnotatedString annotatedStringFlutterError = AnnotatedStringKt.FlutterError(annotatedString, range.getColorUtils(), range.getFlutterError());
            ParagraphStyle paragraphStyleColorUtilsCompanion = range.ColorUtilsCompanion();
            int wakelockPlusApiCompanion = paragraphStyleColorUtilsCompanion.getWakelockPlusApiCompanion();
            TextDirection.Companion companion = TextDirection.INSTANCE;
            paragraphStyleColorUtilsCompanion = TextDirection.IsEnabledMessageCompanion(wakelockPlusApiCompanion, TextDirection.Companion.ToggleMessageCompanion()) ? ParagraphStyle.ColorUtils(paragraphStyleColorUtilsCompanion, paragraphStyle.getWakelockPlusApiCompanion()) : paragraphStyleColorUtilsCompanion;
            String colorUtils = annotatedStringFlutterError.getColorUtils();
            TextStyle textStyle2 = new TextStyle(textStyle.ColorUtils, textStyle.ColorUtilsCompanion.IsEnabledMessageCompanion(paragraphStyleColorUtilsCompanion));
            List<AnnotatedString.Range<SpanStyle>> listEmptyList = annotatedStringFlutterError.IsEnabledMessageCompanion;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            arrayList2.add(new ParagraphIntrinsicInfo(ParagraphIntrinsicsKt.IsEnabledMessage(colorUtils, textStyle2, listEmptyList, MultiParagraphIntrinsicsKt.IsEnabledMessageCompanion(ToggleMessageCompanion(), range.getColorUtils(), range.getFlutterError()), density, resolver), range.getColorUtils(), range.getFlutterError()));
        }
        this.IsEnabledMessage = arrayList;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float IsEnabledMessage() {
        return ((Number) this.IsEnabledMessageCompanion.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float IsEnabledMessageCompanion() {
        return ((Number) this.ColorUtilsCompanion.getValue()).floatValue();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean ColorUtils() {
        List<ParagraphIntrinsicInfo> list = this.IsEnabledMessage;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).getIsEnabledMessageCompanion().ColorUtils()) {
                return true;
            }
        }
        return false;
    }

    public final List<AnnotatedString.Range<Placeholder>> ToggleMessageCompanion() {
        return this.Messages_gKt;
    }

    public final List<ParagraphIntrinsicInfo> ColorUtilsCompanion() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final AnnotatedString getFlutterError() {
        return this.FlutterError;
    }
}
