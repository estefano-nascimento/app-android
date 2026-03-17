package br.com.xp.push.approvals.presentation.adapter;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/push/approvals/presentation/adapter/TabHorizontalAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "p0", "", "Landroidx/fragment/app/Fragment;", "p1", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;)V", "", "IsEnabledMessage", "(I)Landroidx/fragment/app/Fragment;", "getItemCount", "()I", "ColorUtils", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TabHorizontalAdapter extends FragmentStateAdapter {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<Fragment> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TabHorizontalAdapter(FragmentActivity fragmentActivity, List<? extends Fragment> list) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.get(p0);
        }
        int i3 = 10 / 0;
        return this.IsEnabledMessage.get(p0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.size();
            obj.hashCode();
            throw null;
        }
        int size = this.IsEnabledMessage.size();
        int i3 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return size;
        }
        throw null;
    }
}
