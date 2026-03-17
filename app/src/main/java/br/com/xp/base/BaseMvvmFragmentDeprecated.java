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
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.disposables.CompositeDisposable;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Deprecated(message = "Use commons BaseMvvmFragment from base library ")
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u0003J\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u0003J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0003J\r\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0003J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0003R\"\u0010\u001b\u001a\u00020\u001a8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\"\u001a\u00020!8\u0005X\u0085\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%"}, d2 = {"Lbr/com/xp/base/BaseMvvmFragmentDeprecated;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/content/Context;", "context", "", "onAttach", "(Landroid/content/Context;)V", "showLoading", "hideLoadingNow", "hideLoading", "onDetach", "showDefaultErrorView", "hideDefaultErrorView", "", "text", "setDefaultErrorViewText", "(Ljava/lang/String;)V", "showEmptyView", "hideEmptyView", "", TtmlNode.ATTR_TTS_COLOR, "setupDefaultErrorView", "(Ljava/lang/String;Ljava/lang/Integer;)V", "onTryAgainClicked", "Lbr/com/xp/components/XPProgressDialog;", "xpProgressDialog", "Lbr/com/xp/components/XPProgressDialog;", "getXpProgressDialog", "()Lbr/com/xp/components/XPProgressDialog;", "setXpProgressDialog", "(Lbr/com/xp/components/XPProgressDialog;)V", "Lio/reactivex/disposables/CompositeDisposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "getCompositeDisposable", "()Lio/reactivex/disposables/CompositeDisposable;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class BaseMvvmFragmentDeprecated extends BaseMvvmFragment {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public XPProgressDialog xpProgressDialog;

    @Inject
    public BaseMvvmFragmentDeprecated() {
    }

    public final XPProgressDialog getXpProgressDialog() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
        XPProgressDialog xPProgressDialog = this.xpProgressDialog;
        if (xPProgressDialog != null) {
            return xPProgressDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        super.onAttach(context);
        setXpProgressDialog(new XPProgressDialog());
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    public void showLoading() {
        FragmentManager supportFragmentManager;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        XPProgressDialog xpProgressDialog = getXpProgressDialog();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i4 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            supportFragmentManager = activity.getSupportFragmentManager();
        } else {
            int i6 = ColorUtilsCompanion + 83;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            supportFragmentManager = null;
        }
        XPProgressDialog.show$default(xpProgressDialog, supportFragmentManager, false, 0L, 0, 14, null);
        int i8 = ColorUtilsCompanion + 27;
        IsEnabledMessageCompanion = i8 % 128;
        int i9 = i8 % 2;
    }

    public void hideLoadingNow() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        getXpProgressDialog().dismissNow();
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
    }

    public void hideLoading() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            getXpProgressDialog().dismiss();
            obj.hashCode();
            throw null;
        }
        getXpProgressDialog().dismiss();
        int i3 = ColorUtilsCompanion + 5;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDetach();
        getXpProgressDialog().dismissNow();
        this.compositeDisposable.dispose();
        this.compositeDisposable.ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 8 / 0;
        }
    }

    public final void showDefaultErrorView() {
        View decorView;
        View rootView;
        int i = 2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i2 = IsEnabledMessageCompanion + 81;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Window window = activity.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null || (rootView = decorView.getRootView()) == null) {
                return;
            }
            int i4 = IsEnabledMessageCompanion + 5;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            ViewFlipper viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper");
            if (i5 != 0) {
                int i6 = 62 / 0;
                if (viewFlipper == null) {
                    return;
                }
            } else if (viewFlipper == null) {
                return;
            }
            int i7 = IsEnabledMessageCompanion + 77;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
            viewFlipper.setDisplayedChild(1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void hideDefaultErrorView() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.base.BaseMvvmFragmentDeprecated.IsEnabledMessageCompanion
            int r1 = r1 + 83
            int r2 = r1 % 128
            br.com.xp.base.BaseMvvmFragmentDeprecated.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L4f
            androidx.fragment.app.FragmentActivity r1 = r5.getActivity()
            if (r1 == 0) goto L45
            android.view.Window r1 = r1.getWindow()
            if (r1 == 0) goto L45
            android.view.View r1 = r1.getDecorView()
            if (r1 == 0) goto L45
            android.view.View r1 = r1.getRootView()
            if (r1 == 0) goto L45
            int r2 = br.com.xp.base.BaseMvvmFragmentDeprecated.IsEnabledMessageCompanion
            int r2 = r2 + 41
            int r3 = r2 % 128
            br.com.xp.base.BaseMvvmFragmentDeprecated.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            r3 = 0
            java.lang.String r4 = "viewFlipper"
            android.view.View r1 = r1.findViewWithTag(r4)
            android.widget.ViewFlipper r1 = (android.widget.ViewFlipper) r1
            if (r2 == 0) goto L40
            r2 = 39
            int r2 = r2 / r3
            if (r1 == 0) goto L45
            goto L42
        L40:
            if (r1 == 0) goto L45
        L42:
            r1.setDisplayedChild(r3)
        L45:
            int r1 = br.com.xp.base.BaseMvvmFragmentDeprecated.IsEnabledMessageCompanion
            int r1 = r1 + 7
            int r2 = r1 % 128
            br.com.xp.base.BaseMvvmFragmentDeprecated.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            return
        L4f:
            r5.getActivity()
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.base.BaseMvvmFragmentDeprecated.hideDefaultErrorView():void");
    }

    public final void setDefaultErrorViewText(String text) {
        TextView textView;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(text, "");
            getActivity();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(text, "");
        FragmentActivity activity = getActivity();
        if (activity != null && (textView = (TextView) activity.findViewById(R.id.ColorUtils)) != null) {
            textView.setText(text);
        }
        int i3 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void showEmptyView() {
        View decorView;
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i2 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Window window = activity.getWindow();
            if (window == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            int i4 = ColorUtilsCompanion + 17;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                decorView.getRootView();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            View rootView = decorView.getRootView();
            if (rootView == null || (viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper")) == null) {
                return;
            }
            int i5 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            viewFlipper.setDisplayedChild(2);
        }
    }

    public final void hideEmptyView() {
        Window window;
        View rootView;
        ViewFlipper viewFlipper;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentActivity activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            window.getDecorView();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        View decorView = window.getDecorView();
        if (decorView == null || (rootView = decorView.getRootView()) == null || (viewFlipper = (ViewFlipper) rootView.findViewWithTag("viewFlipper")) == null) {
            return;
        }
        viewFlipper.setDisplayedChild(0);
    }

    public final void setupDefaultErrorView(String text, Integer color) {
        ViewParent parent;
        TextView textView;
        TextView textView2;
        View view;
        TextView textView3;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i2 % 128;
        View view2 = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(text, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(text, "");
        if (color != null && (view = getView()) != null && (textView3 = (TextView) view.findViewById(R.id.ColorUtils)) != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            textView3.setTextColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{contextRequireContext, Integer.valueOf(color.intValue())}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            int i3 = ColorUtilsCompanion + 9;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 5 / 3;
            }
        }
        View view3 = getView();
        if (view3 != null && (textView2 = (TextView) view3.findViewById(R.id.ColorUtils)) != null) {
            int i5 = IsEnabledMessageCompanion + 65;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            textView2.setText(text);
        }
        View view4 = getView();
        if (view4 == null || (textView = (TextView) view4.findViewById(R.id.ColorUtils)) == null) {
            parent = null;
        } else {
            int i7 = IsEnabledMessageCompanion + 61;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                textView.getParent();
                throw null;
            }
            parent = textView.getParent();
        }
        if (parent instanceof View) {
            view2 = (View) parent;
            int i8 = IsEnabledMessageCompanion + 35;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 3;
            }
        }
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.base.BaseMvvmFragmentDeprecated$$ExternalSyntheticLambda0
                private static int ColorUtilsCompanion = 1;
                private static int FlutterError;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    int i10 = 2 % 2;
                    int i11 = ColorUtilsCompanion + 103;
                    FlutterError = i11 % 128;
                    int i12 = i11 % 2;
                    BaseMvvmFragmentDeprecated.$r8$lambda$LMwtLa6d46s2Z6azP8_ZuZ5UQbQ(this.f$0, view5);
                    if (i12 == 0) {
                        return;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            });
        }
    }

    private static final void setupDefaultErrorView$lambda$1(BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(baseMvvmFragmentDeprecated, "");
            baseMvvmFragmentDeprecated.onTryAgainClicked();
        } else {
            Intrinsics.checkNotNullParameter(baseMvvmFragmentDeprecated, "");
            baseMvvmFragmentDeprecated.onTryAgainClicked();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public void onTryAgainClicked() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        hideDefaultErrorView();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setXpProgressDialog(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        this.xpProgressDialog = xPProgressDialog;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    protected final CompositeDisposable getCompositeDisposable() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        int i5 = i3 + 117;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return compositeDisposable;
    }

    /* JADX INFO: renamed from: instrumented$0$setupDefaultErrorView$-Ljava-lang-String-Ljava-lang-Integer--V, reason: not valid java name */
    private static /* synthetic */ void m75xeb577e5c(BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                setupDefaultErrorView$lambda$1(baseMvvmFragmentDeprecated, view);
                Callback.onClick_exit();
                int i4 = 62 / 0;
            } else {
                setupDefaultErrorView$lambda$1(baseMvvmFragmentDeprecated, view);
                Callback.onClick_exit();
            }
            int i5 = ColorUtilsCompanion + 11;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static /* synthetic */ void $r8$lambda$LMwtLa6d46s2Z6azP8_ZuZ5UQbQ(BaseMvvmFragmentDeprecated baseMvvmFragmentDeprecated, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        m75xeb577e5c(baseMvvmFragmentDeprecated, view);
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
