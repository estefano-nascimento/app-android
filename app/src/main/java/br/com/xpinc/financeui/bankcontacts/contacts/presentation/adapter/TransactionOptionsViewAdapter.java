package br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.LobbyNavigation;
import br.com.xpinc.financeui.bankcontacts.contacts.domain.model.TransferOptionsVO;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.TransactionOptionsViewAdapter;
import com.xpinc.soma.cells.cell.SomaCell;
import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import com.xpinc.soma.cells.cell.SomaCellVO;
import com.xpinc.soma.view.StateComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u001b\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter$TransactionOptionsViewHolder;", "Lkotlin/Function1;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessageCompanion", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter$TransactionOptionsViewHolder;", "FlutterError", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter$TransactionOptionsViewHolder;I)V", "Lkotlin/jvm/functions/Function1;", "Companion", "TransactionOptionsViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransactionOptionsViewAdapter extends ListAdapter<TransferOptionsVO, TransactionOptionsViewHolder> {
    private static final DiffUtil.ItemCallback<TransferOptionsVO> ColorUtilsCompanion = new DiffUtil.ItemCallback<TransferOptionsVO>() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.TransactionOptionsViewAdapter$Companion$diffCallback$1
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(TransferOptionsVO transferOptionsVO, TransferOptionsVO transferOptionsVO2) {
            int i = 2 % 2;
            int i2 = FlutterError + 57;
            ColorUtilsCompanion = i2 % 128;
            TransferOptionsVO transferOptionsVO3 = transferOptionsVO;
            TransferOptionsVO transferOptionsVO4 = transferOptionsVO2;
            if (i2 % 2 != 0) {
                return IsEnabledMessageCompanion(transferOptionsVO3, transferOptionsVO4);
            }
            IsEnabledMessageCompanion(transferOptionsVO3, transferOptionsVO4);
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(TransferOptionsVO transferOptionsVO, TransferOptionsVO transferOptionsVO2) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            boolean zFlutterError = FlutterError(transferOptionsVO, transferOptionsVO2);
            int i4 = ColorUtilsCompanion + 109;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 72 / 0;
            }
            return zFlutterError;
        }

        private static boolean FlutterError(TransferOptionsVO p0, TransferOptionsVO p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0.getTitle(), p1.getTitle());
            int i4 = ColorUtilsCompanion + 77;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return zAreEqual;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        private static boolean IsEnabledMessageCompanion(TransferOptionsVO p0, TransferOptionsVO p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 51;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.areEqual(p0, p1);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0, p1);
            int i3 = FlutterError + 3;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return zAreEqual;
        }
    };

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final Function1<LobbyNavigation, Unit> IsEnabledMessageCompanion;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 37;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((TransactionOptionsViewHolder) viewHolder, i);
        int i5 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        TransactionOptionsViewHolder transactionOptionsViewHolderIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewGroup);
        int i5 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return transactionOptionsViewHolderIsEnabledMessageCompanion;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TransactionOptionsViewAdapter(Function1<? super LobbyNavigation, Unit> function1) {
        super(ColorUtilsCompanion);
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessageCompanion = function1;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "ColorUtilsCompanion", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = FlutterError + 89;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private static TransactionOptionsViewHolder IsEnabledMessageCompanion(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        SomaCell somaCell = new SomaCell(context, null, 0, 0, 14, null);
        somaCell.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        TransactionOptionsViewHolder transactionOptionsViewHolder = new TransactionOptionsViewHolder(somaCell);
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 29 / 0;
        }
        return transactionOptionsViewHolder;
    }

    private void FlutterError(TransactionOptionsViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Object obj2 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNullExpressionValue(obj2, "");
            p0.IsEnabledMessage((TransferOptionsVO) obj2, this.IsEnabledMessageCompanion);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj3 = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj3, "");
        p0.IsEnabledMessage((TransferOptionsVO) obj3, this.IsEnabledMessageCompanion);
        int i3 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/TransactionOptionsViewAdapter$TransactionOptionsViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/xpinc/soma/cells/cell/SomaCell;", "p0", "<init>", "(Lcom/xpinc/soma/cells/cell/SomaCell;)V", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;", "Lkotlin/Function1;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/LobbyNavigation;", "", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/domain/model/TransferOptionsVO;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "Lcom/xpinc/soma/cells/cell/SomaCell;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class TransactionOptionsViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SomaCell ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TransactionOptionsViewHolder(SomaCell somaCell) {
            super(somaCell);
            Intrinsics.checkNotNullParameter(somaCell, "");
            this.ColorUtilsCompanion = somaCell;
        }

        public final void IsEnabledMessage(final TransferOptionsVO p0, final Function1<? super LobbyNavigation, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtilsCompanion.setCurrentState(StateComponent.State.ColorUtilsCompanion);
            SomaCell somaCell = this.ColorUtilsCompanion;
            String title = p0.getTitle();
            SomaCellImageType.Icon icon = new SomaCellImageType.Icon(p0.getIcon(), ContextCompat.getColor(this.ColorUtilsCompanion.getContext(), p0.getIconColor()), null, 4, null);
            somaCell.setSomaCellVO(new SomaCellVO(title, p0.getDescription(), null, true, new SomaCellControlType.ChevronRight(null, 1, null), icon, new Function1() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.TransactionOptionsViewAdapter$TransactionOptionsViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int ColorUtilsCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = ColorUtilsCompanion + 57;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    Unit unitIsEnabledMessage = TransactionOptionsViewAdapter.TransactionOptionsViewHolder.IsEnabledMessage(p1, p0);
                    int i5 = ColorUtils + 91;
                    ColorUtilsCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        int i6 = 54 / 0;
                    }
                    return unitIsEnabledMessage;
                }
            }, 4, null));
            int i2 = FlutterError + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final Unit ColorUtils(Function1 function1, TransferOptionsVO transferOptionsVO) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(function1, "");
                Intrinsics.checkNotNullParameter(transferOptionsVO, "");
                function1.invoke(transferOptionsVO.getNavigation());
                Unit unit = Unit.INSTANCE;
                throw null;
            }
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(transferOptionsVO, "");
            function1.invoke(transferOptionsVO.getNavigation());
            Unit unit2 = Unit.INSTANCE;
            int i3 = ColorUtilsCompanion + 117;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                return unit2;
            }
            throw null;
        }

        public static /* synthetic */ Unit IsEnabledMessage(Function1 function1, TransferOptionsVO transferOptionsVO) {
            int i = 2 % 2;
            int i2 = FlutterError + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return ColorUtils(function1, transferOptionsVO);
            }
            ColorUtils(function1, transferOptionsVO);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }
}
