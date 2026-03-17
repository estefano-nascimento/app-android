package br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financeui.bankcontacts.contacts.R;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceItemContactHeaderBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountHeaderCellVO;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR\u001f\u0010\n\u001a\u0006*\u00020\u000e0\u000e8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\n\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/viewholder/TransferAccountHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceItemContactHeaderBinding;", "p0", "<init>", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceItemContactHeaderBinding;)V", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountHeaderCellVO;)V", "ColorUtilsCompanion", "ColorUtils", "()V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/databinding/ViewFinanceItemContactHeaderBinding;", "Landroid/content/Context;", "Lkotlin/Lazy;", "()Landroid/content/Context;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferAccountHeaderViewHolder extends RecyclerView.ViewHolder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewFinanceItemContactHeaderBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferAccountHeaderViewHolder(ViewFinanceItemContactHeaderBinding viewFinanceItemContactHeaderBinding) {
        super(viewFinanceItemContactHeaderBinding.getRoot());
        Intrinsics.checkNotNullParameter(viewFinanceItemContactHeaderBinding, "");
        this.ColorUtils = viewFinanceItemContactHeaderBinding;
        this.ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.TransferAccountHeaderViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 73;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    TransferAccountHeaderViewHolder.ColorUtilsCompanion(this.IsEnabledMessage);
                    throw null;
                }
                Context contextColorUtilsCompanion = TransferAccountHeaderViewHolder.ColorUtilsCompanion(this.IsEnabledMessage);
                int i3 = IsEnabledMessageCompanion + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return contextColorUtilsCompanion;
            }
        });
    }

    private final Context ColorUtilsCompanion() {
        Context context;
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            context = (Context) this.ColorUtilsCompanion.getValue();
            int i3 = 18 / 0;
        } else {
            context = (Context) this.ColorUtilsCompanion.getValue();
        }
        int i4 = IsEnabledMessageCompanion + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return context;
        }
        throw null;
    }

    private static final Context IsEnabledMessage(TransferAccountHeaderViewHolder transferAccountHeaderViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(transferAccountHeaderViewHolder, "");
            return transferAccountHeaderViewHolder.ColorUtils.getRoot().getContext();
        }
        Intrinsics.checkNotNullParameter(transferAccountHeaderViewHolder, "");
        int i3 = 25 / 0;
        return transferAccountHeaderViewHolder.ColorUtils.getRoot().getContext();
    }

    public final void IsEnabledMessageCompanion(BankAccountHeaderCellVO p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
            ColorUtils();
            int i3 = 5 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            ColorUtilsCompanion(p0);
            ColorUtils();
        }
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(BankAccountHeaderCellVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtils.ColorUtilsCompanion.setText(p0.getAbbreviation());
        this.ColorUtils.ColorUtils.setText(p0.getName());
        this.ColorUtils.IsEnabledMessage.setText(ColorUtilsCompanion().getString(R.string.ICustomTabsServiceStub, p0.getDocument()));
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-1, -2);
        layoutParams.bottomMargin = this.ColorUtils.getRoot().getContext().getResources().getDimensionPixelOffset(R.dimen.IsEnabledMessage);
        this.ColorUtils.getRoot().setLayoutParams(layoutParams);
        int i2 = IsEnabledMessageCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    public static /* synthetic */ Context ColorUtilsCompanion(TransferAccountHeaderViewHolder transferAccountHeaderViewHolder) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(transferAccountHeaderViewHolder);
        }
        IsEnabledMessage(transferAccountHeaderViewHolder);
        throw null;
    }
}
