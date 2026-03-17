package br.com.xp.productoperations.flow.bankSelector;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.productoperations.databinding.ItemCustomerAccountBinding;
import br.com.xp.productoperations.flow.bankSelector.domain.IBankSelectorAnalytics;
import br.com.xp.productoperations.redemption.data.model.BankAccount;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\r\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u001eB#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ#\u0010\f\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0018R\"\u0010\u0012\u001a\u00020\u00068\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0012\u0010\u001a\"\u0004\b\u0017\u0010\u001bR\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00060\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter$BankViewHolder;", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "p0", "Lkotlin/Function1;", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "", "p1", "<init>", "(Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;Lkotlin/jvm/functions/Function1;)V", "", "FlutterError", "(Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter$BankViewHolder;I)V", "Landroid/view/ViewGroup;", "ColorUtils", "(Landroid/view/ViewGroup;)Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter$BankViewHolder;", "", "IsEnabledMessageCompanion", "(Ljava/util/List;)V", "getItemCount", "()I", "Lbr/com/xp/productoperations/flow/bankSelector/domain/IBankSelectorAnalytics;", "IsEnabledMessage", "Lkotlin/jvm/functions/Function1;", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "()Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "ColorUtilsCompanion", "Ljava/util/List;", "BankViewHolder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankAdapter extends RecyclerView.Adapter<BankViewHolder> {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;
    private List<BankAccount> ColorUtilsCompanion;
    private final Function1<BankAccount, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public BankAccount IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IBankSelectorAnalytics IsEnabledMessage;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FlutterError((BankViewHolder) viewHolder, i);
        int i5 = ColorUtils + 15;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 43;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        BankViewHolder bankViewHolderColorUtils = ColorUtils(viewGroup);
        int i5 = ToggleMessage + 105;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return bankViewHolderColorUtils;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BankAdapter(IBankSelectorAnalytics iBankSelectorAnalytics, Function1<? super BankAccount, Unit> function1) {
        Intrinsics.checkNotNullParameter(iBankSelectorAnalytics, "");
        Intrinsics.checkNotNullParameter(function1, "");
        this.IsEnabledMessage = iBankSelectorAnalytics;
        this.FlutterError = function1;
        this.ColorUtilsCompanion = CollectionsKt.emptyList();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r1 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r2 = r2 + 31;
        br.com.xp.productoperations.flow.bankSelector.BankAdapter.ToggleMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xp.productoperations.redemption.data.model.BankAccount IsEnabledMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.flow.bankSelector.BankAdapter.ToggleMessage
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.productoperations.flow.bankSelector.BankAdapter.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L17
            br.com.xp.productoperations.redemption.data.model.BankAccount r1 = r4.IsEnabledMessageCompanion
            r3 = 11
            int r3 = r3 / 0
            if (r1 == 0) goto L23
            goto L1b
        L17:
            br.com.xp.productoperations.redemption.data.model.BankAccount r1 = r4.IsEnabledMessageCompanion
            if (r1 == 0) goto L23
        L1b:
            int r2 = r2 + 31
            int r3 = r2 % 128
            br.com.xp.productoperations.flow.bankSelector.BankAdapter.ToggleMessage = r3
            int r2 = r2 % r0
            return r1
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.bankSelector.BankAdapter.IsEnabledMessageCompanion():br.com.xp.productoperations.redemption.data.model.BankAccount");
    }

    private static final void IsEnabledMessageCompanion(BankAdapter bankAdapter, BankAccount bankAccount) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankAdapter, "");
            Intrinsics.checkNotNullParameter(bankAccount, "");
            bankAdapter.IsEnabledMessage(bankAccount);
            bankAdapter.IsEnabledMessage.FlutterError(bankAccount);
            bankAdapter.notifyDataSetChanged();
            bankAdapter.FlutterError.invoke(bankAdapter.IsEnabledMessageCompanion());
            throw null;
        }
        Intrinsics.checkNotNullParameter(bankAdapter, "");
        Intrinsics.checkNotNullParameter(bankAccount, "");
        bankAdapter.IsEnabledMessage(bankAccount);
        bankAdapter.IsEnabledMessage.FlutterError(bankAccount);
        bankAdapter.notifyDataSetChanged();
        bankAdapter.FlutterError.invoke(bankAdapter.IsEnabledMessageCompanion());
        int i3 = ToggleMessage + 83;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void FlutterError(BankViewHolder p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final BankAccount bankAccount = this.ColorUtilsCompanion.get(p1);
        p0.itemView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.bankSelector.BankAdapter$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 51;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                BankAdapter bankAdapter = this.ColorUtils;
                if (i4 != 0) {
                    BankAdapter.$r8$lambda$oBYczpjRaVqT6Kf96VFBLHpRJW0(bankAdapter, bankAccount, view);
                    return;
                }
                BankAdapter.$r8$lambda$oBYczpjRaVqT6Kf96VFBLHpRJW0(bankAdapter, bankAccount, view);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        p0.FlutterError(bankAccount);
        int i2 = ColorUtils + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BankViewHolder ColorUtils(ViewGroup viewGroup) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        ItemCustomerAccountBinding itemCustomerAccountBindingIsEnabledMessage = ItemCustomerAccountBinding.IsEnabledMessage(ContextExtensionKt.ColorUtils(context));
        Intrinsics.checkNotNullExpressionValue(itemCustomerAccountBindingIsEnabledMessage, "");
        BankViewHolder bankViewHolder = new BankViewHolder(this, itemCustomerAccountBindingIsEnabledMessage);
        int i2 = ToggleMessage + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return bankViewHolder;
        }
        throw null;
    }

    public final void IsEnabledMessageCompanion(List<BankAccount> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = p0;
            p0.iterator();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = p0;
        Iterator<T> it = p0.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            int i3 = ToggleMessage + 33;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Object next = it.next();
            if (((BankAccount) next).isSelected()) {
                obj = next;
                break;
            }
        }
        BankAccount bankAccount = (BankAccount) obj;
        if (bankAccount == null) {
            int i5 = ColorUtils + 81;
            ToggleMessage = i5 % 128;
            bankAccount = (i5 % 2 == 0 ? this.ColorUtilsCompanion : this.ColorUtilsCompanion).get(0);
        }
        IsEnabledMessage(bankAccount);
        notifyDataSetChanged();
        this.FlutterError.invoke(IsEnabledMessageCompanion());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size();
        int i4 = ColorUtils + 31;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter$BankViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/productoperations/databinding/ItemCustomerAccountBinding;", "p0", "<init>", "(Lbr/com/xp/productoperations/flow/bankSelector/BankAdapter;Lbr/com/xp/productoperations/databinding/ItemCustomerAccountBinding;)V", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "", "FlutterError", "(Lbr/com/xp/productoperations/redemption/data/model/BankAccount;)V", "ColorUtils", "Lbr/com/xp/productoperations/databinding/ItemCustomerAccountBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public final class BankViewHolder extends RecyclerView.ViewHolder {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final ItemCustomerAccountBinding IsEnabledMessage;
        final /* synthetic */ BankAdapter ColorUtilsCompanion;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BankViewHolder(BankAdapter bankAdapter, ItemCustomerAccountBinding itemCustomerAccountBinding) {
            super(itemCustomerAccountBinding.IsEnabledMessage());
            Intrinsics.checkNotNullParameter(itemCustomerAccountBinding, "");
            this.ColorUtilsCompanion = bankAdapter;
            this.IsEnabledMessage = itemCustomerAccountBinding;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0044  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0033  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void FlutterError(br.com.xp.productoperations.redemption.data.model.BankAccount r6) {
            /*
                r5 = this;
                r0 = 2
                int r1 = r0 % r0
                int r1 = br.com.xp.productoperations.flow.bankSelector.BankAdapter.BankViewHolder.IsEnabledMessage
                int r1 = r1 + 31
                int r2 = r1 % 128
                br.com.xp.productoperations.flow.bankSelector.BankAdapter.BankViewHolder.FlutterError = r2
                int r1 = r1 % r0
                r2 = 0
                java.lang.String r3 = ""
                if (r1 != 0) goto L24
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                br.com.xp.productoperations.flow.bankSelector.BankAdapter r1 = r5.ColorUtilsCompanion
                br.com.xp.productoperations.redemption.data.model.BankAccount r1 = r1.IsEnabledMessageCompanion()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                r4 = 24
                int r4 = r4 / r2
                if (r1 == 0) goto L44
                goto L33
            L24:
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r3)
                br.com.xp.productoperations.flow.bankSelector.BankAdapter r1 = r5.ColorUtilsCompanion
                br.com.xp.productoperations.redemption.data.model.BankAccount r1 = r1.IsEnabledMessageCompanion()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
                if (r1 == 0) goto L44
            L33:
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r0 = r5.IsEnabledMessage
                android.widget.TextView r0 = r0.IsEnabledMessage
                r1 = 0
                r3 = 1
                r0.setTypeface(r1, r3)
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r0 = r5.IsEnabledMessage
                android.widget.ImageView r0 = r0.ColorUtilsCompanion
                r0.setVisibility(r2)
                goto L5b
            L44:
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r1 = r5.IsEnabledMessage
                android.widget.LinearLayout r1 = r1.IsEnabledMessage()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r3)
                android.view.View r1 = (android.view.View) r1
                br.com.xp.shared.extensions.KotlinExtensionsKt.IsEnabledMessage(r1)
                int r1 = br.com.xp.productoperations.flow.bankSelector.BankAdapter.BankViewHolder.FlutterError
                int r1 = r1 + 77
                int r2 = r1 % 128
                br.com.xp.productoperations.flow.bankSelector.BankAdapter.BankViewHolder.IsEnabledMessage = r2
                int r1 = r1 % r0
            L5b:
                java.lang.String r0 = r6.getAccount()
                java.lang.String r1 = r6.getAccountDigit()
                int r2 = r6.getAgency()
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r0)
                java.lang.String r0 = "-"
                r3.append(r0)
                r3.append(r1)
                java.lang.String r0 = " / "
                r3.append(r0)
                r3.append(r2)
                java.lang.String r0 = r3.toString()
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r1 = r5.IsEnabledMessage
                android.widget.TextView r1 = r1.IsEnabledMessage
                java.lang.String r2 = r6.getBankName()
                java.lang.CharSequence r2 = (java.lang.CharSequence) r2
                r1.setText(r2)
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r1 = r5.IsEnabledMessage
                android.widget.TextView r1 = r1.ColorUtils
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                r1.setText(r0)
                br.com.xp.productoperations.databinding.ItemCustomerAccountBinding r0 = r5.IsEnabledMessage
                android.widget.TextView r0 = r0.IsEnabledMessageCompanion
                java.lang.String r6 = r6.getAccountTypeString()
                java.lang.CharSequence r6 = (java.lang.CharSequence) r6
                r0.setText(r6)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.bankSelector.BankAdapter.BankViewHolder.FlutterError(br.com.xp.productoperations.redemption.data.model.BankAccount):void");
        }
    }

    private void IsEnabledMessage(BankAccount bankAccount) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bankAccount, "");
        this.IsEnabledMessageCompanion = bankAccount;
        if (i3 == 0) {
            int i4 = 59 / 0;
        }
    }

    private static /* synthetic */ void IsEnabledMessage(BankAdapter bankAdapter, BankAccount bankAccount, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(bankAdapter, bankAccount);
                Callback.onClick_exit();
            } else {
                IsEnabledMessageCompanion(bankAdapter, bankAccount);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$oBYczpjRaVqT6Kf96VFBLHpRJW0(BankAdapter bankAdapter, BankAccount bankAccount, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(bankAdapter, bankAccount, view);
        int i4 = ColorUtils + 117;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
