package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ShaderBrush;
import androidx.compose.ui.graphics.SolidColor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0016J\u0016\u0010\u0010\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle;", "", "alpha", "", "getAlpha", "()F", "brush", "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "merge", "other", "takeOrElse", "Lkotlin/Function0;", "Companion", "Unspecified", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface TextForegroundStyle {
    public static final Companion ColorUtilsCompanion = Companion.ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtils */
    long getIsEnabledMessageCompanion();

    TextForegroundStyle ColorUtils(TextForegroundStyle textForegroundStyle);

    TextForegroundStyle ColorUtilsCompanion(Function0<? extends TextForegroundStyle> function0);

    Brush FlutterError();

    /* JADX INFO: renamed from: IsEnabledMessage */
    float getColorUtilsCompanion();

    /* JADX INFO: renamed from: androidx.compose.ui.text.style.TextForegroundStyle$-CC, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    public final /* synthetic */ class CC {
        public static TextForegroundStyle ColorUtilsCompanion(final TextForegroundStyle textForegroundStyle, TextForegroundStyle textForegroundStyle2) {
            boolean z = textForegroundStyle2 instanceof BrushStyle;
            if (z && (textForegroundStyle instanceof BrushStyle)) {
                return new BrushStyle(((BrushStyle) textForegroundStyle2).getFlutterError(), TextDrawStyleKt.IsEnabledMessage(textForegroundStyle2.getColorUtilsCompanion(), new Function0<Float>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(textForegroundStyle.getColorUtilsCompanion());
                    }

                    {
                        super(0);
                    }
                }));
            }
            return (!z || (textForegroundStyle instanceof BrushStyle)) ? (z || !(textForegroundStyle instanceof BrushStyle)) ? textForegroundStyle2.ColorUtilsCompanion(new Function0<TextForegroundStyle>() { // from class: androidx.compose.ui.text.style.TextForegroundStyle$merge$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final TextForegroundStyle invoke() {
                    return textForegroundStyle;
                }

                {
                    super(0);
                }
            }) : textForegroundStyle : textForegroundStyle2;
        }

        public static TextForegroundStyle IsEnabledMessage(TextForegroundStyle textForegroundStyle, Function0 function0) {
            return Intrinsics.areEqual(textForegroundStyle, Unspecified.INSTANCE) ? (TextForegroundStyle) function0.invoke() : textForegroundStyle;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0017\u0010\t\u001a\u00020\f8WX\u0096\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u000b\u0010\r\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Unspecified;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "<init>", "()V", "", "IsEnabledMessage", "()F", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/Brush;", "FlutterError", "()Landroidx/compose/ui/graphics/Brush;", "ColorUtils", "Landroidx/compose/ui/graphics/Color;", "()J"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Unspecified implements TextForegroundStyle {
        public static final Unspecified INSTANCE = new Unspecified();

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public final Brush FlutterError() {
            return null;
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: IsEnabledMessage */
        public final float getColorUtilsCompanion() {
            return Float.NaN;
        }

        private Unspecified() {
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        /* JADX INFO: renamed from: ColorUtils */
        public final long getIsEnabledMessageCompanion() {
            Color.Companion companion = Color.INSTANCE;
            return Color.Companion.FlutterError();
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public final /* synthetic */ TextForegroundStyle ColorUtilsCompanion(Function0 function0) {
            return CC.IsEnabledMessage(this, function0);
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public final /* synthetic */ TextForegroundStyle ColorUtils(TextForegroundStyle textForegroundStyle) {
            return CC.ColorUtilsCompanion(this, textForegroundStyle);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000bø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Brush;", "p0", "", "p1", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "IsEnabledMessageCompanion", "(Landroidx/compose/ui/graphics/Brush;F)Landroidx/compose/ui/text/style/TextForegroundStyle;", "Landroidx/compose/ui/graphics/Color;", "IsEnabledMessage", "(J)Landroidx/compose/ui/text/style/TextForegroundStyle;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion ColorUtilsCompanion = new Companion();

        private Companion() {
        }

        public static TextForegroundStyle IsEnabledMessageCompanion(Brush p0, float p1) {
            if (p0 == null) {
                return Unspecified.INSTANCE;
            }
            if (p0 instanceof SolidColor) {
                return IsEnabledMessage(TextDrawStyleKt.ColorUtils(((SolidColor) p0).getIsEnabledMessage(), p1));
            }
            if (p0 instanceof ShaderBrush) {
                return new BrushStyle((ShaderBrush) p0, p1);
            }
            throw new NoWhenBranchMatchedException();
        }

        public static TextForegroundStyle IsEnabledMessage(long p0) {
            Color.Companion companion = Color.INSTANCE;
            return p0 != Color.Companion.FlutterError() ? new ColorStyle(p0, null) : Unspecified.INSTANCE;
        }
    }
}
