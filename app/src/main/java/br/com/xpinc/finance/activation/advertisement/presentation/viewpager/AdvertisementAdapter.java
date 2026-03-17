package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0013R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/AdvertisementAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/fragment/app/FragmentActivity;", "p0", "", "Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;", "p1", "", "p2", "<init>", "(Landroidx/fragment/app/FragmentActivity;Ljava/util/List;Z)V", "", "getItemCount", "()I", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(I)Landroidx/fragment/app/Fragment;", "ColorUtilsCompanion", "(ILandroidx/fragment/app/Fragment;)Landroidx/fragment/app/Fragment;", "(I)Z", "Messages_gKt", "Ljava/util/List;", "ColorUtils", "Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AdvertisementAdapter extends FragmentStateAdapter {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<PageVO> ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvertisementAdapter(FragmentActivity fragmentActivity, List<PageVO> list, boolean z) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.ColorUtilsCompanion = list;
        this.IsEnabledMessage = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        int size = this.ColorUtilsCompanion.size() + 1;
        int i4 = ToggleMessage + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return size;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment IsEnabledMessage(int p0) {
        boolean z;
        StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0 ? (z = this.IsEnabledMessage) : (z = this.IsEnabledMessage)) {
            startUsingRicoDigitalAccountFragment = new StartUsingRicoDigitalAccountFragment();
            int i3 = ToggleMessage + 123;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        } else {
            if (z) {
                throw new NoWhenBranchMatchedException();
            }
            startUsingRicoDigitalAccountFragment = new StartUsingTheDigitalAccountNowPageFragment();
        }
        return ColorUtilsCompanion(p0, startUsingRicoDigitalAccountFragment);
    }

    private final Fragment ColorUtilsCompanion(int p0, Fragment p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(p0);
            throw null;
        }
        if (!ColorUtilsCompanion(p0)) {
            p1 = new Fragment(this.ColorUtilsCompanion.get(p0).getLayout());
        }
        int i3 = ToggleMessageCompanion + 115;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return p1;
    }

    private final boolean ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 119;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtilsCompanion.size();
            obj.hashCode();
            throw null;
        }
        boolean z = false;
        if (p0 == this.ColorUtilsCompanion.size()) {
            int i3 = ToggleMessage + 57;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                z = true;
            }
        } else {
            int i4 = ToggleMessage + 7;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = ToggleMessage + 87;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return z;
        }
        throw null;
    }
}
