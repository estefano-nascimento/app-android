package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment;
import br.com.xpinc.stock.commonsui.characteristic.presentation.view.StockCharacteristicFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0011\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0016R\u0011\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0016\u0010\u0013\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u0016\u0010\u0019\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0016\u0010\"\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010!R\u0016\u0010\u001d\u001a\u00020\r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/WatchlistDetailTabAdapter;", "Landroidx/fragment/app/FragmentStatePagerAdapter;", "Landroidx/fragment/app/FragmentManager;", "p0", "Landroid/content/Context;", "p1", "", "p2", "", "p3", "<init>", "(Landroidx/fragment/app/FragmentManager;Landroid/content/Context;ZLjava/lang/String;)V", "", "Landroidx/fragment/app/Fragment;", "ColorUtils", "(I)Landroidx/fragment/app/Fragment;", "", "FlutterError", "(I)Ljava/lang/CharSequence;", "ColorUtilsCompanion", "()I", "", "(Z)V", "Landroid/content/Context;", "IsEnabledMessage", "ToggleMessageCompanion", "Z", "Messages_gKt", "Ljava/lang/String;", "WakelockPlusApi", "IsEnabledMessageCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "WakelockPlusApiCompanion", "Landroidx/fragment/app/Fragment;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistDetailTabAdapter extends FragmentStatePagerAdapter {
    private static int ArtificialStackFrames = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Fragment ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final String ColorUtils;
    private Fragment ToggleMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private Fragment WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private String WakelockPlusApiCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WatchlistDetailTabAdapter(FragmentManager fragmentManager, Context context, boolean z, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            int i2 = ArtificialStackFrames + 27;
            int i3 = i2 % 128;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 13;
            ArtificialStackFrames = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            z = true;
        }
        this(fragmentManager, context, z, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchlistDetailTabAdapter(FragmentManager fragmentManager, Context context, boolean z, String str) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = context;
        this.ColorUtilsCompanion = z;
        this.ColorUtils = str;
        FlutterError(z);
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment ColorUtils(int p0) {
        Fragment fragment;
        int i;
        int i2;
        int i3 = 2 % 2;
        if (p0 == 0) {
            fragment = this.ToggleMessageCompanion;
            if (fragment == null) {
                int i4 = ArtificialStackFrames + 77;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
                int i5 = i4 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i5 == 0) {
                    int i6 = 51 / 0;
                }
                i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
                i2 = i % 128;
                ArtificialStackFrames = i2;
                int i7 = i % 2;
                return null;
            }
            return fragment;
        }
        if (p0 != 1) {
            fragment = this.WakelockPlusApi;
            if (fragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                return null;
            }
        } else {
            fragment = this.ToggleMessage;
            if (fragment == null) {
                int i8 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 67;
                ArtificialStackFrames = i8 % 128;
                int i9 = i8 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                i = WakelockPlusApiCompanionExternalSyntheticLambda0 + 77;
                i2 = i % 128;
                ArtificialStackFrames = i2;
                int i72 = i % 2;
                return null;
            }
        }
        return fragment;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence FlutterError(int p0) {
        int i = 2 % 2;
        String str = null;
        if (p0 == 0) {
            String str2 = this.FlutterError;
            if (str2 == null) {
                int i2 = ArtificialStackFrames + 111;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
                if (i2 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i3 = 89 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
            } else {
                str = str2;
            }
            return str;
        }
        if (p0 == 1) {
            String str3 = this.IsEnabledMessageCompanion;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                str = str3;
            }
            return str;
        }
        int i6 = ArtificialStackFrames + 77;
        int i7 = i6 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7;
        if (i6 % 2 == 0) {
            str.hashCode();
            throw null;
        }
        String str4 = this.WakelockPlusApiCompanion;
        if (str4 == null) {
            int i8 = i7 + 7;
            ArtificialStackFrames = i8 % 128;
            if (i8 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i9 = 23 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            str = str4;
        }
        return str;
    }

    private void FlutterError(boolean p0) {
        int i = 2 % 2;
        this.ColorUtilsCompanion = p0;
        if (!p0) {
            this.FlutterError = this.IsEnabledMessage.getString(R.string._BOUNDARY);
            InsightsFragment.Companion companion = InsightsFragment.INSTANCE;
            this.ToggleMessageCompanion = InsightsFragment.Companion.IsEnabledMessageCompanion(false);
            this.IsEnabledMessageCompanion = this.IsEnabledMessage.getString(R.string.WakelockPlusApiCodec);
            StockCharacteristicFragment.Companion companion2 = StockCharacteristicFragment.INSTANCE;
            this.ToggleMessage = StockCharacteristicFragment.Companion.ColorUtils(R.style.IsEnabledMessageCompanion, this.ColorUtils);
            this.WakelockPlusApiCompanion = this.IsEnabledMessage.getString(R.string.ICustomTabsCallback);
            InsightsFragment.Companion companion3 = InsightsFragment.INSTANCE;
            this.WakelockPlusApi = InsightsFragment.Companion.IsEnabledMessageCompanion(true);
            return;
        }
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 99;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = this.IsEnabledMessage.getString(R.string.WakelockPlusApiCodec);
        StockCharacteristicFragment.Companion companion4 = StockCharacteristicFragment.INSTANCE;
        this.ToggleMessageCompanion = StockCharacteristicFragment.Companion.ColorUtils(R.style.IsEnabledMessageCompanion, this.ColorUtils);
        int i4 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 93 / 0;
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int ColorUtilsCompanion() {
        int i;
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames;
        int i4 = i3 + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (this.ColorUtilsCompanion) {
            i = 1;
        } else {
            int i5 = i3 + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i5 % 128;
            int i6 = i5 % 2;
            i = 3;
        }
        int i7 = i3 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
        return i;
    }
}
