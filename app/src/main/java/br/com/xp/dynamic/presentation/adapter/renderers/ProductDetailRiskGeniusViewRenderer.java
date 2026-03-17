package br.com.xp.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView;
import br.com.xp.dynamic.data.model.SimpleVO;
import br.com.xp.dynamic.domain.ActionControl;
import br.com.xp.dynamic.domain.DynamicComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailRiskGeniusViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ViewRenderer;", "Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailRiskGeniusViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "actionControl", "<init>", "(Lbr/com/xp/dynamic/domain/ActionControl;)V", "Lbr/com/xp/dynamic/data/model/SimpleVO;", "model", "holder", "", "isHidden", "", "position", "", "bindView", "(Lbr/com/xp/dynamic/data/model/SimpleVO;Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailRiskGeniusViewHolder;ZI)V", "Landroid/view/ViewGroup;", "parent", "createViewHolder", "(Landroid/view/ViewGroup;)Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductDetailRiskGeniusViewHolder;", "Lbr/com/xp/dynamic/domain/ActionControl;", "getActionControl", "()Lbr/com/xp/dynamic/domain/ActionControl;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductDetailRiskGeniusViewRenderer extends ViewRenderer<ProductDetailRiskGeniusViewHolder> {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ActionControl actionControl;

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ void bindView(SimpleVO simpleVO, RecyclerView.ViewHolder viewHolder, boolean z, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        bindView(simpleVO, (ProductDetailRiskGeniusViewHolder) viewHolder, z, i);
        int i5 = IsEnabledMessageCompanion + 63;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder createViewHolder(ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ProductDetailRiskGeniusViewHolder productDetailRiskGeniusViewHolderCreateViewHolder = createViewHolder(viewGroup);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return productDetailRiskGeniusViewHolderCreateViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductDetailRiskGeniusViewRenderer(ActionControl actionControl) {
        super(DynamicComponent.RISKGENIUS.getType());
        Intrinsics.checkNotNullParameter(actionControl, "");
        this.actionControl = actionControl;
    }

    @Override // br.com.xp.dynamic.presentation.adapter.renderers.ViewRenderer
    public final ProductDetailRiskGeniusViewHolder createViewHolder(ViewGroup parent) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(parent, "");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        XPDynamicProductRiskGeniusView xPDynamicProductRiskGeniusView = new XPDynamicProductRiskGeniusView(context, null, 2, null);
        xPDynamicProductRiskGeniusView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        ProductDetailRiskGeniusViewHolder productDetailRiskGeniusViewHolder = new ProductDetailRiskGeniusViewHolder(xPDynamicProductRiskGeniusView);
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return productDetailRiskGeniusViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindView(br.com.xp.dynamic.data.model.SimpleVO r8, br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewHolder r9, boolean r10, int r11) {
        /*
            r7 = this;
            java.lang.String r10 = ""
            r11 = 2
            int r0 = r11 % r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r10)
            java.lang.Object r8 = r8.getValue()
            com.fasterxml.jackson.databind.ObjectMapper r0 = new com.fasterxml.jackson.databind.ObjectMapper
            r0.<init>()
            java.lang.Class<br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo> r1 = br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo.class
            java.lang.Object r8 = r0.convertValue(r8, r1)
            if (r8 == 0) goto Lbc
            br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo r8 = (br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo) r8
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r0 = r9.getItem()
            br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding r0 = r0.getBinding()
            r0.ColorUtilsCompanion(r8)
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r0 = r9.getItem()
            br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding r0 = r0.getBinding()
            java.lang.String r1 = r8.getRiskLevel()
            if (r1 == 0) goto L48
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r2 = r9.getItem()
            android.content.res.Resources r2 = r2.getResources()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r10)
            java.lang.String r1 = com.xpinc.soma.utils.ResourcesExtensionKt.IsEnabledMessageCompanion(r2, r1)
            if (r1 != 0) goto L55
        L48:
            java.lang.String r1 = r8.getColor()
            int r2 = br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewRenderer.IsEnabledMessageCompanion
            int r2 = r2 + 55
            int r3 = r2 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewRenderer.IsEnabledMessage = r3
            int r2 = r2 % r11
        L55:
            r0.ColorUtils(r1)
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r0 = r9.getItem()
            br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding r0 = r0.getBinding()
            br.com.xp.dynamic.domain.ActionControl r1 = r7.actionControl
            r0.FlutterError(r1)
            java.lang.String r8 = r8.getBody()
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            int r8 = r8.length()
            if (r8 != 0) goto L8d
            int r8 = br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewRenderer.IsEnabledMessage
            int r8 = r8 + 105
            int r0 = r8 % 128
            br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewRenderer.IsEnabledMessageCompanion = r0
            int r8 = r8 % r11
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r8 = r9.getItem()
            br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding r8 = r8.getBinding()
            android.widget.TextView r8 = r8.ToggleMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r10)
            android.view.View r8 = (android.view.View) r8
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r8)
            return
        L8d:
            br.com.xp.dynamic.component.XPDynamicProductRiskGeniusView r8 = r9.getItem()
            br.com.xp.dynamic.databinding.ViewDynamicProductRiskGeniusBinding r8 = r8.getBinding()
            android.widget.TextView r8 = r8.ToggleMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r10)
            android.view.View r8 = (android.view.View) r8
            r9 = 1
            java.lang.Object[] r3 = new java.lang.Object[r9]
            r9 = 0
            r3[r9] = r8
            int r2 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r0 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r1 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r4 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r6 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r0, r1, r2, r3, r4, r5, r6)
            return
        Lbc:
            java.lang.NullPointerException r8 = new java.lang.NullPointerException
            java.lang.String r9 = "null cannot be cast to non-null type br.com.xp.dynamic.data.model.ProductDetailRiskGeniusDisclaimerVo"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewRenderer.bindView(br.com.xp.dynamic.data.model.SimpleVO, br.com.xp.dynamic.presentation.adapter.renderers.ProductDetailRiskGeniusViewHolder, boolean, int):void");
    }

    public final ActionControl getActionControl() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ActionControl actionControl = this.actionControl;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return actionControl;
        }
        throw null;
    }
}
