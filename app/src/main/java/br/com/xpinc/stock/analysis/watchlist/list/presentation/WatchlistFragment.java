package br.com.xpinc.stock.analysis.watchlist.list.presentation;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ViewFlipper;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.MutableLiveData;
import androidx.view.ViewModelProvider;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.ActivityVMFragmentDelegate;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding;
import br.com.xpinc.stock.analysis.watchlist.add.presentation.AddSymbolActivity;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity;
import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.presentation.WatchlistsBottomSheetFragment;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistAction;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistState;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.adapter.WatchlistWithImageAdapter;
import br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.WatchlistOrdinationActivity;
import br.com.xpinc.stock.analysis.watchlist.ordination.presentation.model.SymbolArgs;
import br.com.xpinc.stock.analysis.watchlist.rename.presentation.RenameWatchlistActivity;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.WatchlistDetailActivity;
import br.com.xpinc.stock.commons.deeplink.DeeplinkKt;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.commonsui.onboarding.presentation.view.StockOnboardingActivity;
import br.com.xpinc.stock.commonsui.selectionfilter.ActionBottomSheet;
import br.com.xpinc.stock.trading.basetrade.presentation.view.StockBaseTradeActivity;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import com.xpinc.soma.infoview.SomaInfoView;
import com.xpinc.soma.utils.ViewExtentionKt;
import io.flutter.plugins.webviewflutter.PigeonApiWebResourceError;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.bouncycastle.crypto.digests.Kangaroo;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\u0012J\u001d\u0010\u000b\u001a\u00020\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002¢\u0006\u0004\b\u000b\u0010\u0015J)\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0005\u001a\u00020\u001a2\b\u0010\u0011\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u001c2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\"\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u0003R\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010%R\u001b\u0010\r\u001a\u00020'8GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010(\u001a\u0004\b&\u0010)"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "ToggleMessageCompanion", "", "ColorUtilsCompanion", "(Ljava/lang/String;)V", "IsEnabledMessage", "", "ColorUtils", "(I)V", "p1", "(Ljava/lang/String;Ljava/lang/String;)V", "", "Lbr/com/xpinc/stock/analysis/watchlist/ordination/presentation/model/SymbolArgs;", "(Ljava/util/List;)V", "Landroid/content/Intent;", "p2", "onActivityResult", "(IILandroid/content/Intent;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "WakelockPlusApi", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistBinding;", "Lbr/com/xpinc/stock/analysis/databinding/FragmentWatchlistBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;", "Lbr/com/xpinc/mobile/commons/base/ActivityVMFragmentDelegate;", "()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistFragment extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private FragmentWatchlistBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ActivityVMFragmentDelegate IsEnabledMessage;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(WatchlistFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i6);
        int i9 = (~(i7 | i)) | i8;
        int i10 = ~i6;
        int i11 = ~(i10 | i2);
        int i12 = i8 | i11 | (~(i10 | i));
        int i13 = (~((~i) | i10)) | i8 | i11;
        int i14 = i2 + i6 + i4 + ((-369695973) * i5) + (1794320298 * i3);
        int i15 = i14 * i14;
        int i16 = ((-1820121865) * i2) + 1478230016 + (776760710 * i6) + ((-1698084721) * i9) + ((-1731255050) * i12) + (865627525 * i13) + ((-88866816) * i4) + (217841664 * i5) + ((-410517504) * i3) + ((-175177728) * i15);
        int i17 = ((i2 * 1872133577) - 2052485254) + (i6 * 1872135674) + (i9 * 2097) + (i12 * (-1398)) + (i13 * 699) + (i4 * 1872134975) + (i5 * (-1328892763)) + (i3 * (-1296121642)) + (i15 * (-1691287552));
        switch (i16 + (i17 * i17 * (-1729036288))) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessageCompanion(objArr);
            case 5:
                return WakelockPlusApi(objArr);
            case 6:
                return ToggleMessage(objArr);
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return Messages_gKt(objArr);
            case 9:
                return WakelockPlusApiCompanion(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public WatchlistFragment() {
        final WatchlistFragment watchlistFragment = this;
        this.IsEnabledMessage = new ActivityVMFragmentDelegate(Reflection.getOrCreateKotlinClass(WatchlistViewModel.class), new Function0<ViewModelProvider.Factory>() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$special$$inlined$appActivityViewModel$1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ViewModelProvider.Factory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 39;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    FlutterError();
                    throw null;
                }
                ViewModelProvider.Factory factoryFlutterError = FlutterError();
                int i3 = FlutterError + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return factoryFlutterError;
            }

            private ViewModelProvider.Factory FlutterError() {
                int i = 2 % 2;
                int i2 = FlutterError + 109;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = watchlistFragment.requireBaseActivity().getVmFactory();
                int i4 = FlutterError + 79;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 70 / 0;
                }
                return vmFactory;
            }
        });
    }

    public static final /* synthetic */ FragmentWatchlistBinding Messages_gKt(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        Object obj = null;
        FragmentWatchlistBinding fragmentWatchlistBinding = watchlistFragment.IsEnabledMessageCompanion;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i3 + 29;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return fragmentWatchlistBinding;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = WakelockPlusApiCompanion + 67;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public final WatchlistViewModel IsEnabledMessageCompanion() {
        ActivityVMFragmentDelegate activityVMFragmentDelegate;
        WatchlistFragment watchlistFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            watchlistFragment = this;
            kProperty = IsEnabledMessage[0];
        } else {
            activityVMFragmentDelegate = this.IsEnabledMessage;
            watchlistFragment = this;
            kProperty = IsEnabledMessage[0];
        }
        WatchlistViewModel watchlistViewModel = (WatchlistViewModel) activityVMFragmentDelegate.IsEnabledMessage(watchlistFragment, kProperty);
        int i3 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return watchlistViewModel;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        requireBaseActivity().getLifecycle().removeObserver(IsEnabledMessageCompanion());
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        super.onCreate(p0);
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            StockOnboardingActivity.Companion companion_ = StockOnboardingActivity.INSTANCE;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
            startActivity(StockOnboardingActivity.Companion.FlutterError(fragmentActivityRequireActivity, IsEnabledMessageCompanion().WakelockPlusApiCompanioncodec2()));
            return;
        }
        StockOnboardingActivity.Companion companion_2 = StockOnboardingActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "");
        startActivity(StockOnboardingActivity.Companion.FlutterError(fragmentActivityRequireActivity2, IsEnabledMessageCompanion().WakelockPlusApiCompanioncodec2()));
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        WatchlistDetailActivity.Companion companion_ = WatchlistDetailActivity.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity = watchlistFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "");
        watchlistFragment.startActivity(WatchlistDetailActivity.Companion.ColorUtilsCompanion(fragmentActivityRequireActivity, str));
        FragmentActivity activity = watchlistFragment.getActivity();
        if (activity == null) {
            return null;
        }
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        activity.overridePendingTransition(R.anim.IsEnabledMessage, R.anim.ColorUtilsCompanion);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        StockBaseTradeActivity.Companion companion = StockBaseTradeActivity.INSTANCE;
        Context contextRequireContext = watchlistFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        watchlistFragment.startActivity(StockBaseTradeActivity.Companion.IsEnabledMessage(contextRequireContext, str));
        int i4 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private final void ColorUtils(int p0) {
        int i = 2 % 2;
        Context context = getContext();
        if (context != null) {
            int i2 = IsEnabledMessageCompanion + 21;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            AddSymbolActivity.Companion companion_ = AddSymbolActivity.INSTANCE;
            startActivityForResult(AddSymbolActivity.Companion.FlutterError(context, p0), 101);
            int i4 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        Context context = getContext();
        if (context != null) {
            int i2 = IsEnabledMessageCompanion + 63;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            CreateWatchlistActivity.Companion companion = CreateWatchlistActivity.FlutterError;
            startActivityForResult(CreateWatchlistActivity.Companion.ColorUtilsCompanion(context), 103);
        }
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Context context = getContext();
        if (context != null) {
            int i4 = ColorUtilsCompanion + 107;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            RenameWatchlistActivity.Companion companion_ = RenameWatchlistActivity.INSTANCE;
            startActivityForResult(RenameWatchlistActivity.Companion.IsEnabledMessageCompanion(context, p0, p1), 102);
        }
    }

    private final void ColorUtilsCompanion(List<SymbolArgs> p0) {
        Intent intentIsEnabledMessageCompanion;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            getContext();
            obj.hashCode();
            throw null;
        }
        Context context = getContext();
        if (context != null) {
            int i4 = ColorUtilsCompanion + 117;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                WatchlistOrdinationActivity.Companion companion_ = WatchlistOrdinationActivity.INSTANCE;
                intentIsEnabledMessageCompanion = WatchlistOrdinationActivity.Companion.IsEnabledMessageCompanion(context, p0);
                i = 66;
            } else {
                WatchlistOrdinationActivity.Companion companion_2 = WatchlistOrdinationActivity.INSTANCE;
                intentIsEnabledMessageCompanion = WatchlistOrdinationActivity.Companion.IsEnabledMessageCompanion(context, p0);
                i = 104;
            }
            startActivityForResult(intentIsEnabledMessageCompanion, i);
        }
        int i5 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int p0, int p1, Intent p2) {
        Bundle extras;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityResult(p0, p1, p2);
        Object obj = null;
        if (p1 == -1 && p2 != null && (extras = p2.getExtras()) != null) {
            switch (p0) {
                case 101:
                    IsEnabledMessageCompanion().ColorUtilsCompanion(extras);
                    break;
                case 102:
                case 103:
                    IsEnabledMessageCompanion().IsEnabledMessage(extras);
                    return;
                case 104:
                    IsEnabledMessageCompanion().IsEnabledMessageCompanion(extras);
                    int i4 = ColorUtilsCompanion + 95;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                default:
                    return;
            }
        }
        int i5 = ColorUtilsCompanion + 81;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
        /*
            r4 = this;
            r7 = 2
            int r0 = r7 % r7
            int r0 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r0 = r0 + 103
            int r1 = r0 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r1
            int r0 = r0 % r7
            r1 = 0
            r2 = 0
            java.lang.String r3 = ""
            if (r0 != 0) goto L22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r0 = br.com.xpinc.stock.analysis.R.layout.WakelockPlusApiCompanion
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.DataBindingUtil.inflate(r5, r0, r6, r1)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r5 = (br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding) r5
            r4.IsEnabledMessageCompanion = r5
            if (r5 != 0) goto L3e
            goto L31
        L22:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r3)
            int r0 = br.com.xpinc.stock.analysis.R.layout.WakelockPlusApiCompanion
            androidx.databinding.ViewDataBinding r5 = androidx.databinding.DataBindingUtil.inflate(r5, r0, r6, r1)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r5 = (br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding) r5
            r4.IsEnabledMessageCompanion = r5
            if (r5 != 0) goto L3e
        L31:
            int r5 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r5 = r5 + 29
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r6
            int r5 = r5 % r7
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L3e:
            r6 = r4
            androidx.lifecycle.LifecycleOwner r6 = (androidx.view.LifecycleOwner) r6
            r5.setLifecycleOwner(r6)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r5 = r4.IsEnabledMessageCompanion
            if (r5 != 0) goto L4c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r5 = r2
        L4c:
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel r6 = r4.IsEnabledMessageCompanion()
            r5.IsEnabledMessageCompanion(r6)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r5 = r4.IsEnabledMessageCompanion
            if (r5 != 0) goto L6d
            int r5 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r5 = r5 + 75
            int r6 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r6
            int r5 = r5 % r7
            if (r5 == 0) goto L66
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            goto L6e
        L66:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r2.hashCode()
            throw r2
        L6d:
            r2 = r5
        L6e:
            android.view.View r5 = r2.getRoot()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        FragmentWatchlistBinding fragmentWatchlistBinding = this.IsEnabledMessageCompanion;
        FragmentWatchlistBinding fragmentWatchlistBinding2 = null;
        if (fragmentWatchlistBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentWatchlistBinding = null;
        }
        fragmentWatchlistBinding.CoroutineDebuggingKt.setAdapter(new WatchlistWithImageAdapter(IsEnabledMessageCompanion()));
        if (!(!((Boolean) WatchlistViewModel.ColorUtilsCompanion(463358104, new Object[]{IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -463358097, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).booleanValue())) {
            FragmentWatchlistBinding fragmentWatchlistBinding3 = this.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding3 = null;
            }
            fragmentWatchlistBinding3.CoroutineDebuggingKt.setItemAnimator(null);
            int i2 = IsEnabledMessageCompanion + 23;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        }
        FragmentWatchlistBinding fragmentWatchlistBinding4 = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding4 == null) {
            int i4 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentWatchlistBinding2 = fragmentWatchlistBinding4;
        }
        fragmentWatchlistBinding2.WakelockPlusApi.ColorUtils(0L);
        ColorUtilsCompanion();
        ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -68807240, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 68807245);
        WakelockPlusApiCompanion();
        FlutterError();
    }

    private static final Unit ToggleMessageCompanion(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        watchlistFragment.IsEnabledMessageCompanion().ICustomTabsCallback_Parcel();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FragmentWatchlistBinding fragmentWatchlistBinding = this.IsEnabledMessageCompanion;
        FragmentWatchlistBinding fragmentWatchlistBinding2 = null;
        if (fragmentWatchlistBinding == null) {
            int i2 = ColorUtilsCompanion + 61;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 3;
            }
            fragmentWatchlistBinding = null;
        }
        fragmentWatchlistBinding.ICustomTabsCallback_Parcel.setOnActionListener(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 97;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
                Unit unit = (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -705768061, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 705768065);
                int i7 = IsEnabledMessage + 67;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                return unit;
            }
        });
        FragmentWatchlistBinding fragmentWatchlistBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding3 == null) {
            int i5 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = IsEnabledMessageCompanion + 27;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            fragmentWatchlistBinding2 = fragmentWatchlistBinding3;
        }
        fragmentWatchlistBinding2._BOUNDARY.setListener(new OptionPreviewWithButtonView.OptionPreviewListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$setupListeners$2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.OptionPreviewListener
            public final void IsEnabledMessage() {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    WatchlistViewModel.ColorUtilsCompanion(125846267, new Object[]{this.ColorUtils.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -125846236, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                    int i11 = 96 / 0;
                } else {
                    WatchlistViewModel.ColorUtilsCompanion(125846267, new Object[]{this.ColorUtils.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -125846236, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                }
                int i12 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    int i13 = 25 / 0;
                }
            }

            @Override // br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.OptionPreviewListener
            public final void FlutterError() {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 45;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                WatchlistViewModel.ColorUtilsCompanion(711326088, new Object[]{this.ColorUtils.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -711326082, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
                int i12 = IsEnabledMessageCompanion + 91;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
            
                if (r1 != false) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x0093, code lost:
            
                if (r1 != false) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0095, code lost:
            
                r5 = r5 + 103;
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$setupListeners$2.IsEnabledMessage = r5 % 128;
                r5 = r5 % 2;
                r0 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.Messages_gKt(r6);
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x00a0, code lost:
            
                if (r0 != null) goto L23;
             */
            /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
            
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
             */
            /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
            
                r2 = r0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:0x00a7, code lost:
            
                r2.CoroutineDebuggingKt.addItemDecoration(new br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.WatchListItemDecoration(r7, (int) com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessage(r7, br.com.xpinc.stock.analysis.R.dimen.FlutterError), (int) com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessage(r7, br.com.xpinc.stock.analysis.R.dimen.FlutterError), 0, 0, 24, null));
             */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x00c7, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
            
                r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.Messages_gKt(r6);
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
            
                if (r1 != null) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x00ce, code lost:
            
                r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$setupListeners$2.IsEnabledMessage + 123;
                br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$setupListeners$2.IsEnabledMessageCompanion = r1 % 128;
                r1 = r1 % 2;
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x00da, code lost:
            
                if (r1 != 0) goto L32;
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x00dc, code lost:
            
                r0 = 41 / 0;
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x00e0, code lost:
            
                r2 = r1;
             */
            /* JADX WARN: Code restructure failed: missing block: B:32:0x00e1, code lost:
            
                r2.CoroutineDebuggingKt.removeItemDecorationAt(0);
             */
            /* JADX WARN: Code restructure failed: missing block: B:33:0x00e6, code lost:
            
                return;
             */
            @Override // br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.OptionPreviewListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void IsEnabledMessageCompanion() {
                /*
                    Method dump skipped, instruction units count: 231
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$setupListeners$2.IsEnabledMessageCompanion():void");
            }
        });
    }

    private static final Unit IsEnabledMessageCompanion(WatchlistFragment watchlistFragment, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistFragment, "");
            FragmentWatchlistBinding fragmentWatchlistBinding = watchlistFragment.IsEnabledMessageCompanion;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentWatchlistBinding2 = null;
        }
        RecyclerView.Adapter adapter = fragmentWatchlistBinding2.CoroutineDebuggingKt.getAdapter();
        Intrinsics.checkNotNull(adapter, "");
        Intrinsics.checkNotNull(list);
        ((WatchlistWithImageAdapter) adapter).IsEnabledMessage(list);
        Unit unit = Unit.INSTANCE;
        int i3 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessageCompanion(final WatchlistFragment watchlistFragment, WatchlistAction watchlistAction) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        Intrinsics.checkNotNullParameter(watchlistAction, "");
        if (watchlistAction instanceof WatchlistAction.ShowDetail) {
            ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -728857097, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, ((WatchlistAction.ShowDetail) watchlistAction).ColorUtils()}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 728857103);
        } else if (watchlistAction instanceof WatchlistAction.ShowTrade) {
            ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1441357296, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, ((WatchlistAction.ShowTrade) watchlistAction).ColorUtils()}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1441357296);
        } else if (!(watchlistAction instanceof WatchlistAction.ShowMoreOption)) {
            if (watchlistAction instanceof WatchlistAction.ShowMoreOptionWithAdd) {
                if (watchlistFragment.getContext() != null) {
                    ActionBottomSheet.Builder builder = new ActionBottomSheet.Builder();
                    String string = watchlistFragment.getString(R.string.IEngagementSignalsCallbackStub);
                    Intrinsics.checkNotNullExpressionValue(string, "");
                    ActionBottomSheet.Builder builderColorUtilsCompanion = builder.ColorUtilsCompanion(string);
                    int i2 = R.drawable.FlutterError;
                    String string2 = watchlistFragment.getString(R.string.ICustomTabsService);
                    Intrinsics.checkNotNullExpressionValue(string2, "");
                    Context contextRequireContext = watchlistFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                    ActionBottomSheet.Builder builderColorUtilsCompanion2 = ActionBottomSheet.Builder.ColorUtilsCompanion(builderColorUtilsCompanion, Integer.valueOf(i2), string2, ViewExtensionsKt.FlutterError(contextRequireContext, android.R.attr.textColorPrimary), new WatchlistFragment$setupObservers$2$2$1(watchlistFragment.IsEnabledMessageCompanion()));
                    int i3 = R.drawable.IsEnabledMessage;
                    String string3 = watchlistFragment.getString(R.string.ICustomTabsCallbackStubProxy);
                    Intrinsics.checkNotNullExpressionValue(string3, "");
                    Context contextRequireContext2 = watchlistFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
                    ActionBottomSheet.Builder builderIsEnabledMessageCompanion = ActionBottomSheet.Builder.IsEnabledMessageCompanion(builderColorUtilsCompanion2, Integer.valueOf(i3), string3, ViewExtensionsKt.FlutterError(contextRequireContext2, android.R.attr.textColorPrimary), new WatchlistFragment$setupObservers$2$2$2(watchlistFragment.IsEnabledMessageCompanion()));
                    int i4 = R.drawable.WakelockPlusApiCompanion;
                    String string4 = watchlistFragment.getString(R.string.ICustomTabsCallbackStub);
                    Intrinsics.checkNotNullExpressionValue(string4, "");
                    Context contextRequireContext3 = watchlistFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext3, "");
                    ActionBottomSheet.Builder builder2 = (ActionBottomSheet.Builder) ActionBottomSheet.Builder.FlutterError(164996369, -164996369, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{builderIsEnabledMessageCompanion, Integer.valueOf(i4), string4, Integer.valueOf(ViewExtensionsKt.FlutterError(contextRequireContext3, android.R.attr.textColorPrimary)), new WatchlistFragment$setupObservers$2$2$3(watchlistFragment.IsEnabledMessageCompanion())}, RxAppBarLayout.ColorUtilsCompanion());
                    int i5 = R.drawable.ColorUtilsCompanion;
                    String string5 = watchlistFragment.getString(R.string.ICustomTabsServiceDefault);
                    Intrinsics.checkNotNullExpressionValue(string5, "");
                    ActionBottomSheet actionBottomSheetIsEnabledMessage = ActionBottomSheet.Builder.FlutterError(builder2, Integer.valueOf(i5), string5, ContextCompat.getColor(watchlistFragment.requireContext(), R.color.ColorUtils), new WatchlistFragment$setupObservers$2$2$4(watchlistFragment.IsEnabledMessageCompanion())).IsEnabledMessage();
                    FragmentManager childFragmentManager = watchlistFragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
                    actionBottomSheetIsEnabledMessage.ColorUtils(childFragmentManager);
                }
            } else if (!(!(watchlistAction instanceof WatchlistAction.ShowAdd))) {
                watchlistFragment.ColorUtils(((WatchlistAction.ShowAdd) watchlistAction).IsEnabledMessageCompanion());
            } else if (watchlistAction instanceof WatchlistAction.ShowCreate) {
                watchlistFragment.ColorUtils();
                int i6 = ColorUtilsCompanion + 53;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
            } else if (watchlistAction instanceof WatchlistAction.ShowEdit) {
                WatchlistAction.ShowEdit showEdit = (WatchlistAction.ShowEdit) watchlistAction;
                watchlistFragment.ColorUtilsCompanion(showEdit.ColorUtils(), showEdit.FlutterError());
            } else if (watchlistAction instanceof WatchlistAction.ShowOrdinate) {
                watchlistFragment.ColorUtilsCompanion(((WatchlistAction.ShowOrdinate) watchlistAction).ColorUtils());
            } else if (Intrinsics.areEqual(watchlistAction, WatchlistAction.RedirectToLogin.INSTANCE)) {
                int i8 = IsEnabledMessageCompanion + 41;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    Context contextRequireContext4 = watchlistFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext4, "");
                    DeeplinkKt.FlutterError(contextRequireContext4);
                    throw null;
                }
                Context contextRequireContext5 = watchlistFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext5, "");
                DeeplinkKt.FlutterError(contextRequireContext5);
            } else if (watchlistAction instanceof WatchlistAction.ShowDelete) {
                AlertDialog.Builder builder3 = new AlertDialog.Builder(watchlistFragment.requireContext(), R.style.FlutterError);
                builder3.setTitle(watchlistFragment.getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1)).setMessage(watchlistFragment.getString(R.string.ToggleMessageCompanion)).setPositiveButton(watchlistFragment.getString(R.string.WakelockPlusApiCompanion), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda0
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9) {
                        int i10 = 2 % 2;
                        int i11 = IsEnabledMessageCompanion + 95;
                        ColorUtils = i11 % 128;
                        int i12 = i11 % 2;
                        WatchlistFragment.FlutterError(this.ColorUtilsCompanion);
                        int i13 = IsEnabledMessageCompanion + 29;
                        ColorUtils = i13 % 128;
                        int i14 = i13 % 2;
                    }
                }).setNegativeButton(watchlistFragment.getString(R.string.Messages_gKt), new DialogInterface.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda8
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i9) {
                        int i10 = 2 % 2;
                        int i11 = FlutterError + 107;
                        IsEnabledMessage = i11 % 128;
                        int i12 = i11 % 2;
                        WatchlistFragment.IsEnabledMessage();
                        if (i12 != 0) {
                            int i13 = 83 / 0;
                        }
                    }
                }).create();
                builder3.show();
            } else if (watchlistAction instanceof WatchlistAction.ShowFilter) {
                WatchlistsBottomSheetFragment watchlistsBottomSheetFragmentColorUtilsCompanion = new WatchlistsBottomSheetFragment().FlutterError(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda9
                    private static int FlutterError = 1;
                    private static int IsEnabledMessage;

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i9 = 2 % 2;
                        int i10 = IsEnabledMessage + 95;
                        FlutterError = i10 % 128;
                        int i11 = i10 % 2;
                        Unit unitIsEnabledMessage = WatchlistFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, (WatchlistVO) obj);
                        int i12 = FlutterError + 125;
                        IsEnabledMessage = i12 % 128;
                        int i13 = i12 % 2;
                        return unitIsEnabledMessage;
                    }
                }).ColorUtilsCompanion(new WatchlistFragment$setupObservers$2$6(watchlistFragment.IsEnabledMessageCompanion()));
                FragmentManager childFragmentManager2 = watchlistFragment.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
                WatchlistsBottomSheetFragment.FlutterError(Kangaroo.FlutterError(), Kangaroo.FlutterError(), 869337355, Kangaroo.FlutterError(), new Object[]{watchlistsBottomSheetFragmentColorUtilsCompanion, childFragmentManager2, watchlistFragment.getString(R.string.ArtificialStackFrames), ((WatchlistAction.ShowFilter) watchlistAction).IsEnabledMessage()}, Kangaroo.FlutterError(), -869337352);
            } else if (watchlistAction instanceof WatchlistAction.ShowWithDeeplink) {
                Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(((WatchlistAction.ShowWithDeeplink) watchlistAction).IsEnabledMessageCompanion()));
                Context contextRequireContext6 = watchlistFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext6, "");
                DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext6);
            } else {
                if (!(watchlistAction instanceof WatchlistAction.ShowNewWatchListTutorial)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i9 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    ((WatchlistAction.ShowNewWatchListTutorial) watchlistAction).ColorUtilsCompanion();
                    throw null;
                }
                if (((WatchlistAction.ShowNewWatchListTutorial) watchlistAction).ColorUtilsCompanion()) {
                    watchlistFragment.ToggleMessageCompanion();
                }
            }
        } else if (watchlistFragment.getContext() != null) {
            ActionBottomSheet.Builder builder4 = new ActionBottomSheet.Builder();
            String string6 = watchlistFragment.getString(R.string.IEngagementSignalsCallbackStub);
            Intrinsics.checkNotNullExpressionValue(string6, "");
            ActionBottomSheet.Builder builderColorUtilsCompanion3 = builder4.ColorUtilsCompanion(string6);
            int i10 = R.drawable.IsEnabledMessage;
            String string7 = watchlistFragment.getString(R.string.ICustomTabsCallbackStubProxy);
            Intrinsics.checkNotNullExpressionValue(string7, "");
            Context contextRequireContext7 = watchlistFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext7, "");
            ActionBottomSheet.Builder builderColorUtilsCompanion4 = ActionBottomSheet.Builder.ColorUtilsCompanion(builderColorUtilsCompanion3, Integer.valueOf(i10), string7, ViewExtensionsKt.FlutterError(contextRequireContext7, android.R.attr.textColorPrimary), new WatchlistFragment$setupObservers$2$1$1(watchlistFragment.IsEnabledMessageCompanion()));
            int i11 = R.drawable.WakelockPlusApiCompanion;
            String string8 = watchlistFragment.getString(R.string.ICustomTabsCallbackStub);
            Intrinsics.checkNotNullExpressionValue(string8, "");
            Context contextRequireContext8 = watchlistFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext8, "");
            ActionBottomSheet.Builder builderIsEnabledMessageCompanion2 = ActionBottomSheet.Builder.IsEnabledMessageCompanion(builderColorUtilsCompanion4, Integer.valueOf(i11), string8, ViewExtensionsKt.FlutterError(contextRequireContext8, android.R.attr.textColorPrimary), new WatchlistFragment$setupObservers$2$1$2(watchlistFragment.IsEnabledMessageCompanion()));
            int i12 = R.drawable.ColorUtilsCompanion;
            String string9 = watchlistFragment.getString(R.string.ICustomTabsServiceDefault);
            Intrinsics.checkNotNullExpressionValue(string9, "");
            ActionBottomSheet actionBottomSheetIsEnabledMessage2 = ((ActionBottomSheet.Builder) ActionBottomSheet.Builder.FlutterError(164996369, -164996369, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), new Object[]{builderIsEnabledMessageCompanion2, Integer.valueOf(i12), string9, Integer.valueOf(ContextCompat.getColor(watchlistFragment.requireContext(), R.color.ColorUtils)), new WatchlistFragment$setupObservers$2$1$3(watchlistFragment.IsEnabledMessageCompanion())}, RxAppBarLayout.ColorUtilsCompanion())).IsEnabledMessage();
            FragmentManager childFragmentManager3 = watchlistFragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager3, "");
            actionBottomSheetIsEnabledMessage2.ColorUtils(childFragmentManager3);
        }
        return Unit.INSTANCE;
    }

    private static final void ToggleMessage(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistFragment, "");
            watchlistFragment.IsEnabledMessageCompanion().ICustomTabsServiceStub();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        watchlistFragment.IsEnabledMessageCompanion().ICustomTabsServiceStub();
        int i3 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit FlutterError(WatchlistFragment watchlistFragment, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(watchlistFragment, "");
            Intrinsics.checkNotNullParameter(watchlistVO, "");
            watchlistFragment.IsEnabledMessageCompanion().ColorUtils(watchlistVO);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        Intrinsics.checkNotNullParameter(watchlistVO, "");
        watchlistFragment.IsEnabledMessageCompanion().ColorUtils(watchlistVO);
        Unit unit = Unit.INSTANCE;
        throw null;
    }

    private static final Unit IsEnabledMessage(WatchlistFragment watchlistFragment, WatchlistState watchlistState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        FragmentWatchlistBinding fragmentWatchlistBinding = null;
        if (watchlistState instanceof WatchlistState.Success) {
            FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding2 == null) {
                int i2 = ColorUtilsCompanion + 81;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding2;
            }
            fragmentWatchlistBinding.ICustomTabsServiceDefault.setDisplayedChild(0);
        } else if (!(!(watchlistState instanceof WatchlistState.Empty))) {
            FragmentWatchlistBinding fragmentWatchlistBinding3 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                int i4 = ColorUtilsCompanion + 69;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding3;
            }
            fragmentWatchlistBinding.ICustomTabsServiceDefault.setDisplayedChild(1);
            int i6 = IsEnabledMessageCompanion + 57;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            if (!(watchlistState instanceof WatchlistState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentWatchlistBinding fragmentWatchlistBinding4 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding4 = null;
            }
            fragmentWatchlistBinding4.ICustomTabsServiceDefault.setDisplayedChild(2);
            FragmentWatchlistBinding fragmentWatchlistBinding5 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding5 = null;
            }
            WatchlistState.Error error = (WatchlistState.Error) watchlistState;
            fragmentWatchlistBinding5.Messages_gKt.setFeedbackMessageTitle(error.ColorUtilsCompanion());
            FragmentWatchlistBinding fragmentWatchlistBinding6 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding6 == null) {
                int i8 = IsEnabledMessageCompanion + 65;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentWatchlistBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding6 = null;
            }
            fragmentWatchlistBinding6.Messages_gKt.setFeedbackMessageSubtitle(error.FlutterError());
            FragmentWatchlistBinding fragmentWatchlistBinding7 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding7 == null) {
                int i9 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i9 % 128;
                if (i9 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentWatchlistBinding.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding7 = null;
            }
            fragmentWatchlistBinding7.Messages_gKt.setFeedbackMessageState(error.IsEnabledMessageCompanion());
            FragmentWatchlistBinding fragmentWatchlistBinding8 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding8;
            }
            fragmentWatchlistBinding.Messages_gKt.setFeedbackMessageIconAction(error.ColorUtils());
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        WatchlistFilterLoadingState watchlistFilterLoadingState = (WatchlistFilterLoadingState) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        Intrinsics.checkNotNullParameter(watchlistFilterLoadingState, "");
        int i2 = WhenMappings.$EnumSwitchMapping$0[watchlistFilterLoadingState.ordinal()];
        FragmentWatchlistBinding fragmentWatchlistBinding = null;
        if (i2 != 1) {
            int i3 = IsEnabledMessageCompanion;
            int i4 = i3 + 99;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0 ? i2 != 2 : i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = i3 + 77;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
                throw null;
            }
            FragmentWatchlistBinding fragmentWatchlistBinding3 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding3;
            }
            fragmentWatchlistBinding._BOUNDARY.IsEnabledMessage();
        } else {
            FragmentWatchlistBinding fragmentWatchlistBinding4 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding4 == null) {
                int i6 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i7 = 97 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding4;
            }
            fragmentWatchlistBinding._BOUNDARY.FlutterError();
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(WatchlistFragment watchlistFragment, WatchlistListState watchlistListState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        FragmentWatchlistBinding fragmentWatchlistBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(watchlistFragment, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        int i3 = watchlistListState == null ? -1 : WhenMappings.$EnumSwitchMapping$1[watchlistListState.ordinal()];
        if (i3 == 1) {
            FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding2;
            }
            fragmentWatchlistBinding.WakelockPlusApiCompanioncodec2.setDisplayedChild(0);
        } else {
            if (i3 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i4 = IsEnabledMessageCompanion + 99;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            FragmentWatchlistBinding fragmentWatchlistBinding3 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding3;
            }
            fragmentWatchlistBinding.WakelockPlusApiCompanioncodec2.setDisplayedChild(1);
            int i6 = ColorUtilsCompanion + 105;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtils(WatchlistFragment watchlistFragment, WatchlistLoadingState watchlistLoadingState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        Intrinsics.checkNotNullParameter(watchlistLoadingState, "");
        int i2 = WhenMappings.$EnumSwitchMapping$2[watchlistLoadingState.ordinal()];
        Object obj = null;
        if (i2 == 1) {
            FragmentWatchlistBinding fragmentWatchlistBinding = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding == null) {
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = ColorUtilsCompanion + 33;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                fragmentWatchlistBinding = null;
            }
            ViewFlipper viewFlipper = fragmentWatchlistBinding.ICustomTabsServiceDefault;
            Intrinsics.checkNotNullExpressionValue(viewFlipper, "");
            ViewExtentionKt.IsEnabledMessageCompanion(viewFlipper);
            FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding2 = null;
            }
            View root = fragmentWatchlistBinding2.ICustomTabsCallbackStubProxy.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            ViewExtentionKt.FlutterError(root);
            FragmentWatchlistBinding fragmentWatchlistBinding3 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding3 = null;
            }
            fragmentWatchlistBinding3.ICustomTabsCallbackStubProxy.FlutterError.IsEnabledMessage();
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentWatchlistBinding fragmentWatchlistBinding4 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding4 == null) {
                int i6 = ColorUtilsCompanion + 77;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding4 = null;
            }
            View root2 = fragmentWatchlistBinding4.ICustomTabsCallbackStubProxy.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "");
            ViewExtentionKt.IsEnabledMessageCompanion(root2);
            FragmentWatchlistBinding fragmentWatchlistBinding5 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentWatchlistBinding5 = null;
            }
            ViewFlipper viewFlipper2 = fragmentWatchlistBinding5.ICustomTabsServiceDefault;
            Intrinsics.checkNotNullExpressionValue(viewFlipper2, "");
            ViewExtentionKt.FlutterError(viewFlipper2);
            FragmentWatchlistBinding fragmentWatchlistBinding6 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding6 == null) {
                int i7 = ColorUtilsCompanion + 95;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i8 = 43 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                fragmentWatchlistBinding6 = null;
            }
            fragmentWatchlistBinding6.ICustomTabsCallbackStubProxy.FlutterError.IsEnabledMessageCompanion();
            watchlistFragment.IsEnabledMessageCompanion().IPostMessageServiceStub();
        }
        Unit unit = Unit.INSTANCE;
        int i9 = ColorUtilsCompanion + 111;
        IsEnabledMessageCompanion = i9 % 128;
        if (i9 % 2 == 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment r8, br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistConnectionState r9) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment, br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistConnectionState):kotlin.Unit");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[PHI: r4
      0x004b: PHI (r4v14 br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding) = 
      (r4v11 br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding)
      (r4v15 br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding)
     binds: [B:20:0x0045, B:17:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtils(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment r4, br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistShowHideState r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L1a
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            r1 = 93
            int r1 = r1 / 0
            if (r5 != 0) goto L21
            goto L1f
        L1a:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            if (r5 != 0) goto L21
        L1f:
            r5 = -1
            goto L29
        L21:
            int[] r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.WhenMappings.$EnumSwitchMapping$3
            int r5 = r5.ordinal()
            r5 = r1[r5]
        L29:
            r1 = 1
            r3 = 0
            if (r5 == r1) goto L5d
            if (r5 != r0) goto L57
            int r5 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r5 = r5 + 123
            int r1 = r5 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r1
            int r5 = r5 % r0
            if (r5 != 0) goto L43
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r4 = r4.IsEnabledMessageCompanion
            r5 = 49
            int r5 = r5 / 0
            if (r4 != 0) goto L4b
            goto L47
        L43:
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r4 = r4.IsEnabledMessageCompanion
            if (r4 != 0) goto L4b
        L47:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L4c
        L4b:
            r3 = r4
        L4c:
            androidx.constraintlayout.widget.ConstraintLayout r4 = r3.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            android.view.View r4 = (android.view.View) r4
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r4)
            goto L83
        L57:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L5d:
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r4 = r4.IsEnabledMessageCompanion
            if (r4 != 0) goto L78
            int r4 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion
            int r4 = r4 + 5
            int r5 = r4 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion = r5
            int r4 = r4 % r0
            if (r4 == 0) goto L74
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r4 = 47
            int r4 = r4 / 0
            goto L79
        L74:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            goto L79
        L78:
            r3 = r4
        L79:
            androidx.constraintlayout.widget.ConstraintLayout r4 = r3.ColorUtilsCompanion
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r2)
            android.view.View r4 = (android.view.View) r4
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r4)
        L83:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtils(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment, br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistShowHideState):kotlin.Unit");
    }

    private static final Unit ColorUtilsCompanion(WatchlistFragment watchlistFragment, WatchlistShowHideState watchlistShowHideState) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        int i2 = watchlistShowHideState == null ? -1 : WhenMappings.$EnumSwitchMapping$3[watchlistShowHideState.ordinal()];
        FragmentWatchlistBinding fragmentWatchlistBinding = null;
        if (i2 != 1) {
            int i3 = IsEnabledMessageCompanion + 121;
            int i4 = i3 % 128;
            ColorUtilsCompanion = i4;
            if (i3 % 2 != 0 ? i2 != 2 : i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentWatchlistBinding fragmentWatchlistBinding2 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding2 == null) {
                int i5 = i4 + 65;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding2;
            }
            SomaInfoView somaInfoView = fragmentWatchlistBinding.ICustomTabsCallback_Parcel;
            Intrinsics.checkNotNullExpressionValue(somaInfoView, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaInfoView);
        } else {
            FragmentWatchlistBinding fragmentWatchlistBinding3 = watchlistFragment.IsEnabledMessageCompanion;
            if (fragmentWatchlistBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentWatchlistBinding = fragmentWatchlistBinding3;
            }
            SomaInfoView somaInfoView2 = fragmentWatchlistBinding.ICustomTabsCallback_Parcel;
            Intrinsics.checkNotNullExpressionValue(somaInfoView2, "");
            ViewExtentionKt.FlutterError(somaInfoView2);
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        final WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        int i = 2 % 2;
        watchlistFragment.IsEnabledMessageCompanion().ToggleMessage().observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = WatchlistFragment.FlutterError(this.IsEnabledMessageCompanion, (List) obj);
                if (i4 != 0) {
                    int i5 = 39 / 0;
                }
                return unitFlutterError;
            }
        }));
        SingleLiveEvent<WatchlistAction> singleLiveEventWakelockPlusApiCompanion = watchlistFragment.IsEnabledMessageCompanion().WakelockPlusApiCompanion();
        LifecycleOwner viewLifecycleOwner = watchlistFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventWakelockPlusApiCompanion.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda11
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    WatchlistFragment.FlutterError(this.FlutterError, (WatchlistAction) obj);
                    throw null;
                }
                Unit unitFlutterError = WatchlistFragment.FlutterError(this.FlutterError, (WatchlistAction) obj);
                int i4 = IsEnabledMessage + 77;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitFlutterError;
            }
        }));
        ((MutableLiveData) WatchlistViewModel.ColorUtilsCompanion(288191364, new Object[]{watchlistFragment.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -288191339, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda12
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (WatchlistState) obj);
                int i5 = IsEnabledMessage + 1;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        SingleLiveEvent<WatchlistFilterLoadingState> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = watchlistFragment.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda0();
        LifecycleOwner viewLifecycleOwner2 = watchlistFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0.observe(viewLifecycleOwner2, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda13
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 23;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (WatchlistFilterLoadingState) obj);
                int i5 = ColorUtils + 109;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 98 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
        watchlistFragment.IsEnabledMessageCompanion().ArtificialStackFrames().observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda14
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 9;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                Unit unit = (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -839314672, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, (WatchlistListState) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 839314675);
                int i4 = ColorUtils + 85;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return unit;
            }
        }));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) WatchlistViewModel.ColorUtilsCompanion(-71275397, new Object[]{watchlistFragment.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), 71275433, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        LifecycleOwner viewLifecycleOwner3 = watchlistFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEvent.observe(viewLifecycleOwner3, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda15
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = WatchlistFragment.FlutterError(this.ColorUtilsCompanion, (WatchlistLoadingState) obj);
                int i5 = IsEnabledMessageCompanion + 121;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        SingleLiveEvent<WatchlistConnectionState> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1 = watchlistFragment.IsEnabledMessageCompanion().WakelockPlusApiCompanionExternalSyntheticLambda1();
        LifecycleOwner viewLifecycleOwner4 = watchlistFragment.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda1.observe(viewLifecycleOwner4, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda16
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 61;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 513186723, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.IsEnabledMessageCompanion, (WatchlistConnectionState) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -513186721);
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        ((MutableLiveData) WatchlistViewModel.ColorUtilsCompanion(-478804527, new Object[]{watchlistFragment.IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), 478804545, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils())).observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 79;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1560379769, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (WatchlistShowHideState) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1560379770);
                }
                int i4 = 53 / 0;
                return (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1560379769, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.ColorUtils, (WatchlistShowHideState) obj}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1560379770);
            }
        }));
        watchlistFragment.IsEnabledMessageCompanion().ICustomTabsCallbackDefault().observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistFragment.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (WatchlistShowHideState) obj);
                int i5 = ColorUtilsCompanion + 9;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        watchlistFragment.IsEnabledMessageCompanion()._BOUNDARY().observe(watchlistFragment.getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 1;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatchlistFragment watchlistFragment2 = this.IsEnabledMessage;
                Boolean bool = (Boolean) obj;
                if (i4 != 0) {
                    return WatchlistFragment.ColorUtils(watchlistFragment2, bool);
                }
                Unit unitColorUtils = WatchlistFragment.ColorUtils(watchlistFragment2, bool);
                int i5 = 97 / 0;
                return unitColorUtils;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 81 / 0;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment r12, java.lang.Boolean r13) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion
            int r1 = r1 + 43
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            r3 = 0
            r4 = 1
            java.lang.String r5 = ""
            if (r1 == 0) goto L20
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r5)
            boolean r13 = r13.booleanValue()
            r1 = 34
            int r1 = r1 / r3
            if (r13 == 0) goto L65
            goto L2a
        L20:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r5)
            boolean r13 = r13.booleanValue()
            r13 = r13 ^ r4
            if (r13 == r4) goto L65
        L2a:
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r12 = r12.IsEnabledMessageCompanion
            if (r12 != 0) goto L3b
            int r12 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion
            int r12 = r12 + 29
            int r13 = r12 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion = r13
            int r12 = r12 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L3c
        L3b:
            r2 = r12
        L3c:
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView r12 = r2._BOUNDARY
            java.lang.Object[] r11 = new java.lang.Object[r4]
            r11[r3] = r12
            int r7 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r9 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r8 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r10 = com.google.android.gms.internal.location.zzct.ColorUtils()
            r5 = 1195322106(0x473f2afa, float:48938.977)
            r6 = -1195322104(0xffffffffb8c0d508, float:-9.1949536E-5)
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.FlutterError(r5, r6, r7, r8, r9, r10, r11)
            int r12 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r12 = r12 + 3
            int r13 = r12 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r13
            int r12 = r12 % r0
            goto L96
        L65:
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r12 = r12.IsEnabledMessageCompanion
            if (r12 != 0) goto L76
            int r12 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion
            int r12 = r12 + 13
            int r13 = r12 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion = r13
            int r12 = r12 % r0
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r5)
            goto L77
        L76:
            r2 = r12
        L77:
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView r12 = r2._BOUNDARY
            java.lang.Object[] r11 = new java.lang.Object[r4]
            r11[r3] = r12
            int r7 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r9 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r8 = com.google.android.gms.internal.location.zzct.ColorUtils()
            int r10 = com.google.android.gms.internal.location.zzct.ColorUtils()
            r5 = 1995127054(0x76eb390e, float:2.3854433E33)
            r6 = -1995127053(0xffffffff8914c6f3, float:-1.7908397E-33)
            br.com.xpinc.stock.analysis.watchlist.list.presentation.customview.OptionPreviewWithButtonView.FlutterError(r5, r6, r7, r8, r9, r10, r11)
        L96:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessage(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment, java.lang.Boolean):kotlin.Unit");
    }

    private static final Unit WakelockPlusApiCompanion(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        watchlistFragment.IsEnabledMessageCompanion().IPostMessageServiceDefault();
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit WakelockPlusApi(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion
            int r1 = r1 + 9
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            r2 = 0
            java.lang.String r3 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r1 = r10.IsEnabledMessageCompanion
            r4 = 14
            int r4 = r4 / r2
            if (r1 != 0) goto L27
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            br.com.xpinc.stock.analysis.databinding.FragmentWatchlistBinding r1 = r10.IsEnabledMessageCompanion
            if (r1 != 0) goto L27
        L23:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
            r1 = 0
        L27:
            br.com.xpinc.stock.widget.xpviewcomponents.banner.ServiceDialog r1 = r1.WakelockPlusApiCompanionExternalSyntheticLambda0
            r3 = 8
            r1.setVisibility(r3)
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel r10 = r10.IsEnabledMessageCompanion()
            r1 = 1
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r4[r2] = r10
            int r7 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r5 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r9 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            int r8 = io.flutter.plugins.webviewflutter.PigeonApiWebResourceError.ColorUtils()
            r6 = -1675649694(0xffffffff9c1f9d62, float:-5.28121E-22)
            r3 = 1675649727(0x63e062bf, float:8.278372E21)
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistViewModel.ColorUtilsCompanion(r3, r4, r5, r6, r7, r8, r9)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.IsEnabledMessageCompanion
            int r1 = r1 + 121
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.ColorUtilsCompanion = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L60
            r0 = 58
            int r0 = r0 / r2
        L60:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment.WakelockPlusApi(br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment):kotlin.Unit");
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistFragment, "");
        FragmentWatchlistBinding fragmentWatchlistBinding = watchlistFragment.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding == null) {
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = IsEnabledMessageCompanion + 91;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 5 % 5;
            }
            fragmentWatchlistBinding = null;
        }
        fragmentWatchlistBinding.ColorUtils.setVisibility(8);
        watchlistFragment.IsEnabledMessageCompanion().IEngagementSignalsCallback();
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        FragmentWatchlistBinding fragmentWatchlistBinding = this.IsEnabledMessageCompanion;
        FragmentWatchlistBinding fragmentWatchlistBinding2 = null;
        if (fragmentWatchlistBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = IsEnabledMessageCompanion + 93;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            fragmentWatchlistBinding = null;
        }
        fragmentWatchlistBinding.WakelockPlusApiCompanionExternalSyntheticLambda0.setLinkAction(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda5
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                Unit unitIsEnabledMessageCompanion = WatchlistFragment.IsEnabledMessageCompanion(this.ColorUtils);
                if (i6 == 0) {
                    int i7 = 9 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        });
        FragmentWatchlistBinding fragmentWatchlistBinding3 = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding3 == null) {
            int i4 = IsEnabledMessageCompanion + 17;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentWatchlistBinding3 = null;
        }
        fragmentWatchlistBinding3.WakelockPlusApiCompanionExternalSyntheticLambda0.setDismissAction(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unit;
                int i6 = 2 % 2;
                int i7 = ColorUtils + 69;
                IsEnabledMessage = i7 % 128;
                if (i7 % 2 == 0) {
                    unit = (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 647697675, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -647697666);
                    int i8 = 34 / 0;
                } else {
                    unit = (Unit) WatchlistFragment.ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 647697675, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this.ColorUtilsCompanion}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -647697666);
                }
                int i9 = ColorUtils + 1;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                return unit;
            }
        });
        FragmentWatchlistBinding fragmentWatchlistBinding4 = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentWatchlistBinding2 = fragmentWatchlistBinding4;
        }
        fragmentWatchlistBinding2.ColorUtils.setDismissAction(new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.list.presentation.WatchlistFragment$$ExternalSyntheticLambda7
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 89;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                Unit unitColorUtils = WatchlistFragment.ColorUtils(this.FlutterError);
                int i9 = IsEnabledMessageCompanion + 123;
                ColorUtils = i9 % 128;
                if (i9 % 2 != 0) {
                    return unitColorUtils;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        WatchlistViewModel.ColorUtilsCompanion(1371282645, new Object[]{IsEnabledMessageCompanion()}, PigeonApiWebResourceError.ColorUtils(), -1371282602, PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils(), PigeonApiWebResourceError.ColorUtils());
        IsEnabledMessageCompanion().ITrustedWebActivityCallbackDefault();
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment;", "ColorUtilsCompanion", "()Lbr/com/xpinc/stock/analysis/watchlist/list/presentation/WatchlistFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static WatchlistFragment ColorUtilsCompanion() {
            int i = 2 % 2;
            WatchlistFragment watchlistFragment = new WatchlistFragment();
            int i2 = FlutterError + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return watchlistFragment;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final void FlutterError() {
        Bundle arguments;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            arguments = getArguments();
            int i3 = 94 / 0;
            if (arguments == null) {
                return;
            }
        } else {
            arguments = getArguments();
            if (arguments == null) {
                return;
            }
        }
        int i4 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        boolean z = arguments.getBoolean("isBottomNavBarMode");
        FragmentWatchlistBinding fragmentWatchlistBinding = this.IsEnabledMessageCompanion;
        if (fragmentWatchlistBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentWatchlistBinding = null;
        }
        View view = fragmentWatchlistBinding.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(view, "");
        view.setVisibility(z ^ true ? 8 : 0);
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(watchlistFragment);
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitWakelockPlusApi;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessageCompanion = ToggleMessageCompanion(watchlistFragment);
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessageCompanion;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        WatchlistListState watchlistListState = (WatchlistListState) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistFragment, watchlistListState);
        int i4 = ColorUtilsCompanion + 47;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        WatchlistConnectionState watchlistConnectionState = (WatchlistConnectionState) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(watchlistFragment, watchlistConnectionState);
        int i4 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 27 / 0;
        }
        return unitIsEnabledMessage;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        WatchlistFragment watchlistFragment = (WatchlistFragment) objArr[0];
        WatchlistShowHideState watchlistShowHideState = (WatchlistShowHideState) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(watchlistFragment, watchlistShowHideState);
            throw null;
        }
        Unit unitColorUtils = ColorUtils(watchlistFragment, watchlistShowHideState);
        int i3 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1(WatchlistFragment watchlistFragment) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 169846659, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -169846651);
    }

    private static final Unit ColorUtils(WatchlistFragment watchlistFragment, WatchlistFilterLoadingState watchlistFilterLoadingState) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 945399512, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, watchlistFilterLoadingState}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -945399505);
    }

    private final void WakelockPlusApi() {
        ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -68807240, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 68807245);
    }

    private final void IsEnabledMessage(String p0) {
        ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1441357296, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this, p0}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1441357296);
    }

    private final void ColorUtilsCompanion(String p0) {
        ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -728857097, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{this, p0}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 728857103);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistFragment watchlistFragment, WatchlistState watchlistState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(watchlistFragment, watchlistState);
        }
        IsEnabledMessage(watchlistFragment, watchlistState);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistFragment watchlistFragment, WatchlistShowHideState watchlistShowHideState) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -1560379769, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, watchlistShowHideState}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 1560379770);
    }

    public static /* synthetic */ void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistFragment watchlistFragment, WatchlistListState watchlistListState) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -839314672, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, watchlistListState}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 839314675);
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistFragment watchlistFragment) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -705768061, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 705768065);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistFragment watchlistFragment, WatchlistShowHideState watchlistShowHideState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(watchlistFragment, watchlistShowHideState);
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 9 / 0;
        }
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 5;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 169846659, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -169846651);
        }
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistFragment watchlistFragment, WatchlistAction watchlistAction) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(watchlistFragment, watchlistAction);
        if (i3 != 0) {
            int i4 = 85 / 0;
        }
        int i5 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit FlutterError(WatchlistFragment watchlistFragment, WatchlistLoadingState watchlistLoadingState) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(watchlistFragment, watchlistLoadingState);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(watchlistFragment, watchlistLoadingState);
        int i3 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
        }
        return unitColorUtils;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanion = WakelockPlusApiCompanion(watchlistFragment);
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return unitWakelockPlusApiCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistFragment watchlistFragment, WatchlistConnectionState watchlistConnectionState) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 513186723, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, watchlistConnectionState}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -513186721);
    }

    public static /* synthetic */ Unit FlutterError(WatchlistFragment watchlistFragment, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(watchlistFragment, list);
        }
        IsEnabledMessageCompanion(watchlistFragment, list);
        throw null;
    }

    public static /* synthetic */ void FlutterError(WatchlistFragment watchlistFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ToggleMessage(watchlistFragment);
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage(WatchlistFragment watchlistFragment, WatchlistVO watchlistVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(watchlistFragment, watchlistVO);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(WatchlistFragment watchlistFragment) {
        return (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 647697675, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -647697666);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[WatchlistFilterLoadingState.values().length];
            try {
                iArr[WatchlistFilterLoadingState.IsEnabledMessage.ordinal()] = 1;
                int i = ColorUtils + 55;
                IsEnabledMessageCompanion = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatchlistFilterLoadingState.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[WatchlistListState.values().length];
            try {
                iArr2[WatchlistListState.ColorUtils.ordinal()] = 1;
                int i4 = IsEnabledMessageCompanion + 35;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[WatchlistListState.FlutterError.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[WatchlistLoadingState.values().length];
            try {
                iArr3[WatchlistLoadingState.IsEnabledMessageCompanion.ordinal()] = 1;
                int i7 = IsEnabledMessageCompanion + 17;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 2 % 2;
                }
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[WatchlistLoadingState.ColorUtils.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[WatchlistShowHideState.values().length];
            try {
                iArr4[WatchlistShowHideState.ColorUtils.ordinal()] = 1;
                int i9 = 2 % 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr4[WatchlistShowHideState.IsEnabledMessageCompanion.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    public static /* synthetic */ Unit ColorUtils(WatchlistFragment watchlistFragment, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(watchlistFragment, bool);
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(WatchlistFragment watchlistFragment, WatchlistFilterLoadingState watchlistFilterLoadingState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit = (Unit) ColorUtilsCompanion(WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), 945399512, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), new Object[]{watchlistFragment, watchlistFilterLoadingState}, WatchlistViewModel$$ExternalSyntheticLambda56.ColorUtilsCompanion(), -945399505);
        int i3 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }
}
