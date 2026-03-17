package br.com.xpinc.stock.trading.order.presentation.view.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding;
import br.com.xpinc.stock.widget.R;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R.\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R:\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R.\u0010%\u001a\u0004\u0018\u00010$2\b\u0010\u0012\u001a\u0004\u0018\u00010$8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R.\u0010+\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0014\u001a\u0004\b,\u0010\u0016\"\u0004\b-\u0010\u0018R:\u0010.\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001f\u001a\u0004\b/\u0010!\"\u0004\b0\u0010#"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderFeedbackView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderFeedbackBinding;", "binding", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderFeedbackBinding;", "getBinding", "()Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderFeedbackBinding;", "setBinding", "(Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderFeedbackBinding;)V", "", "value", "feedbackMessageTitle", "Ljava/lang/String;", "getFeedbackMessageTitle", "()Ljava/lang/String;", "setFeedbackMessageTitle", "(Ljava/lang/String;)V", "feedbackMessageDescription", "getFeedbackMessageDescription", "setFeedbackMessageDescription", "Lkotlin/Function0;", "", "feedbackMessageIconAction", "Lkotlin/jvm/functions/Function0;", "getFeedbackMessageIconAction", "()Lkotlin/jvm/functions/Function0;", "setFeedbackMessageIconAction", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/graphics/drawable/Drawable;", "feedbackIllustration", "Landroid/graphics/drawable/Drawable;", "getFeedbackIllustration", "()Landroid/graphics/drawable/Drawable;", "setFeedbackIllustration", "(Landroid/graphics/drawable/Drawable;)V", "feedbackMessageSecondaryActionText", "getFeedbackMessageSecondaryActionText", "setFeedbackMessageSecondaryActionText", "feedbackMessageSecondaryAction", "getFeedbackMessageSecondaryAction", "setFeedbackMessageSecondaryAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderFeedbackView extends ConstraintLayout {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private StockTradingOrderFeedbackBinding binding;
    private Drawable feedbackIllustration;
    private String feedbackMessageDescription;
    private Function0<Unit> feedbackMessageIconAction;
    private Function0<Unit> feedbackMessageSecondaryAction;
    private String feedbackMessageSecondaryActionText;
    private String feedbackMessageTitle;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingOrderFeedbackView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 51;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            i = R.attr.WakelockPlusApi;
            int i7 = IsEnabledMessage + 79;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            int i9 = 2 % 2;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderFeedbackView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.feedbackMessageTitle = "";
        this.feedbackMessageDescription = "";
        this.binding = StockTradingOrderFeedbackBinding.IsEnabledMessage(LayoutInflater.from(context), this);
    }

    public final void setFeedbackMessageTitle(String str) {
        int i = 2 % 2;
        this.feedbackMessageTitle = str;
        if (str != null) {
            int i2 = IsEnabledMessage + 17;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            if (!StringsKt.isBlank(r11)) {
                int i4 = ColorUtils + 33;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                SomaTextView somaTextView = this.binding.ToggleMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(somaTextView, "");
                ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
                this.binding.ToggleMessageCompanion.setText(this.feedbackMessageTitle);
                return;
            }
        }
        SomaTextView somaTextView2 = this.binding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i6 = IsEnabledMessage + 73;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021 A[PHI: r12
      0x0021: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v15 java.lang.String) binds: [B:8:0x001f, B:5:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFeedbackMessageDescription(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.ColorUtils
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.IsEnabledMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L1b
            r11.feedbackMessageDescription = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            r1 = 22
            int r1 = r1 / r3
            if (r12 == 0) goto L64
            goto L21
        L1b:
            r11.feedbackMessageDescription = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            if (r12 == 0) goto L64
        L21:
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            if (r12 == 0) goto L28
            goto L64
        L28:
            int r12 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.IsEnabledMessage
            int r12 = r12 + 23
            int r1 = r12 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.ColorUtils = r1
            int r12 = r12 % r0
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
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
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.ColorUtils
            java.lang.String r0 = r11.feedbackMessageDescription
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r12.setText(r0)
            return
        L64:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.typography.SomaTextView r12 = r12.ColorUtils
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r2)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.setFeedbackMessageDescription(java.lang.String):void");
    }

    private static final void FlutterError(StockTradingOrderFeedbackView stockTradingOrderFeedbackView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderFeedbackView, "");
            Function0<Unit> function0 = stockTradingOrderFeedbackView.feedbackMessageIconAction;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderFeedbackView, "");
        Function0<Unit> function02 = stockTradingOrderFeedbackView.feedbackMessageIconAction;
        if (function02 != null) {
            int i3 = IsEnabledMessage + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
            if (i4 != 0) {
                int i5 = 60 / 0;
            }
        }
    }

    public final void setFeedbackMessageIconAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.feedbackMessageIconAction = function0;
        this.binding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 63;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderFeedbackView.FlutterError(this.IsEnabledMessage, view);
                int i5 = ColorUtils + 17;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setFeedbackIllustration(Drawable drawable) {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.feedbackIllustration = drawable;
            obj.hashCode();
            throw null;
        }
        this.feedbackIllustration = drawable;
        StockTradingOrderFeedbackBinding stockTradingOrderFeedbackBinding = this.binding;
        if (drawable == null) {
            AppCompatImageView appCompatImageView = stockTradingOrderFeedbackBinding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.FlutterError(appCompatImageView);
            AppCompatImageView appCompatImageView2 = stockTradingOrderFeedbackBinding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            return;
        }
        AppCompatImageView appCompatImageView3 = stockTradingOrderFeedbackBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        stockTradingOrderFeedbackBinding.ColorUtilsCompanion.setImageDrawable(this.feedbackIllustration);
        AppCompatImageView appCompatImageView4 = stockTradingOrderFeedbackBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "");
        ExtentionsKt.FlutterError(appCompatImageView4);
        int i3 = ColorUtils + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r12) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        r12 = r11.binding.IsEnabledMessageCompanion;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r12}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r11.binding.IsEnabledMessageCompanion.setText(r11.feedbackMessageSecondaryActionText);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r12) == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFeedbackMessageSecondaryActionText(java.lang.String r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            r11.feedbackMessageSecondaryActionText = r12
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            java.lang.String r1 = ""
            if (r12 == 0) goto L59
            int r2 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.ColorUtils
            int r2 = r2 + 53
            int r3 = r2 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.IsEnabledMessage = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 != 0) goto L20
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            r2 = 7
            int r2 = r2 / r3
            if (r12 != 0) goto L59
            goto L26
        L20:
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            if (r12 != 0) goto L59
        L26:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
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
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
            java.lang.String r0 = r11.feedbackMessageSecondaryActionText
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r12.setText(r0)
            return
        L59:
            br.com.xpinc.stock.trading.order.databinding.StockTradingOrderFeedbackBinding r12 = r11.binding
            com.xpinc.soma.buttons.SomaButton r12 = r12.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r1)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            int r12 = br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.IsEnabledMessage
            int r12 = r12 + 31
            int r1 = r12 % 128
            br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.ColorUtils = r1
            int r12 = r12 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView.setFeedbackMessageSecondaryActionText(java.lang.String):void");
    }

    private static final void ColorUtilsCompanion(StockTradingOrderFeedbackView stockTradingOrderFeedbackView) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderFeedbackView, "");
            Function0<Unit> function0 = stockTradingOrderFeedbackView.feedbackMessageSecondaryAction;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderFeedbackView, "");
        Function0<Unit> function02 = stockTradingOrderFeedbackView.feedbackMessageSecondaryAction;
        if (function02 != null) {
            function02.invoke();
        }
        int i3 = IsEnabledMessage + 101;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setFeedbackMessageSecondaryAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.feedbackMessageSecondaryAction = function0;
        this.binding.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderFeedbackView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderFeedbackView.ColorUtilsCompanion(this.IsEnabledMessage, view);
                if (i4 == 0) {
                    throw null;
                }
            }
        });
        int i2 = IsEnabledMessage + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setBinding(StockTradingOrderFeedbackBinding stockTradingOrderFeedbackBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 107;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderFeedbackBinding, "");
        this.binding = stockTradingOrderFeedbackBinding;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFeedbackMessageTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.feedbackMessageTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFeedbackMessageSecondaryActionText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.feedbackMessageSecondaryActionText;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Function0<Unit> getFeedbackMessageSecondaryAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.feedbackMessageSecondaryAction;
        }
        throw null;
    }

    public final Function0<Unit> getFeedbackMessageIconAction() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Function0<Unit> function0 = this.feedbackMessageIconAction;
        int i4 = i2 + 91;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return function0;
        }
        obj.hashCode();
        throw null;
    }

    public final String getFeedbackMessageDescription() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 3;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.feedbackMessageDescription;
        int i5 = i2 + 99;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final Drawable getFeedbackIllustration() {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        Drawable drawable = this.feedbackIllustration;
        int i4 = i3 + 15;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return drawable;
        }
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderFeedbackBinding getBinding() {
        StockTradingOrderFeedbackBinding stockTradingOrderFeedbackBinding;
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            stockTradingOrderFeedbackBinding = this.binding;
            int i4 = 10 / 0;
        } else {
            stockTradingOrderFeedbackBinding = this.binding;
        }
        int i5 = i3 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderFeedbackBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtils(StockTradingOrderFeedbackView stockTradingOrderFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtilsCompanion(stockTradingOrderFeedbackView);
                Callback.onClick_exit();
                int i4 = 85 / 0;
            } else {
                ColorUtilsCompanion(stockTradingOrderFeedbackView);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(StockTradingOrderFeedbackView stockTradingOrderFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                FlutterError(stockTradingOrderFeedbackView);
                Callback.onClick_exit();
                int i4 = 78 / 0;
            } else {
                FlutterError(stockTradingOrderFeedbackView);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderFeedbackView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderFeedbackView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(StockTradingOrderFeedbackView stockTradingOrderFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(stockTradingOrderFeedbackView, view);
        int i4 = ColorUtils + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingOrderFeedbackView stockTradingOrderFeedbackView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stockTradingOrderFeedbackView, view);
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
