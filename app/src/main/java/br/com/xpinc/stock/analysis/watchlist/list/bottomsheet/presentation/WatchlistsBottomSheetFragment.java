package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistsBottomSheetBinding;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.widget.xpviewcomponents.DaggerBottomSheetDialogFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J!\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00060\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\f\u001a\u00020\u001c¢\u0006\u0004\b\u0013\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001b2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0019\u001a\u00020'8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0019\u0010(\u001a\u0004\b\u0019\u0010)\"\u0004\b\u0012\u0010*R\"\u0010\u0012\u001a\u00020+8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b\u0012\u0010/R$\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u00100R\u001e\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0013\u00101R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u00102"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment;", "Lbr/com/xpinc/stock/widget/xpviewcomponents/DaggerBottomSheetDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "IsEnabledMessageCompanion", "ColorUtils", "Lkotlin/Function1;", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "FlutterError", "(Lkotlin/jvm/functions/Function1;)Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment;", "Lkotlin/Function0;", "ColorUtilsCompanion", "(Lkotlin/jvm/functions/Function0;)Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment;", "Landroidx/fragment/app/FragmentManager;", "", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Ljava/lang/String;)V", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "factory", "Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "getFactory", "()Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;", "setFactory", "(Lbr/com/xpinc/mobile/commons/base/DaggerViewModelFactory;)V", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;", "()Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistBottomSheetViewModel;)V", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetBinding;", "()Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetBinding;", "(Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistsBottomSheetBinding;)V", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "Ljava/lang/String;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistsBottomSheetFragment extends DaggerBottomSheetDialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Function0<Unit> IsEnabledMessage;
    public WatchlistBottomSheetViewModel ColorUtilsCompanion;
    private Function1<? super WatchlistVO, Unit> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public FragmentWatchlistsBottomSheetBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils = "";

    @Inject
    public DaggerViewModelFactory factory;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = (~(i3 | i2)) | i6;
        int i8 = i2 | i3 | i6;
        int i9 = ~i3;
        int i10 = i3 + i6 + i5 + ((-421447895) * i) + ((-859425246) * i4);
        int i11 = i10 * i10;
        int i12 = (i3 * (-629045104)) + 1817116672 + ((-629045104) * i6) + (i7 * (-1407420559)) + ((-1407420559) * i8) + (1407420559 * i9) + ((-2036465664) * i5) + ((-2125594624) * i) + (888930304 * i4) + (441384960 * i11);
        int i13 = (i3 * 1303038832) + 2077918271 + (i6 * 1303038832) + (i7 * (-49)) + (i8 * (-49)) + (i9 * 49) + (i5 * 1303038783) + (i * 1583617559) + (i4 * (-1102559138)) + (i11 * 510722048);
        int i14 = i12 + (i13 * i13 * 607191040);
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public final DaggerViewModelFactory getFactory() {
        int i = 2 % 2;
        DaggerViewModelFactory daggerViewModelFactory = this.factory;
        if (daggerViewModelFactory != null) {
            int i2 = WakelockPlusApiCompanion + 109;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return daggerViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private WatchlistBottomSheetViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 109;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModel = this.ColorUtilsCompanion;
        if (watchlistBottomSheetViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 21 / 0;
        }
        return watchlistBottomSheetViewModel;
    }

    private FragmentWatchlistsBottomSheetBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 109;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FragmentWatchlistsBottomSheetBinding fragmentWatchlistsBottomSheetBinding = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistsBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 49;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 67 / 0;
        }
        return fragmentWatchlistsBottomSheetBinding;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 262070570, Kangaroo.FlutterError(), new Object[]{this, (WatchlistBottomSheetViewModel) new ViewModelProvider(this, getFactory()).get(WatchlistBottomSheetViewModel.class)}, Kangaroo.FlutterError(), -262070570);
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessageCompanion((FragmentWatchlistsBottomSheetBinding) DataBindingUtil.inflate(p0, R.layout.ToggleMessage, p1, false));
        IsEnabledMessage().setLifecycleOwner(this);
        IsEnabledMessage().ColorUtils(ColorUtilsCompanion());
        IsEnabledMessage().ColorUtilsCompanion(this.ColorUtils);
        View root = IsEnabledMessage().getRoot();
        int i4 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessageCompanion();
            ColorUtils();
            int i3 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            IsEnabledMessageCompanion();
            ColorUtils();
        }
        int i4 = WakelockPlusApiCompanion + 49;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().IsEnabledMessageCompanion.setAdapter(new WatchlistBottomSheetAdapter(null, new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 31;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    WatchlistsBottomSheetFragment.IsEnabledMessage(this.IsEnabledMessage, (WatchlistVO) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = WatchlistsBottomSheetFragment.IsEnabledMessage(this.IsEnabledMessage, (WatchlistVO) obj);
                int i4 = ColorUtils + 41;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 25;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    WatchlistsBottomSheetFragment.ColorUtils(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitColorUtils = WatchlistsBottomSheetFragment.ColorUtils(this.ColorUtilsCompanion);
                int i4 = IsEnabledMessage + 103;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 59 / 0;
                }
                return unitColorUtils;
            }
        }, 1, null));
        int i2 = ToggleMessageCompanion + 77;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028 A[PHI: r1
      0x0028: PHI (r1v5 kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO, kotlin.Unit>) = 
      (r1v4 kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO, kotlin.Unit>)
      (r1v7 kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO, kotlin.Unit>)
     binds: [B:8:0x0026, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment r4, br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.ToggleMessageCompanion
            r2 = 23
            int r1 = r1 + r2
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.WakelockPlusApiCompanion = r3
            int r1 = r1 % r0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO, kotlin.Unit> r1 = r4.FlutterError
            int r2 = r2 / 0
            if (r1 == 0) goto L41
            goto L28
        L1e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            kotlin.jvm.functions.Function1<? super br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO, kotlin.Unit> r1 = r4.FlutterError
            if (r1 == 0) goto L41
        L28:
            int r2 = br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.ToggleMessageCompanion
            int r2 = r2 + 33
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.WakelockPlusApiCompanion = r3
            int r2 = r2 % r0
            r1.invoke(r5)
            int r5 = br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.WakelockPlusApiCompanion
            int r5 = r5 + 97
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.ToggleMessageCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L41
            int r0 = r0 / 3
        L41:
            r4.dismiss()
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment.ColorUtils(br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment, br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO):kotlin.Unit");
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Unit unit;
        WatchlistsBottomSheetFragment watchlistsBottomSheetFragment = (WatchlistsBottomSheetFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
            watchlistsBottomSheetFragment.ColorUtilsCompanion().IsEnabledMessageCompanion();
            unit = Unit.INSTANCE;
            int i3 = 58 / 0;
        } else {
            Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
            watchlistsBottomSheetFragment.ColorUtilsCompanion().IsEnabledMessageCompanion();
            unit = Unit.INSTANCE;
        }
        int i4 = ToggleMessageCompanion + 27;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
        RecyclerView.Adapter adapter = watchlistsBottomSheetFragment.IsEnabledMessage().IsEnabledMessageCompanion.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        ((WatchlistBottomSheetAdapter) adapter).ColorUtils(list);
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 9;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, WatchlistBottomSheetState watchlistBottomSheetState) {
        int i;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 47;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
        if (watchlistBottomSheetState == null) {
            int i5 = WakelockPlusApiCompanion + 83;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[watchlistBottomSheetState.ordinal()];
        }
        if (i == 1) {
            watchlistsBottomSheetFragment.IsEnabledMessage().ToggleMessage.setDisplayedChild(0);
        } else if (i != 2) {
            int i7 = ToggleMessageCompanion + 9;
            WakelockPlusApiCompanion = i7 % 128;
            if (i7 % 2 == 0 ? i != 3 : i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            watchlistsBottomSheetFragment.IsEnabledMessage().ToggleMessage.setDisplayedChild(2);
        } else {
            watchlistsBottomSheetFragment.IsEnabledMessage().ToggleMessage.setDisplayedChild(1);
        }
        return Unit.INSTANCE;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        ColorUtilsCompanion().ColorUtilsCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) WatchlistsBottomSheetFragment.FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 2016286933, Kangaroo.FlutterError(), new Object[]{this.ColorUtils, (List) obj}, Kangaroo.FlutterError(), -2016286931);
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtilsCompanion().Messages_gKt().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistsBottomSheetFragment.IsEnabledMessageCompanion(this.FlutterError, (WatchlistBottomSheetState) obj);
                int i5 = ColorUtils + 119;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ColorUtilsCompanion().ToggleMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = WatchlistsBottomSheetFragment.ColorUtils(this.ColorUtilsCompanion, (WatchlistsBottomSheetAction) obj);
                int i5 = FlutterError + 19;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 83 / 0;
                }
                return unitColorUtils;
            }
        }));
        int i2 = WakelockPlusApiCompanion + 35;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit ColorUtilsCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, WatchlistsBottomSheetAction watchlistsBottomSheetAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 119;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetFragment, "");
        if (watchlistsBottomSheetAction == null || WhenMappings.$EnumSwitchMapping$1[watchlistsBottomSheetAction.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        Function0<Unit> function0 = watchlistsBottomSheetFragment.IsEnabledMessage;
        if (function0 != null) {
            int i3 = WakelockPlusApiCompanion + 67;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            function0.invoke();
            int i5 = WakelockPlusApiCompanion + 119;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        watchlistsBottomSheetFragment.dismiss();
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistsBottomSheetFragment watchlistsBottomSheetFragment = (WatchlistsBottomSheetFragment) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 91;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(str2, "");
        if (watchlistsBottomSheetFragment.isAdded()) {
            return null;
        }
        int i4 = WakelockPlusApiCompanion + 59;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        if (fragmentManager.findFragmentByTag("LoadingSelectionView") != null) {
            return null;
        }
        watchlistsBottomSheetFragment.ColorUtils = str;
        watchlistsBottomSheetFragment.setArguments(new Bundle());
        Bundle arguments = watchlistsBottomSheetFragment.getArguments();
        Intrinsics.checkNotNull(arguments);
        arguments.putString("selected_id", str2);
        super.show(fragmentManager, "LoadingSelectionView");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        if (!isAdded()) {
            int i2 = WakelockPlusApiCompanion + 53;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (p0.findFragmentByTag("LoadingSelectionView") == null) {
                this.ColorUtils = p1;
                super.show(p0, "LoadingSelectionView");
            }
        }
        int i4 = WakelockPlusApiCompanion + 61;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/presentation/WatchlistsBottomSheetFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistsBottomSheetFragment watchlistsBottomSheetFragment = (WatchlistsBottomSheetFragment) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistsBottomSheetFragment, list);
        int i4 = ToggleMessageCompanion + 23;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistsBottomSheetFragment watchlistsBottomSheetFragment = (WatchlistsBottomSheetFragment) objArr[0];
        WatchlistBottomSheetViewModel watchlistBottomSheetViewModel = (WatchlistBottomSheetViewModel) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistBottomSheetViewModel, "");
        watchlistsBottomSheetFragment.ColorUtilsCompanion = watchlistBottomSheetViewModel;
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    public final void ColorUtils(FragmentManager p0, String p1, String p2) {
        FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 869337355, Kangaroo.FlutterError(), new Object[]{this, p0, p1, p2}, Kangaroo.FlutterError(), -869337352);
    }

    private void IsEnabledMessageCompanion(WatchlistBottomSheetViewModel watchlistBottomSheetViewModel) {
        FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 262070570, Kangaroo.FlutterError(), new Object[]{this, watchlistBottomSheetViewModel}, Kangaroo.FlutterError(), -262070570);
    }

    public final void setFactory(DaggerViewModelFactory daggerViewModelFactory) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(daggerViewModelFactory, "");
        this.factory = daggerViewModelFactory;
        int i4 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void IsEnabledMessageCompanion(FragmentWatchlistsBottomSheetBinding fragmentWatchlistsBottomSheetBinding) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentWatchlistsBottomSheetBinding, "");
        this.IsEnabledMessageCompanion = fragmentWatchlistsBottomSheetBinding;
        int i4 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public final WatchlistsBottomSheetFragment FlutterError(Function1<? super WatchlistVO, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.FlutterError = p0;
        if (i3 != 0) {
            int i4 = 14 / 0;
        }
        int i5 = ToggleMessageCompanion + 41;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    public final WatchlistsBottomSheetFragment ColorUtilsCompanion(Function0<Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        this.IsEnabledMessage = p0;
        if (i3 == 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment) {
        return (Unit) FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 387855474, Kangaroo.FlutterError(), new Object[]{watchlistsBottomSheetFragment}, Kangaroo.FlutterError(), -387855473);
    }

    static {
        int i = ToggleMessage + 7;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, WatchlistsBottomSheetAction watchlistsBottomSheetAction) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistsBottomSheetFragment, watchlistsBottomSheetAction);
        if (i3 == 0) {
            int i4 = 47 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, List list) {
        return (Unit) FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 2016286933, Kangaroo.FlutterError(), new Object[]{watchlistsBottomSheetFragment, list}, Kangaroo.FlutterError(), -2016286931);
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 21;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(watchlistsBottomSheetFragment, watchlistVO);
        }
        ColorUtils(watchlistsBottomSheetFragment, watchlistVO);
        throw null;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;

        static {
            int[] iArr = new int[WatchlistBottomSheetState.values().length];
            try {
                iArr[WatchlistBottomSheetState.ColorUtilsCompanion.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatchlistBottomSheetState.IsEnabledMessage.ordinal()] = 2;
                int i = ColorUtilsCompanion + 79;
                FlutterError = i % 128;
                if (i % 2 != 0) {
                    int i2 = 5 / 3;
                } else {
                    int i3 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatchlistBottomSheetState.ColorUtils.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WatchlistsBottomSheetAction.values().length];
            try {
                iArr2[WatchlistsBottomSheetAction.FlutterError.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int i4 = ColorUtilsCompanion + 109;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 54 / 0;
            }
        }
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment, WatchlistBottomSheetState watchlistBottomSheetState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 125;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistsBottomSheetFragment, watchlistBottomSheetState);
        int i4 = ToggleMessageCompanion + 93;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistsBottomSheetFragment watchlistsBottomSheetFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 387855474, Kangaroo.FlutterError(), new Object[]{watchlistsBottomSheetFragment}, Kangaroo.FlutterError(), -387855473);
        int i4 = WakelockPlusApiCompanion + 57;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 86 / 0;
        }
        return unit;
    }
}
