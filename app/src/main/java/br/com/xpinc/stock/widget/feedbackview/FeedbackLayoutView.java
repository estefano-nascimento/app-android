package br.com.xpinc.stock.widget.feedbackview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.mobile.soma.base.R;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDialogInfoUIModel;
import br.com.xpinc.stock.widget.databinding.FeedbackViewComponentBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u00010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R.\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR.\u0010\u001b\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR.\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u000eR:\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010#8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010\r\u001a\u00020\u00068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\r\u0010,R\u001b\u0010-\u001a\u00020\u00068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b\u0010\u0010,R\u001b\u0010\u0010\u001a\u00020\u00068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b-\u0010+\u001a\u0004\b-\u0010,R\u001b\u0010*\u001a\u00020\u00068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b.\u0010+\u001a\u0004\b\u0012\u0010,R\u001b\u0010/\u001a\u00020\u00068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b*\u0010,"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "p0", "Landroid/util/AttributeSet;", "p1", "", "p2", "p3", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;IB)V", "Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView$State;", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView$State;)V", "Lbr/com/xpinc/stock/widget/databinding/FeedbackViewComponentBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/FeedbackViewComponentBinding;", "ColorUtilsCompanion", "", "value", "feedbackMessageTitle", "Ljava/lang/String;", "getFeedbackMessageTitle", "()Ljava/lang/String;", "setFeedbackMessageTitle", "(Ljava/lang/String;)V", "feedbackMessageSubtitle", "getFeedbackMessageSubtitle", "setFeedbackMessageSubtitle", "feedbackMessageState", "Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView$State;", "getFeedbackMessageState", "()Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView$State;", "setFeedbackMessageState", "Lkotlin/Function0;", "feedbackMessageIconAction", "Lkotlin/jvm/functions/Function0;", "getFeedbackMessageIconAction", "()Lkotlin/jvm/functions/Function0;", "setFeedbackMessageIconAction", "(Lkotlin/jvm/functions/Function0;)V", "ColorUtils", "Lkotlin/Lazy;", "()I", "IsEnabledMessageCompanion", "ToggleMessageCompanion", "ToggleMessage", "State"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeedbackLayoutView extends ConstraintLayout {
    private static int ToggleMessage = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FeedbackViewComponentBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;
    private Function0<Unit> feedbackMessageIconAction;
    private State feedbackMessageState;
    private String feedbackMessageSubtitle;
    private String feedbackMessageTitle;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FeedbackLayoutView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i3 & 2) != 0) {
            int i4 = WakelockPlusApi + 113;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        if ((i3 & 4) != 0) {
            int i7 = WakelockPlusApi + 91;
            ToggleMessage = i7 % 128;
            int i8 = i7 % 2;
            i = 0;
        }
        this(context, attributeSet, i, (byte) 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private FeedbackLayoutView(final Context context, AttributeSet attributeSet, int i, byte b) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = FeedbackViewComponentBinding.FlutterError(LayoutInflater.from(context), this);
        this.feedbackMessageTitle = "";
        this.feedbackMessageSubtitle = "";
        this.FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int iFlutterError = FeedbackLayoutView.FlutterError(context);
                if (i4 != 0) {
                    return Integer.valueOf(iFlutterError);
                }
                Integer.valueOf(iFlutterError);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 17;
                ColorUtils = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    Integer.valueOf(((Integer) FeedbackLayoutView.IsEnabledMessage(-955211074, 955211074, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{context}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue());
                    throw null;
                }
                Integer numValueOf = Integer.valueOf(((Integer) FeedbackLayoutView.IsEnabledMessage(-955211074, 955211074, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{context}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue());
                int i4 = ColorUtils + 27;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return numValueOf;
                }
                obj.hashCode();
                throw null;
            }
        });
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Integer numValueOf = Integer.valueOf(FeedbackLayoutView.IsEnabledMessage(context));
                int i5 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return numValueOf;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                int iColorUtilsCompanion = FeedbackLayoutView.ColorUtilsCompanion(context);
                if (i4 == 0) {
                    return Integer.valueOf(iColorUtilsCompanion);
                }
                Integer.valueOf(iColorUtilsCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        this.ToggleMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Integer numValueOf;
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    numValueOf = Integer.valueOf(FeedbackLayoutView.IsEnabledMessageCompanion(context));
                    int i4 = 73 / 0;
                } else {
                    numValueOf = Integer.valueOf(FeedbackLayoutView.IsEnabledMessageCompanion(context));
                }
                int i5 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return numValueOf;
            }
        });
    }

    public final void setFeedbackMessageTitle(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.feedbackMessageTitle = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.ColorUtilsCompanion.ColorUtilsCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        SomaTextView somaTextView2 = this.ColorUtilsCompanion.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ViewExtentionKt.FlutterError(somaTextView2);
        this.ColorUtilsCompanion.ColorUtilsCompanion.setText(this.feedbackMessageTitle);
        int i4 = ToggleMessage + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r6) == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        r6 = r5.ColorUtilsCompanion.IsEnabledMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, "");
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6);
        r5.ColorUtilsCompanion.IsEnabledMessage.setText(r5.feedbackMessageSubtitle);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (kotlin.text.StringsKt.isBlank(r6) == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setFeedbackMessageSubtitle(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView.WakelockPlusApi
            int r2 = r1 + 11
            int r3 = r2 % 128
            br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView.ToggleMessage = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L54
            r5.feedbackMessageSubtitle = r6
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            java.lang.String r2 = ""
            if (r6 == 0) goto L47
            r3 = 49
            int r1 = r1 + r3
            int r4 = r1 % 128
            br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView.ToggleMessage = r4
            int r1 = r1 % r0
            if (r1 != 0) goto L29
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)
            int r3 = r3 / 0
            if (r6 != 0) goto L47
            goto L2f
        L29:
            boolean r6 = kotlin.text.StringsKt.isBlank(r6)
            if (r6 != 0) goto L47
        L2f:
            br.com.xpinc.stock.widget.databinding.FeedbackViewComponentBinding r6 = r5.ColorUtilsCompanion
            com.xpinc.soma.typography.SomaTextView r6 = r6.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            android.view.View r6 = (android.view.View) r6
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r6)
            br.com.xpinc.stock.widget.databinding.FeedbackViewComponentBinding r6 = r5.ColorUtilsCompanion
            com.xpinc.soma.typography.SomaTextView r6 = r6.IsEnabledMessage
            java.lang.String r0 = r5.feedbackMessageSubtitle
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            r6.setText(r0)
            return
        L47:
            br.com.xpinc.stock.widget.databinding.FeedbackViewComponentBinding r6 = r5.ColorUtilsCompanion
            com.xpinc.soma.typography.SomaTextView r6 = r6.IsEnabledMessage
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
            android.view.View r6 = (android.view.View) r6
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r6)
            return
        L54:
            r5.feedbackMessageSubtitle = r6
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView.setFeedbackMessageSubtitle(java.lang.String):void");
    }

    public final void setFeedbackMessageState(State state) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.feedbackMessageState = state;
            FlutterError(state);
        } else {
            this.feedbackMessageState = state;
            FlutterError(state);
            throw null;
        }
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        if (function0 != null) {
            function0.invoke();
            int i4 = WakelockPlusApi + 21;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setFeedbackMessageIconAction(final Function0<Unit> function0) {
        int i = 2 % 2;
        this.feedbackMessageIconAction = function0;
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.feedbackview.FeedbackLayoutView$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 37;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    FeedbackLayoutView.ColorUtilsCompanion(function0, view);
                    throw null;
                }
                FeedbackLayoutView.ColorUtilsCompanion(function0, view);
                int i4 = FlutterError + 75;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
        });
        int i2 = ToggleMessage + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        FeedbackLayoutView feedbackLayoutView = (FeedbackLayoutView) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            ((Number) feedbackLayoutView.FlutterError.getValue()).intValue();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int iIntValue = ((Number) feedbackLayoutView.FlutterError.getValue()).intValue();
        int i3 = WakelockPlusApi + 43;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return Integer.valueOf(iIntValue);
    }

    private final int IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = ((Number) this.IsEnabledMessageCompanion.getValue()).intValue();
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return iIntValue;
    }

    private static final int ToggleMessage(Context context) {
        int iIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 81;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessage);
            int i3 = 41 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessage);
        }
        int i4 = ToggleMessage + 45;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessageCompanion;
    }

    private final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 13;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ((Number) this.IsEnabledMessage.getValue()).intValue();
            obj.hashCode();
            throw null;
        }
        int iIntValue = ((Number) this.IsEnabledMessage.getValue()).intValue();
        int i3 = WakelockPlusApi + 17;
        ToggleMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return iIntValue;
        }
        obj.hashCode();
        throw null;
    }

    private static final int WakelockPlusApiCompanion(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            return ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils);
        }
        Intrinsics.checkNotNullParameter(context, "");
        ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils);
        throw null;
    }

    private final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iIntValue = ((Number) this.ColorUtils.getValue()).intValue();
        int i4 = ToggleMessage + 29;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return iIntValue;
        }
        throw null;
    }

    private static final int Messages_gKt(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(context, "");
            ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(context, "");
        int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtilsCompanion);
        int i3 = WakelockPlusApi + 123;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return iIsEnabledMessageCompanion;
    }

    private final int ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ((Number) this.ToggleMessage.getValue()).intValue();
        }
        ((Number) this.ToggleMessage.getValue()).intValue();
        throw null;
    }

    private static final int WakelockPlusApi(Context context) {
        int iIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 3;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(context, "");
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion);
            int i3 = 47 / 0;
        } else {
            Intrinsics.checkNotNullParameter(context, "");
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.IsEnabledMessageCompanion);
        }
        int i4 = ToggleMessage + 83;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return iIsEnabledMessageCompanion;
    }

    private final void FlutterError(State p0) {
        int i;
        int i2 = 2 % 2;
        if (p0 == null) {
            int i3 = WakelockPlusApi + 7;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        }
        if (i == 1) {
            AppCompatImageView appCompatImageView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ViewExtentionKt.FlutterError(appCompatImageView);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.FlutterError);
            int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
            DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable()), ((Integer) IsEnabledMessage(984558053, -984558051, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue());
            return;
        }
        int i5 = WakelockPlusApi + 67;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0 ? i == 2 : i == 3) {
            AppCompatImageView appCompatImageView2 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
            ViewExtentionKt.FlutterError(appCompatImageView2);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.IsEnabledMessageCompanion);
            DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable()), ColorUtilsCompanion());
            return;
        }
        if (i == 3) {
            AppCompatImageView appCompatImageView3 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView3, "");
            ViewExtentionKt.FlutterError(appCompatImageView3);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.IsEnabledMessage);
            DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable()), IsEnabledMessage());
            return;
        }
        if (i == 4) {
            AppCompatImageView appCompatImageView4 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView4, "");
            ViewExtentionKt.FlutterError(appCompatImageView4);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.ColorUtils);
            DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable()), IsEnabledMessageCompanion());
            int i6 = ToggleMessage + 69;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (i != 5) {
            AppCompatImageView appCompatImageView5 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView5, "");
            ViewExtentionKt.FlutterError(appCompatImageView5);
            this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.WakelockPlusApiCompanion);
            DrawableCompat.ColorUtils(DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable()), ColorUtils());
            return;
        }
        AppCompatImageView appCompatImageView6 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView6, "");
        ViewExtentionKt.FlutterError(appCompatImageView6);
        this.ColorUtilsCompanion.IsEnabledMessageCompanion.setImageResource(R.drawable.ColorUtilsCompanion);
        Drawable drawableWakelockPlusApi = DrawableCompat.WakelockPlusApi(this.ColorUtilsCompanion.IsEnabledMessageCompanion.getDrawable());
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        DrawableCompat.ColorUtils(drawableWakelockPlusApi, ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ToggleMessage));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f"}, d2 = {"Lbr/com/xpinc/stock/widget/feedbackview/FeedbackLayoutView$State;", "", "", "p0", "<init>", "(Ljava/lang/String;I)V", "ColorUtilsCompanion", "IsEnabledMessage", "ToggleMessage", "FlutterError", "ColorUtils", "Messages_gKt", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class State {
        private static int ToggleMessageCompanion = 0;
        private static final /* synthetic */ State[] WakelockPlusApi;
        private static int WakelockPlusApiCodec = 1;
        private static final /* synthetic */ EnumEntries WakelockPlusApiCompanion;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 0;
        private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
        public static final State ColorUtilsCompanion = new State("SUCCESS", 0);
        public static final State IsEnabledMessage = new State("ERROR", 1);
        public static final State ToggleMessage = new State("WARNING", 2);
        public static final State FlutterError = new State("INFO", 3);
        public static final State ColorUtils = new State("LOADING", 4);
        public static final State Messages_gKt = new State("WAITING", 5);
        public static final State IsEnabledMessageCompanion = new State("RETRY", 6);

        private State(String str, int i) {
        }

        static {
            State[] stateArrColorUtilsCompanion = ColorUtilsCompanion();
            WakelockPlusApi = stateArrColorUtilsCompanion;
            WakelockPlusApiCompanion = EnumEntriesKt.enumEntries(stateArrColorUtilsCompanion);
            int i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
            WakelockPlusApiCodec = i % 128;
            int i2 = i % 2;
        }

        public static State valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 93;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            if (i2 % 2 != 0) {
                return (State) Enum.valueOf(State.class, str);
            }
            throw null;
        }

        public static State[] values() {
            int i = 2 % 2;
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 1;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return (State[]) WakelockPlusApi.clone();
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static final /* synthetic */ State[] ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion;
            int i3 = i2 + 13;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            int i4 = i3 % 2;
            State[] stateArr = {ColorUtilsCompanion, IsEnabledMessage, ToggleMessage, FlutterError, ColorUtils, Messages_gKt, IsEnabledMessageCompanion};
            int i5 = i2 + 59;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 27 / 0;
            }
            return stateArr;
        }
    }

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i5;
        int i9 = i8 | i2;
        int i10 = (~(i7 | i8)) | (~(i7 | i2)) | (~i9);
        int i11 = ~i2;
        int i12 = (~(i5 | i11 | i)) | (~(i7 | i11 | i8)) | (~(i9 | i));
        int i13 = ~(i8 | i11 | i);
        int i14 = i2 + i + i4 + ((-973178360) * i3) + (1542423572 * i6);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i2) - 1073741824) + ((-187520530) * i) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i4) + (1207959552 * i3) + ((-1275068416) * i6) + (196542464 * i15);
        int i17 = (i2 * (-490823948)) + 944362368 + (i * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i4 * (-490822951)) + (i3 * 2145288392) + (i6 * 779328756) + (i15 * (-1138819072));
        int i18 = i16 + (i17 * i17 * 1440284672);
        if (i18 == 1) {
            Context context = (Context) objArr[0];
            int i19 = 2 % 2;
            int i20 = WakelockPlusApi + 93;
            ToggleMessage = i20 % 128;
            int i21 = i20 % 2;
            Intrinsics.checkNotNullParameter(context, "");
            int iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError);
            int i22 = WakelockPlusApi + 47;
            ToggleMessage = i22 % 128;
            int i23 = i22 % 2;
            return Integer.valueOf(iIsEnabledMessageCompanion);
        }
        if (i18 == 2) {
            return FlutterError(objArr);
        }
        Context context2 = (Context) objArr[0];
        int i24 = 2 % 2;
        int i25 = ToggleMessage + 27;
        WakelockPlusApi = i25 % 128;
        int i26 = i25 % 2;
        int iToggleMessage = ToggleMessage(context2);
        int i27 = ToggleMessage + 41;
        WakelockPlusApi = i27 % 128;
        int i28 = i27 % 2;
        return Integer.valueOf(iToggleMessage);
    }

    public final String getFeedbackMessageTitle() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.feedbackMessageTitle;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getFeedbackMessageSubtitle() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.feedbackMessageSubtitle;
        }
        throw null;
    }

    public final State getFeedbackMessageState() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        State state = this.feedbackMessageState;
        int i5 = i3 + 47;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return state;
    }

    public final Function0<Unit> getFeedbackMessageIconAction() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.feedbackMessageIconAction;
        int i5 = i3 + 103;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return function0;
        }
        throw null;
    }

    private static final int ToggleMessageCompanion(Context context) {
        return ((Integer) IsEnabledMessage(2045325062, -2045325061, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{context}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue();
    }

    private static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 91;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(function0);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 27;
            ToggleMessage = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 11 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final int FlutterError() {
        return ((Integer) IsEnabledMessage(984558053, -984558051, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{this}, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackLayoutView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackLayoutView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FeedbackLayoutView(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtilsCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(function0, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ToggleMessage + 87;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ int IsEnabledMessage(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 101;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iWakelockPlusApiCompanion = WakelockPlusApiCompanion(context);
        int i4 = WakelockPlusApi + 85;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return iWakelockPlusApiCompanion;
    }

    public static /* synthetic */ int FlutterError(Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion();
        int iIntValue = ((Integer) IsEnabledMessage(2045325062, -2045325061, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion(), new Object[]{context}, iIsEnabledMessageCompanion, StockTradingOrderItemDialogInfoUIModel.IsEnabledMessageCompanion())).intValue();
        int i4 = ToggleMessage + 1;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return iIntValue;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.ToggleMessage.ordinal()] = 2;
                int i = FlutterError + 19;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.IsEnabledMessage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.FlutterError.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[State.Messages_gKt.ordinal()] = 5;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = IsEnabledMessage + 65;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static /* synthetic */ int IsEnabledMessageCompanion(Context context) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int iWakelockPlusApi = WakelockPlusApi(context);
        int i4 = WakelockPlusApi + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iWakelockPlusApi;
        }
        throw null;
    }

    public static /* synthetic */ int ColorUtilsCompanion(Context context) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return Messages_gKt(context);
        }
        Messages_gKt(context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
