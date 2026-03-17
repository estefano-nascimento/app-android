package br.com.xpinc.financecomponenents.recycler.home.transactions;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.FinanceItemCellBankStatementItemBinding;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionItemAction;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionSectionStatementItem;
import br.com.xpinc.financecomponenents.recycler.home.model.transactions.TransactionStatementEntryType;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\n\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\rH\u0002¢\u0006\u0004\b\n\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0015\u001a\u0006*\u00020\u00120\u00128CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0013\u001a\u0004\b\n\u0010\u0014"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/transactions/TransactionStatementItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/FinanceItemCellBankStatementItemBinding;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/databinding/FinanceItemCellBankStatementItemBinding;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionSectionStatementItem;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;", "Landroid/content/Context;", "", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/transactions/TransactionStatementEntryType;Landroid/content/Context;)I", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/FinanceItemCellBankStatementItemBinding;", "Landroid/content/res/Resources;", "Lkotlin/Lazy;", "()Landroid/content/res/Resources;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionStatementItemViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FinanceItemCellBankStatementItemBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransactionStatementItemViewHolder(FinanceItemCellBankStatementItemBinding financeItemCellBankStatementItemBinding) {
        super(financeItemCellBankStatementItemBinding.getRoot());
        Intrinsics.checkNotNullParameter(financeItemCellBankStatementItemBinding, "");
        this.ColorUtils = financeItemCellBankStatementItemBinding;
        this.IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionStatementItemViewHolder$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 17;
                FlutterError = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    TransactionStatementItemViewHolder.ColorUtilsCompanion(this.ColorUtilsCompanion);
                    throw null;
                }
                Resources resourcesColorUtilsCompanion = TransactionStatementItemViewHolder.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i3 = IsEnabledMessage + 75;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    return resourcesColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
    }

    private final Resources ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Resources) this.IsEnabledMessage.getValue();
        }
        int i3 = 54 / 0;
        return (Resources) this.IsEnabledMessage.getValue();
    }

    private static final Resources IsEnabledMessage(TransactionStatementItemViewHolder transactionStatementItemViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(transactionStatementItemViewHolder, "");
            transactionStatementItemViewHolder.ColorUtils.getRoot().getContext().getResources();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(transactionStatementItemViewHolder, "");
        Resources resources = transactionStatementItemViewHolder.ColorUtils.getRoot().getContext().getResources();
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            return resources;
        }
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessage(IActionClickListener iActionClickListener) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(iActionClickListener, "");
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnStatementItemClicked.INSTANCE);
        } else {
            Intrinsics.checkNotNullParameter(iActionClickListener, "");
            iActionClickListener.ColorUtilsCompanion(TransactionItemAction.OnStatementItemClicked.INSTANCE);
            int i3 = 76 / 0;
        }
    }

    private static int ColorUtils(TransactionStatementEntryType p0, Context p1) {
        int i;
        int i2 = 2 % 2;
        int i3 = WhenMappings.$EnumSwitchMapping$0[p0.ordinal()];
        if (i3 != 1) {
            int i4 = ColorUtilsCompanion;
            int i5 = i4 + 53;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i7 = i4 + 37;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            i = R.attr.ColorUtils;
        } else {
            i = R.attr.IsEnabledMessageCompanion;
        }
        return ContextExtensionKt.IsEnabledMessageCompanion(p1, i);
    }

    public final void ColorUtils(TransactionSectionStatementItem p0, final IActionClickListener p1) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FinanceItemCellBankStatementItemBinding financeItemCellBankStatementItemBinding = this.ColorUtils;
        financeItemCellBankStatementItemBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.home.transactions.TransactionStatementItemViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                TransactionStatementItemViewHolder.ColorUtils(p1, view);
                int i5 = IsEnabledMessageCompanion + 83;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        View view = financeItemCellBankStatementItemBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(view, "");
        view.setVisibility(0);
        SomaTextView somaTextView = financeItemCellBankStatementItemBinding.Messages_gKt;
        TransactionStatementEntryType entryType = p0.getEntryType();
        Context context = this.ColorUtils.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaTextView.setTextColor(ColorUtils(entryType, context));
        financeItemCellBankStatementItemBinding.Messages_gKt.setText(p0.getValue());
        financeItemCellBankStatementItemBinding.ColorUtilsCompanion.setText(p0.getDescription());
        SomaTextView somaTextView2 = financeItemCellBankStatementItemBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
        SomaTextView somaTextView3 = somaTextView2;
        ViewGroup.LayoutParams layoutParams = somaTextView3.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        int i2 = IsEnabledMessage + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams2.setMarginStart(ColorUtils().getDimensionPixelOffset(R.dimen.FlutterError));
        somaTextView3.setLayoutParams(marginLayoutParams2);
        SomaTextView somaTextView4 = financeItemCellBankStatementItemBinding.Messages_gKt;
        Intrinsics.checkNotNullExpressionValue(somaTextView4, "");
        SomaTextView somaTextView5 = somaTextView4;
        ViewGroup.LayoutParams layoutParams2 = somaTextView5.getLayoutParams();
        if (layoutParams2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        int i4 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginEnd(1);
        } else {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginEnd(0);
        }
        somaTextView5.setLayoutParams(marginLayoutParams);
        SomaTextView somaTextView6 = financeItemCellBankStatementItemBinding.IsEnabledMessage;
        somaTextView6.setText(p0.getDate());
        somaTextView6.setVisibility(0);
    }

    private static /* synthetic */ void IsEnabledMessage(IActionClickListener iActionClickListener, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(iActionClickListener);
            } else {
                IsEnabledMessage(iActionClickListener);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        static {
            int[] iArr = new int[TransactionStatementEntryType.values().length];
            try {
                iArr[TransactionStatementEntryType.Credit.ordinal()] = 1;
                int i = FlutterError + 17;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 / 4;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TransactionStatementEntryType.Debit.ordinal()] = 2;
                int i4 = IsEnabledMessageCompanion + 125;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 3 / 3;
                } else {
                    int i6 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void ColorUtils(IActionClickListener iActionClickListener, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(iActionClickListener, view);
        int i4 = IsEnabledMessage + 115;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Resources ColorUtilsCompanion(TransactionStatementItemViewHolder transactionStatementItemViewHolder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Resources resourcesIsEnabledMessage = IsEnabledMessage(transactionStatementItemViewHolder);
        int i4 = ColorUtilsCompanion + 81;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return resourcesIsEnabledMessage;
        }
        throw null;
    }
}
