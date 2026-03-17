package br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.finance.navigations.model.bankcontacts.model.BankContact;
import br.com.xpinc.financecomponenents.cell.CellWithInitialsAvatarView;
import br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.BankContactAdapter;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u00122\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0012\u0013B\u001f\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter$BankContactViewHolder;", "Lkotlin/Function1;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/ViewGroup;", "", "p1", "IsEnabledMessage", "(Landroid/view/ViewGroup;)Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter$BankContactViewHolder;", "FlutterError", "(Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter$BankContactViewHolder;I)V", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function1;", "Companion", "BankContactViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankContactAdapter extends ListAdapter<BankContact, BankContactViewHolder> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final DiffUtil.ItemCallback<BankContact> FlutterError = new DiffUtil.ItemCallback<BankContact>() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.BankContactAdapter$Companion$diffCallback$1
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areContentsTheSame(BankContact bankContact, BankContact bankContact2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            IsEnabledMessageCompanion = i2 % 128;
            BankContact bankContact3 = bankContact;
            BankContact bankContact4 = bankContact2;
            if (i2 % 2 == 0) {
                return IsEnabledMessage(bankContact3, bankContact4);
            }
            IsEnabledMessage(bankContact3, bankContact4);
            throw null;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final /* synthetic */ boolean areItemsTheSame(BankContact bankContact, BankContact bankContact2) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 41;
            IsEnabledMessageCompanion = i2 % 128;
            BankContact bankContact3 = bankContact;
            BankContact bankContact4 = bankContact2;
            if (i2 % 2 == 0) {
                return IsEnabledMessageCompanion(bankContact3, bankContact4);
            }
            IsEnabledMessageCompanion(bankContact3, bankContact4);
            throw null;
        }

        private static boolean IsEnabledMessageCompanion(BankContact p0, BankContact p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 59;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                return Intrinsics.areEqual(p0.getContactId(), p1.getContactId());
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            boolean zAreEqual = Intrinsics.areEqual(p0.getContactId(), p1.getContactId());
            int i3 = 88 / 0;
            return zAreEqual;
        }

        private static boolean IsEnabledMessage(BankContact p0, BankContact p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 39;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            if (Intrinsics.areEqual(p0.getName(), p1.getName()) && p0.getPixKeys().size() == p1.getPixKeys().size()) {
                int i4 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                if (p0.getAccounts().size() == p1.getAccounts().size()) {
                    return true;
                }
            }
            return false;
        }
    };
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int ToggleMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<BankContact, Unit> IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ BankContactAdapter(Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            int i2 = ToggleMessage + 45;
            Messages_gKt = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i3 = 2 % 2;
            function1 = null;
        }
        this(function1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 49;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Object obj = null;
        FlutterError((BankContactViewHolder) viewHolder, i);
        if (i4 != 0) {
            obj.hashCode();
            throw null;
        }
        int i5 = ToggleMessage + 97;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 95;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        BankContactViewHolder bankContactViewHolderIsEnabledMessage = IsEnabledMessage(viewGroup);
        int i5 = Messages_gKt + 63;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return bankContactViewHolderIsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter$Companion;", "", "<init>", "()V", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "FlutterError", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BankContactAdapter(Function1<? super BankContact, Unit> function1) {
        super(FlutterError);
        this.IsEnabledMessage = function1;
    }

    static {
        int i = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static BankContactViewHolder IsEnabledMessage(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        BankContactViewHolder bankContactViewHolder = new BankContactViewHolder(new CellWithInitialsAvatarView(context, null, 0, 6, null));
        int i2 = Messages_gKt + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return bankContactViewHolder;
    }

    private void FlutterError(BankContactViewHolder p0, int p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object obj = this.ColorUtils.Messages_gKt.get(p1);
        Intrinsics.checkNotNullExpressionValue(obj, "");
        p0.IsEnabledMessage((BankContact) obj, this.IsEnabledMessage);
        int i4 = Messages_gKt + 99;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\n\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Lbr/com/xpinc/financeui/bankcontacts/contacts/presentation/adapter/BankContactAdapter$BankContactViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "p0", "<init>", "(Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;)V", "Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;", "Lkotlin/Function1;", "", "p1", "IsEnabledMessage", "(Lbr/com/xpinc/finance/navigations/model/bankcontacts/model/BankContact;Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/cell/CellWithInitialsAvatarView;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class BankContactViewHolder extends RecyclerView.ViewHolder {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final CellWithInitialsAvatarView ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankContactViewHolder(CellWithInitialsAvatarView cellWithInitialsAvatarView) {
            super(cellWithInitialsAvatarView);
            Intrinsics.checkNotNullParameter(cellWithInitialsAvatarView, "");
            this.ColorUtilsCompanion = cellWithInitialsAvatarView;
        }

        public final void IsEnabledMessage(final BankContact p0, final Function1<? super BankContact, Unit> p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            CellWithInitialsAvatarView cellWithInitialsAvatarView = this.ColorUtilsCompanion;
            cellWithInitialsAvatarView.setLabel(p0.getName());
            cellWithInitialsAvatarView.setAbbreviation(BankContactItemAdapterKt.ColorUtils(p0.getName()));
            cellWithInitialsAvatarView.setHasAction(true);
            cellWithInitialsAvatarView.setLayoutParams(new RecyclerView.LayoutParams(-1, -2));
            cellWithInitialsAvatarView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financeui.bankcontacts.contacts.presentation.adapter.BankContactAdapter$BankContactViewHolder$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 37;
                    ColorUtilsCompanion = i3 % 128;
                    int i4 = i3 % 2;
                    Function1 function1 = p1;
                    if (i4 != 0) {
                        BankContactAdapter.BankContactViewHolder.IsEnabledMessage(function1, p0, view);
                        return;
                    }
                    BankContactAdapter.BankContactViewHolder.IsEnabledMessage(function1, p0, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }

        private static final void ColorUtils(Function1 function1, BankContact bankContact) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(bankContact, "");
            if (function1 != null) {
                function1.invoke(bankContact);
                int i4 = ColorUtilsCompanion + 53;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        private static /* synthetic */ void FlutterError(Function1 function1, BankContact bankContact, View view) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 69;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                ColorUtils(function1, bankContact);
                Callback.onClick_exit();
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public static /* synthetic */ void IsEnabledMessage(Function1 function1, BankContact bankContact, View view) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            FlutterError(function1, bankContact, view);
            if (i3 != 0) {
                throw null;
            }
        }
    }

    public BankContactAdapter() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
