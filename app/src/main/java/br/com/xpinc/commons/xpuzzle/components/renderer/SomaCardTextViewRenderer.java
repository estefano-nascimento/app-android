package br.com.xpinc.commons.xpuzzle.components.renderer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.commons.xpuzzle.components.R;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0;
import br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleState;
import br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO;
import br.com.xpinc.commons.xpuzzle.dynamic.renderer.ActionViewRenderer;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel;
import br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction;
import br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.cards.SomaCardText;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJK\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00102*\u0010\t\u001a&\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0013\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011j\u0004\u0018\u0001`\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardTextViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/dynamic/renderer/ActionViewRenderer;", "Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardTextViewHolder;", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;", "p0", "p1", "", "p2", "", "p3", "", "ColorUtils", "(Lbr/com/xpinc/commons/xpuzzle/dynamic/model/XPuzzleVO;Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardTextViewHolder;)V", "Landroid/view/ViewGroup;", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/RequestContent;", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;Lkotlin/jvm/functions/Function2;)Lbr/com/xpinc/commons/xpuzzle/components/renderer/SomaCardTextViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaCardTextViewRenderer extends ActionViewRenderer<SomaCardTextViewHolder> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i3;
        int i9 = (~(i7 | i8)) | (~(i8 | i4));
        int i10 = ~i4;
        int i11 = i9 | (~(i10 | i6 | i3));
        int i12 = i6 | i3;
        int i13 = i10 | i12;
        int i14 = (~(i4 | i6)) | (~i12);
        int i15 = i6 + i3 + i + (1068639271 * i5) + ((-1919980423) * i2);
        int i16 = i15 * i15;
        int i17 = ((i6 * 1648758371) - 594280448) + (1648758371 * i3) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i) + ((-1693188096) * i5) + (611057664 * i2) + ((-810221568) * i16);
        int i18 = (i6 * 982247175) + 1844138806 + (i3 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i * 982246413) + (i5 * 1533776379) + (i2 * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        if (i19 == 1) {
            return ColorUtilsCompanion(objArr);
        }
        if (i19 != 2) {
            return IsEnabledMessage(objArr);
        }
        ViewGroup viewGroup = (ViewGroup) objArr[0];
        IAnalytics iAnalytics = (IAnalytics) objArr[1];
        Function2 function2 = (Function2) objArr[2];
        int i20 = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        int iColorUtils = (int) ContextExtensionKt.ColorUtils(context, R.attr.IsEnabledMessageCompanion);
        Context context2 = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        SomaCardText somaCardText = new SomaCardText(context2, null, 0, 0, 14, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(iColorUtils, 0, iColorUtils, 0);
        somaCardText.setLayoutParams(layoutParams);
        SomaCardTextViewHolder somaCardTextViewHolder = new SomaCardTextViewHolder(somaCardText, function2, iAnalytics);
        int i21 = ColorUtils + 7;
        IsEnabledMessage = i21 % 128;
        int i22 = i21 % 2;
        return somaCardTextViewHolder;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ RecyclerView.ViewHolder ColorUtilsCompanion(ViewGroup viewGroup, IAnalytics iAnalytics, Function2 function2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        ColorUtils = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[3];
        if (i2 % 2 != 0) {
            objArr[0] = viewGroup;
            objArr[1] = iAnalytics;
            objArr[2] = function2;
            int iColorUtils = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
            throw null;
        }
        objArr[0] = viewGroup;
        objArr[1] = iAnalytics;
        objArr[2] = function2;
        int iColorUtils2 = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
        SomaCardTextViewHolder somaCardTextViewHolder = (SomaCardTextViewHolder) FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1429206711, objArr, iColorUtils2, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1429206709);
        int i3 = IsEnabledMessage + 37;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return somaCardTextViewHolder;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.commons.xpuzzle.dynamic.renderer.ViewRenderer
    public final /* synthetic */ void ColorUtilsCompanion(XPuzzleVO xPuzzleVO, RecyclerView.ViewHolder viewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        SomaCardTextViewHolder somaCardTextViewHolder = (SomaCardTextViewHolder) viewHolder;
        Object[] objArr = new Object[3];
        if (i2 % 2 == 0) {
            objArr[0] = this;
            objArr[1] = xPuzzleVO;
            objArr[2] = somaCardTextViewHolder;
            int iColorUtils = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
            FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1465153973, objArr, iColorUtils, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1465153973);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        objArr[0] = this;
        objArr[1] = xPuzzleVO;
        objArr[2] = somaCardTextViewHolder;
        int iColorUtils2 = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
        FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1465153973, objArr, iColorUtils2, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1465153973);
        int i3 = ColorUtils + 81;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public SomaCardTextViewRenderer() {
        super("SomaCardText");
    }

    private static final Unit FlutterError(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO) {
        AnalyticsUserInteraction userAction;
        SomaCardTextButtonV0 secondaryButton;
        SomaCardTextButtonV0 secondaryButton2;
        AnalyticsModel analyticsModel;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaCardTextViewHolder, "");
        Intrinsics.checkNotNullParameter(somaCardTextViewRenderer, "");
        Intrinsics.checkNotNullParameter(somaCardText, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        IAnalytics iAnalyticsIsEnabledMessageCompanion = somaCardTextViewHolder.IsEnabledMessageCompanion();
        String action = null;
        if (somaCardTextVO == null || (secondaryButton2 = somaCardTextVO.getSecondaryButton()) == null || (analyticsModel = secondaryButton2.getAnalyticsModel()) == null) {
            int i2 = IsEnabledMessage + 101;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            userAction = null;
        } else {
            int i4 = ColorUtils + 25;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            userAction = analyticsModel.getUserAction();
        }
        AnalyticsExtensionsKt.IsEnabledMessageCompanion(iAnalyticsIsEnabledMessageCompanion, userAction);
        Context context = somaCardText.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        if (somaCardTextVO != null && (secondaryButton = somaCardTextVO.getSecondaryButton()) != null) {
            action = secondaryButton.getAction();
        }
        somaCardTextViewRenderer.ColorUtils(context, action, xPuzzleVO.getTag());
        Unit unit = Unit.INSTANCE;
        int i6 = ColorUtils + 37;
        IsEnabledMessage = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034 A[PHI: r3
      0x0034: PHI (r3v6 br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0) = 
      (r3v5 br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0)
      (r3v9 br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0)
     binds: [B:10:0x0032, B:7:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder r5, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO r6, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer r7, com.xpinc.soma.cards.SomaCardText r8, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r5 = r5.IsEnabledMessageCompanion()
            r2 = 0
            if (r6 == 0) goto L3f
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage
            int r3 = r3 + 37
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L2e
            br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0 r3 = r6.getLeftGhostButton()
            r4 = 12
            int r4 = r4 / 0
            if (r3 == 0) goto L3f
            goto L34
        L2e:
            br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0 r3 = r6.getLeftGhostButton()
            if (r3 == 0) goto L3f
        L34:
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r3.getAnalyticsModel()
            if (r3 == 0) goto L3f
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r3 = r3.getUserAction()
            goto L40
        L3f:
            r3 = r2
        L40:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r5, r3)
            android.content.Context r5 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r1)
            if (r6 == 0) goto L6f
            int r8 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils
            int r8 = r8 + 65
            int r1 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage = r1
            int r8 = r8 % r0
            br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0 r6 = r6.getLeftGhostButton()
            if (r6 == 0) goto L6f
            int r8 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage
            int r8 = r8 + 57
            int r1 = r8 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils = r1
            int r8 = r8 % r0
            if (r8 != 0) goto L6b
            java.lang.String r2 = r6.getAction()
            goto L6f
        L6b:
            r6.getAction()
            throw r2
        L6f:
            java.lang.String r6 = r9.getTag()
            r7.ColorUtils(r5, r2, r6)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessageCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer, com.xpinc.soma.cards.SomaCardText, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApiCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder r6, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO r7, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer r8, com.xpinc.soma.cards.SomaCardText r9, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r6 = r6.IsEnabledMessageCompanion()
            r2 = 0
            if (r7 == 0) goto L44
            br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0 r3 = r7.getRightGhostButton()
            if (r3 == 0) goto L44
            int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage
            int r4 = r4 + 45
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils = r5
            int r4 = r4 % r0
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r3.getAnalyticsModel()
            if (r3 == 0) goto L44
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r3 = r3.getUserAction()
            int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils
            int r4 = r4 + 91
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage = r5
            int r4 = r4 % r0
            goto L45
        L44:
            r3 = r2
        L45:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r6, r3)
            android.content.Context r6 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            if (r7 == 0) goto L5b
            br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextButtonV0 r7 = r7.getRightGhostButton()
            if (r7 == 0) goto L5b
            java.lang.String r2 = r7.getAction()
        L5b:
            java.lang.String r7 = r10.getTag()
            r8.ColorUtils(r6, r2, r7)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.WakelockPlusApiCompanion(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer, com.xpinc.soma.cards.SomaCardText, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void Messages_gKt(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder r6, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO r7, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer r8, com.xpinc.soma.cards.SomaCardText r9, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            br.com.xpinc.mobile.commons.analytics.IAnalytics r6 = r6.IsEnabledMessageCompanion()
            r2 = 0
            if (r7 == 0) goto L3b
            int r3 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils
            int r3 = r3 + 27
            int r4 = r3 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage = r4
            int r3 = r3 % r0
            if (r3 == 0) goto L37
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsModel r3 = r7.getAnalyticsModel()
            if (r3 == 0) goto L3b
            br.com.xpinc.mobile.commons.dynamic.data.model.AnalyticsUserInteraction r3 = r3.getUserAction()
            int r4 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage
            int r4 = r4 + 23
            int r5 = r4 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils = r5
            int r4 = r4 % r0
            goto L3c
        L37:
            r7.getAnalyticsModel()
            throw r2
        L3b:
            r3 = r2
        L3c:
            br.com.xpinc.mobile.commons.dynamic.extensions.AnalyticsExtensionsKt.IsEnabledMessageCompanion(r6, r3)
            android.content.Context r6 = r9.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r1)
            if (r7 == 0) goto L55
            int r9 = br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.ColorUtils
            int r9 = r9 + 45
            int r1 = r9 % 128
            br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage = r1
            int r9 = r9 % r0
            java.lang.String r2 = r7.getAction()
        L55:
            java.lang.String r7 = r10.getTag()
            r8.ColorUtils(r6, r2, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.Messages_gKt(br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewHolder, br.com.xpinc.commons.xpuzzle.components.model.SomaCardTextVO, br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer, com.xpinc.soma.cards.SomaCardText, br.com.xpinc.commons.xpuzzle.dynamic.model.XPuzzleVO):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r15) {
        /*
            Method dump skipped, instruction units count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.xpuzzle.components.renderer.SomaCardTextViewRenderer.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaCardTextViewHolder somaCardTextViewHolder = (SomaCardTextViewHolder) objArr[0];
        XPuzzleVO xPuzzleVO = (XPuzzleVO) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        String str = "";
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(somaCardTextViewHolder, "");
            Intrinsics.checkNotNullParameter(xPuzzleVO, "");
            somaCardTextViewHolder.ColorUtils();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaCardTextViewHolder, "");
        Intrinsics.checkNotNullParameter(xPuzzleVO, "");
        Function2<String, String, Unit> function2ColorUtils = somaCardTextViewHolder.ColorUtils();
        if (function2ColorUtils != null) {
            String id = xPuzzleVO.getId();
            String path = xPuzzleVO.getPath();
            if (path == null) {
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
            } else {
                str = path;
            }
            function2ColorUtils.invoke(id, str);
        }
        return null;
    }

    private static SomaCardTextViewHolder IsEnabledMessageCompanion(ViewGroup p0, IAnalytics p1, Function2<? super String, ? super String, Unit> p2) {
        return (SomaCardTextViewHolder) FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1429206711, new Object[]{p0, p1, p2}, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1429206709);
    }

    private void ColorUtils(XPuzzleVO xPuzzleVO, SomaCardTextViewHolder somaCardTextViewHolder) {
        int iColorUtils = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
        FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1465153973, new Object[]{this, xPuzzleVO, somaCardTextViewHolder}, iColorUtils, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1465153973);
    }

    private static /* synthetic */ void FlutterError(SomaCardTextViewHolder somaCardTextViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                int iColorUtils = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
                FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1309093840, new Object[]{somaCardTextViewHolder, xPuzzleVO}, iColorUtils, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1309093841);
                Callback.onClick_exit();
                return;
            }
            int iColorUtils2 = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
            FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1309093840, new Object[]{somaCardTextViewHolder, xPuzzleVO}, iColorUtils2, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1309093841);
            Callback.onClick_exit();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                Messages_gKt(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO);
            } else {
                Messages_gKt(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    private static final void IsEnabledMessageCompanion(SomaCardTextViewHolder somaCardTextViewHolder, XPuzzleVO xPuzzleVO) {
        int iColorUtils = DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils();
        FlutterError(DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), -1309093840, new Object[]{somaCardTextViewHolder, xPuzzleVO}, iColorUtils, DaggerAppComponent.MainActivitySubcomponentImpl.InvestmentAccountHomeWithoutActivationFragmentSubcomponentImpl.ColorUtils(), 1309093841);
    }

    public static /* synthetic */ Unit ColorUtils(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO);
        int i4 = IsEnabledMessage + 73;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 76 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardTextViewHolder somaCardTextViewHolder, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(somaCardTextViewHolder, xPuzzleVO, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 101;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[XPuzzleState.values().length];
            try {
                iArr[XPuzzleState.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[XPuzzleState.STATIC.ordinal()] = 2;
                int i = ColorUtils + 121;
                FlutterError = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[XPuzzleState.LOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[XPuzzleState.ERROR.ordinal()] = 4;
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 2 % 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO);
        int i4 = IsEnabledMessage + 65;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaCardTextViewHolder somaCardTextViewHolder, SomaCardTextVO somaCardTextVO, SomaCardTextViewRenderer somaCardTextViewRenderer, SomaCardText somaCardText, XPuzzleVO xPuzzleVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaCardTextViewHolder, somaCardTextVO, somaCardTextViewRenderer, somaCardText, xPuzzleVO);
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
