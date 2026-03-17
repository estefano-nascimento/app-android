package br.com.xp.push.pendingItem.fragments.html.presentation;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import br.com.xp.components.TermWebView;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.push.R;
import br.com.xp.push.databinding.FragmentHtmlViewBinding;
import br.com.xp.push.pendingItem.fragments.base.BasePendingItemFragment;
import br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract;
import br.com.xp.push.summary.domain.model.PendingItem;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.StringExtensionsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import java.util.HashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J;\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00132\"\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017j\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013`\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u001c\u001a\u00020\u001b8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001b\u0010\u0014\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment;", "Lbr/com/xp/push/pendingItem/fragments/base/BasePendingItemFragment;", "Lbr/com/xp/push/pendingItem/fragments/html/domain/HtmlViewContract$IView;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "showLoading", "hideLoadingNow", "", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;)V", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "ColorUtils", "(Ljava/lang/String;Ljava/util/HashMap;)V", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;", "presenter", "Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;", "getPresenter", "()Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;", "setPresenter", "(Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewPresenter;)V", "Lbr/com/xp/push/databinding/FragmentHtmlViewBinding;", "IsEnabledMessage", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "ColorUtilsCompanion", "()Lbr/com/xp/push/databinding/FragmentHtmlViewBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HtmlViewFragment extends BasePendingItemFragment implements HtmlViewContract.IView {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate IsEnabledMessageCompanion = FragmentViewBindingDelegateKt.ColorUtilsCompanion(HtmlViewFragment$binding$2.FlutterError);

    @Inject
    public HtmlViewPresenter presenter;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(HtmlViewFragment.class, "binding", "getBinding()Lbr/com/xp/push/databinding/FragmentHtmlViewBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    public static /* synthetic */ Object IsEnabledMessage(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i6;
        int i9 = ~i3;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = ~(i8 | i4 | i3);
        int i12 = (~(i3 | i4)) | (~(i7 | i9)) | i8;
        int i13 = i4 + i6 + i5 + ((-1422066268) * i) + ((-2108786386) * i2);
        int i14 = i13 * i13;
        int i15 = ((-1583913924) * i4) + 967573504 + (322476998 * i6) + (i10 * 1194288187) + (1194288187 * i11) + ((-1194288187) * i12) + (1516765184 * i5) + ((-1298137088) * i) + (1722810368 * i2) + (518782976 * i14);
        int i16 = (i4 * 793895740) + 1353643607 + (i6 * 793896262) + (i10 * (-261)) + (i11 * (-261)) + (i12 * 261) + (i5 * 793896001) + (i * 692483748) + (i2 * (-1016611666)) + (i14 * 166461440);
        if (i15 + (i16 * i16 * 1997799424) != 1) {
            return ColorUtils(objArr);
        }
        String str = (String) objArr[0];
        Intent intent = (Intent) objArr[1];
        int i17 = 2 % 2;
        int i18 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i18 % 128;
        int i19 = i18 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(intent, "");
        intent.setAction("android.intent.action.VIEW");
        intent.setDataAndType(StringExtensionsKt.IsEnabledMessage(str), "text/html");
        Unit unit = Unit.INSTANCE;
        int i20 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i20 % 128;
        int i21 = i20 % 2;
        return unit;
    }

    public final HtmlViewPresenter getPresenter() {
        int i = 2 % 2;
        HtmlViewPresenter htmlViewPresenter = this.presenter;
        if (htmlViewPresenter != null) {
            int i2 = IsEnabledMessageCompanion + 3;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 57 / 0;
            }
            return htmlViewPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/html/presentation/HtmlViewFragment$Companion;", "", "<init>", "()V", "Lbr/com/xp/push/summary/domain/model/PendingItem;", "p0", "Landroidx/fragment/app/Fragment;", "ColorUtilsCompanion", "(Lbr/com/xp/push/summary/domain/model/PendingItem;)Landroidx/fragment/app/Fragment;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static Fragment ColorUtilsCompanion(PendingItem p0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            HtmlViewFragment htmlViewFragment = new HtmlViewFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("pendingItem", p0);
            htmlViewFragment.setArguments(bundle);
            HtmlViewFragment htmlViewFragment2 = htmlViewFragment;
            int i2 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 65 / 0;
            }
            return htmlViewFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 71;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 19 / 0;
        }
    }

    private final FragmentHtmlViewBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentHtmlViewBinding fragmentHtmlViewBinding = (FragmentHtmlViewBinding) this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this, FlutterError[0]);
        int i4 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentHtmlViewBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 3;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            constraintLayoutColorUtils = ColorUtilsCompanion().ColorUtils();
            int i3 = 38 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            constraintLayoutColorUtils = ColorUtilsCompanion().ColorUtils();
        }
        int i4 = ColorUtilsCompanion + 75;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private static final void ColorUtilsCompanion(HtmlViewFragment htmlViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(htmlViewFragment, "");
        } else {
            Intrinsics.checkNotNullParameter(htmlViewFragment, "");
        }
        BasePendingItemFragment.ColorUtilsCompanion$default(htmlViewFragment, pendingItem, null, 2, null);
    }

    private static final void ColorUtils(HtmlViewFragment htmlViewFragment, PendingItem pendingItem) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(htmlViewFragment, "");
        htmlViewFragment.ColorUtilsCompanion(pendingItem);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            getArguments();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        final PendingItem pendingItem = arguments != null ? (PendingItem) arguments.getParcelable("pendingItem") : null;
        final FragmentHtmlViewBinding fragmentHtmlViewBindingColorUtilsCompanion = ColorUtilsCompanion();
        if (pendingItem != null) {
            getPresenter().IsEnabledMessageCompanion(pendingItem);
            fragmentHtmlViewBindingColorUtilsCompanion.WakelockPlusApiCompanion.setText(pendingItem.getContent().getHeader());
            fragmentHtmlViewBindingColorUtilsCompanion.ToggleMessageCompanion.setText(pendingItem.getContent().getTitle());
            getPresenter().ColorUtils(pendingItem.getContent().getUrl());
            fragmentHtmlViewBindingColorUtilsCompanion.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment$$ExternalSyntheticLambda1
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 65;
                    IsEnabledMessageCompanion = i4 % 128;
                    Object obj = null;
                    if (i4 % 2 != 0) {
                        HtmlViewFragment.$r8$lambda$1aXzwC4GD1HgiG3p943Rpvf4Y7Q(this.ColorUtilsCompanion, pendingItem, view);
                        throw null;
                    }
                    HtmlViewFragment.$r8$lambda$1aXzwC4GD1HgiG3p943Rpvf4Y7Q(this.ColorUtilsCompanion, pendingItem, view);
                    int i5 = FlutterError + 19;
                    IsEnabledMessageCompanion = i5 % 128;
                    if (i5 % 2 == 0) {
                        return;
                    }
                    obj.hashCode();
                    throw null;
                }
            });
            fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment$$ExternalSyntheticLambda2
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 41;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    HtmlViewFragment htmlViewFragment = this.ColorUtilsCompanion;
                    if (i5 != 0) {
                        HtmlViewFragment.$r8$lambda$FHpNNsOUFYTIM2AxPqP6O7Hrnx8(htmlViewFragment, pendingItem, view);
                        return;
                    }
                    HtmlViewFragment.$r8$lambda$FHpNNsOUFYTIM2AxPqP6O7Hrnx8(htmlViewFragment, pendingItem, view);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
            if (pendingItem.getContent().getValidateScroll()) {
                fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessage.setEnabled(false);
                fragmentHtmlViewBindingColorUtilsCompanion.FlutterError.setEnabled(false);
                TermWebView.setOnBottomReachedListener$default(fragmentHtmlViewBindingColorUtilsCompanion.Messages_gKt, new TermWebView.OnBottomReachedListener() { // from class: br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment$onViewCreated$1$1$3
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // br.com.xp.components.TermWebView.OnBottomReachedListener
                    public final void IsEnabledMessageCompanion(View p02) {
                        FragmentHtmlViewBinding fragmentHtmlViewBinding;
                        int i3 = 2 % 2;
                        int i4 = IsEnabledMessage + 103;
                        IsEnabledMessageCompanion = i4 % 128;
                        if (i4 % 2 == 0) {
                            Intrinsics.checkNotNullParameter(p02, "");
                            fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessage.setEnabled(true);
                            fragmentHtmlViewBindingColorUtilsCompanion.FlutterError.setEnabled(false);
                            fragmentHtmlViewBinding = fragmentHtmlViewBindingColorUtilsCompanion;
                        } else {
                            Intrinsics.checkNotNullParameter(p02, "");
                            fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessage.setEnabled(true);
                            fragmentHtmlViewBindingColorUtilsCompanion.FlutterError.setEnabled(true);
                            fragmentHtmlViewBinding = fragmentHtmlViewBindingColorUtilsCompanion;
                        }
                        TermWebView.setOnBottomReachedListener$default(fragmentHtmlViewBinding.Messages_gKt, null, 0, 2, null);
                        int i5 = IsEnabledMessageCompanion + 113;
                        IsEnabledMessage = i5 % 128;
                        int i6 = i5 % 2;
                    }
                }, 0, 2, null);
                int i3 = ColorUtilsCompanion + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
        }
        fragmentHtmlViewBindingColorUtilsCompanion.Messages_gKt.getSettings().setJavaScriptEnabled(true);
        fragmentHtmlViewBindingColorUtilsCompanion.Messages_gKt.setWebViewClient(new WebViewClient() { // from class: br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment$onViewCreated$1$2
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView view, String url) {
                boolean z;
                int i5 = 2 % 2;
                int i6 = ColorUtils + 81;
                ColorUtilsCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(view, "");
                    Intrinsics.checkNotNullParameter(url, "");
                    this.FlutterError.getPresenter().ColorUtilsCompanion(url);
                    z = true;
                } else {
                    Intrinsics.checkNotNullParameter(view, "");
                    Intrinsics.checkNotNullParameter(url, "");
                    this.FlutterError.getPresenter().ColorUtilsCompanion(url);
                    z = false;
                }
                int i7 = ColorUtils + 103;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    return z;
                }
                throw null;
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView view, String url, Bitmap favicon) {
                int i5 = 2 % 2;
                int i6 = ColorUtils + 105;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                Intrinsics.checkNotNullParameter(view, "");
                Intrinsics.checkNotNullParameter(url, "");
                super.onPageStarted(view, url, favicon);
                this.FlutterError.showLoading();
                int i8 = ColorUtilsCompanion + 105;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView p02, String p12) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 65;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                super.onPageCommitVisible(p02, p12);
                if (p02 != null) {
                    p02.loadUrl("javascript:(function() { var style = document.createElement('style'); style.innerHTML = 'body { line-height: 1.5; margin: 24px; font-size: 14px; font-family: Roboto, sans-serif; } p { margin-bottom: 80px; }'; document.head.appendChild(style);})()");
                }
                this.FlutterError.hideLoadingNow();
                fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessageCompanion.setVisibility(8);
                int i8 = ColorUtilsCompanion + 37;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    throw null;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView p02, WebResourceRequest p12, WebResourceError p2) {
                ConstraintLayout constraintLayout;
                int i5;
                int i6 = 2 % 2;
                int i7 = ColorUtils + 19;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    Intrinsics.checkNotNullParameter(p02, "");
                    Intrinsics.checkNotNullParameter(p12, "");
                    Intrinsics.checkNotNullParameter(p2, "");
                    super.onReceivedError(p02, p12, p2);
                    this.FlutterError.hideLoadingNow();
                    constraintLayout = fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessageCompanion;
                    i5 = 1;
                } else {
                    Intrinsics.checkNotNullParameter(p02, "");
                    Intrinsics.checkNotNullParameter(p12, "");
                    Intrinsics.checkNotNullParameter(p2, "");
                    super.onReceivedError(p02, p12, p2);
                    this.FlutterError.hideLoadingNow();
                    constraintLayout = fragmentHtmlViewBindingColorUtilsCompanion.IsEnabledMessageCompanion;
                    i5 = 0;
                }
                constraintLayout.setVisibility(i5);
                int i8 = ColorUtilsCompanion + 101;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
            }
        });
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void showLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ProgressBar progressBar = ColorUtilsCompanion().ColorUtils;
        if (progressBar != null) {
            int i4 = ColorUtilsCompanion + 73;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                progressBar.setVisibility(1);
            } else {
                progressBar.setVisibility(0);
            }
        }
        int i5 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 4 / 0;
        }
    }

    @Override // br.com.xp.base.BaseFragment, br.com.xp.base.BaseMvpView
    public final void hideLoadingNow() {
        ProgressBar progressBar;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            progressBar = ColorUtilsCompanion().ColorUtils;
            int i3 = 50 / 0;
            if (progressBar == null) {
                return;
            }
        } else {
            progressBar = ColorUtilsCompanion().ColorUtils;
            if (progressBar == null) {
                return;
            }
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        progressBar.setVisibility(8);
    }

    @Override // br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract.IView
    public final void IsEnabledMessageCompanion(String p0, String p1) {
        Drawable drawableIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ColorUtilsCompanion().FlutterError.setText(p1);
        ColorUtilsCompanion().IsEnabledMessage.setText(p0);
        SomaButton somaButton = ColorUtilsCompanion().IsEnabledMessage;
        Context context = getContext();
        if (context != null) {
            drawableIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.drawable.ColorUtils);
            int i4 = ColorUtilsCompanion + 45;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            drawableIsEnabledMessageCompanion = null;
        }
        somaButton.setBackground(drawableIsEnabledMessageCompanion);
        int i6 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract.IView
    public final void IsEnabledMessageCompanion(final String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context context = getContext();
        if (context != null) {
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.FlutterError(StringExtensionsKt.IsEnabledMessage(p0), (Function1<? super Intent, Unit>) new Function1() { // from class: br.com.xp.push.pendingItem.fragments.html.presentation.HtmlViewFragment$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 51;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unit$r8$lambda$fMH8DlS_cc0aojS4AKeQ7fvB7cI = HtmlViewFragment.$r8$lambda$fMH8DlS_cc0aojS4AKeQ7fvB7cI(p0, (Intent) obj);
                    int i7 = IsEnabledMessage + 41;
                    IsEnabledMessageCompanion = i7 % 128;
                    if (i7 % 2 != 0) {
                        return unit$r8$lambda$fMH8DlS_cc0aojS4AKeQ7fvB7cI;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            }), context);
            int i4 = IsEnabledMessageCompanion + 69;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // br.com.xp.push.pendingItem.fragments.html.domain.HtmlViewContract.IView
    public final void ColorUtils(String p0, HashMap<String, String> p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ColorUtilsCompanion().Messages_gKt.loadUrl(p0, p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ColorUtilsCompanion().Messages_gKt.loadUrl(p0, p1);
            int i3 = 59 / 0;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        HtmlViewFragment htmlViewFragment = (HtmlViewFragment) objArr[0];
        PendingItem pendingItem = (PendingItem) objArr[1];
        View view = (View) objArr[2];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(htmlViewFragment, pendingItem);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void setPresenter(HtmlViewPresenter htmlViewPresenter) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 51;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(htmlViewPresenter, "");
        this.presenter = htmlViewPresenter;
        int i4 = IsEnabledMessageCompanion + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(String str, Intent intent) {
        return (Unit) IsEnabledMessage(new Object[]{str, intent}, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1573917380, XPValueSelectorView.FlutterError(), -1573917379);
    }

    private static /* synthetic */ void ColorUtilsCompanion(HtmlViewFragment htmlViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(htmlViewFragment, pendingItem);
                Callback.onClick_exit();
                int i4 = 4 / 0;
            } else {
                ColorUtilsCompanion(htmlViewFragment, pendingItem);
                Callback.onClick_exit();
            }
            int i5 = ColorUtilsCompanion + 77;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$fMH8DlS_cc0aojS4AKeQ7fvB7cI(String str, Intent intent) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = (Unit) IsEnabledMessage(new Object[]{str, intent}, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 1573917380, XPValueSelectorView.FlutterError(), -1573917379);
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$FHpNNsOUFYTIM2AxPqP6O7Hrnx8(HtmlViewFragment htmlViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessageCompanion = i2 % 128;
        Object[] objArr = new Object[3];
        if (i2 % 2 == 0) {
            objArr[0] = htmlViewFragment;
            objArr[1] = pendingItem;
            objArr[2] = view;
            IsEnabledMessage(objArr, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 83326488, XPValueSelectorView.FlutterError(), -83326488);
            int i3 = 56 / 0;
        } else {
            objArr[0] = htmlViewFragment;
            objArr[1] = pendingItem;
            objArr[2] = view;
            IsEnabledMessage(objArr, XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), XPValueSelectorView.FlutterError(), 83326488, XPValueSelectorView.FlutterError(), -83326488);
        }
        int i4 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 3 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$1aXzwC4GD1HgiG3p943Rpvf4Y7Q(HtmlViewFragment htmlViewFragment, PendingItem pendingItem, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(htmlViewFragment, pendingItem, view);
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
    }
}
