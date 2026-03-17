package br.com.xpinc.mobile.commons.mvp;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.commons.extensions.SpringAnimationType;
import br.com.xpinc.mobile.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.mobile.commons.mvp.databinding.LoadingViewBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.xpinc.soma.utils.ContextExtensionKt;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated(message = "Use Soma Progress dialog instead")
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002;<B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u001d2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0017J\b\u0010%\u001a\u00020#H\u0016J\b\u0010&\u001a\u00020#H\u0002J\u0012\u0010'\u001a\u00020#2\b\b\u0002\u0010(\u001a\u00020\u0007H\u0002J\b\u0010)\u001a\u00020#H\u0002J\b\u0010*\u001a\u00020#H\u0002J\b\u0010+\u001a\u00020#H\u0002J5\u0010,\u001a\u00020#2\b\u0010-\u001a\u0004\u0018\u00010.2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u00100J\u001a\u0010,\u001a\u00020#2\u0006\u00101\u001a\u00020.2\b\u00102\u001a\u0004\u0018\u000103H\u0016J\b\u00104\u001a\u00020#H\u0016J\u0006\u00105\u001a\u00020#J\u0016\u00106\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u0007J\b\u00108\u001a\u00020#H\u0016J\b\u00109\u001a\u00020#H\u0016J\u0006\u0010:\u001a\u00020#R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "needStop", "", "yPos", "", "width", "showOverlay", "startDelay", "", "viewColor", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "xpLoadingListener", "Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment$XPLoadingListener;", "getXpLoadingListener", "()Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment$XPLoadingListener;", "setXpLoadingListener", "(Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment$XPLoadingListener;)V", "binding", "Lbr/com/xpinc/mobile/commons/mvp/databinding/LoadingViewBinding;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "", Promotion.ACTION_VIEW, "onDestroy", "initStartAnimation", "initRotationAnimation", "value", "startDismissAnimation", "startDismissToPositionAnimation", "initCloseAnimation", "show", "fm", "Landroidx/fragment/app/FragmentManager;", "overlay", "(Landroidx/fragment/app/FragmentManager;ZJLjava/lang/Integer;)V", "manager", "tag", "", "dismiss", "dismissNow", "dismissToPosition", "xPos", "dismissAllowingStateLoss", "onDestroyView", "detachView", "Companion", "XPLoadingListener", "mvp_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPProgressDialogFragment extends DialogFragment {
    private static int ArtificialStackFrames = 0;
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    private boolean ColorUtils;
    public XPLoadingListener ColorUtilsCompanion;
    private final CompositeDisposable FlutterError = new CompositeDisposable();
    private LoadingViewBinding IsEnabledMessageCompanion;
    private float Messages_gKt;
    private int ToggleMessage;
    private float ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private long WakelockPlusApiCompanion;

    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment$XPLoadingListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface XPLoadingListener {
    }

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i3);
        int i9 = ~i3;
        int i10 = i8 | (~(i9 | i5));
        int i11 = ~(i9 | i2);
        int i12 = i10 | i11;
        int i13 = ~i5;
        int i14 = i11 | (~(i13 | i2));
        int i15 = (~(i3 | i7 | i13)) | (~(i13 | i9 | i2));
        int i16 = i5 + i2 + i + ((-1369571145) * i6) + ((-720088171) * i4);
        int i17 = i16 * i16;
        int i18 = (((-954023988) * i5) - 252706816) + ((-260227018) * i2) + ((-346898485) * i12) + (i14 * 346898485) + (346898485 * i15) + ((-607125504) * i) + (565182464 * i6) + (1611661312 * i4) + ((-409206784) * i17);
        int i19 = ((i5 * (-1931095572)) - 2087550970) + (i2 * (-1931094842)) + (i12 * (-365)) + (i14 * 365) + (i15 * 365) + (i * (-1931095207)) + (i6 * (-789048161)) + (i4 * 356376013) + (i17 * 423362560);
        int i20 = i18 + (i19 * i19 * (-1901854720));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? i20 != 4 ? i20 != 5 ? IsEnabledMessageCompanion(objArr) : WakelockPlusApi(objArr) : IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/mvp/XPProgressDialogFragment$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle savedInstanceState) {
        int i = 2 % 2;
        RelativeLayout relativeLayout = new RelativeLayout(getActivity());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        final Dialog dialog = new Dialog(requireActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(relativeLayout);
        dialog.setCancelable(false);
        if (!this.WakelockPlusApi) {
            int i2 = WakelockPlusApiCompanioncodec2 + 83;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            Window window = dialog.getWindow();
            if (window != null) {
                window.clearFlags(2);
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 65;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        Context context = getContext();
        Object obj = null;
        if (context != null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 9;
            WakelockPlusApiCompanioncodec2 = i6 % 128;
            if (i6 % 2 != 0) {
                dialog.getWindow();
                obj.hashCode();
                throw null;
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                window4.addFlags(Integer.MIN_VALUE);
            }
            Window window5 = dialog.getWindow();
            if (window5 != null) {
                window5.setNavigationBarColor(ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.FlutterError));
            }
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i7, KeyEvent keyEvent) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessageCompanion + 39;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                boolean zIsEnabledMessage = XPProgressDialogFragment.IsEnabledMessage(this.IsEnabledMessage, dialog, i7);
                int i11 = IsEnabledMessageCompanion + 21;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
                return zIsEnabledMessage;
            }
        });
        int i7 = WakelockPlusApiCompanioncodec2 + 19;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
        if (i7 % 2 != 0) {
            return dialog;
        }
        throw null;
    }

    private static final boolean ColorUtilsCompanion(XPProgressDialogFragment xPProgressDialogFragment, Dialog dialog, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 51;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3 % 128;
        if (i3 % 2 == 0) {
            Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
            Intrinsics.checkNotNullParameter(dialog, "");
            if (i != 4) {
                return true;
            }
        } else {
            Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
            Intrinsics.checkNotNullParameter(dialog, "");
            if (i != 4) {
                return true;
            }
        }
        FragmentActivity activity = xPProgressDialogFragment.getActivity();
        if (activity != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 55;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            if (i4 % 2 != 0) {
                activity.finish();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            activity.finish();
        }
        dialog.dismiss();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inflater, "");
        LoadingViewBinding loadingViewBindingColorUtils = LoadingViewBinding.ColorUtils(inflater, container);
        Intrinsics.checkNotNullExpressionValue(loadingViewBindingColorUtils, "");
        this.IsEnabledMessageCompanion = loadingViewBindingColorUtils;
        ConstraintLayout constraintLayoutFlutterError = loadingViewBindingColorUtils.FlutterError();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutFlutterError, "");
        ConstraintLayout constraintLayout = constraintLayoutFlutterError;
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        View view;
        final XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        View view2 = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view2, "");
        super.onViewCreated(view2, bundle);
        Context context = xPProgressDialogFragment.getContext();
        if (context != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 123;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
            LoadingViewBinding loadingViewBinding = xPProgressDialogFragment.IsEnabledMessageCompanion;
            if (loadingViewBinding != null && (view = loadingViewBinding.ColorUtilsCompanion) != null) {
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 37;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                if (i4 % 2 != 0) {
                    view.setBackgroundColor(ContextCompat.getColor(context, xPProgressDialogFragment.ToggleMessage));
                    throw null;
                }
                view.setBackgroundColor(ContextCompat.getColor(context, xPProgressDialogFragment.ToggleMessage));
            }
        }
        CompositeDisposable compositeDisposable = xPProgressDialogFragment.FlutterError;
        Completable completableTimer = Completable.timer(xPProgressDialogFragment.WakelockPlusApiCompanion, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion());
        Action action = new Action() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    Object[] objArr2 = {this.FlutterError};
                    XPProgressDialogFragment.FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -683661038, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 683661040, objArr2, com.xpinc.soma.progress.R.ColorUtilsCompanion());
                } else {
                    Object[] objArr3 = {this.FlutterError};
                    XPProgressDialogFragment.FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -683661038, com.xpinc.soma.progress.R.ColorUtilsCompanion(), com.xpinc.soma.progress.R.ColorUtilsCompanion(), 683661040, objArr3, com.xpinc.soma.progress.R.ColorUtilsCompanion());
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i5 = 2 % 2;
                int i6 = IsEnabledMessage + 99;
                FlutterError = i6 % 128;
                Object obj2 = null;
                if (i6 % 2 == 0) {
                    XPProgressDialogFragment.IsEnabledMessage();
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessage = XPProgressDialogFragment.IsEnabledMessage();
                int i7 = IsEnabledMessage + 123;
                FlutterError = i7 % 128;
                if (i7 % 2 != 0) {
                    return unitIsEnabledMessage;
                }
                obj2.hashCode();
                throw null;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableTimer.subscribe(action, new Consumer() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 19;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    XPProgressDialogFragment.FlutterError(function1, obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                XPProgressDialogFragment.FlutterError(function1, obj);
                int i7 = ColorUtilsCompanion + 87;
                ColorUtils = i7 % 128;
                if (i7 % 2 != 0) {
                    int i8 = 44 / 0;
                }
            }
        }));
        return null;
    }

    private static final void IsEnabledMessageCompanion(XPProgressDialogFragment xPProgressDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 81;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
        IsEnabledMessage(xPProgressDialogFragment);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 41;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
    }

    private static final void FlutterError(final XPProgressDialogFragment xPProgressDialogFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
        xPProgressDialogFragment.FlutterError.ColorUtilsCompanion(Completable.timer(700L, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion()).subscribe(new Action() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 5;
                IsEnabledMessageCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 != 0) {
                    XPProgressDialogFragment.ColorUtils(this.FlutterError);
                    obj.hashCode();
                    throw null;
                }
                XPProgressDialogFragment.ColorUtils(this.FlutterError);
                int i4 = ColorUtils + 107;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
        }));
        xPProgressDialogFragment.ColorUtils();
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 65 / 0;
        }
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 117;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return unit;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        this.IsEnabledMessageCompanion = null;
        super.onDestroy();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 111;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        View view;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 97;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        LoadingViewBinding loadingViewBinding = this.IsEnabledMessageCompanion;
        if (loadingViewBinding != null && (view = loadingViewBinding.ColorUtilsCompanion) != null) {
            ViewExtensionsKt.ColorUtils(view, 64.0f, SpringAnimationType.FlutterError);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ void IsEnabledMessage(XPProgressDialogFragment xPProgressDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        xPProgressDialogFragment.ColorUtils(0.0f);
    }

    private final void ColorUtils(float f) {
        int i = 2 % 2;
        LoadingViewBinding loadingViewBinding = this.IsEnabledMessageCompanion;
        if (loadingViewBinding != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 31;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
            View view = loadingViewBinding.ColorUtilsCompanion;
            if (view != null) {
                ViewExtensionsKt.ColorUtils(view, f + 360.0f, SpringAnimationType.ColorUtilsCompanion, new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$$ExternalSyntheticLambda5
                    private static int ColorUtils = 0;
                    private static int IsEnabledMessage = 1;

                    @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
                    public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f2, float f3) {
                        int i4 = 2 % 2;
                        int i5 = IsEnabledMessage + 35;
                        ColorUtils = i5 % 128;
                        int i6 = i5 % 2;
                        XPProgressDialogFragment.ColorUtils(this.FlutterError, f2);
                        if (i6 == 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                });
                int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 119;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
            }
        }
    }

    private static final void IsEnabledMessageCompanion(XPProgressDialogFragment xPProgressDialogFragment, float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
            boolean z = xPProgressDialogFragment.ColorUtils;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(xPProgressDialogFragment, "");
        if (!xPProgressDialogFragment.ColorUtils) {
            xPProgressDialogFragment.ColorUtils(f);
            return;
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 101;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        xPProgressDialogFragment.ColorUtilsCompanion();
        if (i4 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        LoadingViewBinding loadingViewBinding = this.IsEnabledMessageCompanion;
        if (loadingViewBinding != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 33;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 == 0) {
                View view = loadingViewBinding.ColorUtilsCompanion;
                if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f)) == null || (listener = viewPropertyAnimatorScaleX.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$startDismissAnimation$1
                    private static int ColorUtilsCompanion = 1;
                    private static int FlutterError;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p0) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 121;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        this.IsEnabledMessageCompanion.dismissAllowingStateLoss();
                        int i6 = FlutterError + 29;
                        ColorUtilsCompanion = i6 % 128;
                        if (i6 % 2 == 0) {
                            throw null;
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 51;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        if (i5 == 0) {
                            Object obj = null;
                            obj.hashCode();
                            throw null;
                        }
                        int i6 = ColorUtilsCompanion + 7;
                        FlutterError = i6 % 128;
                        int i7 = i6 % 2;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        int i3 = 2 % 2;
                        int i4 = ColorUtilsCompanion + 67;
                        FlutterError = i4 % 128;
                        int i5 = i4 % 2;
                        Object obj = null;
                        Intrinsics.checkNotNullParameter(p0, "");
                        if (i5 != 0) {
                            throw null;
                        }
                        int i6 = ColorUtilsCompanion + 1;
                        FlutterError = i6 % 128;
                        if (i6 % 2 == 0) {
                            return;
                        }
                        obj.hashCode();
                        throw null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        int i3 = 2 % 2;
                        int i4 = FlutterError + 37;
                        ColorUtilsCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        if (i5 != 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                })) == null) {
                    return;
                }
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 69;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                listener.start();
                int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                int i6 = i5 % 2;
                return;
            }
            View view2 = loadingViewBinding.ColorUtilsCompanion;
            throw null;
        }
    }

    private final void ToggleMessageCompanion() {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        LoadingViewBinding loadingViewBinding = this.IsEnabledMessageCompanion;
        if (loadingViewBinding != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 75;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            if (i2 % 2 == 0) {
                View view = loadingViewBinding.ColorUtilsCompanion;
                throw null;
            }
            View view2 = loadingViewBinding.ColorUtilsCompanion;
            if (view2 != null) {
                ViewExtensionsKt.ColorUtils(view2, this.Messages_gKt - (ViewExtensionsKt.ColorUtils(view2).top + getResources().getDimension(R.dimen.IsEnabledMessage)), SpringAnimationType.IsEnabledMessage);
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
                if (viewPropertyAnimatorAnimate == null || (viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(this.ToggleMessageCompanion)) == null) {
                    return;
                }
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 45;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                int i4 = i3 % 2;
                ViewPropertyAnimator duration = viewPropertyAnimatorScaleX.setDuration(750L);
                if (duration == null || (listener = duration.setListener(new Animator.AnimatorListener() { // from class: br.com.xpinc.mobile.commons.mvp.XPProgressDialogFragment$startDismissToPositionAnimation$1$1
                    private static int IsEnabledMessage = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p0) {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessage + 69;
                        IsEnabledMessageCompanion = i6 % 128;
                        if (i6 % 2 != 0) {
                            Intrinsics.checkNotNullParameter(p0, "");
                            this.ColorUtils.dismissAllowingStateLoss();
                        } else {
                            Intrinsics.checkNotNullParameter(p0, "");
                            this.ColorUtils.dismissAllowingStateLoss();
                            int i7 = 29 / 0;
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessageCompanion + 87;
                        IsEnabledMessage = i6 % 128;
                        int i7 = i6 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        int i8 = IsEnabledMessage + 35;
                        IsEnabledMessageCompanion = i8 % 128;
                        int i9 = i8 % 2;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessageCompanion + 113;
                        IsEnabledMessage = i6 % 128;
                        int i7 = i6 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        if (i7 != 0) {
                            throw null;
                        }
                        int i8 = IsEnabledMessage + 95;
                        IsEnabledMessageCompanion = i8 % 128;
                        if (i8 % 2 == 0) {
                            int i9 = 26 / 0;
                        }
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        int i5 = 2 % 2;
                        int i6 = IsEnabledMessageCompanion + 49;
                        IsEnabledMessage = i6 % 128;
                        int i7 = i6 % 2;
                        Intrinsics.checkNotNullParameter(p0, "");
                        if (i7 == 0) {
                            return;
                        }
                        Object obj = null;
                        obj.hashCode();
                        throw null;
                    }
                })) == null) {
                    return;
                }
                listener.start();
            }
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 != 0 ? this.Messages_gKt > 0.0f : this.Messages_gKt > 1.0f) {
            if (this.ToggleMessageCompanion > 0.0f) {
                ToggleMessageCompanion();
                int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 107;
                WakelockPlusApiCompanioncodec2 = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                return;
            }
        }
        IsEnabledMessageCompanion();
    }

    public static /* synthetic */ void IsEnabledMessage(XPProgressDialogFragment xPProgressDialogFragment, FragmentManager fragmentManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            xPProgressDialogFragment.FlutterError(fragmentManager, false, 1L, null);
        } else {
            xPProgressDialogFragment.FlutterError(fragmentManager, true, 0L, null);
        }
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 21;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void FlutterError(FragmentManager fragmentManager, boolean z, long j, Integer num) {
        int iIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        this.WakelockPlusApi = true;
        this.WakelockPlusApiCompanion = 0L;
        Context context = getContext();
        if (context != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 47;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            iIsEnabledMessageCompanion = ContextExtensionKt.IsEnabledMessageCompanion(context, R.attr.ColorUtils);
        } else {
            iIsEnabledMessageCompanion = 0;
        }
        this.ToggleMessage = iIsEnabledMessageCompanion;
        if (fragmentManager != null) {
            show(fragmentManager, "XPProgressDialogFragment");
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        String str = (String) objArr[2];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        BackStackRecord backStackRecord = new BackStackRecord(fragmentManager);
        if ((!xPProgressDialogFragment.isAdded()) && fragmentManager.findFragmentByTag("XPProgressDialogFragment") == null) {
            backStackRecord.ColorUtils(0, xPProgressDialogFragment, str, 1);
            backStackRecord.IsEnabledMessageCompanion();
            int i2 = WakelockPlusApiCompanioncodec2 + 81;
            WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
            int i3 = i2 % 2;
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 9;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            xPProgressDialogFragment.ToggleMessageCompanion = 0.0f;
            xPProgressDialogFragment.Messages_gKt = 0.0f;
            xPProgressDialogFragment.ColorUtils = true;
            xPProgressDialogFragment.WakelockPlusApiCompanion = 1L;
            xPProgressDialogFragment.WakelockPlusApi = false;
        } else {
            xPProgressDialogFragment.ToggleMessageCompanion = 0.0f;
            xPProgressDialogFragment.Messages_gKt = 0.0f;
            xPProgressDialogFragment.ColorUtils = false;
            xPProgressDialogFragment.WakelockPlusApiCompanion = 0L;
            xPProgressDialogFragment.WakelockPlusApi = true;
        }
        xPProgressDialogFragment.dismissAllowingStateLoss();
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 33;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        xPProgressDialogFragment.FlutterError.ColorUtilsCompanion();
        try {
            XPLoadingListener xPLoadingListener = xPProgressDialogFragment.ColorUtilsCompanion;
            super.dismissAllowingStateLoss();
        } catch (IllegalStateException unused) {
        } catch (Exception e) {
            e.getMessage();
        }
        xPProgressDialogFragment.WakelockPlusApi();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 7;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 78 / 0;
        }
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        xPProgressDialogFragment.FlutterError.ColorUtilsCompanion();
        xPProgressDialogFragment.WakelockPlusApi();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 125;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        Object obj = null;
        if (i4 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPProgressDialogFragment xPProgressDialogFragment = (XPProgressDialogFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(xPProgressDialogFragment);
        int i4 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager manager, String tag) {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1466197519, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1466197522, new Object[]{this, manager, tag}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 2095579752, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -2095579747, new Object[]{this, view, savedInstanceState}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 2133026742, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -2133026741, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissNow() {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1554816887, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1554816883, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), 1980693402, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), -1980693402, new Object[]{this}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion = 2.0f;
            this.Messages_gKt = 2.0f;
            z = false;
        } else {
            this.ToggleMessageCompanion = 0.0f;
            this.Messages_gKt = 0.0f;
            z = true;
        }
        this.ColorUtils = z;
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
        if (i2 % 2 == 0) {
            this.ToggleMessageCompanion = 1.0f;
            this.Messages_gKt = 2.0f;
            this.ColorUtils = true;
            this.WakelockPlusApiCompanion = 0L;
            this.WakelockPlusApi = false;
        } else {
            this.ToggleMessageCompanion = 0.0f;
            this.Messages_gKt = 0.0f;
            this.ColorUtils = false;
            this.WakelockPlusApiCompanion = 0L;
            this.WakelockPlusApi = true;
        }
        int i4 = i3 + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = WakelockPlusApiCodec + 29;
        ArtificialStackFrames = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(XPProgressDialogFragment xPProgressDialogFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPProgressDialogFragment);
        int i4 = WakelockPlusApiCompanioncodec2 + 73;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 4 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(XPProgressDialogFragment xPProgressDialogFragment) {
        int iColorUtilsCompanion = com.xpinc.soma.progress.R.ColorUtilsCompanion();
        FlutterError(com.xpinc.soma.progress.R.ColorUtilsCompanion(), -683661038, iColorUtilsCompanion, com.xpinc.soma.progress.R.ColorUtilsCompanion(), 683661040, new Object[]{xPProgressDialogFragment}, com.xpinc.soma.progress.R.ColorUtilsCompanion());
    }

    public static /* synthetic */ void FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ Unit IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 49;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 83;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return unitFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ void ColorUtils(XPProgressDialogFragment xPProgressDialogFragment, float f) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPProgressDialogFragment, f);
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 103;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean IsEnabledMessage(XPProgressDialogFragment xPProgressDialogFragment, Dialog dialog, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 71;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        boolean zColorUtilsCompanion = ColorUtilsCompanion(xPProgressDialogFragment, dialog, i);
        int i5 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 79;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return zColorUtilsCompanion;
        }
        throw null;
    }
}
