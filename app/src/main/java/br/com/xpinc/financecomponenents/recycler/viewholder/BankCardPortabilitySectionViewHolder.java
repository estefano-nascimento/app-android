package br.com.xpinc.financecomponenents.recycler.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.databinding.ItemPortabilitySectionBinding;
import br.com.xpinc.financecomponenents.patterns.IActionClickListener;
import br.com.xpinc.financecomponenents.recycler.home.model.portability.BankCardPortabilitySection;
import br.com.xpinc.financecomponenents.recycler.home.model.portability.PortabilitySectionAction;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardPortabilitySectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/ItemPortabilitySectionBinding;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/databinding/ItemPortabilitySectionBinding;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/BankCardPortabilitySection;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/BankCardPortabilitySection;)V", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/portability/BankCardPortabilitySection;)V", "FlutterError", "Lbr/com/xpinc/financecomponenents/databinding/ItemPortabilitySectionBinding;", "ColorUtilsCompanion", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BankCardPortabilitySectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private IActionClickListener ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ItemPortabilitySectionBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IActionClickListener IsEnabledMessageCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankCardPortabilitySectionViewHolder(ItemPortabilitySectionBinding itemPortabilitySectionBinding, IActionClickListener iActionClickListener) {
        super(itemPortabilitySectionBinding.getRoot());
        Intrinsics.checkNotNullParameter(itemPortabilitySectionBinding, "");
        Intrinsics.checkNotNullParameter(iActionClickListener, "");
        this.ColorUtilsCompanion = itemPortabilitySectionBinding;
        this.IsEnabledMessageCompanion = iActionClickListener;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardPortabilitySectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardPortabilitySectionViewHolder;", "ColorUtils", "(Landroid/view/ViewGroup;Lbr/com/xpinc/financecomponenents/patterns/IActionClickListener;)Lbr/com/xpinc/financecomponenents/recycler/viewholder/BankCardPortabilitySectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static BankCardPortabilitySectionViewHolder ColorUtils(ViewGroup p0, IActionClickListener p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ItemPortabilitySectionBinding itemPortabilitySectionBindingIsEnabledMessageCompanion = ItemPortabilitySectionBinding.IsEnabledMessageCompanion(LayoutInflater.from(p0.getContext()), p0);
            Intrinsics.checkNotNullExpressionValue(itemPortabilitySectionBindingIsEnabledMessageCompanion, "");
            BankCardPortabilitySectionViewHolder bankCardPortabilitySectionViewHolder = new BankCardPortabilitySectionViewHolder(itemPortabilitySectionBindingIsEnabledMessageCompanion, p1);
            int i2 = FlutterError + 29;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return bankCardPortabilitySectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void IsEnabledMessageCompanion(IActionClickListener p0, BankCardPortabilitySection p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            this.ColorUtils = p0;
            ColorUtils(p1);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        this.ColorUtils = p0;
        ColorUtils(p1);
        throw null;
    }

    private final void ColorUtils(BankCardPortabilitySection p0) {
        int i = 2 % 2;
        ItemPortabilitySectionBinding itemPortabilitySectionBinding = this.ColorUtilsCompanion;
        itemPortabilitySectionBinding.IsEnabledMessageCompanion.setText(p0.getHeader());
        itemPortabilitySectionBinding.ColorUtils.setInstitution(p0.getInstitution());
        itemPortabilitySectionBinding.ColorUtils.setBranchTitle(p0.getStatusTitle());
        itemPortabilitySectionBinding.ColorUtils.setBranch(p0.getStatus());
        itemPortabilitySectionBinding.ColorUtils.setAccountTitle(p0.getCurrentDaysTitle());
        itemPortabilitySectionBinding.ColorUtils.setAccount(p0.getCurrentDays());
        itemPortabilitySectionBinding.IsEnabledMessage.setText(p0.getCheckPortabilityBtnText());
        itemPortabilitySectionBinding.ColorUtils.setAccountCopyIconVisible(false);
        itemPortabilitySectionBinding.ColorUtils.setBranchCopyIconVisible(false);
        itemPortabilitySectionBinding.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.financecomponenents.recycler.viewholder.BankCardPortabilitySectionViewHolder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                BankCardPortabilitySectionViewHolder.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                if (i4 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = ColorUtils + 103;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(BankCardPortabilitySectionViewHolder bankCardPortabilitySectionViewHolder) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bankCardPortabilitySectionViewHolder, "");
        IActionClickListener iActionClickListener = bankCardPortabilitySectionViewHolder.ColorUtils;
        if (iActionClickListener != null) {
            iActionClickListener.ColorUtilsCompanion(PortabilitySectionAction.OnCheckCurrentPortabilityClicked.INSTANCE);
            int i2 = IsEnabledMessageCompanion + 69;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = ColorUtils + 33;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void FlutterError(BankCardPortabilitySectionViewHolder bankCardPortabilitySectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(bankCardPortabilitySectionViewHolder);
                Callback.onClick_exit();
                int i4 = 57 / 0;
            } else {
                ColorUtils(bankCardPortabilitySectionViewHolder);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = Messages_gKt + 49;
        WakelockPlusApi = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(BankCardPortabilitySectionViewHolder bankCardPortabilitySectionViewHolder, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(bankCardPortabilitySectionViewHolder, view);
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
