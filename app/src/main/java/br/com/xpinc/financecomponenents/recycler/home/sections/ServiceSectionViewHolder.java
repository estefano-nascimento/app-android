package br.com.xpinc.financecomponenents.recycler.home.sections;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.ItemCellServiceSectionBinding;
import br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration;
import br.com.xpinc.financecomponenents.recycler.home.ServiceAdapter;
import br.com.xpinc.financecomponenents.recycler.home.model.ServiceSection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/ServiceSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/ItemCellServiceSectionBinding;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/databinding/ItemCellServiceSectionBinding;Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/ServiceSection;", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/ServiceSection;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/ItemCellServiceSectionBinding;", "IsEnabledMessage", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ServiceSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ItemCellServiceSectionBinding IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ServiceAdapter FlutterError;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/ServiceSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/view/ViewGroup;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;", "p2", "Lbr/com/xpinc/financecomponenents/recycler/home/sections/ServiceSectionViewHolder;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/view/ViewGroup;Lbr/com/xpinc/financecomponenents/recycler/home/ServiceAdapter;)Lbr/com/xpinc/financecomponenents/recycler/home/sections/ServiceSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static ServiceSectionViewHolder IsEnabledMessageCompanion(Context p0, ViewGroup p1, ServiceAdapter p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            ItemCellServiceSectionBinding itemCellServiceSectionBindingIsEnabledMessage = ItemCellServiceSectionBinding.IsEnabledMessage(LayoutInflater.from(p0), p1);
            Intrinsics.checkNotNullExpressionValue(itemCellServiceSectionBindingIsEnabledMessage, "");
            ServiceSectionViewHolder serviceSectionViewHolder = new ServiceSectionViewHolder(itemCellServiceSectionBindingIsEnabledMessage, p2);
            int i2 = ColorUtilsCompanion + 25;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 27 / 0;
            }
            return serviceSectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceSectionViewHolder(ItemCellServiceSectionBinding itemCellServiceSectionBinding, ServiceAdapter serviceAdapter) {
        super(itemCellServiceSectionBinding.getRoot());
        Intrinsics.checkNotNullParameter(itemCellServiceSectionBinding, "");
        Intrinsics.checkNotNullParameter(serviceAdapter, "");
        this.IsEnabledMessage = itemCellServiceSectionBinding;
        this.FlutterError = serviceAdapter;
    }

    public final void ColorUtils(ServiceSection p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RecyclerView recyclerView = this.IsEnabledMessage.ColorUtils;
        recyclerView.setAdapter(this.FlutterError);
        recyclerView.setClipToPadding(false);
        recyclerView.hasFixedSize();
        recyclerView.addItemDecoration(new VerticalSpaceItemDecoration((int) this.IsEnabledMessage.getRoot().getContext().getResources().getDimension(R.dimen.FlutterError), 3));
        this.FlutterError.IsEnabledMessageCompanion(p0.getServices());
        int i2 = IsEnabledMessage + 93;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    static {
        int i = FlutterError + 111;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
