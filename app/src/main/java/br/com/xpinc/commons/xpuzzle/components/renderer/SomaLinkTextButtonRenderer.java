package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.LinkTextAlignment;
import br.com.xpinc.commons.xpuzzle.components.model.SomaLinkTextButtonVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112*\u0010\n\u001a&\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012j\u0004\u0018\u0001`\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaLinkTextButtonRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaLinkTextButtonViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaLinkTextButtonVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaLinkTextButtonViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessage", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaLinkTextButtonViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaLinkTextButtonRenderer extends ClickViewRenderer<SomaLinkTextButtonViewHolder, SomaLinkTextButtonVO> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaLinkTextButtonViewHolder somaLinkTextButtonViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup, iAnalytics);
        int i4 = FlutterError + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return somaLinkTextButtonViewHolderIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPuzzleVO, (SomaLinkTextButtonViewHolder) viewHolder);
        int i4 = FlutterError + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
    }

    public SomaLinkTextButtonRenderer() {
        super("SomaLinkTextButton");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048 A[PHI: r1 r4
      0x0048: PHI (r1v5 br.com.xpinc.mobile.commons.analytics.IAnalytics) = (r1v4 br.com.xpinc.mobile.commons.analytics.IAnalytics), (r1v7 br.com.xpinc.mobile.commons.analytics.IAnalytics) binds: [B:8:0x0046, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r4v1 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel) = 
      (r4v0 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
      (r4v3 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
     binds: [B:8:0x0046, B:5:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonViewHolder r10, br.com.xpinc.commons.xpuzzle.components.model.SomaLinkTextButtonVO r11, br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer r12, android.widget.LinearLayout r13, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.ColorUtils
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L2f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r3)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r1 = r10.IsEnabledMessage()
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r4 = r11.getAnalytics()
            r5 = 43
            int r5 = r5 / 0
            if (r4 == 0) goto L5f
            goto L48
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r3)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r1 = r10.IsEnabledMessage()
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r4 = r11.getAnalytics()
            if (r4 == 0) goto L5f
        L48:
            int r5 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.ColorUtils
            int r5 = r5 + 19
            int r6 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.FlutterError = r6
            int r5 = r5 % r0
            if (r5 != 0) goto L58
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r2 = r4.getUserAction()
            goto L5f
        L58:
            r4.getUserAction()
            r2.hashCode()
            throw r2
        L5f:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r1, r2)
            android.content.Context r5 = r13.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r3)
            java.lang.String r7 = r14.getTag()
            int r8 = r10.getAdapterPosition()
            java.lang.String r9 = r11.getAction()
            r4 = r12
            r6 = r11
            r4.ColorUtilsCompanion(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.IsEnabledMessage(br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaLinkTextButtonVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer, android.widget.LinearLayout, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    private static SomaLinkTextButtonViewHolder IsEnabledMessage(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        SomaLinkTextButtonViewHolder somaLinkTextButtonViewHolder = new SomaLinkTextButtonViewHolder(linearLayout, iAnalytics);
        int i2 = FlutterError + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return somaLinkTextButtonViewHolder;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8 A[PHI: r2
      0x00d8: PHI (r2v17 java.lang.Boolean) = (r2v16 java.lang.Boolean), (r2v21 java.lang.Boolean) binds: [B:42:0x00d6, B:39:0x00cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(final br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r24, final br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonViewHolder r25) {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonRenderer.IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaLinkTextButtonViewHolder):void");
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[LinkTextAlignment.values().length];
            try {
                iArr[LinkTextAlignment.LEFT.ordinal()] = 1;
                int i = ColorUtils + 13;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LinkTextAlignment.CENTER.ordinal()] = 2;
                int i3 = IsEnabledMessage + 21;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LinkTextAlignment.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static /* synthetic */ void FlutterError(SomaLinkTextButtonViewHolder somaLinkTextButtonViewHolder, SomaLinkTextButtonVO somaLinkTextButtonVO, SomaLinkTextButtonRenderer somaLinkTextButtonRenderer, LinearLayout linearLayout, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(somaLinkTextButtonViewHolder, somaLinkTextButtonVO, somaLinkTextButtonRenderer, linearLayout, xPuzzleVO);
            } else {
                IsEnabledMessage(somaLinkTextButtonViewHolder, somaLinkTextButtonVO, somaLinkTextButtonRenderer, linearLayout, xPuzzleVO);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(SomaLinkTextButtonViewHolder somaLinkTextButtonViewHolder, SomaLinkTextButtonVO somaLinkTextButtonVO, SomaLinkTextButtonRenderer somaLinkTextButtonRenderer, LinearLayout linearLayout, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaLinkTextButtonViewHolder, somaLinkTextButtonVO, somaLinkTextButtonRenderer, linearLayout, xPuzzleVO, view);
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
