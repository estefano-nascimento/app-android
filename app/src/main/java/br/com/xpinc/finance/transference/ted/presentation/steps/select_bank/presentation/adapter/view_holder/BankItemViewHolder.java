package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BankItemViewHolder;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;", "Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "p0", "Lkotlin/Function1;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;Lkotlin/jvm/functions/Function1;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;)V", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "FlutterError", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankItemViewHolder extends BaseBankItemViewHolder {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<BankOption, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CellWithInitialsAvatarView FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BankItemViewHolder(CellWithInitialsAvatarView cellWithInitialsAvatarView, Function1<? super BankOption, Unit> function1) {
        super(cellWithInitialsAvatarView);
        Intrinsics.checkNotNullParameter(cellWithInitialsAvatarView, "");
        this.FlutterError = cellWithInitialsAvatarView;
        this.IsEnabledMessage = function1;
    }

    private static final void ColorUtils(BankItemViewHolder bankItemViewHolder, BankOption bankOption) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankItemViewHolder, "");
        Intrinsics.checkNotNullParameter(bankOption, "");
        Function1<BankOption, Unit> function1 = bankItemViewHolder.IsEnabledMessage;
        if (function1 != null) {
            int i4 = FlutterError + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            function1.invoke(bankOption);
        }
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BaseBankItemViewHolder
    public final void ColorUtils(BankListable p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final BankOption bankOption = p0 instanceof BankOption ? (BankOption) p0 : null;
        if (bankOption != null) {
            int i4 = ColorUtils + 13;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if (bankOption.getBankIcon() != null) {
                IsEnabledMessageCompanion().setIcon(bankOption.getBankIcon().intValue());
            } else if (bankOption.getAbbreviation() != null) {
                IsEnabledMessageCompanion().setAbbreviation(bankOption.getAbbreviation());
            }
            IsEnabledMessageCompanion().setLabel(bankOption.getName());
            IsEnabledMessageCompanion().setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BankItemViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int FlutterError = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = 2 % 2;
                    int i7 = FlutterError + 55;
                    ColorUtils = i7 % 128;
                    int i8 = i7 % 2;
                    BankItemViewHolder.IsEnabledMessageCompanion(this.IsEnabledMessage, bankOption, view);
                    int i9 = FlutterError + 41;
                    ColorUtils = i9 % 128;
                    int i10 = i9 % 2;
                }
            });
            IsEnabledMessageCompanion().setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
        }
    }

    private CellWithInitialsAvatarView IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(BankItemViewHolder bankItemViewHolder, BankOption bankOption, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(bankItemViewHolder, bankOption);
                Callback.onClick_exit();
                int i4 = 13 / 0;
            } else {
                ColorUtils(bankItemViewHolder, bankOption);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(BankItemViewHolder bankItemViewHolder, BankOption bankOption, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(bankItemViewHolder, bankOption, view);
        int i4 = ColorUtils + 11;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }
}
