package br.com.xpinc.finance.activation.advertisement.presentation.viewpager;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import br.com.xpinc.finance.activation.advertisement.databinding.FragmentStartUsingDigitalAccountRicoBinding;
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
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\"\u0010\u0014\u001a\u00020\u00138\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingRicoDigitalAccountFragment;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingDigitalAccountRicoBinding;", "FlutterError", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "ColorUtils", "()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingDigitalAccountRicoBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "runningAppStrategy", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "getRunningAppStrategy", "()Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "setRunningAppStrategy", "(Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StartUsingRicoDigitalAccountFragment extends DaggerFragment {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate ColorUtilsCompanion = FragmentViewBindingDelegateKt.ColorUtilsCompanion(StartUsingRicoDigitalAccountFragment$binding$2.IsEnabledMessage);

    @Inject
    public IRunningAppStrategy runningAppStrategy;
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessage = {Reflection.property1(new PropertyReference1Impl(StartUsingRicoDigitalAccountFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/activation/advertisement/databinding/FragmentStartUsingDigitalAccountRicoBinding;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    static {
        int i = ColorUtils + 13;
        WakelockPlusApi = i % 128;
        if (i % 2 == 0) {
            int i2 = 40 / 0;
        }
    }

    private final FragmentStartUsingDigitalAccountRicoBinding ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentStartUsingDigitalAccountRicoBinding fragmentStartUsingDigitalAccountRicoBinding = (FragmentStartUsingDigitalAccountRicoBinding) this.ColorUtilsCompanion.IsEnabledMessageCompanion(this, IsEnabledMessage[0]);
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentStartUsingDigitalAccountRicoBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final IRunningAppStrategy getRunningAppStrategy() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        IRunningAppStrategy iRunningAppStrategy = this.runningAppStrategy;
        if (iRunningAppStrategy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i2 + 27;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iRunningAppStrategy;
        }
        throw null;
    }

    private static final void IsEnabledMessage(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(startUsingRicoDigitalAccountFragment, "");
        Context context = startUsingRicoDigitalAccountFragment.getContext();
        if (context != null) {
            String strIsEnabledMessageCompanion = ContextExtKt.IsEnabledMessageCompanion(context, "scheme_app");
            if (strIsEnabledMessageCompanion == null) {
                strIsEnabledMessageCompanion = "appxpinvestimentos";
            }
            Intent intentColorUtils = DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(new FaqDeeplink(strIsEnabledMessageCompanion, startUsingRicoDigitalAccountFragment.getRunningAppStrategy().WakelockPlusApiCompanion()).FlutterError()));
            Context contextRequireContext = startUsingRicoDigitalAccountFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            DeeplinkExtensionsKt.IsEnabledMessage(intentColorUtils, contextRequireContext);
        }
        int i4 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ColorUtils().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.activation.advertisement.presentation.viewpager.StartUsingRicoDigitalAccountFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StartUsingRicoDigitalAccountFragment.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                int i5 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        });
        ScrollView scrollViewColorUtilsCompanion = ColorUtils().ColorUtilsCompanion();
        Intrinsics.checkNotNullExpressionValue(scrollViewColorUtilsCompanion, "");
        ScrollView scrollView = scrollViewColorUtilsCompanion;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return scrollView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/presentation/viewpager/StartUsingRicoDigitalAccountFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setRunningAppStrategy(IRunningAppStrategy iRunningAppStrategy) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iRunningAppStrategy, "");
        this.runningAppStrategy = iRunningAppStrategy;
        int i4 = IsEnabledMessageCompanion + 25;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void ColorUtilsCompanion(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(startUsingRicoDigitalAccountFragment);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(startUsingRicoDigitalAccountFragment);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void IsEnabledMessage(StartUsingRicoDigitalAccountFragment startUsingRicoDigitalAccountFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(startUsingRicoDigitalAccountFragment, view);
        if (i3 == 0) {
            throw null;
        }
    }
}
