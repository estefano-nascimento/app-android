package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.android.LayoutIntrinsics;
import androidx.compose.ui.text.android.LayoutIntrinsicsKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.TypefaceResult;
import androidx.compose.ui.text.platform.extensions.TextPaintExtensions_androidKt;
import androidx.compose.ui.unit.Density;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u0006\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0017\u001a\u00020\u00128\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0013\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001a\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010\u0015\u001a\u00020\u00198WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001fR\u001a\u0010$\u001a\u00020 8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0014\u0010\"\u001a\u00020%8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010&R\u0014\u0010'\u001a\u00020%8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010&R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010(\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b'\u0010,R \u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010)R\u001a\u00100\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\"\u0010.\u001a\u0004\b*\u0010/R\u0014\u00102\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b$\u00101R\u001a\u00106\u001a\u0002038\u0001X\u0081\u0004¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b'\u00105R\u001a\u0010:\u001a\u0002078\u0001X\u0081\u0004¢\u0006\f\n\u0004\b0\u00108\u001a\u0004\b(\u00109"}, d2 = {"Landroidx/compose/ui/text/platform/AndroidParagraphIntrinsics;", "Landroidx/compose/ui/text/ParagraphIntrinsics;", "", "p0", "Landroidx/compose/ui/text/TextStyle;", "p1", "", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/SpanStyle;", "p2", "Landroidx/compose/ui/text/Placeholder;", "p3", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "p4", "Landroidx/compose/ui/unit/Density;", "p5", "<init>", "(Ljava/lang/String;Landroidx/compose/ui/text/TextStyle;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/text/font/FontFamily$Resolver;Landroidx/compose/ui/unit/Density;)V", "", "IsEnabledMessage", "Ljava/lang/CharSequence;", "FlutterError", "()Ljava/lang/CharSequence;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/unit/Density;", "", "ColorUtils", "Z", "ColorUtilsCompanion", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "()Z", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "Landroidx/compose/ui/text/android/LayoutIntrinsics;", "ToggleMessageCompanion", "()Landroidx/compose/ui/text/android/LayoutIntrinsics;", "Messages_gKt", "", "()F", "ToggleMessage", "WakelockPlusApi", "Ljava/util/List;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "Landroidx/compose/ui/text/platform/TypefaceDirtyTrackerLinkedList;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/text/TextStyle;", "()Landroidx/compose/ui/text/TextStyle;", "WakelockPlusApiCodec", "Ljava/lang/String;", "ArtificialStackFrames", "", "I", "()I", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "Landroidx/compose/ui/text/platform/AndroidTextPaint;", "()Landroidx/compose/ui/text/platform/AndroidTextPaint;", "WakelockPlusApiCompanionExternalSyntheticLambda1"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidParagraphIntrinsics implements ParagraphIntrinsics {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final LayoutIntrinsics Messages_gKt;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Density IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CharSequence IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final FontFamily.Resolver ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ArtificialStackFrames;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private TypefaceDirtyTrackerLinkedList WakelockPlusApi;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final TextStyle WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<Placeholder>> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final AndroidTextPaint WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final List<AnnotatedString.Range<SpanStyle>> WakelockPlusApiCompanionExternalSyntheticLambda0;

    public AndroidParagraphIntrinsics(String str, TextStyle textStyle, List<AnnotatedString.Range<SpanStyle>> list, List<AnnotatedString.Range<Placeholder>> list2, FontFamily.Resolver resolver, Density density) {
        AnnotatedString.Range<SpanStyle> range;
        this.ArtificialStackFrames = str;
        this.WakelockPlusApiCodec = textStyle;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = list;
        this.WakelockPlusApiCompanion = list2;
        this.ColorUtils = resolver;
        this.IsEnabledMessage = density;
        AndroidTextPaint androidTextPaint = new AndroidTextPaint(density.getColorUtilsCompanion());
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = androidTextPaint;
        this.ColorUtilsCompanion = !AndroidParagraphIntrinsics_androidKt.IsEnabledMessage(textStyle) ? false : EmojiCompatStatus.INSTANCE.ColorUtilsCompanion().getIsEnabledMessage().booleanValue();
        this.WakelockPlusApiCompanioncodec2 = AndroidParagraphIntrinsics_androidKt.ColorUtils(textStyle.ColorUtilsCompanion.getWakelockPlusApiCompanion(), textStyle.ColorUtils.getWakelockPlusApiCompanionExternalSyntheticLambda0());
        Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface> function4 = new Function4<FontFamily, FontWeight, FontStyle, FontSynthesis, Typeface>() { // from class: androidx.compose.ui.text.platform.AndroidParagraphIntrinsics$resolveTypeface$1
            @Override // kotlin.jvm.functions.Function4
            public final /* synthetic */ Typeface invoke(FontFamily fontFamily, FontWeight fontWeight, FontStyle fontStyle, FontSynthesis fontSynthesis) {
                return ColorUtils(fontFamily, fontWeight, fontStyle.ColorUtils, fontSynthesis.ColorUtils);
            }

            public final Typeface ColorUtils(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
                State<Object> stateFlutterError = this.IsEnabledMessageCompanion.getColorUtils().FlutterError(fontFamily, fontWeight, i, i2);
                if (!(stateFlutterError instanceof TypefaceResult.Immutable)) {
                    TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = new TypefaceDirtyTrackerLinkedList(stateFlutterError, this.IsEnabledMessageCompanion.WakelockPlusApi);
                    this.IsEnabledMessageCompanion.WakelockPlusApi = typefaceDirtyTrackerLinkedList;
                    Object obj = typefaceDirtyTrackerLinkedList.IsEnabledMessage;
                    Intrinsics.checkNotNull(obj, "");
                    return (Typeface) obj;
                }
                Object isEnabledMessage = stateFlutterError.getIsEnabledMessage();
                Intrinsics.checkNotNull(isEnabledMessage, "");
                return (Typeface) isEnabledMessage;
            }

            {
                super(4);
            }
        };
        TextPaintExtensions_androidKt.ColorUtils(androidTextPaint, textStyle.ColorUtilsCompanion.getWakelockPlusApi());
        SpanStyle spanStyleFlutterError = TextPaintExtensions_androidKt.FlutterError(androidTextPaint, textStyle.ColorUtils, function4, density, !list.isEmpty());
        if (spanStyleFlutterError != null) {
            int size = list.size() + 1;
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                if (i == 0) {
                    range = new AnnotatedString.Range<>(spanStyleFlutterError, 0, this.ArtificialStackFrames.length());
                } else {
                    range = this.WakelockPlusApiCompanionExternalSyntheticLambda0.get(i - 1);
                }
                arrayList.add(range);
            }
            list = arrayList;
        }
        CharSequence charSequenceColorUtils = AndroidParagraphHelper_androidKt.ColorUtils(this.ArtificialStackFrames, this.WakelockPlusApiCompanionExternalSyntheticLambda1.getTextSize(), this.WakelockPlusApiCodec, list, this.WakelockPlusApiCompanion, this.IsEnabledMessage, function4, this.ColorUtilsCompanion);
        this.IsEnabledMessageCompanion = charSequenceColorUtils;
        this.Messages_gKt = new LayoutIntrinsics(charSequenceColorUtils, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.WakelockPlusApiCompanioncodec2);
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float IsEnabledMessageCompanion() {
        return this.Messages_gKt.ColorUtilsCompanion();
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final float IsEnabledMessage() {
        LayoutIntrinsics layoutIntrinsics = this.Messages_gKt;
        if (!Float.isNaN(layoutIntrinsics.FlutterError)) {
            return layoutIntrinsics.FlutterError;
        }
        float fIsEnabledMessage = LayoutIntrinsicsKt.IsEnabledMessage(layoutIntrinsics.WakelockPlusApi, layoutIntrinsics.ToggleMessage);
        layoutIntrinsics.FlutterError = fIsEnabledMessage;
        return fIsEnabledMessage;
    }

    @Override // androidx.compose.ui.text.ParagraphIntrinsics
    public final boolean ColorUtils() {
        TypefaceDirtyTrackerLinkedList typefaceDirtyTrackerLinkedList = this.WakelockPlusApi;
        return (typefaceDirtyTrackerLinkedList != null && typefaceDirtyTrackerLinkedList.ColorUtilsCompanion()) || (!this.ColorUtilsCompanion && AndroidParagraphIntrinsics_androidKt.IsEnabledMessage(this.WakelockPlusApiCodec) && EmojiCompatStatus.INSTANCE.ColorUtilsCompanion().getIsEnabledMessage().booleanValue());
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final AndroidTextPaint getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final int getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final TextStyle getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final LayoutIntrinsics getMessages_gKt() {
        return this.Messages_gKt;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final FontFamily.Resolver getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final CharSequence getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }
}
