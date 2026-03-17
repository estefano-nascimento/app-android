package br.com.xpinc.stock.trading.order.presentation.view.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding;
import br.com.xpinc.stock.widget.statuschip.StatusChipView;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R.\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R.\u0010!\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0012\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R.\u0010$\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0016R.\u0010'\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010\u0012\u001a\u0004\b(\u0010\u0014\"\u0004\b)\u0010\u0016R.\u0010*\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010\u0012\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R.\u0010-\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0012\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016R*\u00100\u001a\u00020\u001a2\u0006\u0010\u0010\u001a\u00020\u001a8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R:\u00108\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001062\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u000207\u0018\u0001068\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010="}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderCard;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderCardBinding;", "binding", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderCardBinding;", "getBinding", "()Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderCardBinding;", "setBinding", "(Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderCardBinding;)V", "", "value", "statusDate", "Ljava/lang/String;", "getStatusDate", "()Ljava/lang/String;", "setStatusDate", "(Ljava/lang/String;)V", "statusText", "getStatusText", "setStatusText", "", "statusColor", "Ljava/lang/Integer;", "getStatusColor", "()Ljava/lang/Integer;", "setStatusColor", "(Ljava/lang/Integer;)V", "assetUrlImage", "getAssetUrlImage", "setAssetUrlImage", "assetSymbol", "getAssetSymbol", "setAssetSymbol", "sentPrice", "getSentPrice", "setSentPrice", "sideType", "getSideType", "setSideType", FirebaseAnalytics.Param.QUANTITY, "getQuantity", "setQuantity", "detailVisibility", "I", "getDetailVisibility", "()I", "setDetailVisibility", "(I)V", "Lkotlin/Function0;", "", "detailAction", "Lkotlin/jvm/functions/Function0;", "getDetailAction", "()Lkotlin/jvm/functions/Function0;", "setDetailAction", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderCard extends LinearLayoutCompat {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private String assetSymbol;
    private String assetUrlImage;
    private StockTradingOrderCardBinding binding;
    private Function0<Unit> detailAction;
    private int detailVisibility;
    private String quantity;
    private String sentPrice;
    private String sideType;
    private Integer statusColor;
    private String statusDate;
    private String statusText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingOrderCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 29;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 65;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.statusDate = "";
        this.statusText = "";
        this.statusColor = 0;
        this.assetSymbol = "";
        this.sentPrice = "";
        this.sideType = "";
        this.quantity = "";
        this.binding = StockTradingOrderCardBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
    }

    public final void setStatusDate(String str) {
        int i = 2 % 2;
        this.statusDate = str;
        String str2 = str;
        if (str2 != null) {
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(str2)) {
                int i4 = FlutterError + 17;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                SomaTextView somaTextView = this.binding.ToggleMessage;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ToggleMessage.setText(this.statusDate);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ToggleMessage;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
    }

    public final void setStatusText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            this.statusText = str;
            throw null;
        }
        this.statusText = str;
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            StatusChipView statusChipView = this.binding.WakelockPlusApi;
            Intrinsics.checkNotNullExpressionValue(statusChipView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{statusChipView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.WakelockPlusApi.setStatusText(this.statusText);
            return;
        }
        StatusChipView statusChipView2 = this.binding.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(statusChipView2, "");
        ExtentionsKt.FlutterError(statusChipView2);
        int i3 = FlutterError + 63;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x001b, code lost:
    
        if (br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r13) != true) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0024, code lost:
    
        if (br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r13) != false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0026, code lost:
    
        r13 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion + 43;
        br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r13 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x002f, code lost:
    
        if ((r13 % 2) == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0031, code lost:
    
        r13 = r12.binding.WakelockPlusApi;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13);
        r13 = 60 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0041, code lost:
    
        r13 = r12.binding.WakelockPlusApi;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004e, code lost:
    
        r13 = r12.binding.WakelockPlusApi;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r13}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r12.binding.WakelockPlusApi.setStatusColor(r12.statusColor);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setStatusColor(java.lang.Integer r13) {
        /*
            r12 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion
            int r1 = r1 + 61
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            r4 = 0
            if (r1 == 0) goto L1e
            r12.statusColor = r13
            boolean r13 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r13)
            r1 = 57
            int r1 = r1 / r4
            if (r13 == r2) goto L26
            goto L4e
        L1e:
            r12.statusColor = r13
            boolean r13 = br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt.ColorUtilsCompanion(r13)
            if (r13 == 0) goto L4e
        L26:
            int r13 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion
            int r13 = r13 + 43
            int r1 = r13 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r1
            int r13 = r13 % r0
            if (r13 == 0) goto L41
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r13 = r12.binding
            br.com.xpinc.stock.widget.statuschip.StatusChipView r13 = r13.WakelockPlusApi
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            android.view.View r13 = (android.view.View) r13
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13)
            r13 = 60
            int r13 = r13 / r4
            goto L4d
        L41:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r13 = r12.binding
            br.com.xpinc.stock.widget.statuschip.StatusChipView r13 = r13.WakelockPlusApi
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            android.view.View r13 = (android.view.View) r13
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r13)
        L4d:
            return
        L4e:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r13 = r12.binding
            br.com.xpinc.stock.widget.statuschip.StatusChipView r13 = r13.WakelockPlusApi
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r3)
            android.view.View r13 = (android.view.View) r13
            java.lang.Object[] r8 = new java.lang.Object[r2]
            r8[r4] = r13
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r10 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r9 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r11 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r5, r6, r7, r8, r9, r10, r11)
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r13 = r12.binding
            br.com.xpinc.stock.widget.statuschip.StatusChipView r13 = r13.WakelockPlusApi
            java.lang.Integer r0 = r12.statusColor
            r13.setStatusColor(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.setStatusColor(java.lang.Integer):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setAssetUrlImage(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion
            int r1 = r1 + 23
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L19
            r11.assetUrlImage = r12
            r1 = 55
            int r1 = r1 / r2
            if (r12 == 0) goto L96
            goto L1d
        L19:
            r11.assetUrlImage = r12
            if (r12 == 0) goto L96
        L1d:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r12 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r12 = r12.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
            android.view.View r12 = (android.view.View) r12
            r1 = 1
            java.lang.Object[] r7 = new java.lang.Object[r1]
            r7[r2] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            android.content.Context r12 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
            int r1 = br.com.xpinc.stock.widget.R.drawable.ColorUtils
            android.graphics.drawable.Drawable r12 = br.com.xpinc.stock.commons.extensions.ContextExtensionKt.FlutterError(r12, r1)
            r1 = 0
            if (r12 == 0) goto L8b
            int r2 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError
            int r2 = r2 + 23
            int r4 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            android.content.Context r0 = r11.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = br.com.xpinc.stock.widget.R.attr.WakelockPlusApiCodec
            int r0 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r0, r2)
            androidx.core.graphics.drawable.DrawableCompat.ColorUtils(r12, r0)
            com.squareup.picasso.Picasso r0 = com.squareup.picasso.Picasso.IsEnabledMessage()
            java.lang.String r2 = r11.assetUrlImage
            com.squareup.picasso.RequestCreator r0 = r0.ColorUtils(r2)
            com.squareup.picasso.RequestCreator r0 = r0.FlutterError(r12)
            com.squareup.picasso.RequestCreator r12 = r0.ColorUtilsCompanion(r12)
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r0 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r0 = r0.IsEnabledMessage
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r12.IsEnabledMessage(r0, r1)
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            goto L94
        L8b:
            int r12 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion
            int r12 = r12 + 77
            int r2 = r12 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r2
            int r12 = r12 % r0
        L94:
            if (r1 != 0) goto La5
        L96:
            r12 = r11
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard r12 = (br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard) r12
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r12 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r12 = r12.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r3)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.setAssetUrlImage(java.lang.String):void");
    }

    public final void setAssetSymbol(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.assetSymbol = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i4 = FlutterError + 31;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        int i6 = FlutterError + 65;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.FlutterError.setText(this.assetSymbol);
            return;
        }
        SomaTextView somaTextView3 = this.binding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.FlutterError.setText(this.assetSymbol);
        int i7 = 75 / 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x001e, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r12) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0025, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r12) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0027, code lost:
    
        r12 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError + 25;
        br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion = r12 % 128;
        r12 = r12 % 2;
        r12 = r11.binding.WakelockPlusApiCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r12}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r11.binding.WakelockPlusApiCompanion.setText(r11.sentPrice);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setSentPrice(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            r11.sentPrice = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            java.lang.String r1 = ""
            if (r12 == 0) goto L63
            int r2 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion
            int r2 = r2 + 51
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L21
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            r2 = 13
            int r2 = r2 / r3
            if (r12 != 0) goto L63
            goto L27
        L21:
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            if (r12 != 0) goto L63
        L27:
            int r12 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.FlutterError
            int r12 = r12 + 25
            int r2 = r12 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.ColorUtilsCompanion = r2
            int r12 = r12 % r0
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            android.view.View r12 = (android.view.View) r12
            r0 = 1
            java.lang.Object[] r7 = new java.lang.Object[r0]
            r7[r3] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            java.lang.String r0 = r11.sentPrice
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r12.setText(r0)
            return
        L63:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderCardBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.WakelockPlusApiCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard.setSentPrice(java.lang.String):void");
    }

    public final void setSideType(String str) {
        int i = 2 % 2;
        this.sideType = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = ColorUtilsCompanion + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = FlutterError + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.Messages_gKt;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.Messages_gKt.setText(this.sideType);
            return;
        }
        SomaTextView somaTextView3 = this.binding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.Messages_gKt.setText(this.sideType);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setQuantity(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 19;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.quantity = str;
            obj.hashCode();
            throw null;
        }
        this.quantity = str;
        if (str == null || !(!StringsKt.isBlank(r12))) {
            SomaTextView somaTextView = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i3 = ColorUtilsCompanion + 47;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            SomaTextView somaTextView2 = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ColorUtils.setText(this.quantity);
            return;
        }
        SomaTextView somaTextView3 = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ColorUtils.setText(this.quantity);
        obj.hashCode();
        throw null;
    }

    public final void setDetailVisibility(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 53;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.detailVisibility = i;
            this.binding.IsEnabledMessageCompanion.setVisibility(this.detailVisibility);
            throw null;
        }
        this.detailVisibility = i;
        this.binding.IsEnabledMessageCompanion.setVisibility(this.detailVisibility);
        int i4 = FlutterError + 63;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 25 / 0;
            if (function0 == null) {
                return;
            }
        } else if (function0 == null) {
            return;
        }
        int i5 = i2 + 103;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        function0.invoke();
        int i7 = ColorUtilsCompanion + 41;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
    }

    public final void setDetailAction(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.detailAction = function0;
        this.binding.ToggleMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderCard$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderCard.FlutterError(function0, view);
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 50 / 0;
                }
            }
        });
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setBinding(StockTradingOrderCardBinding stockTradingOrderCardBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderCardBinding, "");
        this.binding = stockTradingOrderCardBinding;
        if (i3 == 0) {
            int i4 = 9 / 0;
        }
    }

    public final String getStatusText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.statusText;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDate() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 55;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        String str = this.statusDate;
        int i4 = i2 + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final Integer getStatusColor() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.statusColor;
        }
        throw null;
    }

    public final String getSideType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 31;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sideType;
        int i5 = i2 + 119;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getSentPrice() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 99;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.sentPrice;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getQuantity() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.quantity;
        if (i3 == 0) {
            int i4 = 74 / 0;
        }
        return str;
    }

    public final int getDetailVisibility() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.detailVisibility;
        int i6 = i2 + 31;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        throw null;
    }

    public final Function0<Unit> getDetailAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.detailAction;
        }
        throw null;
    }

    public final StockTradingOrderCardBinding getBinding() {
        StockTradingOrderCardBinding stockTradingOrderCardBinding;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            stockTradingOrderCardBinding = this.binding;
            int i4 = 79 / 0;
        } else {
            stockTradingOrderCardBinding = this.binding;
        }
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderCardBinding;
        }
        throw null;
    }

    public final String getAssetUrlImage() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.assetUrlImage;
        int i5 = i3 + 7;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAssetSymbol() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 117;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.assetSymbol;
        int i5 = i2 + 71;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return str;
    }

    private static /* synthetic */ void IsEnabledMessage(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(function0);
            Callback.onClick_exit();
            int i4 = FlutterError + 29;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderCard(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function0, view);
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
