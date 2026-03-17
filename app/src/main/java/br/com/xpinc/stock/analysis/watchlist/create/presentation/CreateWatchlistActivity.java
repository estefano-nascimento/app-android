package br.com.xpinc.stock.analysis.watchlist.create.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentManager.PopBackStackState;
import androidx.view.BackEventCompat;
import androidx.view.MutableLiveData;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmActivity;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.stock.analysis.R;
import br.com.xpinc.stock.analysis.databinding.ActivityCreateTradeListBinding;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateTradeListViewModelState;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.name.presentation.NameWatchlistFragment;
import br.com.xpinc.stock.analysis.watchlist.create.presentation.fragment.search.presentation.SymbolSearchFragment;
import br.com.xpinc.stock.commons.extensions.FragmentManagerExtensionsKt;
import br.com.xpinc.stock.commons.extensions.TransitionAnimation;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBar;
import br.com.xpinc.stock.widget.xpviewcomponents.XPSnackBarKt;
import br.com.xpinc.stock.widget.xpviewcomponents.extensions.SomaToolbarExtensionsKt;
import com.dynatrace.android.callback.Callback;
import com.google.common.base.Ascii;
import com.google.firebase.database.collection.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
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
import o.ICustomTabsService;
import o.WakelockPlusApiCompanionExternalSyntheticLambda1;
import okhttp3.internal.ws.WebSocketReader;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0012\u0010\u0012\u001a\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0016J\u0010\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u000fH\u0002J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u000fH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchlistActivity;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmActivity;", "<init>", "()V", "vm", "Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "getVm", "()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", "vm$delegate", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "binding", "Lbr/com/xpinc/stock/analysis/databinding/ActivityCreateTradeListBinding;", "showSearchView", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setToolbarTitle", "title", "", "onBackPressed", "onOptionsItemSelected", "item", "Landroid/view/MenuItem;", "setupObservers", "showSymbolsListLimitReachedDialog", "description", "setupListeners", "Companion", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CreateWatchlistActivity extends BaseMvvmActivity {
    public static final Companion FlutterError;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static char ToggleMessage;
    private static char ToggleMessageCompanion;
    private static char WakelockPlusApi;
    private static char WakelockPlusApiCompanion;
    private static int WakelockPlusApiCompanioncodec2;
    private final ViewModelDelegate ColorUtils;
    private ActivityCreateTradeListBinding ColorUtilsCompanion;
    private boolean IsEnabledMessage;
    private static final byte[] $$c = {97, 113, 109, -41};
    private static final int $$d = 39;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {7, -41, 6, -73, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = 98;
    private static int WakelockPlusApiCodec = 0;
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(int r6, short r7, byte r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r8 = r8 * 4
            int r8 = r8 + 107
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.$$c
            int r6 = r6 * 3
            int r6 = r6 + 1
            byte[] r1 = new byte[r6]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2a
        L17:
            r3 = r2
            r5 = r8
            r8 = r7
            r7 = r5
        L1b:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r4 = r0[r8]
        L2a:
            int r7 = r7 + r4
            int r8 = r8 + 1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.$$e(int, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i3));
        int i11 = ~(i9 | i5);
        int i12 = i10 | i11;
        int i13 = ~i3;
        int i14 = i11 | (~(i13 | i5));
        int i15 = (~(i6 | i7 | i13)) | (~(i13 | i9 | i5));
        int i16 = i3 + i5 + i4 + ((-1369571145) * i2) + ((-720088171) * i);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i3) - 252706816) + ((-260227018) * i5) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i4) + (565182464 * i2) + (1611661312 * i) + ((-409206784) * i17);
        int i19 = ((i3 * (-1931095572)) - 2087550970) + (i5 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i4 * (-1931095207)) + (i2 * (-789048161)) + (i * 356376013) + (i17 * 423362560);
        int i20 = i18 + (i19 * i19 * (-1901854720));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? i20 != 4 ? FlutterError(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, short r8, int r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 73 - r8
            int r7 = r7 + 4
            byte[] r0 = br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.$$a
            int r9 = 25 - r9
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2a
        L13:
            r3 = r2
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L23:
            int r7 = r7 + 1
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r6
        L2a:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.a(int, short, int, java.lang.Object[]):void");
    }

    public CreateWatchlistActivity() {
        final CreateWatchlistActivity createWatchlistActivity = this;
        this.ColorUtils = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(CreateWatchListViewModel.class), createWatchlistActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory vmFactory = createWatchlistActivity.getVmFactory();
                int i4 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 119;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchlistActivity$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "ColorUtilsCompanion", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        public static Intent ColorUtilsCompanion(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) CreateWatchlistActivity.class);
            int i2 = ColorUtils + 35;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        WakelockPlusApiCompanioncodec2 = 1;
        IsEnabledMessage();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(CreateWatchlistActivity.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlist/create/presentation/CreateWatchListViewModel;", 0))};
        FlutterError = new Companion(null);
        int i = WakelockPlusApiCodec + 1;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final CreateWatchListViewModel IsEnabledMessageCompanion() {
        ViewModelDelegate viewModelDelegate;
        CreateWatchlistActivity createWatchlistActivity;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            viewModelDelegate = this.ColorUtils;
            createWatchlistActivity = this;
            kProperty = IsEnabledMessageCompanion[1];
        } else {
            viewModelDelegate = this.ColorUtils;
            createWatchlistActivity = this;
            kProperty = IsEnabledMessageCompanion[0];
        }
        CreateWatchListViewModel createWatchListViewModel = (CreateWatchListViewModel) viewModelDelegate.FlutterError(createWatchlistActivity, kProperty);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            return createWatchListViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(savedInstanceState);
        this.ColorUtilsCompanion = (ActivityCreateTradeListBinding) DataBindingUtil.setContentView(this, R.layout.IsEnabledMessageCompanion);
        getLifecycle().addObserver(IsEnabledMessageCompanion());
        ActivityCreateTradeListBinding activityCreateTradeListBinding = this.ColorUtilsCompanion;
        ActivityCreateTradeListBinding activityCreateTradeListBinding2 = null;
        if (activityCreateTradeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityCreateTradeListBinding = null;
        }
        activityCreateTradeListBinding.setLifecycleOwner(this);
        ActivityCreateTradeListBinding activityCreateTradeListBinding3 = this.ColorUtilsCompanion;
        if (activityCreateTradeListBinding3 == null) {
            int i4 = Messages_gKt + 57;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityCreateTradeListBinding3 = null;
        }
        activityCreateTradeListBinding3.ColorUtils(IsEnabledMessageCompanion());
        ColorUtils();
        FlutterError();
        ActivityCreateTradeListBinding activityCreateTradeListBinding4 = this.ColorUtilsCompanion;
        if (activityCreateTradeListBinding4 == null) {
            int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 27;
            Messages_gKt = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 8 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
        } else {
            activityCreateTradeListBinding2 = activityCreateTradeListBinding4;
        }
        SomaToolbar somaToolbar = activityCreateTradeListBinding2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNullExpressionValue(somaToolbar, "");
        String string = getResources().getString(R.string.ToggleMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        SomaToolbarExtensionsKt.FlutterError(somaToolbar, this, string, false, 4);
        getSupportFragmentManager().ColorUtilsCompanion.add(new FragmentManager.OnBackStackChangedListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda5
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final void ColorUtils() {
                int i7 = 2 % 2;
                int i8 = FlutterError + 63;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                CreateWatchlistActivity.ColorUtils(this.ColorUtilsCompanion);
                if (i9 == 0) {
                    throw null;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final /* synthetic */ void IsEnabledMessage(Fragment fragment, boolean z) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 97;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                FragmentManager.OnBackStackChangedListener.CC.IsEnabledMessage();
                if (i9 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final /* synthetic */ void ColorUtilsCompanion(BackEventCompat backEventCompat) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 115;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                FragmentManager.OnBackStackChangedListener.CC.IsEnabledMessageCompanion();
                int i10 = IsEnabledMessage + 67;
                FlutterError = i10 % 128;
                if (i10 % 2 != 0) {
                    int i11 = 67 / 0;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final /* synthetic */ void ColorUtils(Fragment fragment, boolean z) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 39;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                FragmentManager.OnBackStackChangedListener.CC.FlutterError();
                if (i9 != 0) {
                    int i10 = 85 / 0;
                }
                int i11 = FlutterError + 85;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 == 0) {
                    throw null;
                }
            }

            @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
            public final /* synthetic */ void ColorUtilsCompanion() {
                int i7 = 2 % 2;
                int i8 = FlutterError + 19;
                IsEnabledMessage = i8 % 128;
                int i9 = i8 % 2;
                FragmentManager.OnBackStackChangedListener.CC.ColorUtilsCompanion();
                int i10 = IsEnabledMessage + 97;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
            }
        });
        int i7 = Messages_gKt + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        int i8 = i7 % 2;
    }

    private static final void IsEnabledMessageCompanion(CreateWatchlistActivity createWatchlistActivity) {
        int i;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 35;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
            createWatchlistActivity.IsEnabledMessageCompanion();
            FragmentManager supportFragmentManager = createWatchlistActivity.getSupportFragmentManager();
            supportFragmentManager.IsEnabledMessage.size();
            BackStackRecord backStackRecord = supportFragmentManager.IEngagementSignalsCallback;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
        CreateWatchListViewModel createWatchListViewModelIsEnabledMessageCompanion = createWatchlistActivity.IsEnabledMessageCompanion();
        FragmentManager supportFragmentManager2 = createWatchlistActivity.getSupportFragmentManager();
        int size = supportFragmentManager2.IsEnabledMessage.size();
        if (supportFragmentManager2.IEngagementSignalsCallback != null) {
            int i4 = Messages_gKt + 37;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
            int i5 = i4 % 2;
            i = 1;
        } else {
            i = 0;
        }
        createWatchListViewModelIsEnabledMessageCompanion.FlutterError(size + i);
    }

    private static /* synthetic */ void FlutterError(CreateWatchlistActivity createWatchlistActivity) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity, ""}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).length() - 531498450, -1086370315, R.dimen.ColorUtilsCompanion(), 1086370319, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).codePointAt(0) + 1812772841);
            obj.hashCode();
            throw null;
        }
        IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity, ""}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).length() - 531498450, -1086370315, R.dimen.ColorUtilsCompanion(), 1086370319, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).codePointAt(0) + 1812772841);
        int i3 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 92 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        CreateWatchlistActivity createWatchlistActivity = (CreateWatchlistActivity) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        int i4 = i2 % 2;
        ActivityCreateTradeListBinding activityCreateTradeListBinding = createWatchlistActivity.ColorUtilsCompanion;
        if (activityCreateTradeListBinding == null) {
            int i5 = i3 + 21;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i6 != 0) {
                throw null;
            }
            activityCreateTradeListBinding = null;
        }
        activityCreateTradeListBinding.IsEnabledMessageCompanion.setTitle(str);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    @Override // androidx.view.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBackPressed() {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchListViewModel r1 = r6.IsEnabledMessageCompanion()
            r1.ColorUtilsCompanion()
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            java.util.ArrayList<androidx.fragment.app.BackStackRecord> r2 = r1.IsEnabledMessage
            int r2 = r2.size()
            androidx.fragment.app.BackStackRecord r1 = r1.IEngagementSignalsCallback
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L28
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.Messages_gKt
            int r1 = r1 + 115
            int r5 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r5
            int r1 = r1 % r0
            if (r1 != 0) goto L26
            goto L28
        L26:
            r1 = r3
            goto L29
        L28:
            r1 = r4
        L29:
            int r2 = r2 + r1
            if (r2 <= r3) goto L49
            androidx.fragment.app.FragmentManager r1 = r6.getSupportFragmentManager()
            androidx.fragment.app.FragmentManager$PopBackStackState r2 = new androidx.fragment.app.FragmentManager$PopBackStackState
            r3 = 0
            r5 = -1
            r2.<init>(r3, r5, r4)
            r1.IsEnabledMessageCompanion(r2, r4)
            int r1 = br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.Messages_gKt
            int r1 = r1 + 119
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.WakelockPlusApiCompanionExternalSyntheticLambda0 = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L48
            r0 = 51
            int r0 = r0 / r4
        L48:
            return
        L49:
            r6.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity.onBackPressed():void");
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(item, "");
        if (item.getItemId() != 16908332) {
            return super.onOptionsItemSelected(item);
        }
        onBackPressed();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(CreateWatchlistActivity createWatchlistActivity, CreateTradeListViewModelState createTradeListViewModelState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
        if (createTradeListViewModelState instanceof CreateTradeListViewModelState.CreateName) {
            FragmentManager supportFragmentManager = createWatchlistActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
            int i4 = br.com.xpinc.stock.analysis.R.id.ToggleMessageCompanion;
            NameWatchlistFragment.Companion companion = NameWatchlistFragment.INSTANCE;
            FragmentManagerExtensionsKt.IsEnabledMessageCompanion(supportFragmentManager, i4, NameWatchlistFragment.Companion.FlutterError(), "NameWatchlistFragment", true, TransitionAnimation.NoAnim.INSTANCE);
        } else if (createTradeListViewModelState instanceof CreateTradeListViewModelState.ChooseSymbols) {
            FlutterError(createWatchlistActivity);
            createWatchlistActivity.IsEnabledMessage = true;
            createWatchlistActivity.invalidateOptionsMenu();
            FragmentManager supportFragmentManager2 = createWatchlistActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "");
            int i5 = br.com.xpinc.stock.analysis.R.id.ToggleMessageCompanion;
            SymbolSearchFragment.Companion companion2 = SymbolSearchFragment.INSTANCE;
            FragmentManagerExtensionsKt.IsEnabledMessageCompanion(supportFragmentManager2, i5, SymbolSearchFragment.Companion.FlutterError(), "SymbolSearchFragment", true, TransitionAnimation.RightEnterLeftOutAnim.INSTANCE);
        } else {
            ActivityCreateTradeListBinding activityCreateTradeListBinding = null;
            if (createTradeListViewModelState instanceof CreateTradeListViewModelState.PopBackStack) {
                FragmentManager supportFragmentManager3 = createWatchlistActivity.getSupportFragmentManager();
                supportFragmentManager3.IsEnabledMessageCompanion((FragmentManager.OpGenerator) supportFragmentManager3.new PopBackStackState(null, -1, 0), false);
            } else if (createTradeListViewModelState instanceof CreateTradeListViewModelState.CreationFailed) {
                int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
                Messages_gKt = i6 % 128;
                if (i6 % 2 != 0) {
                    XPSnackBar xPSnackBar = XPSnackBar.INSTANCE;
                    ActivityCreateTradeListBinding activityCreateTradeListBinding2 = createWatchlistActivity.ColorUtilsCompanion;
                    throw null;
                }
                XPSnackBar xPSnackBar2 = XPSnackBar.INSTANCE;
                ActivityCreateTradeListBinding activityCreateTradeListBinding3 = createWatchlistActivity.ColorUtilsCompanion;
                if (activityCreateTradeListBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityCreateTradeListBinding = activityCreateTradeListBinding3;
                }
                FrameLayout frameLayout = activityCreateTradeListBinding.ColorUtils;
                String string = createWatchlistActivity.getResources().getString(br.com.xpinc.stock.analysis.R.string.WakelockPlusApi);
                Intrinsics.checkNotNullExpressionValue(string, "");
                XPSnackBarKt.ColorUtils(xPSnackBar2, frameLayout, string);
            } else if (createTradeListViewModelState instanceof CreateTradeListViewModelState.ButtonLoading) {
                int i7 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
                Messages_gKt = i7 % 128;
                if (i7 % 2 != 0) {
                    ActivityCreateTradeListBinding activityCreateTradeListBinding4 = createWatchlistActivity.ColorUtilsCompanion;
                    throw null;
                }
                ActivityCreateTradeListBinding activityCreateTradeListBinding5 = createWatchlistActivity.ColorUtilsCompanion;
                if (activityCreateTradeListBinding5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityCreateTradeListBinding = activityCreateTradeListBinding5;
                }
                activityCreateTradeListBinding.ColorUtilsCompanion.setLoading(true);
            } else if (createTradeListViewModelState instanceof CreateTradeListViewModelState.ButtonNotLoading) {
                ActivityCreateTradeListBinding activityCreateTradeListBinding6 = createWatchlistActivity.ColorUtilsCompanion;
                if (activityCreateTradeListBinding6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    activityCreateTradeListBinding = activityCreateTradeListBinding6;
                }
                activityCreateTradeListBinding.ColorUtilsCompanion.setLoading(false);
            } else {
                if (!(createTradeListViewModelState instanceof CreateTradeListViewModelState.SymbolsListLimitReached)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i8 = Messages_gKt + 25;
                WakelockPlusApiCompanionExternalSyntheticLambda0 = i8 % 128;
                if (i8 % 2 == 0) {
                    createWatchlistActivity.ColorUtilsCompanion(((CreateTradeListViewModelState.SymbolsListLimitReached) createTradeListViewModelState).ColorUtils());
                    int i9 = 91 / 0;
                } else {
                    createWatchlistActivity.ColorUtilsCompanion(((CreateTradeListViewModelState.SymbolsListLimitReached) createTradeListViewModelState).ColorUtils());
                }
            }
        }
        return Unit.INSTANCE;
    }

    private static void b(int i, char[] cArr, Object[] objArr) throws Throwable {
        int i2 = 2 % 2;
        WakelockPlusApiCompanionExternalSyntheticLambda1 wakelockPlusApiCompanionExternalSyntheticLambda1 = new WakelockPlusApiCompanionExternalSyntheticLambda1();
        char[] cArr2 = new char[cArr.length];
        int i3 = 0;
        wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion = 0;
        char[] cArr3 = new char[2];
        while (wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion < cArr.length) {
            cArr3[i3] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion];
            cArr3[1] = cArr[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1];
            int i4 = 58224;
            int i5 = i3;
            while (i5 < 16) {
                int i6 = $10 + 3;
                $11 = i6 % 128;
                int i7 = i6 % 2;
                char c = cArr3[1];
                char c2 = cArr3[i3];
                char[] cArr4 = cArr3;
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i4) ^ ((c2 << 4) + ((char) (((long) ToggleMessage) ^ 4302155562274205189L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(ToggleMessageCompanion)};
                    Object objColorUtils = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 907, TextUtils.getOffsetAfter("", 0) + 37, 418503545, false, $$e(b, b2, b2), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objColorUtils).invoke(null, objArr2)).charValue();
                    cArr4[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr4[0]), Integer.valueOf((cCharValue + i4) ^ ((cCharValue << 4) + ((char) (((long) WakelockPlusApiCompanion) ^ 4302155562274205189L)))), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(WakelockPlusApi)};
                    Object objColorUtils2 = ICustomTabsService.ColorUtils(-482195779);
                    if (objColorUtils2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) Color.blue(0), 907 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), Process.getGidForName("") + 38, 418503545, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[0] = ((Character) ((Method) objColorUtils2).invoke(null, objArr3)).charValue();
                    i4 -= 40503;
                    i5++;
                    int i8 = $11 + 9;
                    $10 = i8 % 128;
                    int i9 = i8 % 2;
                    cArr3 = cArr4;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr5 = cArr3;
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion] = cArr5[0];
            cArr2[wakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessageCompanion + 1] = cArr5[1];
            Object[] objArr4 = {wakelockPlusApiCompanionExternalSyntheticLambda1, wakelockPlusApiCompanionExternalSyntheticLambda1};
            Object objColorUtils3 = ICustomTabsService.ColorUtils(2009783849);
            if (objColorUtils3 == null) {
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion((char) (KeyEvent.getMaxKeyCode() >> 16), Process.getGidForName("") + 48, 27 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1938209811, false, "l", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils3).invoke(null, objArr4);
            cArr3 = cArr5;
            i3 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static final Unit ColorUtilsCompanion(CreateWatchlistActivity createWatchlistActivity, Watchlist watchlist) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
        Intent intent = new Intent();
        intent.putExtra("watchlist", watchlist);
        createWatchlistActivity.setResult(-1, intent);
        createWatchlistActivity.finish();
        Unit unit = Unit.INSTANCE;
        int i2 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 87 / 0;
        }
        return unit;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        CreateWatchlistActivity createWatchlistActivity = this;
        ((MutableLiveData) CreateWatchListViewModel.IsEnabledMessageCompanion(new Object[]{IsEnabledMessageCompanion()}, -1590342101, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils(), 1590342103, WebSocketReader.ColorUtils(), WebSocketReader.ColorUtils())).observe(createWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 67;
                FlutterError = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 == 0) {
                    CreateWatchlistActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (CreateTradeListViewModelState) obj);
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = CreateWatchlistActivity.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, (CreateTradeListViewModelState) obj);
                int i4 = IsEnabledMessage + 123;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitIsEnabledMessageCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        IsEnabledMessageCompanion().FlutterError().observe(createWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                CreateWatchlistActivity createWatchlistActivity2 = this.IsEnabledMessageCompanion;
                Watchlist watchlist = (Watchlist) obj;
                if (i4 != 0) {
                    return CreateWatchlistActivity.ColorUtils(createWatchlistActivity2, watchlist);
                }
                CreateWatchlistActivity.ColorUtils(createWatchlistActivity2, watchlist);
                throw null;
            }
        }));
        IsEnabledMessageCompanion().ToggleMessageCompanion().observe(createWatchlistActivity, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitFlutterError;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    unitFlutterError = CreateWatchlistActivity.FlutterError(this.ColorUtils, (Boolean) obj);
                    int i4 = 56 / 0;
                } else {
                    unitFlutterError = CreateWatchlistActivity.FlutterError(this.ColorUtils, (Boolean) obj);
                }
                int i5 = IsEnabledMessage + 123;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitFlutterError;
            }
        }));
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit IsEnabledMessage(CreateWatchlistActivity createWatchlistActivity, Boolean bool) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
        ActivityCreateTradeListBinding activityCreateTradeListBinding = createWatchlistActivity.ColorUtilsCompanion;
        if (activityCreateTradeListBinding == null) {
            int i2 = Messages_gKt + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                obj.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = Messages_gKt + 109;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
            int i4 = i3 % 2;
            activityCreateTradeListBinding = null;
        }
        activityCreateTradeListBinding.ColorUtilsCompanion.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    private static final Unit ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        BottomSheetAlertDialog.Builder builder = new BottomSheetAlertDialog.Builder();
        String string = getString(br.com.xpinc.stock.analysis.R.string.ICustomTabsCallback);
        Intrinsics.checkNotNullExpressionValue(string, "");
        BottomSheetAlertDialog.Builder builderIsEnabledMessageCompanion = builder.ColorUtilsCompanion(string).ColorUtils(str).IsEnabledMessageCompanion(true);
        String string2 = getString(br.com.xpinc.stock.analysis.R.string.ICustomTabsCallbackDefault);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        BottomSheetAlertDialog.Builder.ColorUtils(builderIsEnabledMessageCompanion, string2, new Function0() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    CreateWatchlistActivity.ColorUtilsCompanion();
                    throw null;
                }
                Unit unitColorUtilsCompanion = CreateWatchlistActivity.ColorUtilsCompanion();
                int i4 = ColorUtils + 79;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return unitColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        }).ColorUtilsCompanion().ColorUtils().show(getSupportFragmentManager(), Reflection.getOrCreateKotlinClass(BottomSheetAlertDialog.class).getSimpleName());
        int i2 = Messages_gKt + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityCreateTradeListBinding activityCreateTradeListBinding = this.ColorUtilsCompanion;
        if (activityCreateTradeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            activityCreateTradeListBinding = null;
        }
        activityCreateTradeListBinding.ColorUtilsCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.analysis.watchlist.create.presentation.CreateWatchlistActivity$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    Object[] objArr = {this.FlutterError, view};
                    int iFlutterError = DecodedChar.FlutterError();
                    CreateWatchlistActivity.IsEnabledMessageCompanion(DecodedChar.FlutterError(), objArr, DecodedChar.FlutterError(), 435139391, DecodedChar.FlutterError(), -435139388, iFlutterError);
                    return;
                }
                Object[] objArr2 = {this.FlutterError, view};
                int iFlutterError2 = DecodedChar.FlutterError();
                CreateWatchlistActivity.IsEnabledMessageCompanion(DecodedChar.FlutterError(), objArr2, DecodedChar.FlutterError(), 435139391, DecodedChar.FlutterError(), -435139388, iFlutterError2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i4 = Messages_gKt + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        CreateWatchlistActivity createWatchlistActivity = (CreateWatchlistActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(createWatchlistActivity, "");
        CreateWatchListViewModel createWatchListViewModelIsEnabledMessageCompanion = createWatchlistActivity.IsEnabledMessageCompanion();
        ActivityCreateTradeListBinding activityCreateTradeListBinding = createWatchlistActivity.ColorUtilsCompanion;
        if (activityCreateTradeListBinding == null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                throw null;
            }
            activityCreateTradeListBinding = null;
        }
        createWatchListViewModelIsEnabledMessageCompanion.IsEnabledMessage(activityCreateTradeListBinding.ColorUtilsCompanion.getText().toString());
        return null;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        char c;
        int i = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        int i2 = 0;
        if (objColorUtils == null) {
            char cResolveSize = (char) View.resolveSize(0, 0);
            int edgeSlop = (ViewConfiguration.getEdgeSlop() >> 16) + 872;
            int i3 = 35 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
            byte[] bArr = $$a;
            byte b = bArr[8];
            byte b2 = bArr[15];
            Object[] objArr2 = new Object[1];
            a(b, b2, b2, objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cResolveSize, edgeSlop, i3, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion - 13, new char[]{49718, 53898, 23792, 19853, 24107, 1589, 12231, 23490, 26862, 23880, 40227, 63558, 49770, 22754, 36972, 64704, 30997, 46217, 44107, 29380, 47347, 22946}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 14, new char[]{34671, 30796, 42428, 6281, 53361, 13431, 25081, 52636, 62599, 25874, 18801, 3361, 59802, 58985, 7605, 40789}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int iRgb = Color.rgb(0, 0, 0) + 16778088;
            int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 35;
            byte[] bArr2 = $$a;
            Object[] objArr5 = new Object[1];
            a(bArr2[12], bArr2[18], bArr2[23], objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iRgb, longPressTimeout, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 25;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                int iLastIndexOf = 871 - TextUtils.lastIndexOf("", '0');
                int trimmedLength = TextUtils.getTrimmedLength("") + 35;
                byte b3 = (byte) ($$b & 184);
                byte[] bArr3 = $$a;
                Object[] objArr6 = new Object[1];
                a(b3, bArr3[11], bArr3[7], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cResolveOpacity, iLastIndexOf, trimmedLength, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i6 = ((int[]) objArr7[2])[0];
            int i7 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int i8 = (~System.identityHashCode(this)) | 55497435;
            int i9 = ((1373574284 + (i8 * 495)) + (((~i8) | 16913033) * 495)) - 1506201832;
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr[0])[0] = i11 ^ (i11 << 5);
            c = 3;
        } else {
            Object[] objArr8 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_selected).substring(3, 9).length() + 10, new char[]{50120, 37060, 32542, 56303, 42738, 2672, 49718, 53898, 48549, 33380, 44902, 31014, 28399, 38788, 25818, 38368}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_bottom_sheet_collapse_description).substring(4, 5).length() + 15, new char[]{29959, 26302, 52610, 24815, 38673, 42679, 26785, 46607, 51108, 25150, 6806, 24843, 54611, 21313, 1138, 41686}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {404599906};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (1 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), View.MeasureSpec.getSize(0) + 1188, 33 - (Process.myTid() >> 22), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, -1506201832, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0) + 872;
                    int mirror = 'S' - AndroidCharacter.getMirror('0');
                    byte b4 = (byte) ($$b & 184);
                    byte[] bArr4 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(b4, bArr4[11], bArr4[7], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(packedPositionGroup, iResolveOpacity, mirror, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) ((-1) - TextUtils.lastIndexOf("", '0')), Color.green(0) + 1090, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 52), Boolean.TYPE});
                }
                Object[] objArr13 = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0, 0) + 873;
                    int iIndexOf = 34 - TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte b5 = (byte) ($$b & 184);
                    byte[] bArr5 = $$a;
                    Object[] objArr14 = new Object[1];
                    a(b5, bArr5[11], bArr5[7], objArr14);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cArgb, iLastIndexOf2, iIndexOf, 1224434860, false, (String) objArr14[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr13);
                try {
                    Object[] objArr15 = new Object[1];
                    b(22 - Color.alpha(0), new char[]{49718, 53898, 23792, 19853, 24107, 1589, 12231, 23490, 26862, 23880, 40227, 63558, 49770, 22754, 36972, 64704, 30997, 46217, 44107, 29380, 47347, 22946}, objArr15);
                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                    Object[] objArr16 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.default_popup_window_title).substring(6, 7).codePointAt(0) - 17, new char[]{34671, 30796, 42428, 6281, 53361, 13431, 25081, 52636, 62599, 25874, 18801, 3361, 59802, 58985, 7605, 40789}, objArr16);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr16[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iMakeMeasureSpec = 872 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        int deadChar = 35 - KeyEvent.getDeadChar(0, 0);
                        byte[] bArr6 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr6[12], bArr6[18], bArr6[23], objArr17);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(scrollDefaultDelay, iMakeMeasureSpec, deadChar, -1719256914, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char cIndexOf2 = (char) TextUtils.indexOf("", "", 0);
                        int iCombineMeasuredStates = 872 - View.combineMeasuredStates(0, 0);
                        int iMakeMeasureSpec2 = 35 - View.MeasureSpec.makeMeasureSpec(0, 0);
                        byte[] bArr7 = $$a;
                        byte b6 = bArr7[8];
                        byte b7 = bArr7[15];
                        Object[] objArr18 = new Object[1];
                        a(b6, b7, b7, objArr18);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, iCombineMeasuredStates, iMakeMeasureSpec2, 573025130, false, (String) objArr18[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    objArr = objArr13;
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (((int[]) objArr[2])[0] == ((int[]) objArr[c])[0]) {
            Object[] objArr19 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i12 = ((int[]) objArr[0])[0];
            int i13 = ((int[]) objArr[2])[0];
            int i14 = ((int[]) objArr[3])[0];
            String[] strArr2 = (String[]) objArr[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i15 = ~iIdentityHashCode;
            int i16 = i12 + 1806686506 + ((583898985 | i15) * (-757)) + ((~((-1196051) | iIdentityHashCode)) * 1514) + (((~(iIdentityHashCode | 585095035)) | (~(i15 | (-571691548))) | 570495497) * 757);
            int i17 = (i16 << 13) ^ i16;
            int i18 = i17 ^ (i17 >>> 17);
            ((int[]) objArr19[0])[0] = i18 ^ (i18 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr3 = (String[]) objArr[1];
        if (strArr3 != null) {
            while (i2 < strArr3.length) {
                int i19 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 91;
                Messages_gKt = i19 % 128;
                if (i19 % 2 != 0) {
                    arrayList.add(strArr3[i2]);
                    i2 += 102;
                } else {
                    arrayList.add(strArr3[i2]);
                    i2++;
                }
            }
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        CreateWatchlistActivity createWatchlistActivity = (CreateWatchlistActivity) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 81;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(createWatchlistActivity, view);
        int i4 = Messages_gKt + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 95 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        CreateWatchlistActivity createWatchlistActivity = (CreateWatchlistActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        super.onPause();
        if (i3 == 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = Messages_gKt + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        CreateWatchlistActivity createWatchlistActivity = (CreateWatchlistActivity) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        if (i3 != 0) {
            return null;
        }
        int i4 = 79 / 0;
        return null;
    }

    static void IsEnabledMessage() {
        WakelockPlusApiCompanion = (char) 24305;
        WakelockPlusApi = (char) 15593;
        ToggleMessage = (char) 33664;
        ToggleMessageCompanion = (char) 56739;
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int iFlutterError = DecodedChar.FlutterError();
        IsEnabledMessageCompanion((-2058555245) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().length(), new Object[]{this}, R.dimen.ColorUtilsCompanion(), 538168948, R.dimen.ColorUtilsCompanion(), -538168946, iFlutterError);
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        if (i3 == 0) {
            throw null;
        }
        int i4 = Messages_gKt + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{this}, DecodedChar.FlutterError(), 1414101534, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(1) - 1941451431, -1414101534, 2009505594 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.copy_toast_msg).substring(0, 9).codePointAt(5));
    }

    private static final void ColorUtilsCompanion(CreateWatchlistActivity createWatchlistActivity) {
        int iFlutterError = DecodedChar.FlutterError();
        IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity}, DecodedChar.FlutterError(), 1815683695, DecodedChar.FlutterError(), -1815683694, iFlutterError);
    }

    private final void ColorUtils(String str) {
        IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{this, str}, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_picker_title).substring(0, 5).length() - 531498450, -1086370315, R.dimen.ColorUtilsCompanion(), 1086370319, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.not_set).substring(0, 1).codePointAt(0) + 1812772841);
    }

    private static /* synthetic */ void ColorUtils(CreateWatchlistActivity createWatchlistActivity, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                int iFlutterError = DecodedChar.FlutterError();
                IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity}, DecodedChar.FlutterError(), 1815683695, DecodedChar.FlutterError(), -1815683694, iFlutterError);
                Callback.onClick_exit();
                return;
            }
            int iFlutterError2 = DecodedChar.FlutterError();
            IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity}, DecodedChar.FlutterError(), 1815683695, DecodedChar.FlutterError(), -1815683694, iFlutterError2);
            Callback.onClick_exit();
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void ColorUtils(CreateWatchlistActivity createWatchlistActivity) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(createWatchlistActivity);
        if (i3 == 0) {
            int i4 = 84 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ Unit ColorUtils(CreateWatchlistActivity createWatchlistActivity, Watchlist watchlist) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(createWatchlistActivity, watchlist);
        }
        ColorUtilsCompanion(createWatchlistActivity, watchlist);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(CreateWatchlistActivity createWatchlistActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(createWatchlistActivity, bool);
        }
        IsEnabledMessage(createWatchlistActivity, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void FlutterError(CreateWatchlistActivity createWatchlistActivity, View view) {
        int iFlutterError = DecodedChar.FlutterError();
        IsEnabledMessageCompanion(DecodedChar.FlutterError(), new Object[]{createWatchlistActivity, view}, DecodedChar.FlutterError(), 435139391, DecodedChar.FlutterError(), -435139388, iFlutterError);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(CreateWatchlistActivity createWatchlistActivity, CreateTradeListViewModelState createTradeListViewModelState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(createWatchlistActivity, createTradeListViewModelState);
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 61;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 15;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitToggleMessage;
    }
}
