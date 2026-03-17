package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.IllustrationAlignment;
import br.com.xpinc.commons.xpuzzle.components.model.IllustrationVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.utils.ImageViewExtensionsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0013JK\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00152*\u0010\t\u001a&\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0010¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u0016j\u0004\u0018\u0001`\u0018H\u0016¢\u0006\u0004\b\r\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/IllustrationRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/IllustrationViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/IllustrationViewHolder;)V", "Landroid/widget/ImageView;", "", "FlutterError", "(Landroid/widget/ImageView;Ljava/lang/String;Ljava/lang/String;)V", "(Landroid/widget/ImageView;Ljava/lang/String;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/IllustrationViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IllustrationRenderer extends ViewRenderer<IllustrationViewHolder> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    public IllustrationRenderer() {
        super("Illustration");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IllustrationViewHolder illustrationViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return illustrationViewHolderIsEnabledMessage;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleVO, (IllustrationViewHolder) viewHolder);
        int i4 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void FlutterError(ImageView p0, String p1, String p2) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numFlutterError = ContextExtKt.FlutterError(context, p1);
        if (numFlutterError != null && numFlutterError.intValue() == 0) {
            int i2 = IsEnabledMessageCompanion + 97;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 35 / 0;
            }
            numFlutterError = null;
        }
        if (numFlutterError != null) {
            p0.setImageResource(numFlutterError.intValue());
            Context context2 = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            if (p2 == null) {
                p2 = "";
            }
            Integer numColorUtils = ContextExtKt.ColorUtils(context2, p2);
            if (numColorUtils != null) {
                int i4 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    numColorUtils.intValue();
                    num.hashCode();
                    throw null;
                }
                num = numColorUtils.intValue() != 0 ? numColorUtils : null;
                if (num != null) {
                    int i5 = IsEnabledMessageCompanion + 43;
                    ColorUtilsCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    ImageViewExtensionsKt.IsEnabledMessage(p0, ContextCompat.getColor(p0.getContext(), num.intValue()));
                }
            }
        }
    }

    private static void FlutterError(ImageView p0, String p1) {
        int i = 2 % 2;
        Context context = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        Integer numFlutterError = ContextExtKt.FlutterError(context, p1);
        if (numFlutterError != null && numFlutterError.intValue() == 0) {
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            numFlutterError = null;
        }
        if (numFlutterError != null) {
            p0.setImageResource(numFlutterError.intValue());
            int i4 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static IllustrationViewHolder IsEnabledMessage(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        ImageView imageView = new ImageView(viewGroup.getContext());
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        IllustrationViewHolder illustrationViewHolder = new IllustrationViewHolder(imageView);
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return illustrationViewHolder;
    }

    private static void IsEnabledMessage(XPuzzleVO xPuzzleVO, IllustrationViewHolder illustrationViewHolder) {
        ImageView.ScaleType scaleType;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(illustrationViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) IllustrationVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.IllustrationVO");
        }
        IllustrationVO illustrationVO = (IllustrationVO) objConvertValue;
        ImageView imageViewColorUtils = illustrationViewHolder.ColorUtils();
        String backgroundColor = null;
        if (illustrationVO.getIllustration() != null) {
            int i2 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(imageViewColorUtils, illustrationVO.getIllustration());
        } else if (illustrationVO.getIcon() != null) {
            int i4 = ColorUtilsCompanion + 15;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                FlutterError(imageViewColorUtils, illustrationVO.getIcon(), illustrationVO.getIconColor());
                backgroundColor.hashCode();
                throw null;
            }
            FlutterError(imageViewColorUtils, illustrationVO.getIcon(), illustrationVO.getIconColor());
        }
        String alignment = illustrationVO.getAlignment();
        if (alignment != null) {
            String upperCase = alignment.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            int i5 = WhenMappings.$EnumSwitchMapping$0[IllustrationAlignment.valueOf(upperCase).ordinal()];
            if (i5 == 1) {
                scaleType = ImageView.ScaleType.FIT_START;
            } else if (i5 == 2) {
                scaleType = ImageView.ScaleType.FIT_CENTER;
            } else {
                if (i5 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                int i6 = IsEnabledMessageCompanion + 107;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    ImageView.ScaleType scaleType2 = ImageView.ScaleType.FIT_END;
                    throw null;
                }
                scaleType = ImageView.ScaleType.FIT_END;
            }
            imageViewColorUtils.setScaleType(scaleType);
        }
        ImageView imageView = imageViewColorUtils;
        XPuzzleStyle style = xPuzzleVO.getStyle();
        ViewExtKt.ColorUtilsCompanion(imageView, style != null ? style.getBounds() : null);
        XPuzzleStyle style2 = xPuzzleVO.getStyle();
        if (style2 != null) {
            int i7 = ColorUtilsCompanion + 99;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                style2.getBackgroundColor();
                throw null;
            }
            backgroundColor = style2.getBackgroundColor();
        }
        ViewExtKt.ColorUtils(imageView, backgroundColor);
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;

        static {
            int[] iArr = new int[IllustrationAlignment.values().length];
            try {
                iArr[IllustrationAlignment.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IllustrationAlignment.CENTER.ordinal()] = 2;
                int i = IsEnabledMessage + 5;
                FlutterError = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[IllustrationAlignment.RIGHT.ordinal()] = 3;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = IsEnabledMessage + 53;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        }
    }
}
