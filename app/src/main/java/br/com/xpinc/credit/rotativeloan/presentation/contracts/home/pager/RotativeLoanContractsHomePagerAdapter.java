package br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import br.com.xpinc.credit.rotativeloan.domain.model.RotativeLoanContractsTabVO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00182\u0006\u0010\u0006\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR&\u0010\u001e\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001dR\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00150\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xpinc/credit/rotativeloan/presentation/contracts/home/pager/RotativeLoanContractsHomePagerAdapter;", "Landroidx/viewpager2/adapter/FragmentStateAdapter;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "Lkotlin/Function0;", "", "p1", "Lkotlin/Function2;", "", "", "p2", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;)V", "getItemCount", "()I", "", "getItemId", "(I)J", "", "FlutterError", "(J)Z", "Landroidx/fragment/app/Fragment;", "IsEnabledMessage", "(I)Landroidx/fragment/app/Fragment;", "Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;", "ColorUtils", "(Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;Lbr/com/xpinc/credit/rotativeloan/domain/model/RotativeLoanContractsTabVO;)V", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function2;", "ColorUtilsCompanion", "", "WakelockPlusApi", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RotativeLoanContractsHomePagerAdapter extends FragmentStateAdapter {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function2<String, Integer, Unit> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function0<Unit> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final List<Fragment> ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RotativeLoanContractsHomePagerAdapter(AppCompatActivity appCompatActivity, Function0<Unit> function0, Function2<? super String, ? super Integer, Unit> function2) {
        super(appCompatActivity);
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(function2, "");
        this.FlutterError = function0;
        this.ColorUtilsCompanion = function2;
        this.ColorUtils = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils.size();
        }
        this.ColorUtils.size();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        long jHashCode = this.ColorUtils.get(p0).hashCode();
        int i4 = ToggleMessage + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return jHashCode;
        }
        throw null;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean FlutterError(long p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            this.ColorUtils.iterator();
            throw null;
        }
        Iterator<T> it = this.ColorUtils.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((Fragment) next).hashCode() == p0) {
                obj = next;
                break;
            }
        }
        if (obj != null) {
            int i3 = ToggleMessage + 23;
            Messages_gKt = i3 % 128;
            if (i3 % 2 == 0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 53;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Fragment fragment = this.ColorUtils.get(p0);
        int i4 = ToggleMessage + 81;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return fragment;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter, String str) {
        Function2<String, Integer, Unit> function2;
        int i;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 85;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomePagerAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            function2 = rotativeLoanContractsHomePagerAdapter.ColorUtilsCompanion;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomePagerAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            function2 = rotativeLoanContractsHomePagerAdapter.ColorUtilsCompanion;
            i = 0;
        }
        function2.invoke(str, i);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 33;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter, String str) {
        Function2<String, Integer, Unit> function2;
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 25;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomePagerAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            function2 = rotativeLoanContractsHomePagerAdapter.ColorUtilsCompanion;
            i = 1;
        } else {
            Intrinsics.checkNotNullParameter(rotativeLoanContractsHomePagerAdapter, "");
            Intrinsics.checkNotNullParameter(str, "");
            function2 = rotativeLoanContractsHomePagerAdapter.ColorUtilsCompanion;
            i = 1;
        }
        function2.invoke(str, i);
        return Unit.INSTANCE;
    }

    public final void ColorUtils(RotativeLoanContractsTabVO p0, RotativeLoanContractsTabVO p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        List<Fragment> list = this.ColorUtils;
        list.clear();
        list.add(new RotativeLoanContractsHomePagerFragment(p0, this.FlutterError, new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerAdapter$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 113;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    RotativeLoanContractsHomePagerAdapter.FlutterError(this.ColorUtils, (String) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitFlutterError = RotativeLoanContractsHomePagerAdapter.FlutterError(this.ColorUtils, (String) obj);
                int i4 = FlutterError + 103;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        list.add(new RotativeLoanContractsHomePagerFragment(p1, this.FlutterError, new Function1() { // from class: br.com.xpinc.credit.rotativeloan.presentation.contracts.home.pager.RotativeLoanContractsHomePagerAdapter$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = RotativeLoanContractsHomePagerAdapter.ColorUtils(this.IsEnabledMessage, (String) obj);
                int i5 = IsEnabledMessageCompanion + 73;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        }));
        notifyItemChanged(0);
        notifyItemChanged(1);
        int i2 = Messages_gKt + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit ColorUtils(RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(rotativeLoanContractsHomePagerAdapter, str);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(rotativeLoanContractsHomePagerAdapter, str);
        int i3 = Messages_gKt + 1;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(RotativeLoanContractsHomePagerAdapter rotativeLoanContractsHomePagerAdapter, String str) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(rotativeLoanContractsHomePagerAdapter, str);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(rotativeLoanContractsHomePagerAdapter, str);
        int i3 = ToggleMessage + 5;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }
}
