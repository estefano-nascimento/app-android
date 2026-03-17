package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.VerticalSpacingVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012JK\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\u0007\u001a\u00020\u00142*\u0010\t\u001a&\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\t\u0012\u00070\u0016¢\u0006\u0002\b\u0017\u0012\u0004\u0012\u00020\f\u0018\u00010\u0015j\u0004\u0018\u0001`\u0018H\u0016¢\u0006\u0004\b\r\u0010\u0019"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/VerticalSpacingViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/VerticalSpacingViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/VerticalSpacingViewHolder;)V", "Landroid/view/View;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;", "IsEnabledMessage", "(Landroid/view/View;Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleStyle;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/VerticalSpacingViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VerticalSpacingViewRenderer extends ViewRenderer<VerticalSpacingViewHolder> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        VerticalSpacingViewHolder verticalSpacingViewHolderFlutterError = FlutterError(viewGroup, iAnalytics);
        int i4 = FlutterError + 29;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return verticalSpacingViewHolderFlutterError;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPuzzleVO, (VerticalSpacingViewHolder) viewHolder);
        int i4 = FlutterError + 41;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public VerticalSpacingViewRenderer() {
        super("VerticalSpacing");
    }

    private static void IsEnabledMessage(final View p0, final XPuzzleStyle p1) {
        int i = 2 % 2;
        p0.post(new Runnable() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.VerticalSpacingViewRenderer$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                VerticalSpacingViewRenderer.IsEnabledMessage(p1, p0);
                int i5 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 14 / 0;
                }
            }
        });
        int i2 = FlutterError + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 19 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(XPuzzleStyle xPuzzleStyle, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        if (xPuzzleStyle != null) {
            ViewExtKt.ColorUtilsCompanion(view, xPuzzleStyle.getBounds());
        }
        int i3 = IsEnabledMessage + 123;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    private static VerticalSpacingViewHolder FlutterError(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        View view = new View(viewGroup.getContext());
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        VerticalSpacingViewHolder verticalSpacingViewHolder = new VerticalSpacingViewHolder(view);
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return verticalSpacingViewHolder;
    }

    private static void FlutterError(XPuzzleVO xPuzzleVO, VerticalSpacingViewHolder verticalSpacingViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(verticalSpacingViewHolder, "");
        View viewIsEnabledMessageCompanion = verticalSpacingViewHolder.IsEnabledMessageCompanion();
        Object data = xPuzzleVO.getData();
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) VerticalSpacingVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.VerticalSpacingVO");
            }
            VerticalSpacingVO verticalSpacingVO = (VerticalSpacingVO) objConvertValue;
            if (verticalSpacingVO != null) {
                String spacing = verticalSpacingVO.getSpacing();
                int iColorUtils = 0;
                if (spacing != null) {
                    Resources resources = viewIsEnabledMessageCompanion.getResources();
                    Context context = viewIsEnabledMessageCompanion.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "");
                    Integer numIsEnabledMessage = ContextExtKt.IsEnabledMessage(context, spacing);
                    if (numIsEnabledMessage != null) {
                        iColorUtils = numIsEnabledMessage.intValue();
                        int i2 = FlutterError + 85;
                        IsEnabledMessage = i2 % 128;
                        int i3 = i2 % 2;
                    }
                    iColorUtils = resources.getDimensionPixelOffset(iColorUtils);
                }
                if (verticalSpacingVO.getCustomSpacing() != null) {
                    int i4 = IsEnabledMessage + 115;
                    FlutterError = i4 % 128;
                    if (i4 % 2 == 0) {
                        ExtentionsKt.ColorUtils(ExtentionsKt.IsEnabledMessageCompanion(r4.floatValue()));
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                    iColorUtils = (int) ExtentionsKt.ColorUtils(ExtentionsKt.IsEnabledMessageCompanion(r4.floatValue()));
                }
                viewIsEnabledMessageCompanion.getLayoutParams().height = iColorUtils;
                String backgroundColor = verticalSpacingVO.getBackgroundColor();
                if (backgroundColor != null) {
                    Context context2 = viewIsEnabledMessageCompanion.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "");
                    Integer numColorUtils = ContextExtKt.ColorUtils(context2, backgroundColor);
                    if (numColorUtils != null) {
                        viewIsEnabledMessageCompanion.setBackgroundColor(ContextCompat.getColor(viewIsEnabledMessageCompanion.getContext(), numColorUtils.intValue()));
                    }
                }
                View view = verticalSpacingViewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "");
                IsEnabledMessage(view, xPuzzleVO.getStyle());
                return;
            }
        }
        int i5 = FlutterError + 13;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void IsEnabledMessage(XPuzzleStyle xPuzzleStyle, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPuzzleStyle, view);
        int i4 = FlutterError + 35;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
    }
}
