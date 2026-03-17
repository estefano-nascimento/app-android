package br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.BankContactDeletableItemViewBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceChangeLimitBinding;
import br.com.xpinc.financeui.bankcontacts.contacts.databinding.ViewFinanceItemContactHeaderBinding;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountHeaderCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactAccountCellTypesEnum;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.ChangeLimitCTACellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ChangeAccountLimitViewHolder;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.ContactBankAccountViewHolder;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.PixBankAccountViewHolder;
import br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.viewholder.TransferAccountHeaderViewHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 $2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001$BY\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001aR\"\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001c\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR$\u0010\u001e\u001a\u00020 2\u0006\u0010\u0006\u001a\u00020 8\u0002@CX\u0082\u000e¢\u0006\f\n\u0004\b!\u0010\"\"\u0004\b\u0019\u0010#"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/adapter/TransferAccountOptionAccountAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lkotlin/Function1;", "", "p0", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;", "p1", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;", "p2", "Lkotlin/Function0;", "p3", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V", "ColorUtils", "()V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "FlutterError", "Messages_gKt", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lkotlin/jvm/functions/Function0;", "", "ToggleMessageCompanion", "Z", "(Z)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferAccountOptionAccountAdapter extends ListAdapter<BankContactListItem, RecyclerView.ViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DiffUtil.ItemCallback<BankContactListItem> IsEnabledMessage = new DiffUtil.ItemCallback<BankContactListItem>() { // from class: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.adapter.TransferAccountOptionAccountAdapter$Companion$diffCallback$1
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(BankContactListItem bankContactListItem, BankContactListItem bankContactListItem2) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 67;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            boolean zColorUtilsCompanion = ColorUtilsCompanion(bankContactListItem, bankContactListItem2);
            int i4 = ColorUtilsCompanion + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return zColorUtilsCompanion;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(BankContactListItem bankContactListItem, BankContactListItem bankContactListItem2) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            ColorUtils = i2 % 128;
            BankContactListItem bankContactListItem3 = bankContactListItem;
            BankContactListItem bankContactListItem4 = bankContactListItem2;
            if (i2 % 2 == 0) {
                return FlutterError(bankContactListItem3, bankContactListItem4);
            }
            FlutterError(bankContactListItem3, bankContactListItem4);
            throw null;
        }

        private static boolean FlutterError(BankContactListItem p0, BankContactListItem p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 29;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.areEqual(p0.getId(), p1.getId());
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0.getId(), p1.getId());
            int i3 = ColorUtils + 25;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return zAreEqual;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static boolean ColorUtilsCompanion(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem r5, br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem r6) {
            /*
                Method dump skipped, instruction units count: 271
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financeui.bankcontacts.detail.presentation.recycler.adapter.TransferAccountOptionAccountAdapter$Companion$diffCallback$1.ColorUtilsCompanion(br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem, br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankContactListItem):boolean");
        }
    };
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<BankContactListItem, Unit> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<BankAccountContactCellVO, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Function1<PixAccountContactCellVO, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean IsEnabledMessageCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public TransferAccountOptionAccountAdapter(Function1<? super BankContactListItem, Unit> function1, Function1<? super PixAccountContactCellVO, Unit> function12, Function1<? super BankAccountContactCellVO, Unit> function13, Function0<Unit> function0) {
        super(IsEnabledMessage);
        this.FlutterError = function1;
        this.IsEnabledMessage = function12;
        this.ColorUtilsCompanion = function13;
        this.ColorUtils = function0;
    }

    private final void ColorUtilsCompanion(boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 27;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessageCompanion = z;
        notifyItemRangeChanged(1, this.ColorUtils.Messages_gKt.size());
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/recycler/adapter/TransferAccountOptionAccountAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankContactListItem;", "IsEnabledMessage", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 81;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 89;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        AsyncListDiffer<T> asyncListDiffer = this.ColorUtils;
        if (i3 == 0) {
            return ((BankContactListItem) asyncListDiffer.Messages_gKt.get(p0)).getType().ordinal();
        }
        ((BankContactListItem) asyncListDiffer.Messages_gKt.get(p0)).getType().ordinal();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            BankContactAccountCellTypesEnum.Header.ordinal();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        if (p1 == BankContactAccountCellTypesEnum.Header.ordinal()) {
            ViewFinanceItemContactHeaderBinding viewFinanceItemContactHeaderBindingColorUtils = ViewFinanceItemContactHeaderBinding.ColorUtils(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(viewFinanceItemContactHeaderBindingColorUtils, "");
            return new TransferAccountHeaderViewHolder(viewFinanceItemContactHeaderBindingColorUtils);
        }
        if (p1 == BankContactAccountCellTypesEnum.ContactCell.ordinal()) {
            BankContactDeletableItemViewBinding bankContactDeletableItemViewBindingIsEnabledMessage = BankContactDeletableItemViewBinding.IsEnabledMessage(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(bankContactDeletableItemViewBindingIsEnabledMessage, "");
            ContactBankAccountViewHolder contactBankAccountViewHolder = new ContactBankAccountViewHolder(bankContactDeletableItemViewBindingIsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError);
            int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 5;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            return contactBankAccountViewHolder;
        }
        if (p1 == BankContactAccountCellTypesEnum.PixCell.ordinal()) {
            BankContactDeletableItemViewBinding bankContactDeletableItemViewBindingIsEnabledMessage2 = BankContactDeletableItemViewBinding.IsEnabledMessage(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(bankContactDeletableItemViewBindingIsEnabledMessage2, "");
            return new PixBankAccountViewHolder(bankContactDeletableItemViewBindingIsEnabledMessage2, this.IsEnabledMessage, this.FlutterError);
        }
        if (p1 != BankContactAccountCellTypesEnum.ChangeLimitCell.ordinal()) {
            throw new IllegalArgumentException();
        }
        ViewFinanceChangeLimitBinding viewFinanceChangeLimitBindingColorUtilsCompanion = ViewFinanceChangeLimitBinding.ColorUtilsCompanion(LayoutInflater.from(p0.getContext()), p0);
        Intrinsics.checkNotNullExpressionValue(viewFinanceChangeLimitBindingColorUtilsCompanion, "");
        ChangeAccountLimitViewHolder changeAccountLimitViewHolder = new ChangeAccountLimitViewHolder(viewFinanceChangeLimitBindingColorUtilsCompanion, this.ColorUtils);
        int i5 = WakelockPlusApiCompanion + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        int i6 = i5 % 2;
        return changeAccountLimitViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (p0 instanceof ContactBankAccountViewHolder) {
            int i4 = WakelockPlusApiCompanion + 119;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                Object obj = this.ColorUtils.Messages_gKt.get(p1);
                Intrinsics.checkNotNull(obj, "");
                ((ContactBankAccountViewHolder) p0).ColorUtilsCompanion((BankAccountContactCellVO) obj, this.IsEnabledMessageCompanion);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            Object obj3 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNull(obj3, "");
            ((ContactBankAccountViewHolder) p0).ColorUtilsCompanion((BankAccountContactCellVO) obj3, this.IsEnabledMessageCompanion);
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 35;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        if (p0 instanceof PixBankAccountViewHolder) {
            Object obj4 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNull(obj4, "");
            ((PixBankAccountViewHolder) p0).IsEnabledMessage((PixAccountContactCellVO) obj4, this.IsEnabledMessageCompanion);
        } else {
            if (!(p0 instanceof TransferAccountHeaderViewHolder)) {
                if (!(p0 instanceof ChangeAccountLimitViewHolder)) {
                    throw new IllegalArgumentException(String.valueOf(p0));
                }
                Object obj5 = this.ColorUtils.Messages_gKt.get(p1);
                Intrinsics.checkNotNull(obj5, "");
                ((ChangeAccountLimitViewHolder) p0).IsEnabledMessage((ChangeLimitCTACellVO) obj5);
                return;
            }
            int i7 = WakelockPlusApiCompanion + 21;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i7 % 128;
            int i8 = i7 % 2;
            Object obj6 = this.ColorUtils.Messages_gKt.get(p1);
            Intrinsics.checkNotNull(obj6, "");
            ((TransferAccountHeaderViewHolder) p0).IsEnabledMessageCompanion((BankAccountHeaderCellVO) obj6);
        }
    }

    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        ColorUtilsCompanion(!(i2 % 2 == 0 ? this.IsEnabledMessageCompanion : this.IsEnabledMessageCompanion));
    }
}
