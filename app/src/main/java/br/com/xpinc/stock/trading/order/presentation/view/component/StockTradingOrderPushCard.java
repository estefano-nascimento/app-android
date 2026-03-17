package br.com.xpinc.stock.trading.order.presentation.view.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.trading.order.R;
import br.com.xpinc.stock.trading.order.databinding.StockTradingOrderPushCardBinding;
import br.com.xpinc.stock.trading.order.presentation.model.StockTradingOrderItemDetailUIModel;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0017\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R.\u0010\u001a\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R6\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R*\u0010&\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R:\u0010.\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u00104\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b4\u0010'\u001a\u0004\b5\u0010)\"\u0004\b6\u0010+R:\u00107\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b7\u0010/\u001a\u0004\b8\u00101\"\u0004\b9\u00103R*\u0010:\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010'\u001a\u0004\b;\u0010)\"\u0004\b<\u0010+R:\u0010=\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020-\u0018\u00010,8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b=\u0010/\u001a\u0004\b>\u00101\"\u0004\b?\u00103R.\u0010@\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b@\u0010\u0012\u001a\u0004\bA\u0010\u0014\"\u0004\bB\u0010\u0016R*\u0010C\u001a\u00020%2\u0006\u0010\u0010\u001a\u00020%8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010)\"\u0004\bE\u0010+"}, d2 = {"Lbr/com/xpinc/stock/trading/order/presentation/view/component/StockTradingOrderPushCard;", "Landroidx/appcompat/widget/LinearLayoutCompat;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardBinding;", "binding", "Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardBinding;", "getBinding", "()Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardBinding;", "setBinding", "(Lbr/com/xpinc/stock/trading/order/databinding/StockTradingOrderPushCardBinding;)V", "", "value", "statusDate", "Ljava/lang/String;", "getStatusDate", "()Ljava/lang/String;", "setStatusDate", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "message", "getMessage", "setMessage", "", "Lbr/com/xpinc/stock/trading/order/presentation/model/StockTradingOrderItemDetailUIModel;", "listDetail", "Ljava/util/List;", "getListDetail", "()Ljava/util/List;", "setListDetail", "(Ljava/util/List;)V", "", "editOrderVisibility", "I", "getEditOrderVisibility", "()I", "setEditOrderVisibility", "(I)V", "Lkotlin/Function0;", "", "editAction", "Lkotlin/jvm/functions/Function0;", "getEditAction", "()Lkotlin/jvm/functions/Function0;", "setEditAction", "(Lkotlin/jvm/functions/Function0;)V", "approveOrderVisibility", "getApproveOrderVisibility", "setApproveOrderVisibility", "approveAction", "getApproveAction", "setApproveAction", "rejectOrderVisibility", "getRejectOrderVisibility", "setRejectOrderVisibility", "rejectAction", "getRejectAction", "setRejectAction", "statusDescription", "getStatusDescription", "setStatusDescription", "statusColor", "getStatusColor", "setStatusColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockTradingOrderPushCard extends LinearLayoutCompat {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private Function0<Unit> approveAction;
    private int approveOrderVisibility;
    private StockTradingOrderPushCardBinding binding;
    private Function0<Unit> editAction;
    private int editOrderVisibility;
    private List<StockTradingOrderItemDetailUIModel> listDetail;
    private String message;
    private Function0<Unit> rejectAction;
    private int rejectOrderVisibility;
    private int statusColor;
    private String statusDate;
    private String statusDescription;
    private String title;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StockTradingOrderPushCard(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtilsCompanion + 75;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 37;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 3 % 4;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderPushCard(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.statusDate = "";
        this.title = "";
        this.message = "";
        this.listDetail = CollectionsKt.emptyList();
        this.binding = StockTradingOrderPushCardBinding.IsEnabledMessage(LayoutInflater.from(context), this);
    }

    public final void setStatusDate(String str) {
        int i = 2 % 2;
        this.statusDate = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.ToggleMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SomaTextView somaTextView2 = this.binding.ToggleMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.ToggleMessageCompanion.setText(this.statusDate);
        int i4 = ColorUtilsCompanion + 103;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final void setTitle(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.title = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.WakelockPlusApiCodec;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            return;
        }
        int i4 = ColorUtilsCompanion + 43;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        SomaTextView somaTextView2 = this.binding.WakelockPlusApiCodec;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.WakelockPlusApiCodec.setText(this.title);
        int i6 = ColorUtilsCompanion + 29;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.message = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i4 = FlutterError + 81;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return;
        }
        SomaTextView somaTextView2 = this.binding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IsEnabledMessageCompanion.setText(this.message);
        int i6 = FlutterError + 81;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 28 / 0;
        }
    }

    public final void setListDetail(List<StockTradingOrderItemDetailUIModel> list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            this.listDetail = list;
            list.isEmpty();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(list, "");
        this.listDetail = list;
        if (list.isEmpty()) {
            RecyclerView recyclerView = this.binding.IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(recyclerView, "");
            ExtentionsKt.FlutterError(recyclerView);
            return;
        }
        RecyclerView recyclerView2 = this.binding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(recyclerView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{recyclerView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.IsEnabledMessage.setAdapter(new StockTradingOrderPushCardDetailAdapter(this.listDetail));
        int i3 = ColorUtilsCompanion + 43;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setEditOrderVisibility(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 17;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.editOrderVisibility = i;
            this.binding.FlutterError.setVisibility(this.editOrderVisibility);
            int i4 = 52 / 0;
        } else {
            this.editOrderVisibility = i;
            this.binding.FlutterError.setVisibility(this.editOrderVisibility);
        }
        int i5 = ColorUtilsCompanion + 93;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtilsCompanion(StockTradingOrderPushCard stockTradingOrderPushCard) {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
            Function0<Unit> function0 = stockTradingOrderPushCard.editAction;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
        Function0<Unit> function02 = stockTradingOrderPushCard.editAction;
        if (function02 != null) {
            int i3 = ColorUtilsCompanion + 83;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
            if (i4 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }

    public final void setEditAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.editAction = function0;
        this.binding.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderPushCard$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderPushCard.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                int i5 = FlutterError + 65;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 2 / 0;
                }
            }
        });
        int i2 = FlutterError + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setApproveOrderVisibility(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 95;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            this.approveOrderVisibility = i;
            this.binding.ColorUtilsCompanion.setVisibility(this.approveOrderVisibility);
            int i4 = 57 / 0;
        } else {
            this.approveOrderVisibility = i;
            this.binding.ColorUtilsCompanion.setVisibility(this.approveOrderVisibility);
        }
        int i5 = ColorUtilsCompanion + 111;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void ColorUtils(StockTradingOrderPushCard stockTradingOrderPushCard) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
            Function0<Unit> function0 = stockTradingOrderPushCard.approveAction;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
        Function0<Unit> function02 = stockTradingOrderPushCard.approveAction;
        if (function02 != null) {
            int i3 = FlutterError + 17;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            function02.invoke();
        }
    }

    public final void setApproveAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.approveAction = function0;
        this.binding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderPushCard$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderPushCard.ColorUtilsCompanion(this.FlutterError, view);
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setRejectOrderVisibility(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 41;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        this.rejectOrderVisibility = i;
        this.binding.WakelockPlusApiCompanion.setVisibility(this.rejectOrderVisibility);
        int i5 = FlutterError + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void IsEnabledMessage(StockTradingOrderPushCard stockTradingOrderPushCard) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushCard, "");
        Function0<Unit> function0 = stockTradingOrderPushCard.rejectAction;
        if (function0 != null) {
            function0.invoke();
            int i4 = ColorUtilsCompanion + 109;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setRejectAction(Function0<Unit> function0) {
        int i = 2 % 2;
        this.rejectAction = function0;
        this.binding.WakelockPlusApiCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.trading.order.presentation.view.component.StockTradingOrderPushCard$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockTradingOrderPushCard.ColorUtils(this.ColorUtils, view);
                int i5 = IsEnabledMessageCompanion + 53;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setStatusDescription(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.statusDescription = str;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        this.statusDescription = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i3 = FlutterError + 105;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        int i5 = ColorUtilsCompanion + 119;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        SomaTextView somaTextView2 = this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setText(this.statusDescription);
    }

    public final void setStatusColor(int i) {
        int iIsEnabledMessageCompanion;
        int i2 = 2 % 2;
        this.statusColor = i;
        if (KotlinExtensionsKt.ColorUtilsCompanion(Integer.valueOf(i))) {
            int i3 = FlutterError + 71;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils);
            int i5 = FlutterError + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            iIsEnabledMessageCompanion = this.statusColor;
        }
        this.binding.WakelockPlusApiCompanionExternalSyntheticLambda0.setTextColor(iIsEnabledMessageCompanion);
    }

    public final void setBinding(StockTradingOrderPushCardBinding stockTradingOrderPushCardBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockTradingOrderPushCardBinding, "");
        this.binding = stockTradingOrderPushCardBinding;
        int i4 = FlutterError + 75;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 17;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return str;
    }

    public final String getStatusDescription() {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.statusDescription;
        int i5 = i3 + 31;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getStatusDate() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 103;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.statusDate;
        int i5 = i2 + 11;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final int getStatusColor() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = this.statusColor;
        int i5 = i2 + 39;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    public final int getRejectOrderVisibility() {
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 109;
        int i4 = i3 % 128;
        FlutterError = i4;
        if (i3 % 2 == 0) {
            i = this.rejectOrderVisibility;
            int i5 = 29 / 0;
        } else {
            i = this.rejectOrderVisibility;
        }
        int i6 = i4 + 121;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 96 / 0;
        }
        return i;
    }

    public final Function0<Unit> getRejectAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Function0<Unit> function0 = this.rejectAction;
        int i4 = i3 + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return function0;
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 123;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.message;
        int i4 = i2 + 91;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<StockTradingOrderItemDetailUIModel> getListDetail() {
        List<StockTradingOrderItemDetailUIModel> list;
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 117;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.listDetail;
            int i4 = 7 / 0;
        } else {
            list = this.listDetail;
        }
        int i5 = i2 + 75;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final int getEditOrderVisibility() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 85;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.editOrderVisibility;
        int i6 = i2 + 21;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Function0<Unit> getEditAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.editAction;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final StockTradingOrderPushCardBinding getBinding() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 119;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        StockTradingOrderPushCardBinding stockTradingOrderPushCardBinding = this.binding;
        int i5 = i2 + 117;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return stockTradingOrderPushCardBinding;
        }
        throw null;
    }

    public final int getApproveOrderVisibility() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.approveOrderVisibility;
        int i6 = i2 + 107;
        FlutterError = i6 % 128;
        int i7 = i6 % 2;
        return i5;
    }

    public final Function0<Unit> getApproveAction() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.approveAction;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    private static /* synthetic */ void WakelockPlusApi(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(stockTradingOrderPushCard);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(stockTradingOrderPushCard);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(stockTradingOrderPushCard);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 35;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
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

    private static /* synthetic */ void FlutterError(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(stockTradingOrderPushCard);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 49;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StockTradingOrderPushCard(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtilsCompanion(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(stockTradingOrderPushCard, view);
        int i4 = FlutterError + 77;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 20 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(stockTradingOrderPushCard, view);
        int i4 = ColorUtilsCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void ColorUtils(StockTradingOrderPushCard stockTradingOrderPushCard, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        WakelockPlusApi(stockTradingOrderPushCard, view);
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
    }
}
