package androidx.compose.ui.text;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001a\u0010\u0013\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0018\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\u0017\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u001a\u0010\u001b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0015\u0010 R\"\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0!8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010(\u001a\u00020\u00068\u0007X\u0087\u0004ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b(\u0010)\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/TextLayoutResult;", "", "Landroidx/compose/ui/text/TextLayoutInput;", "p0", "Landroidx/compose/ui/text/MultiParagraph;", "p1", "Landroidx/compose/ui/unit/IntSize;", "p2", "<init>", "(Landroidx/compose/ui/text/TextLayoutInput;Landroidx/compose/ui/text/MultiParagraph;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "()Z", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", CoreConstants.Wrapper.Type.FLUTTER, "()F", "ColorUtils", "FlutterError", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/TextLayoutInput;", "()Landroidx/compose/ui/text/TextLayoutInput;", "Landroidx/compose/ui/text/MultiParagraph;", "()Landroidx/compose/ui/text/MultiParagraph;", "", "Landroidx/compose/ui/geometry/Rect;", "Messages_gKt", "Ljava/util/List;", "ToggleMessage", "()Ljava/util/List;", "J", "ToggleMessageCompanion", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TextLayoutResult {
    public static final int ColorUtilsCompanion = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public final MultiParagraph FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final long ToggleMessageCompanion;
    private final float IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final float ColorUtils;
    private final List<Rect> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final TextLayoutInput IsEnabledMessageCompanion;

    private TextLayoutResult(TextLayoutInput textLayoutInput, MultiParagraph multiParagraph, long j) {
        this.IsEnabledMessageCompanion = textLayoutInput;
        this.FlutterError = multiParagraph;
        this.ToggleMessageCompanion = j;
        float fColorUtilsCompanion = 0.0f;
        this.ColorUtils = multiParagraph.WakelockPlusApi.isEmpty() ? 0.0f : multiParagraph.WakelockPlusApi.get(0).getColorUtils().IsEnabledMessage();
        if (!multiParagraph.WakelockPlusApi.isEmpty()) {
            ParagraphInfo paragraphInfo = (ParagraphInfo) CollectionsKt.last((List) multiParagraph.WakelockPlusApi);
            fColorUtilsCompanion = paragraphInfo.getColorUtils().ColorUtilsCompanion() + paragraphInfo.WakelockPlusApiCompanion;
        }
        this.IsEnabledMessage = fColorUtilsCompanion;
        this.Messages_gKt = multiParagraph.ToggleMessage();
    }

    public final boolean IsEnabledMessage() {
        return this.FlutterError.getIsEnabledMessageCompanion() || ((float) IntSize.IsEnabledMessageCompanion(this.ToggleMessageCompanion)) < this.FlutterError.getColorUtils();
    }

    public static /* synthetic */ TextLayoutResult ColorUtils(TextLayoutResult textLayoutResult, TextLayoutInput textLayoutInput) {
        return new TextLayoutResult(textLayoutInput, textLayoutResult.FlutterError, textLayoutResult.ToggleMessageCompanion, null);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof TextLayoutResult)) {
            return false;
        }
        TextLayoutResult textLayoutResult = (TextLayoutResult) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, textLayoutResult.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, textLayoutResult.FlutterError) && IntSize.IsEnabledMessageCompanion(this.ToggleMessageCompanion, textLayoutResult.ToggleMessageCompanion) && this.ColorUtils == textLayoutResult.ColorUtils && this.IsEnabledMessage == textLayoutResult.IsEnabledMessage && Intrinsics.areEqual(this.Messages_gKt, textLayoutResult.Messages_gKt);
    }

    public final int hashCode() {
        int iHashCode = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode2 = this.FlutterError.hashCode();
        int iColorUtils = IntSize.ColorUtils(this.ToggleMessageCompanion);
        int iFloatToIntBits = Float.floatToIntBits(this.ColorUtils);
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iColorUtils) * 31) + iFloatToIntBits) * 31) + Float.floatToIntBits(this.IsEnabledMessage)) * 31) + this.Messages_gKt.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextLayoutResult(layoutInput=");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append(", multiParagraph=");
        sb.append(this.FlutterError);
        sb.append(", size=");
        sb.append((Object) IntSize.ToggleMessageCompanion(this.ToggleMessageCompanion));
        sb.append(", firstBaseline=");
        sb.append(this.ColorUtils);
        sb.append(", lastBaseline=");
        sb.append(this.IsEnabledMessage);
        sb.append(", placeholderRects=");
        sb.append(this.Messages_gKt);
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final long getToggleMessageCompanion() {
        return this.ToggleMessageCompanion;
    }

    public final List<Rect> ToggleMessage() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final MultiParagraph getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final TextLayoutInput getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final float getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final float getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ TextLayoutResult(TextLayoutInput textLayoutInput, MultiParagraph multiParagraph, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(textLayoutInput, multiParagraph, j);
    }
}
