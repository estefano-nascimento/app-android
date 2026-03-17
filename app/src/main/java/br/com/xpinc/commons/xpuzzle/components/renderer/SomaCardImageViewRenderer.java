package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.SomaCardImageComponentViewKt;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardImageVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xpinc.soma.cards.SomaCardImage;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\r\u0010\u0015"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardImageViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardImageViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardImageViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardImageViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardImageViewRenderer extends ActionViewRenderer<SomaCardImageViewHolder> {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaCardImageViewHolder somaCardImageViewHolderColorUtils = ColorUtils(viewGroup, iAnalytics);
        int i4 = FlutterError + 29;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return somaCardImageViewHolderColorUtils;
        }
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPuzzleVO, (SomaCardImageViewHolder) viewHolder);
        int i4 = FlutterError + 63;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public SomaCardImageViewRenderer() {
        super("SomaCardImage");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[PHI: r3
      0x0034: PHI (r3v6 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel) = 
      (r3v5 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
      (r3v8 br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel)
     binds: [B:10:0x0032, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewHolder r5, br.com.xpinc.commons.xpuzzle.components.model.SomaCardImageVO r6, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer r7, com.xpinc.soma.cards.SomaCardImage r8, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r5 = r5.FlutterError()
            r2 = 0
            if (r6 == 0) goto L39
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer.ColorUtils
            int r3 = r3 + 73
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer.FlutterError = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L2e
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r6.getAnalyticsModel()
            r4 = 31
            int r4 = r4 / 0
            if (r3 == 0) goto L39
            goto L34
        L2e:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r6.getAnalyticsModel()
            if (r3 == 0) goto L39
        L34:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r3 = r3.getUserAction()
            goto L3a
        L39:
            r3 = r2
        L3a:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r5, r3)
            android.content.Context r5 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            if (r6 == 0) goto L53
            java.lang.String r2 = r6.getAction()
            int r6 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer.ColorUtils
            int r6 = r6 + 85
            int r8 = r6 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer.FlutterError = r8
            int r6 = r6 % r0
        L53:
            java.lang.String r6 = r9.getTag()
            r7.ColorUtils(r5, r2, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer.ColorUtilsCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaCardImageVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer, com.xpinc.soma.cards.SomaCardImage, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    private void ColorUtils(final XPuzzleVO xPuzzleVO, final SomaCardImageViewHolder somaCardImageViewHolder) {
        SomaCardImageVO somaCardImageVO;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Intrinsics.checkNotNullParameter(somaCardImageViewHolder, "");
        final SomaCardImage somaCardImageColorUtils = somaCardImageViewHolder.ColorUtils();
        XPuzzleState.Companion companion = XPuzzleState.INSTANCE;
        XPuzzleState xPuzzleStateIsEnabledMessageCompanion = XPuzzleState.Companion.IsEnabledMessageCompanion(xPuzzleVO.getState());
        somaCardImageColorUtils.setCurrentState(XPuzzleStateKt.FlutterError(xPuzzleStateIsEnabledMessageCompanion));
        Object data = xPuzzleVO.getData();
        Object obj = null;
        if (data != null) {
            Object objConvertValue = new ObjectMapper().convertValue(data, (Class<Object>) SomaCardImageVO.class);
            if (objConvertValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaCardImageVO");
            }
            int i2 = ColorUtils + 53;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            somaCardImageVO = (SomaCardImageVO) objConvertValue;
        } else {
            int i4 = FlutterError + 89;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 5 / 5;
            }
            somaCardImageVO = null;
        }
        SomaCardImageComponentViewKt.IsEnabledMessage(somaCardImageColorUtils, xPuzzleVO.getStyle());
        int i6 = WhenMappings.$EnumSwitchMapping$0[xPuzzleStateIsEnabledMessageCompanion.ordinal()];
        if (i6 != 1) {
            int i7 = FlutterError + 11;
            ColorUtils = i7 % 128;
            if (i7 % 2 != 0 ? i6 != 2 : i6 != 5) {
                somaCardImageColorUtils.setOnClickListener(null);
                return;
            }
        }
        final SomaCardImageVO somaCardImageVO2 = somaCardImageVO;
        somaCardImageColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardImageViewRenderer$$ExternalSyntheticLambda0
            private static int WakelockPlusApi = 1;
            private static int WakelockPlusApiCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = WakelockPlusApiCompanion + 21;
                WakelockPlusApi = i9 % 128;
                int i10 = i9 % 2;
                SomaCardImageViewRenderer.ColorUtils(somaCardImageViewHolder, somaCardImageVO2, this, somaCardImageColorUtils, xPuzzleVO, view);
                int i11 = WakelockPlusApiCompanion + 61;
                WakelockPlusApi = i11 % 128;
                int i12 = i11 % 2;
            }
        });
        SomaCardImageComponentViewKt.IsEnabledMessageCompanion(somaCardImageColorUtils, somaCardImageVO);
        int i8 = FlutterError + 121;
        ColorUtils = i8 % 128;
        if (i8 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static SomaCardImageViewHolder ColorUtils(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessageCompanion);
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        SomaCardImage somaCardImage = new SomaCardImage(context2, null, 0, 0, 14, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iColorUtils, 0, iColorUtils, 0);
        somaCardImage.setLayoutParams(layoutParams);
        SomaCardImageViewHolder somaCardImageViewHolder = new SomaCardImageViewHolder(somaCardImage, iAnalytics);
        int i2 = ColorUtils + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return somaCardImageViewHolder;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
                int i = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessageCompanion + 119;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaCardImageViewHolder somaCardImageViewHolder, SomaCardImageVO somaCardImageVO, SomaCardImageViewRenderer somaCardImageViewRenderer, SomaCardImage somaCardImage, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(somaCardImageViewHolder, somaCardImageVO, somaCardImageViewRenderer, somaCardImage, xPuzzleVO);
                Callback.onClick_exit();
            } else {
                ColorUtilsCompanion(somaCardImageViewHolder, somaCardImageVO, somaCardImageViewRenderer, somaCardImage, xPuzzleVO);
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

    public static /* synthetic */ void ColorUtils(SomaCardImageViewHolder somaCardImageViewHolder, SomaCardImageVO somaCardImageVO, SomaCardImageViewRenderer somaCardImageViewRenderer, SomaCardImage somaCardImage, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaCardImageViewHolder, somaCardImageVO, somaCardImageViewRenderer, somaCardImage, xPuzzleVO, view);
        int i4 = FlutterError + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
