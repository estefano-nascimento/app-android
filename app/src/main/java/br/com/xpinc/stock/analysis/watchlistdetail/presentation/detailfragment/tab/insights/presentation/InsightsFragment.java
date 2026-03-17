package br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.commons.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import br.com.xpinc.stock.analysis.watchlistdetail.R;
import br.com.xpinc.stock.analysis.watchlistdetail.databinding.InsightsFragmentBinding;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0011\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\bJ\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010!\u001a\u00020\u001d8GX\u0087\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0014\u0010 R\u0016\u0010\u0014\u001a\u00020\"8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0012\u0010#"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onActivityCreated", "ColorUtilsCompanion", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;)V", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "reporter", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "getReporter", "()Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "setReporter", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;", "FlutterError", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/InsightsFragmentBinding;", "Lbr/com/xpinc/stock/analysis/watchlistdetail/databinding/InsightsFragmentBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InsightsFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(InsightsFragment.class, "vm", "getVm()Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private InsightsFragmentBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    @Inject
    public IReporter reporter;

    public InsightsFragment() {
        final InsightsFragment insightsFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(InsightsViewModel.class), insightsFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 105;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    return insightsFragment.getFactory();
                }
                int i3 = 60 / 0;
                return insightsFragment.getFactory();
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 59;
                ColorUtilsCompanion = i2 % 128;
                Object obj = null;
                if (i2 % 2 != 0) {
                    FlutterError();
                    throw null;
                }
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i3 = ColorUtils + 3;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return daggerViewModelFactoryFlutterError;
                }
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment$Companion;", "", "<init>", "()V", "", "p0", "Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment;", "IsEnabledMessageCompanion", "(Z)Lbr/com/xpinc/stock/analysis/watchlistdetail/presentation/detailfragment/tab/insights/presentation/InsightsFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static InsightsFragment IsEnabledMessageCompanion(boolean p0) {
            int i = 2 % 2;
            InsightsFragment insightsFragment = new InsightsFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean("EXTRA_IS_NEWS", p0);
            insightsFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 23;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return insightsFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("");
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r2 != null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        r1 = r1 + 119;
        br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.FlutterError = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final br.com.xpinc.mobile.commons.reporter.IReporter getReporter() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.IsEnabledMessageCompanion
            int r2 = r1 + 59
            int r3 = r2 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.FlutterError = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            br.com.xpinc.mobile.commons.reporter.IReporter r2 = r4.reporter
            r3 = 8
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            br.com.xpinc.mobile.commons.reporter.IReporter r2 = r4.reporter
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.FlutterError = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.getReporter():br.com.xpinc.mobile.commons.reporter.IReporter");
    }

    static {
        int i = Messages_gKt + 37;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private InsightsViewModel IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InsightsViewModel insightsViewModel = (InsightsViewModel) this.FlutterError.FlutterError(this, ColorUtils[0]);
        int i4 = IsEnabledMessageCompanion + 49;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return insightsViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
            int i3 = 60 / 0;
        } else {
            super.onCreate(p0);
            getLifecycle().addObserver(IsEnabledMessageCompanion());
        }
        int i4 = IsEnabledMessageCompanion + 7;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InsightsFragmentBinding insightsFragmentBinding = (InsightsFragmentBinding) DataBindingUtil.inflate(p0, R.layout.ColorUtilsCompanion, p1, false);
        this.IsEnabledMessageCompanion = insightsFragmentBinding;
        InsightsFragmentBinding insightsFragmentBinding2 = null;
        if (insightsFragmentBinding == null) {
            int i4 = IsEnabledMessageCompanion + 65;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                insightsFragmentBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            insightsFragmentBinding = null;
        }
        insightsFragmentBinding.setLifecycleOwner(this);
        InsightsFragmentBinding insightsFragmentBinding3 = this.IsEnabledMessageCompanion;
        if (insightsFragmentBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            insightsFragmentBinding3 = null;
        }
        insightsFragmentBinding3.FlutterError(IsEnabledMessageCompanion());
        InsightsFragmentBinding insightsFragmentBinding4 = this.IsEnabledMessageCompanion;
        if (insightsFragmentBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            insightsFragmentBinding2 = insightsFragmentBinding4;
        }
        return insightsFragmentBinding2.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        IsEnabledMessageCompanion().onDestroy();
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onActivityCreated(p0);
        ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 23;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 85 / 0;
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        IsEnabledMessageCompanion().ColorUtilsCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment$$ExternalSyntheticLambda0
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = InsightsFragment.ColorUtils(this.ColorUtilsCompanion, (String) obj);
                int i5 = FlutterError + 79;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 62 / 0;
                }
                return unitColorUtils;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit FlutterError(InsightsFragment insightsFragment, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(insightsFragment, "");
        Intrinsics.checkNotNull(str);
        insightsFragment.IsEnabledMessageCompanion(str);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 87;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f A[PHI: r1
      0x001f: PHI (r1v5 android.content.Context) = (r1v4 android.content.Context), (r1v8 android.content.Context) binds: [B:8:0x001d, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.IsEnabledMessageCompanion
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L19
            android.content.Context r1 = r6.getContext()
            r2 = 95
            int r2 = r2 / 0
            if (r1 == 0) goto L88
            goto L1f
        L19:
            android.content.Context r1 = r6.getContext()
            if (r1 == 0) goto L88
        L1f:
            androidx.browser.customtabs.CustomTabsIntent$Builder r2 = new androidx.browser.customtabs.CustomTabsIntent$Builder
            r3 = 0
            r2.<init>(r3)
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.R.color.FlutterError
            int r3 = br.com.xpinc.stock.commons.extensions.ContextExtensionKt.ColorUtils(r1, r3)
            androidx.browser.customtabs.CustomTabColorSchemeParams$Builder r4 = r2.IsEnabledMessage
            r5 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r3 = r3 | r5
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r4.IsEnabledMessage = r3
            android.content.res.Resources r3 = r6.getResources()
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.R.drawable.IsEnabledMessageCompanion
            android.graphics.Bitmap r3 = android.graphics.BitmapFactory.decodeResource(r3, r4)
            android.content.Intent r4 = r2.FlutterError
            java.lang.String r5 = "android.support.customtabs.extra.CLOSE_BUTTON_ICON"
            r4.putExtra(r5, r3)
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.R.anim.ColorUtilsCompanion
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.R.anim.FlutterError
            android.app.ActivityOptions r3 = android.app.ActivityOptions.makeCustomAnimation(r1, r3, r4)
            r2.ColorUtilsCompanion = r3
            int r3 = br.com.xpinc.stock.analysis.watchlistdetail.R.anim.ToggleMessage
            int r4 = br.com.xpinc.stock.analysis.watchlistdetail.R.anim.WakelockPlusApiCompanion
            androidx.core.app.ActivityOptionsCompat r3 = androidx.core.app.ActivityOptionsCompat.IsEnabledMessage(r1, r3, r4)
            android.os.Bundle r3 = r3.IsEnabledMessageCompanion()
            android.content.Intent r4 = r2.FlutterError
            java.lang.String r5 = "android.support.customtabs.extra.EXIT_ANIMATION_BUNDLE"
            r4.putExtra(r5, r3)
            androidx.browser.customtabs.CustomTabsIntent r2 = r2.ColorUtilsCompanion()
            java.lang.String r3 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L7e
            android.content.Intent r3 = r2.IsEnabledMessage     // Catch: java.lang.Exception -> L7e
            r3.setData(r7)     // Catch: java.lang.Exception -> L7e
            android.content.Intent r7 = r2.IsEnabledMessage     // Catch: java.lang.Exception -> L7e
            android.os.Bundle r2 = r2.ColorUtilsCompanion     // Catch: java.lang.Exception -> L7e
            androidx.core.content.ContextCompat.startActivity(r1, r7, r2)     // Catch: java.lang.Exception -> L7e
            return
        L7e:
            r7 = move-exception
            br.com.xpinc.mobile.commons.reporter.IReporter r1 = r6.getReporter()
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            r1.FlutterError(r7)
        L88:
            int r7 = br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.FlutterError
            int r7 = r7 + 89
            int r1 = r7 % 128
            br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.IsEnabledMessageCompanion = r1
            int r7 = r7 % r0
            if (r7 == 0) goto L97
            r7 = 20
            int r7 = r7 / 0
        L97:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlistdetail.presentation.detailfragment.tab.insights.presentation.InsightsFragment.IsEnabledMessageCompanion(java.lang.String):void");
    }

    public final void setReporter(IReporter iReporter) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.reporter = iReporter;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 93;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(InsightsFragment insightsFragment, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(insightsFragment, str);
        int i4 = FlutterError + 37;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }
}
