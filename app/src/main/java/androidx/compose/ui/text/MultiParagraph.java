package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.platform.AndroidMultiParagraphDraw_androidKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0013¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u0015J\u0015\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001c\u0010\u0015J\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0018J\u0015\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u0015J\u0018\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u001fø\u0001\u0000¢\u0006\u0004\b\u0010\u0010 J\u0015\u0010!\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b!\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0010\u0010#J\u0018\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0019\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0019\u0010(J\u0017\u0010)\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010(J\u0017\u0010*\u001a\u00020'2\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010(R\u0017\u0010\u0012\u001a\u00020\b8\u0007¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b\u0012\u0010,R\u001a\u0010\u0019\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b\u0019\u0010.R\u001a\u0010)\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010/\u001a\u0004\b\r\u00100R\u001a\u0010\u0010\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b\u0010\u00102R\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u00101R \u0010\u001b\u001a\b\u0012\u0004\u0012\u000204038\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0012\u00105\u001a\u0004\b)\u00106R\"\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\b\u001c\u00106R\u001a\u0010\u0017\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010-\u001a\u0004\b\u001b\u0010.\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/MultiParagraph;", "", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "p0", "Landroidx/compose/ui/unit/Constraints;", "p1", "", "p2", "", "p3", "<init>", "(Landroidx/compose/ui/text/MultiParagraphIntrinsics;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/text/style/ResolvedTextDirection;", "ColorUtilsCompanion", "(I)Landroidx/compose/ui/text/style/ResolvedTextDirection;", "Landroidx/compose/ui/geometry/Rect;", "FlutterError", "(I)Landroidx/compose/ui/geometry/Rect;", "IsEnabledMessageCompanion", "", "ToggleMessageCompanion", "(I)F", "(IZ)I", "WakelockPlusApiCompanion", "(I)I", "ColorUtils", "(F)I", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/geometry/Offset;", "(J)I", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/graphics/Path;", "(II)Landroidx/compose/ui/graphics/Path;", "Landroidx/compose/ui/text/TextRange;", "WakelockPlusApiCodec", "(I)J", "", "(I)V", "IsEnabledMessage", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Z", "()Z", CoreConstants.Wrapper.Type.FLUTTER, "()F", "Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "()Landroidx/compose/ui/text/MultiParagraphIntrinsics;", "I", "()I", "", "Landroidx/compose/ui/text/ParagraphInfo;", "Ljava/util/List;", "()Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MultiParagraph {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final int FlutterError;

    /* JADX INFO: renamed from: FlutterError */
    private final float ColorUtils;
    public final MultiParagraphIntrinsics IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final List<ParagraphInfo> WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion */
    private final float WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<Rect> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final int ColorUtilsCompanion;

    private MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, boolean z) {
        boolean z2;
        ParagraphInfo paragraphInfo;
        Rect rectColorUtils;
        int iMessages_gKt;
        this.IsEnabledMessage = multiParagraphIntrinsics;
        this.ColorUtilsCompanion = i;
        if (Constraints.WakelockPlusApi(j) != 0 || Constraints.ToggleMessage(j) != 0) {
            throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString());
        }
        ArrayList arrayList = new ArrayList();
        List<ParagraphIntrinsicInfo> listColorUtilsCompanion = multiParagraphIntrinsics.ColorUtilsCompanion();
        int size = listColorUtilsCompanion.size();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        float f = 0.0f;
        while (i3 < size) {
            ParagraphIntrinsicInfo paragraphIntrinsicInfo = listColorUtilsCompanion.get(i3);
            ParagraphIntrinsics isEnabledMessageCompanion = paragraphIntrinsicInfo.getIsEnabledMessageCompanion();
            int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
            if (Constraints.FlutterError(j)) {
                iMessages_gKt = RangesKt.coerceAtLeast(Constraints.Messages_gKt(j) - ParagraphKt.FlutterError(f), i2);
            } else {
                iMessages_gKt = Constraints.Messages_gKt(j);
            }
            Paragraph paragraphColorUtilsCompanion = ParagraphKt.ColorUtilsCompanion(isEnabledMessageCompanion, ConstraintsKt.IsEnabledMessage(iWakelockPlusApiCompanion, iMessages_gKt, 5), this.ColorUtilsCompanion - i4, z);
            float fFlutterError = f + paragraphColorUtilsCompanion.FlutterError();
            int iColorUtils = i4 + paragraphColorUtilsCompanion.ColorUtils();
            arrayList.add(new ParagraphInfo(paragraphColorUtilsCompanion, paragraphIntrinsicInfo.getColorUtilsCompanion(), paragraphIntrinsicInfo.getColorUtils(), i4, iColorUtils, f, fFlutterError));
            if (paragraphColorUtilsCompanion.IsEnabledMessageCompanion() || (iColorUtils == this.ColorUtilsCompanion && i3 != CollectionsKt.getLastIndex(this.IsEnabledMessage.ColorUtilsCompanion()))) {
                z2 = true;
                i4 = iColorUtils;
                f = fFlutterError;
                break;
            } else {
                i3++;
                i4 = iColorUtils;
                f = fFlutterError;
                i2 = 0;
            }
        }
        z2 = false;
        this.ColorUtils = f;
        this.FlutterError = i4;
        this.IsEnabledMessageCompanion = z2;
        this.WakelockPlusApi = arrayList;
        this.WakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i5 = 0; i5 < size2; i5++) {
            ParagraphInfo paragraphInfo2 = (ParagraphInfo) arrayList.get(i5);
            List<Rect> listWakelockPlusApi = paragraphInfo2.getColorUtils().WakelockPlusApi();
            ArrayList arrayList3 = new ArrayList(listWakelockPlusApi.size());
            int size3 = listWakelockPlusApi.size();
            int i6 = 0;
            while (i6 < size3) {
                ArrayList arrayList4 = arrayList3;
                Rect rect = listWakelockPlusApi.get(i6);
                if (rect != null) {
                    paragraphInfo = paragraphInfo2;
                    rectColorUtils = rect.ColorUtils(OffsetKt.ColorUtils(0.0f, paragraphInfo2.WakelockPlusApiCompanion));
                } else {
                    paragraphInfo = paragraphInfo2;
                    rectColorUtils = null;
                }
                arrayList4.add(rectColorUtils);
                i6++;
                paragraphInfo2 = paragraphInfo;
            }
            CollectionsKt.addAll(arrayList2, arrayList3);
        }
        ArrayList arrayListPlus = arrayList2;
        if (arrayListPlus.size() < this.IsEnabledMessage.ToggleMessageCompanion().size()) {
            ArrayList arrayList5 = arrayListPlus;
            int size4 = this.IsEnabledMessage.ToggleMessageCompanion().size() - arrayListPlus.size();
            ArrayList arrayList6 = new ArrayList(size4);
            for (int i7 = 0; i7 < size4; i7++) {
                arrayList6.add(null);
            }
            arrayListPlus = CollectionsKt.plus((Collection) arrayList5, (Iterable) arrayList6);
        }
        this.ToggleMessage = arrayListPlus;
    }

    public static /* synthetic */ void ColorUtilsCompanion(MultiParagraph multiParagraph, Canvas canvas, long j, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        DrawScope.Companion companion = DrawScope.IsEnabledMessage;
        int iColorUtilsCompanion = DrawScope.Companion.ColorUtilsCompanion();
        canvas.IsEnabledMessage();
        List<ParagraphInfo> list = multiParagraph.WakelockPlusApi;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            ParagraphInfo paragraphInfo = list.get(i);
            paragraphInfo.getColorUtils().ColorUtilsCompanion(canvas, j, shadow, textDecoration, drawStyle, iColorUtilsCompanion);
            canvas.FlutterError(0.0f, paragraphInfo.getColorUtils().FlutterError());
        }
        canvas.ColorUtilsCompanion();
    }

    public static /* synthetic */ void IsEnabledMessage(MultiParagraph multiParagraph, Canvas canvas, Brush brush, float f, Shadow shadow, TextDecoration textDecoration, DrawStyle drawStyle) {
        DrawScope.Companion companion = DrawScope.IsEnabledMessage;
        AndroidMultiParagraphDraw_androidKt.IsEnabledMessageCompanion(multiParagraph, canvas, brush, f, shadow, textDecoration, drawStyle, DrawScope.Companion.ColorUtilsCompanion());
    }

    public final Path FlutterError(final int p0, final int p1) {
        if (p0 >= 0 && p0 <= p1 && p1 <= this.IsEnabledMessage.getFlutterError().getColorUtils().length()) {
            if (p0 == p1) {
                return AndroidPath_androidKt.ColorUtilsCompanion();
            }
            final Path pathColorUtilsCompanion = AndroidPath_androidKt.ColorUtilsCompanion();
            MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, TextRangeKt.FlutterError(p0, p1), new Function1<ParagraphInfo, Unit>() { // from class: androidx.compose.ui.text.MultiParagraph$getPathForRange$2
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(ParagraphInfo paragraphInfo) {
                    IsEnabledMessageCompanion(paragraphInfo);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(ParagraphInfo paragraphInfo) {
                    Path path = pathColorUtilsCompanion;
                    Path pathFlutterError = paragraphInfo.getColorUtils().FlutterError(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion, RangesKt.coerceIn(p1, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion);
                    pathFlutterError.IsEnabledMessageCompanion(OffsetKt.ColorUtils(0.0f, paragraphInfo.WakelockPlusApiCompanion));
                    Path.CC.FlutterError(path, pathFlutterError);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
            return pathColorUtilsCompanion;
        }
        StringBuilder sb = new StringBuilder("Start(");
        sb.append(p0);
        sb.append(") or End(");
        sb.append(p1);
        sb.append(") is out of range [0..");
        sb.append(this.IsEnabledMessage.getFlutterError().getColorUtils().length());
        sb.append("), or start > end!");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final int ColorUtils(float p0) {
        int iColorUtils;
        if (p0 <= 0.0f) {
            iColorUtils = 0;
        } else if (p0 >= this.ColorUtils) {
            iColorUtils = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iColorUtils = MultiParagraphKt.ColorUtils(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iColorUtils);
        if (paragraphInfo.IsEnabledMessage - paragraphInfo.IsEnabledMessageCompanion == 0) {
            return paragraphInfo.ToggleMessage;
        }
        return paragraphInfo.getColorUtils().IsEnabledMessageCompanion(p0 - paragraphInfo.WakelockPlusApiCompanion) + paragraphInfo.ToggleMessage;
    }

    public final int FlutterError(long p0) {
        int lastIndex;
        if (Offset.Messages_gKt(p0) <= 0.0f) {
            lastIndex = 0;
        } else {
            lastIndex = Offset.Messages_gKt(p0) >= this.ColorUtils ? CollectionsKt.getLastIndex(this.WakelockPlusApi) : MultiParagraphKt.ColorUtils(this.WakelockPlusApi, Offset.Messages_gKt(p0));
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(lastIndex);
        if (paragraphInfo.IsEnabledMessage - paragraphInfo.IsEnabledMessageCompanion == 0) {
            return paragraphInfo.getIsEnabledMessageCompanion();
        }
        return paragraphInfo.getColorUtils().IsEnabledMessageCompanion(OffsetKt.ColorUtils(Offset.ToggleMessage(p0), Offset.Messages_gKt(p0) - paragraphInfo.WakelockPlusApiCompanion)) + paragraphInfo.IsEnabledMessageCompanion;
    }

    public final Rect FlutterError(int p0) {
        ColorUtils(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().ColorUtils(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion).ColorUtils(OffsetKt.ColorUtils(0.0f, paragraphInfo.WakelockPlusApiCompanion));
    }

    public final ResolvedTextDirection WakelockPlusApiCompanioncodec2(int p0) {
        int iIsEnabledMessage;
        IsEnabledMessage(p0);
        if (p0 == this.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iIsEnabledMessage = MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iIsEnabledMessage);
        return paragraphInfo.getColorUtils().Messages_gKt(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion);
    }

    public final ResolvedTextDirection ColorUtilsCompanion(int p0) {
        int iIsEnabledMessage;
        IsEnabledMessage(p0);
        if (p0 == this.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iIsEnabledMessage = MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iIsEnabledMessage);
        return paragraphInfo.getColorUtils().IsEnabledMessageCompanion(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion);
    }

    public final long WakelockPlusApiCodec(int p0) {
        int iIsEnabledMessage;
        IsEnabledMessage(p0);
        if (p0 == this.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iIsEnabledMessage = MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iIsEnabledMessage);
        long jWakelockPlusApiCompanionExternalSyntheticLambda0 = paragraphInfo.getColorUtils().WakelockPlusApiCompanionExternalSyntheticLambda0(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion);
        return TextRangeKt.FlutterError(TextRange.Messages_gKt(jWakelockPlusApiCompanionExternalSyntheticLambda0) + paragraphInfo.IsEnabledMessageCompanion, TextRange.IsEnabledMessage(jWakelockPlusApiCompanionExternalSyntheticLambda0) + paragraphInfo.IsEnabledMessageCompanion);
    }

    public final Rect IsEnabledMessageCompanion(int p0) {
        int iIsEnabledMessage;
        IsEnabledMessage(p0);
        if (p0 == this.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iIsEnabledMessage = MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iIsEnabledMessage);
        return paragraphInfo.getColorUtils().FlutterError(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion).ColorUtils(OffsetKt.ColorUtils(0.0f, paragraphInfo.WakelockPlusApiCompanion));
    }

    public final int WakelockPlusApiCompanion(int p0) {
        int iIsEnabledMessage;
        if (p0 >= this.IsEnabledMessage.getFlutterError().length()) {
            iIsEnabledMessage = CollectionsKt.getLastIndex(this.WakelockPlusApi);
        } else {
            iIsEnabledMessage = p0 < 0 ? 0 : MultiParagraphKt.IsEnabledMessage(this.WakelockPlusApi, p0);
        }
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(iIsEnabledMessage);
        return paragraphInfo.getColorUtils().IsEnabledMessage(RangesKt.coerceIn(p0, paragraphInfo.IsEnabledMessageCompanion, paragraphInfo.IsEnabledMessage) - paragraphInfo.IsEnabledMessageCompanion) + paragraphInfo.ToggleMessage;
    }

    public final float WakelockPlusApi(int p0) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().ToggleMessageCompanion(p0 - paragraphInfo.ToggleMessage);
    }

    public final float ToggleMessage(int p0) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().WakelockPlusApiCompanion(p0 - paragraphInfo.ToggleMessage);
    }

    public final float WakelockPlusApiCompanionExternalSyntheticLambda0(int p0) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().ToggleMessage(p0 - paragraphInfo.ToggleMessage) + paragraphInfo.WakelockPlusApiCompanion;
    }

    public final float ToggleMessageCompanion(int p0) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().ColorUtilsCompanion(p0 - paragraphInfo.ToggleMessage) + paragraphInfo.WakelockPlusApiCompanion;
    }

    public final int Messages_gKt(int p0) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().WakelockPlusApi(p0 - paragraphInfo.ToggleMessage) + paragraphInfo.IsEnabledMessageCompanion;
    }

    public final int FlutterError(int p0, boolean p1) {
        WakelockPlusApiCompanionExternalSyntheticLambda1(p0);
        ParagraphInfo paragraphInfo = this.WakelockPlusApi.get(MultiParagraphKt.IsEnabledMessageCompanion(this.WakelockPlusApi, p0));
        return paragraphInfo.getColorUtils().IsEnabledMessageCompanion(p0 - paragraphInfo.ToggleMessage, p1) + paragraphInfo.IsEnabledMessageCompanion;
    }

    public final void ColorUtils(int p0) {
        if (p0 < 0 || p0 >= this.IsEnabledMessage.getFlutterError().getColorUtils().length()) {
            StringBuilder sb = new StringBuilder("offset(");
            sb.append(p0);
            sb.append(") is out of bounds [0, ");
            sb.append(this.IsEnabledMessage.getFlutterError().length());
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    public final void IsEnabledMessage(int p0) {
        if (p0 < 0 || p0 > this.IsEnabledMessage.getFlutterError().getColorUtils().length()) {
            StringBuilder sb = new StringBuilder("offset(");
            sb.append(p0);
            sb.append(") is out of bounds [0, ");
            sb.append(this.IsEnabledMessage.getFlutterError().length());
            sb.append(']');
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1(int p0) {
        if (p0 < 0 || p0 >= this.FlutterError) {
            StringBuilder sb = new StringBuilder("lineIndex(");
            sb.append(p0);
            sb.append(") is out of bounds [0, ");
            sb.append(this.FlutterError);
            sb.append(')');
            throw new IllegalArgumentException(sb.toString().toString());
        }
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final float getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    public final List<Rect> ToggleMessage() {
        return this.ToggleMessage;
    }

    public final List<ParagraphInfo> IsEnabledMessage() {
        return this.WakelockPlusApi;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final int getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final MultiParagraphIntrinsics getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ MultiParagraph(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(multiParagraphIntrinsics, j, i, z);
    }
}
