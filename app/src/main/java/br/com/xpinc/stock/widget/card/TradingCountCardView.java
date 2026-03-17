package br.com.xpinc.stock.widget.card;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.databinding.TradingCountCardBinding;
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
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR.\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u001e8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R:\u0010'\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,"}, d2 = {"Lbr/com/xpinc/stock/widget/card/TradingCountCardView;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/databinding/TradingCountCardBinding;", "binding", "Lbr/com/xpinc/stock/widget/databinding/TradingCountCardBinding;", "getBinding", "()Lbr/com/xpinc/stock/widget/databinding/TradingCountCardBinding;", "setBinding", "(Lbr/com/xpinc/stock/widget/databinding/TradingCountCardBinding;)V", "", "value", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "", "count", "Ljava/lang/Integer;", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "", "hasDetail", "Ljava/lang/Boolean;", "getHasDetail", "()Ljava/lang/Boolean;", "setHasDetail", "(Ljava/lang/Boolean;)V", "Lkotlin/Function0;", "", "clickAction", "Lkotlin/jvm/functions/Function0;", "getClickAction", "()Lkotlin/jvm/functions/Function0;", "setClickAction", "(Lkotlin/jvm/functions/Function0;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TradingCountCardView extends LinearLayoutCompat {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private TradingCountCardBinding binding;
    private Function0<Unit> clickAction;
    private Integer count;
    private Boolean hasDetail;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TradingCountCardView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 55;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i3 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TradingCountCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.title = "";
        this.hasDetail = Boolean.TRUE;
        this.binding = TradingCountCardBinding.ColorUtils(LayoutInflater.from(context), this);
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        this.title = str;
        String str2 = str;
        Object obj = null;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = ColorUtils + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i3 = ColorUtils + 61;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            SomaTextView somaTextView2 = this.binding.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ColorUtilsCompanion.setText(this.title);
            return;
        }
        SomaTextView somaTextView3 = this.binding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ColorUtilsCompanion.setText(this.title);
        obj.hashCode();
        throw null;
    }

    public final void setCount(Integer num) {
        int i = 2 % 2;
        this.count = num;
        if (num != null) {
            int i2 = FlutterError + 75;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            SomaTextView somaTextView = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.ColorUtils.setText(String.valueOf(this.count));
            return;
        }
        SomaTextView somaTextView2 = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.FlutterError(somaTextView2);
        int i4 = ColorUtils + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0059, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x005a, code lost:
    
        r12 = br.com.xpinc.stock.widget.card.TradingCountCardView.FlutterError + 101;
        br.com.xpinc.stock.widget.card.TradingCountCardView.ColorUtils = r12 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0063, code lost:
    
        if ((r12 % 2) != 0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0065, code lost:
    
        r12 = r11.binding.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
    
        r12 = r11.binding.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12);
        r12 = null;
        r12.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0082, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x001d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r12, java.lang.Boolean.FALSE) != false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r12, java.lang.Boolean.FALSE) != true) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        r12 = r11.binding.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
        br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new java.lang.Object[]{r12}, -178984740, com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        r12 = br.com.xpinc.stock.widget.card.TradingCountCardView.ColorUtils + 29;
        br.com.xpinc.stock.widget.card.TradingCountCardView.FlutterError = r12 % 128;
        r12 = r12 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setHasDetail(java.lang.Boolean r12) {
        /*
            r11 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.card.TradingCountCardView.ColorUtils
            int r1 = r1 + 81
            int r2 = r1 % 128
            br.com.xpinc.stock.widget.card.TradingCountCardView.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            r3 = 0
            java.lang.String r4 = ""
            if (r1 != 0) goto L20
            r11.hasDetail = r12
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            r1 = 39
            int r1 = r1 / r3
            if (r12 == 0) goto L2a
            goto L5a
        L20:
            r11.hasDetail = r12
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            boolean r12 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            if (r12 == r2) goto L5a
        L2a:
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding r12 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r12 = r12.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            java.lang.Object[] r7 = new java.lang.Object[r2]
            r7[r3] = r12
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r4 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r5 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r9 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r8 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r10 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r4, r5, r6, r7, r8, r9, r10)
            int r12 = br.com.xpinc.stock.widget.card.TradingCountCardView.ColorUtils
            int r12 = r12 + 29
            int r1 = r12 % 128
            br.com.xpinc.stock.widget.card.TradingCountCardView.FlutterError = r1
            int r12 = r12 % r0
            return
        L5a:
            int r12 = br.com.xpinc.stock.widget.card.TradingCountCardView.FlutterError
            int r12 = r12 + 101
            int r1 = r12 % 128
            br.com.xpinc.stock.widget.card.TradingCountCardView.ColorUtils = r1
            int r12 = r12 % r0
            if (r12 != 0) goto L72
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding r12 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r12 = r12.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            return
        L72:
            br.com.xpinc.stock.widget.databinding.TradingCountCardBinding r12 = r11.binding
            androidx.appcompat.widget.AppCompatImageView r12 = r12.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r4)
            android.view.View r12 = (android.view.View) r12
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r12)
            r12 = 0
            r12.hashCode()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.card.TradingCountCardView.setHasDetail(java.lang.Boolean):void");
    }

    private static final void IsEnabledMessage(TradingCountCardView tradingCountCardView) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(tradingCountCardView, "");
            Function0<Unit> function0 = tradingCountCardView.clickAction;
            throw null;
        }
        Intrinsics.checkNotNullParameter(tradingCountCardView, "");
        Function0<Unit> function02 = tradingCountCardView.clickAction;
        if (function02 != null) {
            function02.invoke();
        }
        int i3 = ColorUtils + 49;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 15 / 0;
        }
    }

    public final void setClickAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.clickAction = function0;
        this.binding.ColorUtils().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.card.TradingCountCardView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 37;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    TradingCountCardView.FlutterError(this.ColorUtils, view);
                    obj.hashCode();
                    throw null;
                }
                TradingCountCardView.FlutterError(this.ColorUtils, view);
                int i4 = FlutterError + 7;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setBinding(TradingCountCardBinding tradingCountCardBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tradingCountCardBinding, "");
        this.binding = tradingCountCardBinding;
        if (i3 != 0) {
            int i4 = 20 / 0;
        }
        int i5 = FlutterError + 75;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 37;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 30 / 0;
        }
        return str;
    }

    public final Boolean getHasDetail() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.hasDetail;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Integer getCount() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Integer num = this.count;
        int i4 = i2 + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public final Function0<Unit> getClickAction() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.clickAction;
        int i5 = i3 + 65;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    public final TradingCountCardBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 45;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        TradingCountCardBinding tradingCountCardBinding = this.binding;
        int i5 = i2 + 85;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return tradingCountCardBinding;
    }

    private static /* synthetic */ void IsEnabledMessage(TradingCountCardView tradingCountCardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(tradingCountCardView);
            Callback.onClick_exit();
            int i4 = ColorUtils + 63;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TradingCountCardView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(TradingCountCardView tradingCountCardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(tradingCountCardView, view);
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }
}
