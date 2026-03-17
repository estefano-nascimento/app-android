package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO;
import br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ClickViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.banners.image.SomaBannerImage;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJK\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00112*\u0010\n\u001a&\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\t\u0012\u00070\u0013¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\r\u0018\u00010\u0012j\u0004\u0018\u0001`\u0015H\u0016¢\u0006\u0004\b\u000e\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ClickViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/components/model/SomaBannerImageVO;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaBannerImageViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaBannerImageRenderer extends ClickViewRenderer<SomaBannerImageViewHolder, SomaBannerImageVO> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public SomaBannerImageRenderer() {
        super("SomaBannerImage");
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SomaBannerImageViewHolder somaBannerImageViewHolderColorUtils = ColorUtils(viewGroup, iAnalytics);
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        return somaBannerImageViewHolderColorUtils;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPuzzleVO, (SomaBannerImageViewHolder) viewHolder);
        int i4 = IsEnabledMessage + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 37 / 0;
        }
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
    private static final void IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder r10, br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r11, br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer r12, com.xpinc.soma.banners.image.SomaBannerImage r13, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r14) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessage
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L2f
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r3)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r1 = r10.ColorUtilsCompanion()
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r4 = r11.getAnalyticsModel()
            r5 = 86
            int r5 = r5 / 0
            if (r4 == 0) goto L5f
            goto L48
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r3)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r1 = r10.ColorUtilsCompanion()
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r4 = r11.getAnalyticsModel()
            if (r4 == 0) goto L5f
        L48:
            int r5 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessage
            int r5 = r5 + 39
            int r6 = r5 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.FlutterError = r6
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
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer, com.xpinc.soma.banners.image.SomaBannerImage, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e A[PHI: r2
      0x006e: PHI (r2v10 br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO) = 
      (r2v9 br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO)
      (r2v11 br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO)
     binds: [B:18:0x006b, B:15:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ColorUtils(final br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r14, final br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder r15) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            com.xpinc.soma.banners.image.SomaBannerImage r1 = r15.ColorUtils()
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState$Companion r2 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.INSTANCE
            java.lang.String r2 = r14.getState()
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState r2 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState.Companion.IsEnabledMessageCompanion(r2)
            com.xpinc.soma.view.StateComponent$State r3 = br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStateKt.FlutterError(r2)
            r1.setCurrentState(r3)
            br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleStyle r3 = r14.getStyle()
            br.com.xpinc.commons.xpuzzle.components.SomaBannerImageComponentViewKt.IsEnabledMessageCompanion(r1, r3)
            int[] r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r3[r2]
            r3 = 1
            if (r2 == r3) goto L42
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessage
            int r3 = r3 + 115
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.FlutterError = r4
            int r3 = r3 % r0
            if (r2 == r0) goto L42
            r14 = 0
            r1.setOnClickListener(r14)
            return
        L42:
            java.lang.Object r2 = r14.getData()
            if (r2 == 0) goto L78
            com.fasterxml.jackson.databind.ObjectMapper r3 = new com.fasterxml.jackson.databind.ObjectMapper
            r3.<init>()
            java.lang.Class<br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO> r4 = br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO.class
            java.lang.Object r2 = r3.convertValue(r2, r4)
            if (r2 == 0) goto L70
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessage
            int r3 = r3 + 45
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.FlutterError = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L69
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r2 = (br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO) r2
            r3 = 87
            int r3 = r3 / 0
            if (r2 != 0) goto L6e
            goto L78
        L69:
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r2 = (br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO) r2
            if (r2 != 0) goto L6e
            goto L78
        L6e:
            r12 = r2
            goto L88
        L70:
            java.lang.NullPointerException r14 = new java.lang.NullPointerException
            java.lang.String r15 = "null cannot be cast to non-null type br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO"
            r14.<init>(r15)
            throw r14
        L78:
            br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO r12 = new br.com.xpinc.commons.xpuzzle.components.model.SomaBannerImageVO
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 127(0x7f, float:1.78E-43)
            r11 = 0
            r2 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L88:
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer$$ExternalSyntheticLambda0 r8 = new br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer$$ExternalSyntheticLambda0
            r2 = r8
            r3 = r15
            r4 = r12
            r5 = r13
            r6 = r1
            r7 = r14
            r2.<init>()
            r1.setOnClickListener(r8)
            r15.IsEnabledMessageCompanion(r12)
            int r14 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.IsEnabledMessage
            int r14 = r14 + 89
            int r15 = r14 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.FlutterError = r15
            int r14 = r14 % r0
            if (r14 == 0) goto La8
            r14 = 71
            int r14 = r14 / 0
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageRenderer.ColorUtils(br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaBannerImageViewHolder):void");
    }

    private static SomaBannerImageViewHolder ColorUtils(ViewGroup viewGroup, IAnalytics iAnalytics) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        SomaBannerImageViewHolder.Companion companion = SomaBannerImageViewHolder.INSTANCE;
        SomaBannerImageViewHolder somaBannerImageViewHolderIsEnabledMessageCompanion = SomaBannerImageViewHolder.Companion.IsEnabledMessageCompanion(viewGroup, iAnalytics);
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 31 / 0;
        }
        return somaBannerImageViewHolderIsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
                int i = FlutterError + 123;
                ColorUtilsCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = FlutterError + 91;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaBannerImageViewHolder somaBannerImageViewHolder, SomaBannerImageVO somaBannerImageVO, SomaBannerImageRenderer somaBannerImageRenderer, SomaBannerImage somaBannerImage, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(somaBannerImageViewHolder, somaBannerImageVO, somaBannerImageRenderer, somaBannerImage, xPuzzleVO);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 63;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(SomaBannerImageViewHolder somaBannerImageViewHolder, SomaBannerImageVO somaBannerImageVO, SomaBannerImageRenderer somaBannerImageRenderer, SomaBannerImage somaBannerImage, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaBannerImageViewHolder, somaBannerImageVO, somaBannerImageRenderer, somaBannerImage, xPuzzleVO, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
