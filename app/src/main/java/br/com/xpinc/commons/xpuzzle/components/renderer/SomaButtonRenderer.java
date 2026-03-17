package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.extension.ContextExtKt;
import br.com.xpinc.commons.xpuzzle.components.extension.ViewExtKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaButtonStyle;
import br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.buttons.SomaButton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112*\u0010\n\u001a&\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012j\u0004\u0018\u0001`\u0015H\u0016¢\u0006\u0004\b\u000e\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaButtonRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaButtonViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaButtonVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaButtonViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaButtonViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaButtonRenderer extends ClickViewRenderer<SomaButtonViewHolder, SomaButtonVO> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public SomaButtonRenderer() {
        super("SomaButton");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaButtonViewHolder somaButtonViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaButtonViewHolderIsEnabledMessage;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(xPuzzleVO, (SomaButtonViewHolder) viewHolder);
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(SomaButtonViewHolder somaButtonViewHolder, SomaButtonVO somaButtonVO, SomaButtonRenderer somaButtonRenderer, Context context, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        AnalyticsUserInteraction userAction = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaButtonViewHolder, "");
            Intrinsics.checkNotNullParameter(somaButtonVO, "");
            Intrinsics.checkNotNullParameter(somaButtonRenderer, "");
            Intrinsics.checkNotNullParameter(xPuzzleVO, "");
            somaButtonViewHolder.FlutterError();
            somaButtonVO.getAnalytics();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaButtonViewHolder, "");
        Intrinsics.checkNotNullParameter(somaButtonVO, "");
        Intrinsics.checkNotNullParameter(somaButtonRenderer, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        IAnalytics iAnalyticsFlutterError = somaButtonViewHolder.FlutterError();
        AnalyticsModel analytics = somaButtonVO.getAnalytics();
        if (analytics != null) {
            int i3 = ColorUtils + 15;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                analytics.getUserAction();
                userAction.hashCode();
                throw null;
            }
            userAction = analytics.getUserAction();
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsFlutterError, userAction);
        Intrinsics.checkNotNull(context);
        somaButtonRenderer.ColorUtilsCompanion(context, somaButtonVO, xPuzzleVO.getTag(), somaButtonViewHolder.getAdapterPosition(), somaButtonVO.getAction());
    }

    private static SomaButtonViewHolder IsEnabledMessage(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        SomaButtonViewHolder somaButtonViewHolder = new SomaButtonViewHolder(linearLayout, iAnalytics);
        int i2 = ColorUtilsCompanion + 45;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 8 / 0;
        }
        return somaButtonViewHolder;
    }

    private void IsEnabledMessage(final XPuzzleVO xPuzzleVO, final SomaButtonViewHolder somaButtonViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaButtonViewHolder, "");
        Object objConvertValue = new ObjectMapper().convertValue(xPuzzleVO.getData(), (Class<Object>) SomaButtonVO.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaButtonVO");
        }
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        final SomaButtonVO somaButtonVO = (SomaButtonVO) objConvertValue;
        final Context context = somaButtonViewHolder.IsEnabledMessage().getContext();
        SomaButtonStyle style = somaButtonVO.getStyle();
        ContextThemeWrapper contextThemeWrapper = (style == null || !Intrinsics.areEqual(style.isInverse(), Boolean.TRUE)) ? new ContextThemeWrapper(context, R.style.ColorUtils) : new ContextThemeWrapper(context, R.style.IsEnabledMessage);
        Intrinsics.checkNotNull(context);
        SomaButtonStyle style2 = somaButtonVO.getStyle();
        String backgroundColor = null;
        String theme = style2 != null ? style2.getTheme() : null;
        if (theme == null) {
            int i4 = ColorUtilsCompanion + 71;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
            theme = "";
        }
        Integer numIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(context, theme);
        SomaButton somaButton = numIsEnabledMessageCompanion != null ? new SomaButton(contextThemeWrapper, null, 0, numIsEnabledMessageCompanion.intValue(), 6, null) : new SomaButton(contextThemeWrapper, null, 0, R.style.FlutterError, 6, null);
        somaButton.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        somaButton.setText(somaButtonVO.getTitle());
        SomaButton somaButton2 = somaButton;
        XPuzzleStyle style3 = xPuzzleVO.getStyle();
        ViewExtKt.ColorUtilsCompanion(somaButton2, style3 != null ? style3.getBounds() : null);
        somaButton.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaButtonRenderer$$ExternalSyntheticLambda0
            private static int WakelockPlusApi = 0;
            private static int WakelockPlusApiCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = 2 % 2;
                int i6 = WakelockPlusApi + 25;
                WakelockPlusApiCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    SomaButtonRenderer.IsEnabledMessage(somaButtonViewHolder, somaButtonVO, this, context, xPuzzleVO, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                SomaButtonRenderer.IsEnabledMessage(somaButtonViewHolder, somaButtonVO, this, context, xPuzzleVO, view);
                int i7 = WakelockPlusApi + 125;
                WakelockPlusApiCompanion = i7 % 128;
                int i8 = i7 % 2;
            }
        });
        LinearLayout linearLayoutIsEnabledMessage = somaButtonViewHolder.IsEnabledMessage();
        linearLayoutIsEnabledMessage.removeAllViews();
        XPuzzleStyle style4 = xPuzzleVO.getStyle();
        if (style4 != null) {
            backgroundColor = style4.getBackgroundColor();
            int i5 = ColorUtils + 107;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        Integer numColorUtils = ContextExtKt.ColorUtils(context, backgroundColor != null ? backgroundColor : "");
        if (numColorUtils != null) {
            linearLayoutIsEnabledMessage.setBackgroundColor(ContextCompat.getColor(context, numColorUtils.intValue()));
        } else {
            linearLayoutIsEnabledMessage.setBackgroundColor(ContextCompat.getColor(context, android.R.color.transparent));
        }
        linearLayoutIsEnabledMessage.addView(somaButton2);
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaButtonViewHolder somaButtonViewHolder, SomaButtonVO somaButtonVO, SomaButtonRenderer somaButtonRenderer, Context context, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(somaButtonViewHolder, somaButtonVO, somaButtonRenderer, context, xPuzzleVO);
                Callback.onClick_exit();
            } else {
                ColorUtils(somaButtonViewHolder, somaButtonVO, somaButtonRenderer, context, xPuzzleVO);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaButtonViewHolder somaButtonViewHolder, SomaButtonVO somaButtonVO, SomaButtonRenderer somaButtonRenderer, Context context, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaButtonViewHolder, somaButtonVO, somaButtonRenderer, context, xPuzzleVO, view);
        int i4 = ColorUtilsCompanion + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }
}
