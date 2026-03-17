package br.com.xp.base;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xp.components.XPProgressDialog;
import br.com.xp.shared.extensions.ContextExtensionKt;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import dagger.android.support.DaggerFragment;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use MVVM architecture")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u0005J\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u000f\u0010\u0018\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0005J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010\u0005R\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010(\u001a\u00020'8\u0005X\u0085\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+"}, d2 = {"Lbr/com/xp/base/BaseFragment;", "Lbr/com/xp/base/BaseMvpFragment;", "Lbr/com/xp/base/BaseMvpView;", "Ldagger/android/support/DaggerFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "onAttachView", "showLoading", "hideLoadingNow", "hideLoading", "onDetach", "onDetachView", "showDefaultErrorView", "hideDefaultErrorView", "", "text", "setDefaultErrorViewText", "(Ljava/lang/String;)V", "showEmptyView", "hideEmptyView", "", TtmlNode.ATTR_TTS_COLOR, "setupDefaultErrorView", "(Ljava/lang/String;Ljava/lang/Integer;)V", "showToolbarTitle", "hideToolbarTitle", "onTryAgainClicked", "Lbr/com/xp/components/XPProgressDialog;", "xpProgressDialog", "Lbr/com/xp/components/XPProgressDialog;", "getXpProgressDialog", "()Lbr/com/xp/components/XPProgressDialog;", "setXpProgressDialog", "(Lbr/com/xp/components/XPProgressDialog;)V", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseFragment extends DaggerFragment implements BaseMvpFragment, BaseMvpView {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public XPProgressDialog xpProgressDialog;

    @Inject
    public BaseFragment() {
    }

    public final XPProgressDialog getXpProgressDialog() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 125;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        int i7 = i3 + 85;
        ColorUtils = i7 % 128;
        int i8 = i7 % 2;
        return xPProgressDialog;
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        super.onAttach(context);
        setXpProgressDialog(new XPProgressDialog());
        int i2 = ColorUtils + 51;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 26 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showLoading() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        IsEnabledMessageCompanion = i2 % 128;
        FragmentManager supportFragmentManager = null;
        if (i2 % 2 != 0) {
            getXpProgressDialog();
            getActivity();
            supportFragmentManager.hashCode();
            throw null;
        }
        XPProgressDialog xpProgressDialog = getXpProgressDialog();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            supportFragmentManager = activity.getSupportFragmentManager();
        } else {
            int i3 = ColorUtils + 69;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        XPProgressDialog.show$default(xpProgressDialog, supportFragmentManager, false, 0L, 0, 14, null);
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideLoadingNow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            getXpProgressDialog().dismissNow();
            int i3 = 64 / 0;
        } else {
            getXpProgressDialog().dismissNow();
        }
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 26 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideLoading() {
        int i = 2 % 2;
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            getXpProgressDialog().dismiss();
            obj.hashCode();
            throw null;
        }
        getXpProgressDialog().dismiss();
        int i3 = ColorUtils + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDetach();
        getXpProgressDialog().dismissNow();
        this.compositeDisposable.dispose();
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = IsEnabledMessageCompanion + 49;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showDefaultErrorView() {
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            getActivity();
            throw null;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i3 = ColorUtils + 67;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            Window window = activity.getWindow();
            if (i4 != 0) {
                int i5 = 60 / 0;
                if (window == null) {
                    return;
                }
            } else if (window == null) {
                return;
            }
            View decorView = window.getDecorView();
            if (decorView != null) {
                int i6 = IsEnabledMessageCompanion + 35;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                View rootView = decorView.getRootView();
                if (rootView == null || (viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper")) == null) {
                    return;
                }
                int i8 = IsEnabledMessageCompanion + 23;
                ColorUtils = i8 % 128;
                int i9 = i8 % 2;
                viewFlipper.setDisplayedChild(1);
            }
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideDefaultErrorView() {
        FragmentActivity activity;
        View decorView;
        View rootView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            activity = getActivity();
            int i3 = 39 / 0;
            if (activity == null) {
                return;
            }
        } else {
            activity = getActivity();
            if (activity == null) {
                return;
            }
        }
        Window window = activity.getWindow();
        if (window == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null) {
            return;
        }
        int i4 = ColorUtils + 123;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        ViewFlipper viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper");
        if (i5 != 0) {
            throw null;
        }
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(0);
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void setDefaultErrorViewText(String text) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i4 = IsEnabledMessageCompanion + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            TextView textView = (TextView) activity.findViewById(R.id.ColorUtils);
            if (textView != null) {
                int i6 = ColorUtils + 63;
                IsEnabledMessageCompanion = i6 % 128;
                int i7 = i6 % 2;
                textView.setText(text);
                if (i7 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showEmptyView() {
        Window window;
        View rootView;
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        FragmentActivity activity = getActivity();
        Object obj = null;
        if (activity != null && (window = activity.getWindow()) != null) {
            int i2 = IsEnabledMessageCompanion + 45;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                window.getDecorView();
                throw null;
            }
            View decorView = window.getDecorView();
            if (decorView != null && (rootView = decorView.getRootView()) != null && (viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper")) != null) {
                int i3 = IsEnabledMessageCompanion + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                viewFlipper.setDisplayedChild(2);
            }
        }
        int i5 = ColorUtils + 27;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideEmptyView() {
        Window window;
        View decorView;
        View rootView;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null && (decorView = window.getDecorView()) != null && (rootView = decorView.getRootView()) != null) {
            int i4 = IsEnabledMessageCompanion + 105;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            ViewFlipper viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper");
            if (viewFlipper != null) {
                viewFlipper.setDisplayedChild(0);
            }
        }
        int i6 = IsEnabledMessageCompanion + 41;
        ColorUtils = i6 % 128;
        int i7 = i6 % 2;
    }

    @Override // br.com.xp.base.BaseMvpView
    public void setupDefaultErrorView(String text, Integer num) {
        ViewParent parent;
        TextView textView;
        TextView textView2;
        TextView textView3;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(text, "");
        if (num != null) {
            int i4 = IsEnabledMessageCompanion + 23;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            View view = getView();
            if (view != null && (textView3 = (TextView) view.findViewById(R.id.ColorUtils)) != null) {
                Context contextRequireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
                textView3.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{contextRequireContext, Integer.valueOf(num.intValue())}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            }
        }
        View view2 = getView();
        if (view2 != null && (textView2 = (TextView) view2.findViewById(R.id.ColorUtils)) != null) {
            textView2.setText(text);
        }
        View view3 = getView();
        if (view3 == null || (textView = (TextView) view3.findViewById(R.id.ColorUtils)) == null) {
            parent = null;
        } else {
            int i6 = ColorUtils + 21;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                textView.getParent();
                throw null;
            }
            parent = textView.getParent();
        }
        View view4 = parent instanceof View ? (View) parent : null;
        if (view4 != null) {
            view4.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.base.BaseFragment$$ExternalSyntheticLambda0
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessageCompanion + 101;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                    BaseFragment.m72$r8$lambda$TvuVMu5OQiKgbKqfvTUbLOi6P4(this.f$0, view5);
                    int i10 = IsEnabledMessageCompanion + 71;
                    IsEnabledMessage = i10 % 128;
                    if (i10 % 2 != 0) {
                        int i11 = 10 / 0;
                    }
                }
            });
            int i7 = ColorUtils + 53;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                int i8 = 5 % 4;
            }
        }
    }

    private static final void setupDefaultErrorView$lambda$1(BaseFragment baseFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(baseFragment, "");
            baseFragment.onTryAgainClicked();
        } else {
            Intrinsics.checkNotNullParameter(baseFragment, "");
            baseFragment.onTryAgainClicked();
            int i3 = 78 / 0;
        }
    }

    public void onTryAgainClicked() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        hideDefaultErrorView();
        int i4 = ColorUtils + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
    }

    @Override // br.com.xp.base.BaseMvpView
    public void showToolbarTitle() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setXpProgressDialog(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        this.xpProgressDialog = xPProgressDialog;
        int i4 = ColorUtils + 3;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xp.base.BaseMvpFragment
    public void onDetachView() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xp.base.BaseMvpFragment
    public void onAttachView() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xp.base.BaseMvpView
    public void hideToolbarTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }

    protected final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        int i5 = i2 + 71;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 64 / 0;
        }
        return compositeDisposable;
    }

    /* JADX INFO: renamed from: instrumented$0$setupDefaultErrorView$-Ljava-lang-String-Ljava-lang-Integer--V */
    private static /* synthetic */ void m73xeb577e5c(BaseFragment baseFragment, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                setupDefaultErrorView$lambda$1(baseFragment, view);
                throw null;
            }
            setupDefaultErrorView$lambda$1(baseFragment, view);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 73;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$T-vuVMu5OQiKgbKqfvTUbLOi6P4 */
    public static /* synthetic */ void m72$r8$lambda$TvuVMu5OQiKgbKqfvTUbLOi6P4(BaseFragment baseFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        m73xeb577e5c(baseFragment, view);
        if (i3 != 0) {
            int i4 = 5 / 0;
        }
        int i5 = ColorUtils + 37;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
    }
}
