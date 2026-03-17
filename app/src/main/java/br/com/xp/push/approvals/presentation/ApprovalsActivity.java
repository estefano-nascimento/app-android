package br.com.xp.push.approvals.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xp.push.R;
import br.com.xp.push.approvals.data.ApprovalsAnalytics;
import br.com.xp.push.approvals.domain.ApprovalsContract;
import br.com.xp.push.approvals.presentation.adapter.TabHorizontalAdapter;
import br.com.xp.push.approvals.presentation.fragments.ApprovalsItemsFragment;
import br.com.xp.push.databinding.ActivityApprovalsBinding;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.ViewModelDelegate;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler;
import br.com.xpinc.mobile.commons.livedata.SafeObserver;
import br.com.xpinc.mobile.commons.remoteconfig.RemoteConfig;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.common.base.Ascii;
import com.google.firebase.database.collection.R;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.zxing.oned.rss.expanded.decoders.DecodedChar;
import com.xpinc.soma.toolbar.SomaToolbar;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import o.ICustomTabsCallback;
import o.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 82\u00020\u00012\u00020\u0002:\u00018B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0012\u001a\u00020\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J%\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00132\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0018J\u0017\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0019R\"\u0010\u001b\u001a\u00020\u001a8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\"\u001a\u00020!8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010)\u001a\u00020(8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001b\u00104\u001a\u00020/8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001b\u00100\u001a\u0002058CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b0\u00107"}, d2 = {"Lbr/com/xp/push/approvals/presentation/ApprovalsActivity;", "Lbr/com/xpinc/mobile/commons/linkhandler/base/BaseMvvmActivityWithLinkHandler;", "Lbr/com/xp/push/approvals/domain/ApprovalsContract$OnTrackingListener;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "Messages_gKt", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "ToggleMessage", "IsEnabledMessageCompanion", "", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "(Ljava/util/List;)V", "FlutterError", "Landroidx/fragment/app/Fragment;", "(Ljava/util/List;)Ljava/util/List;", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)V", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "analytics", "Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "getAnalytics", "()Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;", "setAnalytics", "(Lbr/com/xp/push/approvals/data/ApprovalsAnalytics;)V", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "remoteConfig", "Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "getRemoteConfig", "()Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;", "setRemoteConfig", "(Lbr/com/xpinc/mobile/commons/remoteconfig/RemoteConfig;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/ViewModelDelegate;", "ColorUtils", "()Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;", "ColorUtilsCompanion", "Lbr/com/xp/push/databinding/ActivityApprovalsBinding;", "Lkotlin/Lazy;", "()Lbr/com/xp/push/databinding/ActivityApprovalsBinding;", "Companion_"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApprovalsActivity extends BaseMvvmActivityWithLinkHandler implements ApprovalsContract.OnTrackingListener {
    private static int[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewModelDelegate ColorUtilsCompanion;

    @Inject
    public ApprovalsAnalytics analytics;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public RemoteConfig remoteConfig;
    private static final byte[] $$c = {38, 68, 73, 54};
    private static final int $$f = 3;
    private static int $10 = 0;
    private static int $11 = 1;
    private static final byte[] $$a = {91, -10, 103, -36, -42, 46, -41, Ascii.CR, -1, -10, 7, 1, Ascii.ETB, -24, -14, 0, Ascii.DC2, -6, 2, 34, -44, 2, -3, Ascii.SI, -13, 5, -6, 1, -44, 3, -3, -3, Ascii.GS, -31, Ascii.VT, -3, -7, -38, -9, 1, 0, Ascii.SI, -13, 45, -45, 0, 3, -3};
    private static final int $$b = TsExtractor.TS_STREAM_TYPE_E_AC3;
    private static int Messages_gKt = 0;
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(int r7, byte r8, int r9) {
        /*
            int r8 = r8 * 8
            int r8 = r8 + 103
            byte[] r0 = br.com.xp.push.approvals.presentation.ApprovalsActivity.$$c
            int r9 = r9 * 2
            int r9 = 4 - r9
            int r7 = r7 * 2
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L16
            r3 = r9
            r4 = r2
            goto L29
        L16:
            r3 = r2
        L17:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L24:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r9 = -r9
            int r8 = r8 + r9
            int r9 = r3 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.approvals.presentation.ApprovalsActivity.$$i(int, byte, int):java.lang.String");
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        ViewModelDelegate viewModelDelegate;
        ApprovalsActivity approvalsActivity;
        KProperty<?> kProperty;
        int i7 = ~((~i5) | i3 | i);
        int i8 = ~((~i3) | i5);
        int i9 = ~i;
        int i10 = i8 | (~(i9 | i5));
        int i11 = ~(i9 | i3);
        int i12 = i5 + i3 + i4 + ((-1568348280) * i2) + (1617068012 * i6);
        int i13 = i12 * i12;
        int i14 = (((-430874860) * i5) - 739508224) + (1544986862 * i3) + (i7 * 987930861) + ((-987930861) * i10) + (987930861 * i11) + (557056000 * i4) + ((-1885339648) * i2) + (1743781888 * i6) + (858456064 * i13);
        int i15 = (i5 * (-973781596)) + 539565670 + (i3 * (-973779706)) + (i7 * 945) + (i10 * (-945)) + (i11 * 945) + (i4 * (-973780651)) + (i2 * 424585256) + (i6 * 537576796) + (i13 * 1078394880);
        int i16 = i14 + (i15 * i15 * 192741376);
        if (i16 == 1) {
            return ColorUtils(objArr);
        }
        if (i16 != 2) {
            return IsEnabledMessageCompanion(objArr);
        }
        ApprovalsActivity approvalsActivity2 = (ApprovalsActivity) objArr[0];
        int i17 = 2 % 2;
        int i18 = ColorUtils + 87;
        ToggleMessageCompanion = i18 % 128;
        if (i18 % 2 == 0) {
            viewModelDelegate = approvalsActivity2.ColorUtilsCompanion;
            approvalsActivity = approvalsActivity2;
            kProperty = IsEnabledMessageCompanion[0];
        } else {
            viewModelDelegate = approvalsActivity2.ColorUtilsCompanion;
            approvalsActivity = approvalsActivity2;
            kProperty = IsEnabledMessageCompanion[0];
        }
        ApprovalsViewModel approvalsViewModel = (ApprovalsViewModel) viewModelDelegate.FlutterError(approvalsActivity, kProperty);
        int i19 = ColorUtils + 43;
        ToggleMessageCompanion = i19 % 128;
        int i20 = i19 % 2;
        return approvalsViewModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(int r7, int r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = 36 - r8
            byte[] r0 = br.com.xp.push.approvals.presentation.ApprovalsActivity.$$a
            int r7 = r7 + 10
            int r9 = r9 * 3
            int r9 = r9 + 67
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r7
            r9 = r8
            r4 = r2
            goto L2c
        L15:
            r3 = r2
            r6 = r9
            r9 = r8
            r8 = r6
        L19:
            int r9 = r9 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r7) goto L2a
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L2a:
            r3 = r0[r9]
        L2c:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.approvals.presentation.ApprovalsActivity.a(int, int, short, java.lang.Object[]):void");
    }

    public ApprovalsActivity() {
        final ApprovalsActivity approvalsActivity = this;
        this.ColorUtilsCompanion = new ViewModelDelegate(Reflection.getOrCreateKotlinClass(ApprovalsViewModel.class), approvalsActivity, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 75;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 == 0) {
                    approvalsActivity.getVmFactory();
                    throw null;
                }
                DaggerViewModelFactory vmFactory = approvalsActivity.getVmFactory();
                int i3 = ColorUtils + 105;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 67 / 0;
                }
                return vmFactory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtils + 69;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
        final ApprovalsActivity approvalsActivity2 = this;
        this.IsEnabledMessage = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<ActivityApprovalsBinding>() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$special$$inlined$viewBinding$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            /* JADX WARN: Type inference failed for: r0v2, types: [androidx.viewbinding.ViewBinding, br.com.xp.push.databinding.ActivityApprovalsBinding] */
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ ActivityApprovalsBinding invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 89;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return ColorUtilsCompanion();
                }
                ColorUtilsCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private ActivityApprovalsBinding ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                LayoutInflater layoutInflater = approvalsActivity2.getLayoutInflater();
                Intrinsics.checkNotNullExpressionValue(layoutInflater, "");
                ActivityApprovalsBinding activityApprovalsBindingColorUtilsCompanion = ActivityApprovalsBinding.ColorUtilsCompanion(layoutInflater);
                int i4 = FlutterError + 117;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return activityApprovalsBindingColorUtilsCompanion;
            }
        });
    }

    public static final /* synthetic */ ApprovalsViewModel access$getVm(ApprovalsActivity approvalsActivity) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ApprovalsViewModel approvalsViewModel = (ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{approvalsActivity});
        int i4 = ToggleMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
        return approvalsViewModel;
    }

    public final ApprovalsAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 9;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ApprovalsAnalytics approvalsAnalytics = this.analytics;
        if (approvalsAnalytics == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 93;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i2 + 19;
        ToggleMessageCompanion = i7 % 128;
        int i8 = i7 % 2;
        return approvalsAnalytics;
    }

    public final RemoteConfig getRemoteConfig() {
        int i = 2 % 2;
        RemoteConfig remoteConfig = this.remoteConfig;
        Object obj = null;
        if (remoteConfig != null) {
            int i2 = ToggleMessageCompanion + 113;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return remoteConfig;
            }
            obj.hashCode();
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtils + 87;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        Object obj = null;
        if (flutterCrossingManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 89;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        int i4 = i2 + 25;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return flutterCrossingManager;
        }
        obj.hashCode();
        throw null;
    }

    static {
        WakelockPlusApi = 1;
        ColorUtilsCompanion();
        IsEnabledMessageCompanion = new KProperty[]{Reflection.property1(new PropertyReference1Impl(ApprovalsActivity.class, "vm", "getVm()Lbr/com/xp/push/approvals/presentation/ApprovalsViewModel;", 0))};
        INSTANCE = new Companion(null);
        int i = Messages_gKt + 35;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    /* JADX INFO: renamed from: br.com.xp.push.approvals.presentation.ApprovalsActivity$Companion_, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/approvals/presentation/ApprovalsActivity$Companion_;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/content/Intent;", "IsEnabledMessage", "(Landroid/content/Context;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Intent IsEnabledMessage(Context p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Intent intent = new Intent(p0, (Class<?>) ApprovalsActivity.class);
            int i2 = ColorUtils + 105;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 87 / 0;
            }
            return intent;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final ActivityApprovalsBinding IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ActivityApprovalsBinding activityApprovalsBinding = (ActivityApprovalsBinding) this.IsEnabledMessage.getValue();
        int i4 = ToggleMessageCompanion + 37;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return activityApprovalsBinding;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        super.onCreate(p0);
        if (getRemoteConfig().IsEnabledMessageCompanion().getBoolean("is_flutter_approvals_enabled")) {
            int i2 = ColorUtils + 121;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            FlutterCrossingManager.DefaultImpls.crossToFlutter$default(getFlutterCrossingManager(), this, "/notification/approvals", false, 4, null);
            finish();
            int i4 = ColorUtils + 11;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        setContentView(IsEnabledMessage().IsEnabledMessageCompanion());
        Messages_gKt();
        getAnalytics().IsEnabledMessageCompanion();
        ToggleMessage();
        int i6 = ToggleMessageCompanion + 41;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onResume() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onResume();
        Object[] objArr = {(ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{this})};
        ApprovalsViewModel.FlutterError(-802651872, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), objArr, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 802651873);
        int i4 = ColorUtils + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        int i2 = ColorUtils + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        setSupportActionBar(IsEnabledMessage().ColorUtils);
        SomaToolbar.setBackEnabled$default(IsEnabledMessage().ColorUtils, this, true, null, 4, null);
        setTitle(getString(R.string.ArtificialStackFrames));
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.ColorUtilsCompanion(true);
        }
        int i4 = ColorUtils + 113;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 51 / 0;
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem item) {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onOptionsItemSelected_enter(item);
        try {
            Intrinsics.checkNotNullParameter(item, "");
            if (item.getItemId() == 16908332) {
                finish();
                int i4 = ColorUtils + 109;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
            }
            return super.onOptionsItemSelected(item);
        } finally {
            Callback.onOptionsItemSelected_exit();
        }
    }

    private static final Unit ColorUtils(ApprovalsActivity approvalsActivity, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(approvalsActivity, "");
            approvalsActivity.IsEnabledMessageCompanion((List<PendingItem>) list);
            approvalsActivity.IsEnabledMessageCompanion();
            approvalsActivity.FlutterError();
            unit = Unit.INSTANCE;
            int i3 = 49 / 0;
        } else {
            Intrinsics.checkNotNullParameter(approvalsActivity, "");
            approvalsActivity.IsEnabledMessageCompanion((List<PendingItem>) list);
            approvalsActivity.IsEnabledMessageCompanion();
            approvalsActivity.FlutterError();
            unit = Unit.INSTANCE;
        }
        int i4 = ColorUtils + 57;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        ApprovalsActivity approvalsActivity = this;
        ((ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{this})).FlutterError().observe(approvalsActivity, new SafeObserver(new Function1() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit$r8$lambda$S0Y4sK6pGCPOLuHxCR1pIVs_6og = ApprovalsActivity.$r8$lambda$S0Y4sK6pGCPOLuHxCR1pIVs_6og(this.ColorUtils, (List) obj);
                int i5 = IsEnabledMessageCompanion + 35;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 73 / 0;
                }
                return unit$r8$lambda$S0Y4sK6pGCPOLuHxCR1pIVs_6og;
            }
        }));
        ((ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{this})).IsEnabledMessage().observe(approvalsActivity, new SafeObserver(new Function1() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                ApprovalsActivity approvalsActivity2 = this.FlutterError;
                Boolean bool = (Boolean) obj;
                if (i4 != 0) {
                    return ApprovalsActivity.$r8$lambda$t2A7SgKSW7_LZBlykWPc_YxguGs(approvalsActivity2, bool);
                }
                ApprovalsActivity.$r8$lambda$t2A7SgKSW7_LZBlykWPc_YxguGs(approvalsActivity2, bool);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = ColorUtils + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit FlutterError(ApprovalsActivity approvalsActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(approvalsActivity, "");
        if (!bool.booleanValue()) {
            int i4 = ColorUtils + 89;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            approvalsActivity.IsEnabledMessage().IsEnabledMessageCompanion.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ViewPager2 viewPager2 = IsEnabledMessage().ColorUtilsCompanion;
        viewPager2.FlutterError.FlutterError.add(new ViewPager2.OnPageChangeCallback() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$observeViewPagerTabSelected$1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 67;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    ApprovalsActivity.access$getVm(this.ColorUtils);
                    throw null;
                }
                ApprovalsViewModel approvalsViewModelAccess$getVm = ApprovalsActivity.access$getVm(this.ColorUtils);
                if (p0 == 0) {
                    approvalsViewModelAccess$getVm.ColorUtilsCompanion();
                    return;
                }
                if (p0 == 1) {
                    int iIsEnabledMessageCompanion = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
                    int iIsEnabledMessageCompanion2 = TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion();
                    ApprovalsViewModel.FlutterError(-134902639, iIsEnabledMessageCompanion, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{approvalsViewModelAccess$getVm}, iIsEnabledMessageCompanion2, 134902639);
                    return;
                }
                int i4 = IsEnabledMessageCompanion + 63;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                if (p0 == 2) {
                    approvalsViewModelAccess$getVm.Messages_gKt();
                }
            }
        });
        int i2 = ColorUtils + 67;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void IsEnabledMessageCompanion(List<PendingItem> p0) {
        int i = 2 % 2;
        List<Fragment> listFlutterError = FlutterError(p0);
        IsEnabledMessage().ColorUtilsCompanion.setAdapter(new TabHorizontalAdapter(this, listFlutterError));
        IsEnabledMessage().ColorUtilsCompanion.setOffscreenPageLimit(listFlutterError.size());
        int i2 = ColorUtils + 27;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(ApprovalsActivity approvalsActivity, TabLayout.Tab tab, int i) {
        int i2 = 2 % 2;
        String string = "";
        Intrinsics.checkNotNullParameter(approvalsActivity, "");
        Intrinsics.checkNotNullParameter(tab, "");
        if (i != 0) {
            int i3 = ToggleMessageCompanion + 121;
            int i4 = i3 % 128;
            ColorUtils = i4;
            if (i3 % 2 == 0 ? i == 1 : i == 1) {
                string = approvalsActivity.getString(R.string.ColorUtils);
            } else if (i != 2) {
                int i5 = i4 + 59;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            } else {
                string = approvalsActivity.getString(R.string.ICustomTabsCallbackDefault);
            }
        } else {
            string = approvalsActivity.getString(R.string.Messages_gKt);
        }
        tab.setText(string);
    }

    private final void FlutterError() {
        int i = 2 % 2;
        new TabLayoutMediator(IsEnabledMessage().FlutterError, IsEnabledMessage().ColorUtilsCompanion, new TabLayoutMediator.TabConfigurationStrategy() { // from class: br.com.xp.push.approvals.presentation.ApprovalsActivity$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
            public final void onConfigureTab(TabLayout.Tab tab, int i2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 63;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                ApprovalsActivity.$r8$lambda$4oSaG7VwTalynCdzRuI5LixHEYo(this.ColorUtils, tab, i2);
                if (i5 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).attach();
        int i2 = ColorUtils + 113;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final List<Fragment> FlutterError(List<PendingItem> p0) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i = 2 % 2;
        ArrayList arrayList3 = null;
        if (p0 != null) {
            ArrayList arrayList4 = new ArrayList();
            Iterator<T> it = p0.iterator();
            while (!(!it.hasNext())) {
                int i2 = ToggleMessageCompanion + 79;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Object next = it.next();
                PendingItem pendingItem = (PendingItem) next;
                if (pendingItem.getStatus() != 2) {
                    int i4 = ColorUtils + 61;
                    ToggleMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    if (pendingItem.getStatus() != 3 && pendingItem.getStatus() != 7) {
                        arrayList4.add(next);
                    }
                }
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        if (p0 != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : p0) {
                if (((PendingItem) obj).getStatus() == 2) {
                    arrayList5.add(obj);
                }
            }
            arrayList2 = arrayList5;
        } else {
            arrayList2 = null;
        }
        if (p0 != null) {
            ArrayList arrayList6 = new ArrayList();
            for (Object obj2 : p0) {
                if (((PendingItem) obj2).getStatus() == 3) {
                    arrayList6.add(obj2);
                }
            }
            arrayList3 = arrayList6;
        }
        if (arrayList != null) {
            arrayList.size();
        }
        ApprovalsItemsFragment.Companion companion = ApprovalsItemsFragment.INSTANCE;
        ApprovalsItemsFragment.Companion companion2 = ApprovalsItemsFragment.INSTANCE;
        ApprovalsItemsFragment.Companion companion3 = ApprovalsItemsFragment.INSTANCE;
        return CollectionsKt.listOf((Object[]) new Fragment[]{ApprovalsItemsFragment.Companion.ColorUtils(arrayList, "pendentes"), ApprovalsItemsFragment.Companion.ColorUtils(arrayList2, "assinados"), ApprovalsItemsFragment.Companion.ColorUtils(arrayList3, "rejeitados")});
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ApprovalsActivity approvalsActivity = (ApprovalsActivity) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pendingItem, "");
            ((ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{approvalsActivity})).ColorUtils(pendingItem);
            return null;
        }
        Intrinsics.checkNotNullParameter(pendingItem, "");
        ((ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{approvalsActivity})).ColorUtils(pendingItem);
        obj.hashCode();
        throw null;
    }

    private static void b(int i, int[] iArr, Object[] objArr) throws Throwable {
        int i2;
        int[] iArr2;
        int i3 = 2 % 2;
        ICustomTabsCallback iCustomTabsCallback = new ICustomTabsCallback();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr3 = ColorUtilsCompanion;
        int i4 = 503835884;
        int i5 = 1;
        int i6 = 0;
        if (iArr3 != null) {
            int length = iArr3.length;
            int[] iArr4 = new int[length];
            int i7 = 0;
            while (i7 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr3[i7])};
                    Object objColorUtils = ICustomTabsService.ColorUtils(i4);
                    if (objColorUtils == null) {
                        byte b = (byte) ($$f - 3);
                        byte b2 = b;
                        objColorUtils = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 2885 - KeyEvent.getDeadChar(0, 0), View.resolveSizeAndState(0, 0, 0) + 41, -441159384, false, $$i(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    iArr4[i7] = ((Integer) ((Method) objColorUtils).invoke(null, objArr2)).intValue();
                    i7++;
                    i4 = 503835884;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr3 = iArr4;
        }
        int length2 = iArr3.length;
        int[] iArr5 = new int[length2];
        int[] iArr6 = ColorUtilsCompanion;
        if (iArr6 != null) {
            int i8 = $11 + 87;
            $10 = i8 % 128;
            int i9 = i8 % 2;
            int length3 = iArr6.length;
            int[] iArr7 = new int[length3];
            int i10 = 0;
            while (i10 < length3) {
                int i11 = $10 + 13;
                $11 = i11 % 128;
                int i12 = i11 % 2;
                Object[] objArr3 = new Object[i5];
                objArr3[i6] = Integer.valueOf(iArr6[i10]);
                Object objColorUtils2 = ICustomTabsService.ColorUtils(503835884);
                if (objColorUtils2 == null) {
                    byte b3 = (byte) ($$f - 3);
                    byte b4 = b3;
                    iArr2 = iArr6;
                    objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion((char) ((-1) - Process.getGidForName("")), TextUtils.indexOf("", "", i6) + 2885, 42 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), -441159384, false, $$i(b3, b4, b4), new Class[]{Integer.TYPE});
                } else {
                    iArr2 = iArr6;
                }
                iArr7[i10] = ((Integer) ((Method) objColorUtils2).invoke(null, objArr3)).intValue();
                i10++;
                iArr6 = iArr2;
                i5 = 1;
                i6 = 0;
            }
            i2 = i6;
            iArr6 = iArr7;
        } else {
            i2 = 0;
        }
        System.arraycopy(iArr6, i2, iArr5, i2, length2);
        iCustomTabsCallback.ColorUtilsCompanion = i2;
        int i13 = $11 + 123;
        $10 = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 3 / 3;
        }
        while (iCustomTabsCallback.ColorUtilsCompanion < iArr.length) {
            int i15 = $11 + 53;
            $10 = i15 % 128;
            int i16 = i15 % 2;
            cArr[0] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion] >> 16);
            cArr[1] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion];
            cArr[2] = (char) (iArr[iCustomTabsCallback.ColorUtilsCompanion + 1] >> 16);
            cArr[3] = (char) iArr[iCustomTabsCallback.ColorUtilsCompanion + 1];
            iCustomTabsCallback.FlutterError = (cArr[0] << 16) + cArr[1];
            iCustomTabsCallback.IsEnabledMessageCompanion = (cArr[2] << 16) + cArr[3];
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            for (int i17 = 0; i17 < 16; i17++) {
                iCustomTabsCallback.FlutterError ^= iArr5[i17];
                Object[] objArr4 = {iCustomTabsCallback, Integer.valueOf(ICustomTabsCallback.IsEnabledMessageCompanion(iCustomTabsCallback.FlutterError)), iCustomTabsCallback, iCustomTabsCallback};
                Object objColorUtils3 = ICustomTabsService.ColorUtils(1963206936);
                if (objColorUtils3 == null) {
                    char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 3548;
                    int iMakeMeasureSpec = 21 - View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte b5 = (byte) ($$f - 3);
                    byte b6 = (byte) (b5 + 1);
                    objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, iLastIndexOf, iMakeMeasureSpec, -1900563236, false, $$i(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objColorUtils3).invoke(null, objArr4)).intValue();
                iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
                iCustomTabsCallback.IsEnabledMessageCompanion = iIntValue;
            }
            int i18 = iCustomTabsCallback.FlutterError;
            iCustomTabsCallback.FlutterError = iCustomTabsCallback.IsEnabledMessageCompanion;
            iCustomTabsCallback.IsEnabledMessageCompanion = i18;
            iCustomTabsCallback.IsEnabledMessageCompanion ^= iArr5[16];
            iCustomTabsCallback.FlutterError ^= iArr5[17];
            int i19 = iCustomTabsCallback.FlutterError;
            int i20 = iCustomTabsCallback.IsEnabledMessageCompanion;
            cArr[0] = (char) (iCustomTabsCallback.FlutterError >>> 16);
            cArr[1] = (char) iCustomTabsCallback.FlutterError;
            cArr[2] = (char) (iCustomTabsCallback.IsEnabledMessageCompanion >>> 16);
            cArr[3] = (char) iCustomTabsCallback.IsEnabledMessageCompanion;
            ICustomTabsCallback.IsEnabledMessageCompanion(iArr5);
            cArr2[iCustomTabsCallback.ColorUtilsCompanion * 2] = cArr[0];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 1] = cArr[1];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 2] = cArr[2];
            cArr2[(iCustomTabsCallback.ColorUtilsCompanion * 2) + 3] = cArr[3];
            Object[] objArr5 = {iCustomTabsCallback, iCustomTabsCallback};
            Object objColorUtils4 = ICustomTabsService.ColorUtils(-1478229478);
            if (objColorUtils4 == null) {
                objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 132 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 23, 1549246430, false, "n", new Class[]{Object.class, Object.class});
            }
            ((Method) objColorUtils4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) throws Throwable {
        Object[] objArr;
        int i;
        int i2 = 2 % 2;
        super.attachBaseContext(context);
        Object objColorUtils = ICustomTabsService.ColorUtils(-644598098);
        if (objColorUtils == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1);
            int scrollDefaultDelay = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
            int iAlpha = 35 - Color.alpha(0);
            byte[] bArr = $$a;
            Object[] objArr2 = new Object[1];
            a(bArr[23], bArr[34], bArr[18], objArr2);
            objColorUtils = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf, scrollDefaultDelay, iAlpha, 573025130, false, (String) objArr2[0], null);
        }
        long j = ((Field) objColorUtils).getLong(null);
        Object[] objArr3 = new Object[1];
        b((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 23, new int[]{584712928, -421644284, -1705607817, 707021221, 874214597, -648971219, -1311495246, -565517561, -1529326278, -633137489, 924131053, -58301553}, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.st_desc_quiz_after_sngl_false).substring(0, 11).codePointAt(1) - 34, new int[]{-1559119704, 1442686534, -1023311209, -2064290982, 1725567592, 621866246, -2017594953, -970322383}, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objColorUtils2 = ICustomTabsService.ColorUtils(1647682922);
        if (objColorUtils2 == null) {
            char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
            int iResolveOpacity = 872 - Drawable.resolveOpacity(0, 0);
            int fadingEdgeLength = 35 - (ViewConfiguration.getFadingEdgeLength() >> 16);
            byte b = $$a[15];
            Object[] objArr5 = new Object[1];
            a(b, r18[29], b, objArr5);
            objColorUtils2 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore, iResolveOpacity, fadingEdgeLength, -1719256914, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objColorUtils2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objColorUtils3 = ICustomTabsService.ColorUtils(-1287063192);
            if (objColorUtils3 == null) {
                char cIndexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                int i3 = (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 871;
                int i4 = 35 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                byte[] bArr2 = $$a;
                Object[] objArr6 = new Object[1];
                a(bArr2[18], bArr2[15], bArr2[11], objArr6);
                objColorUtils3 = ICustomTabsService.IsEnabledMessageCompanion(cIndexOf2, i3, i4, 1224434860, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objColorUtils3).get(null);
            objArr = new Object[]{new int[1], strArr, new int[]{i}, new int[]{i}};
            int i5 = ((int[]) objArr7[2])[0];
            int i6 = ((int[]) objArr7[3])[0];
            String[] strArr = (String[]) objArr7[1];
            int iIdentityHashCode = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode;
            int i8 = (((~((-9848921) | i7)) | (~(1019209983 | iIdentityHashCode))) * 988) + 371912856 + (((~(iIdentityHashCode | (-146229470))) | 136380549 | (~(i7 | 1019209983))) * 988) + 161765862;
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr[0])[0] = i10 ^ (i10 << 5);
            i = 2;
        } else {
            Object[] objArr8 = new Object[1];
            b((ViewConfiguration.getLongPressTimeout() >> 16) + 16, new int[]{-78471609, 693955445, 1442622018, -1156024514, -575293474, -1218923188, 1499486187, -1714809570}, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            b(16 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), new int[]{-1174437640, 2043397882, -171567574, -1429912619, 1489207983, -1558707477, -887887897, 1931051472}, objArr9);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr10 = {-1772515024};
                Object objColorUtils4 = ICustomTabsService.ColorUtils(-1245265303);
                if (objColorUtils4 == null) {
                    objColorUtils4 = ICustomTabsService.IsEnabledMessageCompanion((char) TextUtils.indexOf("", ""), 1188 - View.MeasureSpec.makeMeasureSpec(0, 0), 32 - TextUtils.lastIndexOf("", '0', 0, 0), 1316315053, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArr11 = {Integer.valueOf(iIntValue), 0, 161765862, ((Constructor) objColorUtils4).newInstance(objArr10), false};
                Object objColorUtils5 = ICustomTabsService.ColorUtils(834403453);
                if (objColorUtils5 == null) {
                    char offsetBefore2 = (char) TextUtils.getOffsetBefore("", 0);
                    int i11 = (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 872;
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0) + 36;
                    byte[] bArr3 = $$a;
                    Object[] objArr12 = new Object[1];
                    a(bArr3[18], bArr3[15], bArr3[11], objArr12);
                    objColorUtils5 = ICustomTabsService.IsEnabledMessageCompanion(offsetBefore2, i11, iLastIndexOf, -905420359, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, (Class) ICustomTabsService.ColorUtilsCompanion((char) (ViewConfiguration.getEdgeSlop() >> 16), 1090 - View.resolveSizeAndState(0, 0, 0), TextUtils.getOffsetAfter("", 0) + 52), Boolean.TYPE});
                }
                objArr = (Object[]) ((Method) objColorUtils5).invoke(null, objArr11);
                Object objColorUtils6 = ICustomTabsService.ColorUtils(-1287063192);
                if (objColorUtils6 == null) {
                    char cMyPid = (char) (Process.myPid() >> 22);
                    int keyRepeatDelay = (ViewConfiguration.getKeyRepeatDelay() >> 16) + 872;
                    int i12 = 36 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1));
                    byte[] bArr4 = $$a;
                    Object[] objArr13 = new Object[1];
                    a(bArr4[18], bArr4[15], bArr4[11], objArr13);
                    objColorUtils6 = ICustomTabsService.IsEnabledMessageCompanion(cMyPid, keyRepeatDelay, i12, 1224434860, false, (String) objArr13[0], null);
                }
                ((Field) objColorUtils6).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    b(View.combineMeasuredStates(0, 0) + 22, new int[]{584712928, -421644284, -1705607817, 707021221, 874214597, -648971219, -1311495246, -565517561, -1529326278, -633137489, 924131053, -58301553}, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    b(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.m3c_date_range_input_title).substring(1, 2).length() + 14, new int[]{-1559119704, 1442686534, -1023311209, -2064290982, 1725567592, 621866246, -2017594953, -970322383}, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Long lValueOf = Long.valueOf(jLongValue2);
                    Object objColorUtils7 = ICustomTabsService.ColorUtils(1647682922);
                    if (objColorUtils7 == null) {
                        char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                        int scrollDefaultDelay2 = (ViewConfiguration.getScrollDefaultDelay() >> 16) + 872;
                        int offsetAfter = 35 - TextUtils.getOffsetAfter("", 0);
                        byte b2 = $$a[15];
                        Object[] objArr16 = new Object[1];
                        a(b2, r5[29], b2, objArr16);
                        objColorUtils7 = ICustomTabsService.IsEnabledMessageCompanion(jumpTapTimeout, scrollDefaultDelay2, offsetAfter, -1719256914, false, (String) objArr16[0], null);
                    }
                    ((Field) objColorUtils7).set(null, lValueOf);
                    Long lValueOf2 = Long.valueOf(jLongValue2 >> 11);
                    Object objColorUtils8 = ICustomTabsService.ColorUtils(-644598098);
                    if (objColorUtils8 == null) {
                        char minimumFlingVelocity = (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16);
                        int longPressTimeout = (ViewConfiguration.getLongPressTimeout() >> 16) + 872;
                        int size = View.MeasureSpec.getSize(0) + 35;
                        byte[] bArr5 = $$a;
                        Object[] objArr17 = new Object[1];
                        a(bArr5[23], bArr5[34], bArr5[18], objArr17);
                        objColorUtils8 = ICustomTabsService.IsEnabledMessageCompanion(minimumFlingVelocity, longPressTimeout, size, 573025130, false, (String) objArr17[0], null);
                    }
                    ((Field) objColorUtils8).set(null, lValueOf2);
                    int i13 = ColorUtils + 29;
                    ToggleMessageCompanion = i13 % 128;
                    i = 2;
                    int i14 = i13 % 2;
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
        int i15 = ((int[]) objArr[3])[0];
        int i16 = ((int[]) objArr[i])[0];
        if (i16 != i15) {
            ArrayList arrayList = new ArrayList();
            String[] strArr2 = (String[]) objArr[1];
            if (strArr2 != null) {
                int i17 = ColorUtils + 47;
                ToggleMessageCompanion = i17 % 128;
                for (int i18 = i17 % 2 == 0 ? 1 : 0; i18 < strArr2.length; i18++) {
                    arrayList.add(strArr2[i18]);
                }
            }
            Toast.makeText((Context) null, i16 / (((i16 - 1) * i16) % 2), 0).show();
            Object[] objArr18 = {new int[1], strArr, new int[]{i}, new int[]{i}};
            int i19 = ((int[]) objArr[0])[0];
            int i20 = ((int[]) objArr[2])[0];
            int i21 = ((int[]) objArr[3])[0];
            String[] strArr3 = (String[]) objArr[1];
            int iCodePointAt = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getPackageName().codePointAt(11) + 1231883083;
            int i22 = ~iCodePointAt;
            int i23 = i19 + (-378746036) + ((iCodePointAt | 920607882) * 140) + (((~(920607882 | i22)) | 134250608) * (-280)) + (((~(iCodePointAt | (-134250609))) | (~(234982650 | i22)) | 819875840) * 140);
            int i24 = (i23 << 13) ^ i23;
            int i25 = i24 ^ (i24 >>> 17);
            ((int[]) objArr18[0])[0] = i25 ^ (i25 << 5);
            return;
        }
        int i26 = ToggleMessageCompanion + 117;
        ColorUtils = i26 % 128;
        int i27 = i26 % i;
        Object[] objArr19 = new Object[4];
        objArr19[0] = new int[1];
        objArr19[i] = new int[]{i};
        objArr19[3] = new int[]{i};
        int i28 = ((int[]) objArr[0])[0];
        int i29 = ((int[]) objArr[i])[0];
        int i30 = ((int[]) objArr[3])[0];
        objArr19[1] = (String[]) objArr[1];
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i31 = ~iIdentityHashCode2;
        int i32 = i28 + (-1438754388) + (((~((-463331284) | i31)) | (~((-692259250) | iIdentityHashCode2))) * 1900) + (((~(i31 | 692259249)) | (~(iIdentityHashCode2 | 463331283))) * (-950)) + (((~(iIdentityHashCode2 | 692259249)) | (~(i31 | 463331283))) * 950);
        int i33 = (i32 << 13) ^ i32;
        int i34 = i33 ^ (i33 >>> 17);
        ((int[]) objArr19[0])[0] = i34 ^ (i34 << 5);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ApprovalsActivity approvalsActivity = (ApprovalsActivity) objArr[0];
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onStart();
        int i4 = ColorUtils + 73;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    static void ColorUtilsCompanion() {
        ColorUtilsCompanion = new int[]{-965469499, -513141067, 1265225405, 522311042, -386070657, -1034432384, -23041687, 1654488464, -1778220232, 1961737329, -1458866543, 51161743, -195548515, -545800298, 182134099, 1992194927, -1823580455, -1849229317};
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onPause() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onPause();
        if (i3 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.mobile.commons.linkhandler.base.BaseMvvmActivityWithLinkHandler, br.com.xpinc.mobile.commons.base.BaseMvvmActivity, dagger.android.support.DaggerAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStart() {
        IsEnabledMessageCompanion(818781905 + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.abc_menu_delete_shortcut_label).substring(0, 6).codePointAt(3), R.dimen.ColorUtilsCompanion(), -1647234488, R.dimen.ColorUtilsCompanion(), 1647234488, R.dimen.ColorUtilsCompanion(), new Object[]{this});
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(remoteConfig, "");
        this.remoteConfig = remoteConfig;
        int i4 = ToggleMessageCompanion + 93;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 72 / 0;
        }
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = ToggleMessageCompanion + 77;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 15 / 0;
        }
    }

    public final void setAnalytics(ApprovalsAnalytics approvalsAnalytics) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(approvalsAnalytics, "");
        this.analytics = approvalsAnalytics;
        if (i3 == 0) {
            throw null;
        }
    }

    @Override // br.com.xp.push.approvals.domain.ApprovalsContract.OnTrackingListener
    public final void FlutterError(PendingItem p0) {
        IsEnabledMessageCompanion(((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.reminder_off_text).substring(1, 3).length() + 1270829776, ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getApplicationInfo().targetSdkVersion + 389965085, 370108453, (-888899653) + ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getApplicationContext().getResources().getString(br.com.rico.mobile.R.string.fingerprint_error_user_canceled).substring(11, 12).codePointAt(0), -370108452, R.dimen.ColorUtilsCompanion(), new Object[]{this, p0});
    }

    private final ApprovalsViewModel ColorUtils() {
        return (ApprovalsViewModel) IsEnabledMessageCompanion(DecodedChar.FlutterError(), DecodedChar.FlutterError(), 2009483522, DecodedChar.FlutterError(), -2009483520, DecodedChar.FlutterError(), new Object[]{this});
    }

    public static /* synthetic */ Unit $r8$lambda$t2A7SgKSW7_LZBlykWPc_YxguGs(ApprovalsActivity approvalsActivity, Boolean bool) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(approvalsActivity, bool);
        }
        FlutterError(approvalsActivity, bool);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$S0Y4sK6pGCPOLuHxCR1pIVs_6og(ApprovalsActivity approvalsActivity, List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(approvalsActivity, list);
        int i4 = ColorUtils + 51;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void $r8$lambda$4oSaG7VwTalynCdzRuI5LixHEYo(ApprovalsActivity approvalsActivity, TabLayout.Tab tab, int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ColorUtils(approvalsActivity, tab, i);
        int i5 = ToggleMessageCompanion + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 89 / 0;
        }
    }
}
