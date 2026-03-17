package br.com.xpinc.financecomponenents.recycler.home.sections;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.databinding.ItemCellShortcutSectionBinding;
import br.com.xpinc.financecomponenents.recycler.decoration.VerticalSpaceItemDecoration;
import br.com.xpinc.financecomponenents.recycler.home.ShortcutAdapter;
import br.com.xpinc.financecomponenents.recycler.home.model.ShortcutSection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/ShortcutSectionViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/financecomponenents/databinding/ItemCellShortcutSectionBinding;", "p0", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "p1", "<init>", "(Lbr/com/xpinc/financecomponenents/databinding/ItemCellShortcutSectionBinding;Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;)V", "Lbr/com/xpinc/financecomponenents/recycler/home/model/ShortcutSection;", "", "IsEnabledMessage", "(Lbr/com/xpinc/financecomponenents/recycler/home/model/ShortcutSection;)V", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/ItemCellShortcutSectionBinding;", "FlutterError", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShortcutSectionViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ItemCellShortcutSectionBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ShortcutAdapter ColorUtils;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/sections/ShortcutSectionViewHolder$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/view/ViewGroup;", "p1", "Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;", "p2", "Lbr/com/xpinc/financecomponenents/recycler/home/sections/ShortcutSectionViewHolder;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/view/ViewGroup;Lbr/com/xpinc/financecomponenents/recycler/home/ShortcutAdapter;)Lbr/com/xpinc/financecomponenents/recycler/home/sections/ShortcutSectionViewHolder;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static ShortcutSectionViewHolder IsEnabledMessageCompanion(Context p0, ViewGroup p1, ShortcutAdapter p2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            ItemCellShortcutSectionBinding itemCellShortcutSectionBindingIsEnabledMessage = ItemCellShortcutSectionBinding.IsEnabledMessage(LayoutInflater.from(p0), p1);
            Intrinsics.checkNotNullExpressionValue(itemCellShortcutSectionBindingIsEnabledMessage, "");
            ShortcutSectionViewHolder shortcutSectionViewHolder = new ShortcutSectionViewHolder(itemCellShortcutSectionBindingIsEnabledMessage, p2);
            int i2 = IsEnabledMessage + 13;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 67 / 0;
            }
            return shortcutSectionViewHolder;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShortcutSectionViewHolder(ItemCellShortcutSectionBinding itemCellShortcutSectionBinding, ShortcutAdapter shortcutAdapter) {
        super(itemCellShortcutSectionBinding.getRoot());
        Intrinsics.checkNotNullParameter(itemCellShortcutSectionBinding, "");
        Intrinsics.checkNotNullParameter(shortcutAdapter, "");
        this.FlutterError = itemCellShortcutSectionBinding;
        this.ColorUtils = shortcutAdapter;
    }

    public final void IsEnabledMessage(ShortcutSection p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        RecyclerView recyclerView = this.FlutterError.ColorUtils;
        recyclerView.setAdapter(this.ColorUtils);
        recyclerView.hasFixedSize();
        recyclerView.addItemDecoration(new VerticalSpaceItemDecoration((int) this.FlutterError.getRoot().getContext().getResources().getDimension(R.dimen.ToggleMessageCompanion), 3));
        this.ColorUtils.FlutterError(p0.getShortcuts());
        int i2 = WakelockPlusApiCompanion + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    static {
        int i = ColorUtils + 51;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
