package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankLabel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BankItemViewHolder;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BankLabelItemViewHolder;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.view_holder.BaseBankItemViewHolder;
import br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u0000 \u00162\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0016B \u0012\u0017\u0010\b\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0014\u001a\u0013\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/BankListAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "Lkotlin/ParameterName;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "ColorUtilsCompanion", "(Landroid/view/ViewGroup;I)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;", "getItemViewType", "(I)I", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/view_holder/BaseBankItemViewHolder;I)V", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function1;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankListAdapter extends ListAdapter<BankListable, BaseBankItemViewHolder> {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DiffUtil.ItemCallback<BankListable> FlutterError = new DiffUtil.ItemCallback<BankListable>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.BankListAdapter$Companion$diffCallback$1
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(BankListable bankListable, BankListable bankListable2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 55;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zFlutterError = FlutterError(bankListable, bankListable2);
            int i4 = ColorUtils + 105;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return zFlutterError;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(BankListable bankListable, BankListable bankListable2) {
            int i = 2 % 2;
            int i2 = ColorUtils + 107;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtils = ColorUtils(bankListable, bankListable2);
            int i4 = FlutterError + 17;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return zColorUtils;
        }

        private static boolean ColorUtils(BankListable p0, BankListable p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 69;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                return Intrinsics.areEqual(p0.getUuid(), p1.getUuid());
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0.getUuid(), p1.getUuid());
            int i3 = 21 / 0;
            return zAreEqual;
        }

        private static boolean FlutterError(BankListable p0, BankListable p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (p0.hashCode() != p1.hashCode()) {
                return false;
            }
            int i4 = FlutterError + 111;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return true;
        }
    };
    private static int IsEnabledMessage = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final Function1<BankOption, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        IsEnabledMessage((BaseBankItemViewHolder) viewHolder, i);
        int i5 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 105;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        BaseBankItemViewHolder baseBankItemViewHolderColorUtilsCompanion = ColorUtilsCompanion(viewGroup, i);
        int i5 = ToggleMessage + 69;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 24 / 0;
        }
        return baseBankItemViewHolderColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/BankListAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "FlutterError", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BankListAdapter(Function1<? super BankOption, Unit> function1) {
        super(FlutterError);
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }

    static {
        int i = IsEnabledMessage + 21;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }

    private BaseBankItemViewHolder ColorUtilsCompanion(ViewGroup p0, int p1) throws Throwable {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == 0) {
            Context context = p0.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            return new BankItemViewHolder(new CellWithInitialsAvatarView(context, null, 0, 6, null), this.IsEnabledMessageCompanion);
        }
        int i4 = ToggleMessage + 75;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0 ? p1 != 1 : p1 != 0) {
            throw new Throwable("viewType not found!");
        }
        Context context2 = p0.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        BankLabelItemViewHolder bankLabelItemViewHolder = new BankLabelItemViewHolder(new SomaTextView(context2, null, 0, 6, null));
        int i5 = WakelockPlusApiCompanion + 49;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return bankLabelItemViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) throws Throwable {
        int i = 2 % 2;
        int i2 = 1;
        if (!(((BankListable) this.ColorUtils.Messages_gKt.get(p0)) instanceof BankLabel)) {
            if (!(r4 instanceof BankOption)) {
                throw new Throwable("viewType not found!");
            }
            int i3 = ToggleMessage + 89;
            WakelockPlusApiCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                i2 = 0;
            }
        } else {
            int i4 = ToggleMessage + 59;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ToggleMessage + 35;
        WakelockPlusApiCompanion = i6 % 128;
        int i7 = i6 % 2;
        return i2;
    }

    private void IsEnabledMessage(BaseBankItemViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            p0.ColorUtils((BankListable) obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj2, "");
        p0.ColorUtils((BankListable) obj2);
        int i3 = WakelockPlusApiCompanion + 101;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
    }
}
