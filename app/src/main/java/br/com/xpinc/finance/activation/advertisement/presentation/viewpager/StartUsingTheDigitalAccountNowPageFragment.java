package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingTheDigitalAccountNowHorizontalBinding;
import br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy;
import br.com.xpinc.finance.navigations.deeplinks.faq.FaqDeeplink;
import br.com.xpinc.mobile.commons.extensions.ContextExtKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.dynatrace.android.callback.Callback;
import dagger.android.support.DaggerFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0011\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\"\u0010\u0013\u001a\u00020\u00128\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingTheDigitalAccountNowPageFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingTheDigitalAccountNowHorizontalBinding;", "IsEnabledMessage", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingTheDigitalAccountNowHorizontalBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "runningAppStrategy", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "getRunningAppStrategy", "()Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "setRunningAppStrategy", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StartUsingTheDigitalAccountNowPageFragment extends DaggerFragment {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate ColorUtilsCompanion = FragmentViewBindingDelegateKt.ColorUtilsCompanion(StartUsingTheDigitalAccountNowPageFragment$binding$2.ColorUtilsCompanion);

    @Inject
    public IRunningAppStrategy runningAppStrategy;
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(StartUsingTheDigitalAccountNowPageFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingTheDigitalAccountNowHorizontalBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    static {
        int i = ColorUtils + 81;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final FragmentStartUsingTheDigitalAccountNowHorizontalBinding IsEnabledMessage() {
        FragmentInflaterViewBindingDelegate fragmentInflaterViewBindingDelegate;
        StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            startUsingTheDigitalAccountNowPageFragment = this;
            kProperty = FlutterError[0];
        } else {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            startUsingTheDigitalAccountNowPageFragment = this;
            kProperty = FlutterError[0];
        }
        return (FragmentStartUsingTheDigitalAccountNowHorizontalBinding) fragmentInflaterViewBindingDelegate.IsEnabledMessageCompanion(startUsingTheDigitalAccountNowPageFragment, kProperty);
    }

    public final IRunningAppStrategy getRunningAppStrategy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IRunningAppStrategy iRunningAppStrategy = this.runningAppStrategy;
        if (iRunningAppStrategy != null) {
            return iRunningAppStrategy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void IsEnabledMessage(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(startUsingTheDigitalAccountNowPageFragment, "");
        Context context = startUsingTheDigitalAccountNowPageFragment.getContext();
        Object obj = null;
        if (context != null) {
            String strIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(context, "scheme_app");
            if (strIsEnabledMessageCompanion == null) {
                int i2 = ColorUtilsCompanion + 55;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    throw null;
                }
                strIsEnabledMessageCompanion = "appxpinvestimentos";
            }
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(new FaqDeeplink(strIsEnabledMessageCompanion, startUsingTheDigitalAccountNowPageFragment.getRunningAppStrategy().WakelockPlusApiCompanion()).FlutterError()));
            Context contextRequireContext = startUsingTheDigitalAccountNowPageFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        }
        int i3 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IsEnabledMessage().ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingTheDigitalAccountNowPageFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StartUsingTheDigitalAccountNowPageFragment.IsEnabledMessage(this.FlutterError, view);
                if (i4 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        ScrollView scrollViewIsEnabledMessageCompanion = IsEnabledMessage().IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(scrollViewIsEnabledMessageCompanion, "");
        ScrollView scrollView = scrollViewIsEnabledMessageCompanion;
        int i2 = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return scrollView;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingTheDigitalAccountNowPageFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setRunningAppStrategy(IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.runningAppStrategy = iRunningAppStrategy;
        int i4 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void ColorUtilsCompanion(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(startUsingTheDigitalAccountNowPageFragment);
                throw null;
            }
            IsEnabledMessage(startUsingTheDigitalAccountNowPageFragment);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 65;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } finally {
            Callback.onClick_exit();
        }
    }

    public static /* synthetic */ void IsEnabledMessage(StartUsingTheDigitalAccountNowPageFragment startUsingTheDigitalAccountNowPageFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(startUsingTheDigitalAccountNowPageFragment, view);
        int i4 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
