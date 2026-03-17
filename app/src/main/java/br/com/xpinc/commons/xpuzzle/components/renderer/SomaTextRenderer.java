package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.R;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.Alignment;
import br.com.xpinc.commons.xpuzzle.components.model.SomaTextStyle;
import br.com.xpinc.commons.xpuzzle.components.model.SomaTextVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleBounds;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.Style;
import com.xpinc.soma.utils.StyleTextExtensionKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaTextRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaTextViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaTextViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaTextViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaTextRenderer extends ViewRenderer<SomaTextViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public SomaTextRenderer() {
        super("SomaText");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaTextViewHolder somaTextViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup, iAnalytics);
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = ColorUtils + 11;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return somaTextViewHolderColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPuzzleVO, (SomaTextViewHolder) viewHolder);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static SomaTextViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaTextView somaTextView = new SomaTextView(context, null, 0, 6, null);
        somaTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SomaTextViewHolder somaTextViewHolder = new SomaTextViewHolder(somaTextView);
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return somaTextViewHolder;
    }

    private static void FlutterError(XPuzzleVO xPuzzleVO, SomaTextViewHolder somaTextViewHolder) {
        String theme;
        String backgroundColor;
        XPuzzleBounds bounds;
        int i = 2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaTextViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) SomaTextVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaTextVO");
        }
        int i2 = ColorUtils + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(somaTextViewHolder.FlutterError().getContext(), "");
            ((SomaTextVO) objConvertValue).getStyle();
            textAlignment.hashCode();
            throw null;
        }
        SomaTextVO somaTextVO = (SomaTextVO) objConvertValue;
        SomaTextView somaTextViewFlutterError = somaTextViewHolder.FlutterError();
        Context context = somaTextViewFlutterError.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaTextStyle style = somaTextVO.getStyle();
        if (style != null) {
            theme = style.getTheme();
        } else {
            int i3 = ColorUtils + 111;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            theme = null;
        }
        if (theme == null) {
            int i5 = ColorUtils + 49;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            theme = "";
        }
        Integer numIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(context, theme);
        if (numIsEnabledMessageCompanion != null) {
            int i7 = ColorUtils + 79;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                TextViewCompat.FlutterError(somaTextViewFlutterError, numIsEnabledMessageCompanion.intValue());
                throw null;
            }
            TextViewCompat.FlutterError(somaTextViewFlutterError, numIsEnabledMessageCompanion.intValue());
        }
        somaTextViewFlutterError.setText(StyleTextExtensionKt.IsEnabledMessage(somaTextVO.getTitle(), new Style[0]));
        Context context2 = somaTextViewFlutterError.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        SomaTextStyle style2 = somaTextVO.getStyle();
        String textColor = style2 != null ? style2.getTextColor() : null;
        if (textColor == null) {
            int i8 = ColorUtilsCompanion + 9;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            textColor = "";
        }
        Integer numColorUtils = ContextExtKt.ColorUtils(context2, textColor);
        if (numColorUtils != null) {
            somaTextViewFlutterError.setTextColor(ContextCompat.getColor(somaTextViewFlutterError.getContext(), numColorUtils.intValue()));
        }
        Context context3 = somaTextViewFlutterError.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "");
        XPuzzleStyle style3 = xPuzzleVO.getStyle();
        if (style3 != null) {
            int i10 = ColorUtilsCompanion + 37;
            ColorUtils = i10 % 128;
            int i11 = i10 % 2;
            backgroundColor = style3.getBackgroundColor();
        } else {
            backgroundColor = null;
        }
        if (backgroundColor == null) {
            int i12 = ColorUtilsCompanion + 67;
            ColorUtils = i12 % 128;
            if (i12 % 2 != 0) {
                int i13 = 21 / 0;
            }
        } else {
            str = backgroundColor;
        }
        Integer numColorUtils2 = ContextExtKt.ColorUtils(context3, str);
        if (numColorUtils2 != null) {
            somaTextViewFlutterError.setBackgroundColor(ContextCompat.getColor(somaTextViewFlutterError.getContext(), numColorUtils2.intValue()));
        } else {
            somaTextViewFlutterError.setBackgroundColor(ContextCompat.getColor(somaTextViewFlutterError.getContext(), R.color.transparent));
        }
        SomaTextView somaTextView = somaTextViewFlutterError;
        XPuzzleStyle style4 = xPuzzleVO.getStyle();
        if (style4 != null) {
            bounds = style4.getBounds();
            int i14 = ColorUtilsCompanion + 31;
            ColorUtils = i14 % 128;
            int i15 = i14 % 2;
        } else {
            bounds = null;
        }
        ViewExtKt.ColorUtils(somaTextView, bounds);
        SomaTextStyle style5 = somaTextVO.getStyle();
        textAlignment = style5 != null ? style5.getTextAlignment() : null;
        int i16 = textAlignment == null ? -1 : WhenMappings.$EnumSwitchMapping$0[textAlignment.ordinal()];
        if (i16 == -1 || i16 == 1) {
            somaTextViewFlutterError.setTextAlignment(5);
            return;
        }
        int i17 = ColorUtilsCompanion + 9;
        ColorUtils = i17 % 128;
        int i18 = i17 % 2;
        if (i16 == 2) {
            somaTextViewFlutterError.setTextAlignment(4);
            return;
        }
        if (i16 == 3) {
            somaTextViewFlutterError.setTextAlignment(6);
        } else {
            if (i16 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (Build.VERSION.SDK_INT >= 26) {
                somaTextViewFlutterError.setJustificationMode(1);
            } else {
                somaTextViewFlutterError.setTextAlignment(4);
            }
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[Alignment.values().length];
            try {
                iArr[Alignment.LEFT.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Alignment.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Alignment.RIGHT.ordinal()] = 3;
                int i = ColorUtilsCompanion + 119;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Alignment.JUSTIFIED.ordinal()] = 4;
                int i4 = FlutterError + 3;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
