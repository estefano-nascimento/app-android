package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.SomaCellItemComponentViewKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.cells.SomaCellItemView;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use SomaCellRenderer instead.")
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellItemRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellItemViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellItemViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessage", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCellItemViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCellItemRenderer extends ActionViewRenderer<SomaCellItemViewHolder> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SomaCellItemViewHolder somaCellItemViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics);
        int i4 = ColorUtilsCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return somaCellItemViewHolderIsEnabledMessage;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPuzzleVO, (SomaCellItemViewHolder) viewHolder);
        int i4 = ColorUtils + 119;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public SomaCellItemRenderer() {
        super("SomaCellItem");
    }

    private void IsEnabledMessageCompanion(final XPuzzleVO xPuzzleVO, final SomaCellItemViewHolder somaCellItemViewHolder) {
        SomaCellItemVO somaCellItemVO;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaCellItemViewHolder, "");
        final SomaCellItemView somaCellItemViewIsEnabledMessage = somaCellItemViewHolder.IsEnabledMessage();
        XPuzzleState.Companion companion = XPuzzleState.INSTANCE;
        XPuzzleState xPuzzleStateIsEnabledMessageCompanion = XPuzzleState.Companion.IsEnabledMessageCompanion(xPuzzleVO.getState());
        somaCellItemViewIsEnabledMessage.setCurrentState(XPuzzleStateKt.FlutterError(xPuzzleStateIsEnabledMessageCompanion));
        SomaCellItemComponentViewKt.ColorUtils(somaCellItemViewIsEnabledMessage, xPuzzleVO.getStyle());
        Object data = xPuzzleVO.getData();
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) SomaCellItemVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO");
            }
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            somaCellItemVO = (SomaCellItemVO) objConvertValue;
        } else {
            somaCellItemVO = null;
        }
        int i4 = WhenMappings.$EnumSwitchMapping$0[xPuzzleStateIsEnabledMessageCompanion.ordinal()];
        if (i4 != 1) {
            int i5 = ColorUtilsCompanion + 33;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0 ? i4 != 2 : i4 != 3) {
                somaCellItemViewIsEnabledMessage.setOnClickListener(null);
                return;
            }
        }
        SomaCellItemComponentViewKt.IsEnabledMessageCompanion(somaCellItemViewIsEnabledMessage, somaCellItemVO);
        final SomaCellItemVO somaCellItemVO2 = somaCellItemVO;
        somaCellItemViewIsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer$$ExternalSyntheticLambda0
            private static int ToggleMessageCompanion = 0;
            private static int WakelockPlusApi = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i6 = 2 % 2;
                int i7 = ToggleMessageCompanion + 41;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                SomaCellItemRenderer.IsEnabledMessage(somaCellItemViewHolder, somaCellItemVO2, this, somaCellItemViewIsEnabledMessage, xPuzzleVO, view);
                int i9 = ToggleMessageCompanion + 109;
                WakelockPlusApi = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i6 = ColorUtils + 5;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemViewHolder r5, br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO r6, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer r7, com.xpinc.soma.cells.SomaCellItemView r8, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtils
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L60
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r5 = r5.IsEnabledMessageCompanion()
            if (r6 == 0) goto L37
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtils
            int r1 = r1 + 59
            int r4 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtilsCompanion = r4
            int r1 = r1 % r0
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r1 = r6.getAnalyticsModel()
            if (r1 == 0) goto L37
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r1 = r1.getUserAction()
            goto L38
        L37:
            r1 = r2
        L38:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r5, r1)
            android.content.Context r5 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            if (r6 == 0) goto L58
            int r8 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtils
            int r8 = r8 + 69
            int r1 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.ColorUtilsCompanion = r1
            int r8 = r8 % r0
            if (r8 == 0) goto L54
            java.lang.String r2 = r6.getAction()
            goto L58
        L54:
            r6.getAction()
            throw r2
        L58:
            java.lang.String r6 = r9.getTag()
            r7.ColorUtils(r5, r2, r6)
            return
        L60:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            r5.IsEnabledMessageCompanion()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer.IsEnabledMessage(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaCellItemVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCellItemRenderer, com.xpinc.soma.cells.SomaCellItemView, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    private static SomaCellItemViewHolder IsEnabledMessage(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCellItemView somaCellItemView = new SomaCellItemView(context, null, 0, 0, 0, 0, 62, null);
        somaCellItemView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SomaCellItemViewHolder somaCellItemViewHolder = new SomaCellItemViewHolder(somaCellItemView, iAnalytics);
        int i2 = ColorUtils + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return somaCellItemViewHolder;
        }
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
                int i = ColorUtilsCompanion + 53;
                ColorUtils = i % 128;
                if (i % 2 != 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = ColorUtilsCompanion + 125;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtils(SomaCellItemViewHolder somaCellItemViewHolder, SomaCellItemVO somaCellItemVO, SomaCellItemRenderer somaCellItemRenderer, SomaCellItemView somaCellItemView, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(somaCellItemViewHolder, somaCellItemVO, somaCellItemRenderer, somaCellItemView, xPuzzleVO);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(somaCellItemViewHolder, somaCellItemVO, somaCellItemRenderer, somaCellItemView, xPuzzleVO);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(SomaCellItemViewHolder somaCellItemViewHolder, SomaCellItemVO somaCellItemVO, SomaCellItemRenderer somaCellItemRenderer, SomaCellItemView somaCellItemView, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(somaCellItemViewHolder, somaCellItemVO, somaCellItemRenderer, somaCellItemView, xPuzzleVO, view);
        int i4 = ColorUtils + 109;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
