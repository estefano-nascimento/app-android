package br.com.xpinc.stock.presentation;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0004\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012"}, d2 = {"Lbr/com/xpinc/stock/presentation/StocksMarketAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "p0", "", "Lbr/com/xpinc/stock/presentation/StockMarketTabModel;", "p1", "<init>", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(I)Landroidx/fragment/app/Fragment;", "ColorUtilsCompanion", "()I", "", "FlutterError", "(I)Ljava/lang/CharSequence;", "Ljava/util/List;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StocksMarketAdapter extends FragmentPagerAdapter {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;
    private final List<StockMarketTabModel> IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StocksMarketAdapter(FragmentManager fragmentManager, List<StockMarketTabModel> list) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.IsEnabledMessage = list;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment IsEnabledMessage(int p0) {
        Fragment fragmentIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentIsEnabledMessageCompanion = this.IsEnabledMessage.get(p0).IsEnabledMessageCompanion();
            int i3 = 78 / 0;
        } else {
            fragmentIsEnabledMessageCompanion = this.IsEnabledMessage.get(p0).IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApi + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 5 / 0;
        }
        return fragmentIsEnabledMessageCompanion;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage.size();
        }
        int i3 = 8 / 0;
        return this.IsEnabledMessage.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = this.IsEnabledMessage.get(p0).ColorUtils();
        int i4 = WakelockPlusApi + 41;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 90 / 0;
        }
        return strColorUtils;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/presentation/StocksMarketAdapter$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 31;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
