package br.com.xp.push.shoppingCart.presentation.fragment.html.presentation;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xp.base.BaseMvvmFragmentDeprecated;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentPushHtmlBinding;
import br.com.xp.push.shoppingCart.data.model.XPDynamicPushPdf;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModelState;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import com.google.android.material.snackbar.Snackbar;
import java.util.HashMap;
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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J;\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00112\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0012j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001a\u001a\u00020\u00168CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment;", "Lbr/com/xp/base/BaseMvvmFragmentDeprecated;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "ColorUtils", "", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;", "FlutterError", "Lbr/com/xp/push/databinding/FragmentPushHtmlBinding;", "ColorUtilsCompanion", "Lbr/com/xp/push/databinding/FragmentPushHtmlBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushHtmlFragment extends BaseMvvmFragmentDeprecated {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int FlutterError = 0;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(PushHtmlFragment.class, "vm", "getVm()Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlViewModel;", 0))};
    private static int IsEnabledMessageCompanion = 1;
    private static int Messages_gKt = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;
    private FragmentPushHtmlBinding ColorUtilsCompanion;

    public PushHtmlFragment() {
        final PushHtmlFragment pushHtmlFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(PushHtmlViewModel.class), pushHtmlFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessage() {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 65;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = pushHtmlFragment.getFactory();
                int i4 = FlutterError + 95;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 11 / 0;
                }
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = FlutterError + 113;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage();
                }
                IsEnabledMessage();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;", "p0", "Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment;", "ColorUtils", "(Lbr/com/xp/push/shoppingCart/data/model/XPDynamicPushPdf;)Lbr/com/xp/push/shoppingCart/presentation/fragment/html/presentation/PushHtmlFragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        public static PushHtmlFragment ColorUtils(XPDynamicPushPdf p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PushHtmlFragment pushHtmlFragment = new PushHtmlFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("BUNDLE_HTML_URL", p0);
            pushHtmlFragment.setArguments(bundle);
            int i2 = ColorUtilsCompanion + 103;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return pushHtmlFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = Messages_gKt + 71;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    private final PushHtmlViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PushHtmlViewModel pushHtmlViewModel = (PushHtmlViewModel) this.FlutterError.FlutterError(this, IsEnabledMessage[0]);
        int i4 = FlutterError + 39;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return pushHtmlViewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onCreate(p0);
        getLifecycle().addObserver(IsEnabledMessage());
        ColorUtils();
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 82 / 0;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentPushHtmlBinding fragmentPushHtmlBinding = (FragmentPushHtmlBinding) DataBindingUtil.inflate(p0, R.layout.WakelockPlusApiCompanionExternalSyntheticLambda1, p1, false);
        this.ColorUtilsCompanion = fragmentPushHtmlBinding;
        FragmentPushHtmlBinding fragmentPushHtmlBinding2 = null;
        if (fragmentPushHtmlBinding == null) {
            int i2 = FlutterError + 109;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 46 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = FlutterError + 43;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentPushHtmlBinding = null;
        }
        fragmentPushHtmlBinding.setLifecycleOwner(this);
        FragmentPushHtmlBinding fragmentPushHtmlBinding3 = this.ColorUtilsCompanion;
        if (fragmentPushHtmlBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentPushHtmlBinding3 = null;
        }
        fragmentPushHtmlBinding3.FlutterError(IsEnabledMessage());
        FragmentPushHtmlBinding fragmentPushHtmlBinding4 = this.ColorUtilsCompanion;
        if (fragmentPushHtmlBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = IsEnabledMessageCompanion + 37;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
        } else {
            fragmentPushHtmlBinding2 = fragmentPushHtmlBinding4;
        }
        return fragmentPushHtmlBinding2.getRoot();
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtilsCompanion().observe(this, new SafeObserver(new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                PushHtmlFragment pushHtmlFragment = this.IsEnabledMessage;
                PushHtmlViewModelState pushHtmlViewModelState = (PushHtmlViewModelState) obj;
                if (i4 != 0) {
                    return PushHtmlFragment.$r8$lambda$CuV4x0Ji5ex9xyR_9bckGIMOBsk(pushHtmlFragment, pushHtmlViewModelState);
                }
                PushHtmlFragment.$r8$lambda$CuV4x0Ji5ex9xyR_9bckGIMOBsk(pushHtmlFragment, pushHtmlViewModelState);
                throw null;
            }
        }));
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static final Unit IsEnabledMessage(PushHtmlFragment pushHtmlFragment, PushHtmlViewModelState pushHtmlViewModelState) {
        int i;
        int i2 = 2 % 2;
        int i3 = FlutterError + 65;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(pushHtmlFragment, "");
        if (pushHtmlViewModelState instanceof PushHtmlViewModelState.LoadWebView) {
            PushHtmlViewModelState.LoadWebView loadWebView = (PushHtmlViewModelState.LoadWebView) pushHtmlViewModelState;
            pushHtmlFragment.IsEnabledMessageCompanion(loadWebView.IsEnabledMessage(), loadWebView.ColorUtilsCompanion());
            i = IsEnabledMessageCompanion + 65;
        } else {
            if (!(pushHtmlViewModelState instanceof PushHtmlViewModelState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            int i5 = IsEnabledMessageCompanion + 53;
            FlutterError = i5 % 128;
            FragmentPushHtmlBinding fragmentPushHtmlBinding = null;
            if (i5 % 2 != 0) {
                FragmentPushHtmlBinding fragmentPushHtmlBinding2 = pushHtmlFragment.ColorUtilsCompanion;
                fragmentPushHtmlBinding.hashCode();
                throw null;
            }
            FragmentPushHtmlBinding fragmentPushHtmlBinding3 = pushHtmlFragment.ColorUtilsCompanion;
            if (fragmentPushHtmlBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = IsEnabledMessageCompanion + 111;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 4 / 4;
                }
            } else {
                fragmentPushHtmlBinding = fragmentPushHtmlBinding3;
            }
            Snackbar.make(fragmentPushHtmlBinding.IsEnabledMessageCompanion, pushHtmlFragment.getString(R.string.ColorUtilsCompanion), -1).show();
            i = IsEnabledMessageCompanion + 113;
        }
        FlutterError = i % 128;
        int i8 = i % 2;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(String p0, HashMap<String, String> p1) {
        FragmentManager supportFragmentManager;
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentPushHtmlBinding fragmentPushHtmlBinding = null;
        if (getContext() != null) {
            XPProgressDialog xpProgressDialog = getXpProgressDialog();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                int i4 = FlutterError + 49;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    activity.getSupportFragmentManager();
                    fragmentPushHtmlBinding.hashCode();
                    throw null;
                }
                supportFragmentManager = activity.getSupportFragmentManager();
            } else {
                supportFragmentManager = null;
            }
            XPProgressDialog.show$default(xpProgressDialog, supportFragmentManager, false, 0L, R.color.IsEnabledMessageCompanion, 4, null);
        }
        FragmentPushHtmlBinding fragmentPushHtmlBinding2 = this.ColorUtilsCompanion;
        if (fragmentPushHtmlBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentPushHtmlBinding2 = null;
        }
        fragmentPushHtmlBinding2.IsEnabledMessageCompanion.loadUrl(p0, p1);
        FragmentPushHtmlBinding fragmentPushHtmlBinding3 = this.ColorUtilsCompanion;
        if (fragmentPushHtmlBinding3 == null) {
            int i5 = FlutterError + 121;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i7 = FlutterError + 61;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else {
            fragmentPushHtmlBinding = fragmentPushHtmlBinding3;
        }
        fragmentPushHtmlBinding.IsEnabledMessageCompanion.setWebViewClient(new WebViewClient() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlFragment$loadHtml$2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                int i9 = 2 % 2;
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(url, "");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(Uri.parse(url), "text/html");
                try {
                    this.ColorUtils.startActivity(intent);
                } catch (Exception unused) {
                }
                int i10 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    return false;
                }
                throw null;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 71;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(url, "");
                super.onPageStarted(view, url, favicon);
                int i12 = IsEnabledMessage + 85;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView p02, String p12) {
                int i9 = 2 % 2;
                super.onPageCommitVisible(p02, p12);
                if (p02 != null) {
                    int i10 = IsEnabledMessageCompanion + 17;
                    IsEnabledMessage = i10 % 128;
                    int i11 = i10 % 2;
                    p02.loadUrl("javascript:(function() { var style = document.createElement('style'); style.innerHTML = 'body { line-height: 1.5; margin: 24px; font-size: 14px; font-family: Roboto, sans-serif; } p { margin-bottom: 80px; }'; document.head.appendChild(style);})()");
                }
                this.ColorUtils.hideLoadingNow();
                int i12 = IsEnabledMessageCompanion + 63;
                IsEnabledMessage = i12 % 128;
                int i13 = i12 % 2;
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView p02, WebResourceRequest p12, WebResourceError p2) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                Intrinsics.checkNotNullParameter(p12, "");
                Intrinsics.checkNotNullParameter(p2, "");
                super.onReceivedError(p02, p12, p2);
                this.ColorUtils.hideLoadingNow();
                int i12 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 11 / 0;
                }
            }
        });
    }

    public static /* synthetic */ Unit $r8$lambda$CuV4x0Ji5ex9xyR_9bckGIMOBsk(PushHtmlFragment pushHtmlFragment, PushHtmlViewModelState pushHtmlViewModelState) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(pushHtmlFragment, pushHtmlViewModelState);
        }
        IsEnabledMessage(pushHtmlFragment, pushHtmlViewModelState);
        throw null;
    }
}
