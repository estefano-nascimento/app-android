package br.com.xpinc.stock.home.investment.presentation.view.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding;
import com.dynatrace.android.callback.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001cB\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u00102\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00038\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R*\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00188\u0006@\u0007X\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0019\"\u0004\b\u0015\u0010\u001aR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter$OptionHolder;", "", "p0", "", "Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionOption;", "p1", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/view/ViewGroup;", "", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter$OptionHolder;", "getItemCount", "()I", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter$OptionHolder;I)V", "ColorUtils", "Ljava/lang/String;", "IsEnabledMessage", "FlutterError", "Ljava/util/List;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Integer;", "OptionHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentWatchlistSelectionAdapter extends RecyclerView.Adapter<OptionHolder> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Integer ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final List<InvestmentWatchlistSelectionOption> ColorUtilsCompanion;
    private Function1<? super InvestmentWatchlistSelectionOption, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 7;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessageCompanion((OptionHolder) viewHolder, i);
        int i5 = ToggleMessage + 91;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 39;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        OptionHolder optionHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup);
        if (i4 != 0) {
            throw null;
        }
        int i5 = ToggleMessage + 41;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return optionHolderColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public InvestmentWatchlistSelectionAdapter(String str, List<InvestmentWatchlistSelectionOption> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = str;
        this.ColorUtilsCompanion = list;
        Iterator<InvestmentWatchlistSelectionOption> it = list.iterator();
        int i = 2 % 2;
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().ColorUtilsCompanion(), this.IsEnabledMessage)) {
                    break;
                } else {
                    i2++;
                }
            } else {
                int i3 = ToggleMessage + 59;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                i2 = -1;
                break;
            }
        }
        this.ColorUtils = Integer.valueOf(i2);
        int i5 = ToggleMessage + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
    }

    private OptionHolder ColorUtilsCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        InvestmentWatchlistSelectionItemBinding investmentWatchlistSelectionItemBindingIsEnabledMessage = InvestmentWatchlistSelectionItemBinding.IsEnabledMessage(LayoutInflater.from(viewGroup.getContext()));
        Intrinsics.checkNotNullExpressionValue(investmentWatchlistSelectionItemBindingIsEnabledMessage, "");
        OptionHolder optionHolder = new OptionHolder(this, investmentWatchlistSelectionItemBindingIsEnabledMessage);
        int i2 = ToggleMessage + 111;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return optionHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            size = this.ColorUtilsCompanion.size();
            int i3 = 91 / 0;
        } else {
            size = this.ColorUtilsCompanion.size();
        }
        int i4 = ToggleMessage + 79;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return size;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.OptionHolder r14, final int r15) {
        /*
            r13 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            java.util.List<br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption> r2 = r13.ColorUtilsCompanion
            java.lang.Object r2 = r2.get(r15)
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption r2 = (br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption) r2
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r3 = r14.IsEnabledMessageCompanion()
            com.xpinc.soma.typography.SomaTextView r3 = r3.ColorUtils
            java.lang.String r4 = r2.ColorUtils()
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r3.setText(r4)
            java.lang.String r3 = r2.IsEnabledMessage()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L4e
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r3 = r14.IsEnabledMessageCompanion()
            com.xpinc.soma.typography.SomaTextView r3 = r3.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            android.view.View r3 = (android.view.View) r3
            br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(r3)
            int r1 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage
            int r1 = r1 + 117
            int r3 = r1 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage = r3
            int r1 = r1 % r0
            goto L85
        L4e:
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r3 = r14.IsEnabledMessageCompanion()
            com.xpinc.soma.typography.SomaTextView r3 = r3.IsEnabledMessageCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r1)
            android.view.View r3 = (android.view.View) r3
            java.lang.Object[] r9 = new java.lang.Object[r4]
            r9[r5] = r3
            int r8 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r6 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r7 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            int r11 = com.google.firebase.crashlytics.internal.common.CrashlyticsController.AnonymousClass5.IsEnabledMessage()
            r10 = -178984740(0xfffffffff554e8dc, float:-2.69895E32)
            r12 = 178984742(0xaab1726, float:1.6475408E-32)
            br.com.xpinc.mobile.soma.base.ExtentionsKt.ColorUtils(r6, r7, r8, r9, r10, r11, r12)
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r1 = r14.IsEnabledMessageCompanion()
            com.xpinc.soma.typography.SomaTextView r1 = r1.IsEnabledMessageCompanion
            java.lang.String r3 = r2.IsEnabledMessage()
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r1.setText(r3)
        L85:
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r1 = r14.IsEnabledMessageCompanion()
            com.xpinc.soma.toggles.SomaRadioButton r1 = r1.ColorUtilsCompanion
            java.lang.Integer r3 = r13.ColorUtils
            if (r3 == 0) goto L9f
            int r6 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage
            int r6 = r6 + 81
            int r7 = r6 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage = r7
            int r6 = r6 % r0
            int r3 = r3.intValue()
            if (r3 != r15) goto L9f
            goto La0
        L9f:
            r4 = r5
        La0:
            r1.setChecked(r4)
            br.com.xpinc.stock.home.investment.databinding.InvestmentWatchlistSelectionItemBinding r14 = r14.IsEnabledMessageCompanion()
            androidx.constraintlayout.widget.ConstraintLayout r14 = r14.IsEnabledMessage
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter$$ExternalSyntheticLambda0 r1 = new br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter$$ExternalSyntheticLambda0
            r1.<init>()
            r14.setOnClickListener(r1)
            int r14 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage
            int r14 = r14 + 5
            int r15 = r14 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage = r15
            int r14 = r14 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter$OptionHolder, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d A[PHI: r1
      0x002d: PHI (r1v5 java.lang.Integer) = (r1v4 java.lang.Integer), (r1v9 java.lang.Integer) binds: [B:8:0x002b, B:5:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter r3, int r4, br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r3.notifyItemChanged(r4)
            java.lang.Integer r1 = r3.ColorUtils
            int r2 = r0 / 0
            if (r1 == 0) goto L36
            goto L2d
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            r3.notifyItemChanged(r4)
            java.lang.Integer r1 = r3.ColorUtils
            if (r1 == 0) goto L36
        L2d:
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r3.notifyItemChanged(r1)
        L36:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.ColorUtils = r4
            kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption, kotlin.Unit> r3 = r3.IsEnabledMessageCompanion
            if (r3 == 0) goto L57
            int r4 = br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessage
            int r4 = r4 + 15
            int r1 = r4 % 128
            br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.ToggleMessage = r1
            int r4 = r4 % r0
            if (r4 == 0) goto L4f
            r3.invoke(r5)
            goto L57
        L4f:
            r3.invoke(r5)
            r3 = 0
            r3.hashCode()
            throw r3
        L57:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter.IsEnabledMessageCompanion(br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionAdapter, int, br.com.xpinc.stock.home.investment.presentation.view.adapter.InvestmentWatchlistSelectionOption):void");
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter$OptionHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/stock/home/investment/presentation/view/adapter/InvestmentWatchlistSelectionAdapter;Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionItemBinding;)V", "IsEnabledMessage", "Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionItemBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/stock/home/investment/databinding/InvestmentWatchlistSelectionItemBinding;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class OptionHolder extends RecyclerView.ViewHolder {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final InvestmentWatchlistSelectionItemBinding ColorUtils;
        final /* synthetic */ InvestmentWatchlistSelectionAdapter IsEnabledMessageCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OptionHolder(InvestmentWatchlistSelectionAdapter investmentWatchlistSelectionAdapter, InvestmentWatchlistSelectionItemBinding investmentWatchlistSelectionItemBinding) {
            super(investmentWatchlistSelectionItemBinding.FlutterError());
            Intrinsics.checkNotNullParameter(investmentWatchlistSelectionItemBinding, "");
            this.IsEnabledMessageCompanion = investmentWatchlistSelectionAdapter;
            this.ColorUtils = investmentWatchlistSelectionItemBinding;
        }

        public final InvestmentWatchlistSelectionItemBinding IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.ColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public final void IsEnabledMessage(Function1<? super InvestmentWatchlistSelectionOption, Unit> function1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = function1;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 55;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    private static /* synthetic */ void ColorUtils(InvestmentWatchlistSelectionAdapter investmentWatchlistSelectionAdapter, int i, InvestmentWatchlistSelectionOption investmentWatchlistSelectionOption, View view) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 113;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessageCompanion(investmentWatchlistSelectionAdapter, i, investmentWatchlistSelectionOption);
            Callback.onClick_exit();
            int i5 = IsEnabledMessage + 17;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(InvestmentWatchlistSelectionAdapter investmentWatchlistSelectionAdapter, int i, InvestmentWatchlistSelectionOption investmentWatchlistSelectionOption, View view) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 101;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(investmentWatchlistSelectionAdapter, i, investmentWatchlistSelectionOption, view);
        int i5 = IsEnabledMessage + 23;
        ToggleMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 44 / 0;
        }
    }
}
