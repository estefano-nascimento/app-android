package br.com.xp.components;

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
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xp.shared.extensions.AnimationExtensionsKt;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xp.xpviewcomponents.databinding.LoginLegacyLoadingViewBinding;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Completable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u0000 =2\u00020\u0001:\u0002=>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J$\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\u001a\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020!2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0017J\b\u0010)\u001a\u00020'H\u0002J\u0012\u0010*\u001a\u00020'2\b\b\u0002\u0010+\u001a\u00020\rH\u0002J\b\u0010,\u001a\u00020'H\u0002J\b\u0010-\u001a\u00020'H\u0002J\b\u0010.\u001a\u00020'H\u0002J.\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u0001012\b\b\u0002\u00102\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u0013J\u001a\u0010/\u001a\u00020'2\u0006\u00103\u001a\u0002012\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020'H\u0016J\u0006\u00107\u001a\u00020'J\u0016\u00108\u001a\u00020'2\u0006\u0010\f\u001a\u00020\r2\u0006\u00109\u001a\u00020\rJ\b\u0010:\u001a\u00020'H\u0016J\b\u0010;\u001a\u00020'H\u0016J\u0006\u0010<\u001a\u00020'R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006?"}, d2 = {"Lbr/com/xp/components/XPProgressDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "binding", "Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyLoadingViewBinding;", "getBinding", "()Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyLoadingViewBinding;", "setBinding", "(Lbr/com/xp/xpviewcomponents/databinding/LoginLegacyLoadingViewBinding;)V", "needStop", "", "yPos", "", "width", "showOverlay", "startDelay", "", "viewColor", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "xpLoadingListener", "Lbr/com/xp/components/XPProgressDialog$XPLoadingListener;", "getXpLoadingListener", "()Lbr/com/xp/components/XPProgressDialog$XPLoadingListener;", "setXpLoadingListener", "(Lbr/com/xp/components/XPProgressDialog$XPLoadingListener;)V", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "onViewCreated", "", Promotion.ACTION_VIEW, "initStartAnimation", "initRotationAnimation", "value", "startDismissAnimation", "startDismissToPositionAnimation", "initCloseAnimation", "show", "fm", "Landroidx/fragment/app/FragmentManager;", "overlay", "manager", "tag", "", "dismiss", "dismissNow", "dismissToPosition", "xPos", "dismissAllowingStateLoss", "onDestroyView", "detachView", "Companion", "XPLoadingListener", "xpviewcomponents_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPProgressDialog extends DialogFragment {
    private static int ArtificialStackFrames = 0;
    public static final Companion IsEnabledMessage = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    public LoginLegacyLoadingViewBinding ColorUtils;
    private boolean ColorUtilsCompanion;
    public XPLoadingListener IsEnabledMessageCompanion;
    private long ToggleMessage;
    private float ToggleMessageCompanion;
    private boolean WakelockPlusApi;
    private float WakelockPlusApiCompanion;
    private int Messages_gKt = R.color.ArtificialStackFrames;
    private final CompositeDisposable FlutterError = new CompositeDisposable();

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bf\u0018\u00002\u00020\u0001"}, d2 = {"Lbr/com/xp/components/XPProgressDialog$XPLoadingListener;", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface XPLoadingListener {
    }

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i6;
        int i9 = ~(i7 | i8);
        int i10 = ~i5;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i2 | i5 | i6));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i6 | i5)) | (~(i13 | i8)) | (~(i2 | i6));
        int i16 = i2 + i5 + i4 + ((-298151579) * i) + ((-427515960) * i3);
        int i17 = i16 * i16;
        int i18 = (i2 * (-431502880)) + 875560960 + ((-431502880) * i5) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i4) + ((-16252928) * i) + (423624704 * i3) + (1109590016 * i17);
        int i19 = ((i2 * (-2003555040)) - 1632655964) + (i5 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i4 * (-2003554617)) + (i * 1812671363) + (i3 * (-1519508360)) + (i17 * (-1288372224));
        int i20 = i18 + (i19 * i19 * (-1796407296));
        return i20 != 1 ? i20 != 2 ? i20 != 3 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPProgressDialog$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        XPProgressDialog xPProgressDialog = (XPProgressDialog) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 49;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        LoginLegacyLoadingViewBinding loginLegacyLoadingViewBinding = xPProgressDialog.ColorUtils;
        Object obj = null;
        if (loginLegacyLoadingViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 77;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 == 0) {
            return loginLegacyLoadingViewBinding;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Window window;
        final XPProgressDialog xPProgressDialog = (XPProgressDialog) objArr[0];
        int i = 2 % 2;
        RelativeLayout relativeLayout = new RelativeLayout(xPProgressDialog.getActivity());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        final Dialog dialog = new Dialog(xPProgressDialog.requireActivity());
        dialog.requestWindowFeature(1);
        dialog.setContentView(relativeLayout);
        dialog.setCancelable(false);
        if (!xPProgressDialog.WakelockPlusApi && (window = dialog.getWindow()) != null) {
            window.clearFlags(2);
            int i2 = WakelockPlusApiCompanioncodec2 + 55;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            window3.setLayout(-1, -1);
        }
        Context context = xPProgressDialog.getContext();
        if (context != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 97;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                dialog.getWindow();
                throw null;
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                int i5 = ArtificialStackFrames + 111;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                if (i5 % 2 == 0) {
                    window4.addFlags(Integer.MIN_VALUE);
                    throw null;
                }
                window4.addFlags(Integer.MIN_VALUE);
            }
            Window window5 = dialog.getWindow();
            if (window5 != null) {
                int i6 = ArtificialStackFrames + 99;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                if (i6 % 2 == 0) {
                    window5.setNavigationBarColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                    throw null;
                }
                window5.setNavigationBarColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ColorUtils)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            }
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda4
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i7, KeyEvent keyEvent) {
                int i8 = 2 % 2;
                int i9 = FlutterError + 71;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                boolean z$r8$lambda$BnfKGr9OYjuI33KE6suVJOoo0IU = XPProgressDialog.$r8$lambda$BnfKGr9OYjuI33KE6suVJOoo0IU(this.ColorUtils, dialog, dialogInterface, i7, keyEvent);
                int i11 = FlutterError + 43;
                IsEnabledMessageCompanion = i11 % 128;
                int i12 = i11 % 2;
                return z$r8$lambda$BnfKGr9OYjuI33KE6suVJOoo0IU;
            }
        });
        int i7 = WakelockPlusApiCompanioncodec2 + 9;
        ArtificialStackFrames = i7 % 128;
        int i8 = i7 % 2;
        return dialog;
    }

    private static final boolean ColorUtilsCompanion(XPProgressDialog xPProgressDialog, Dialog dialog, int i) {
        int i2 = 2 % 2;
        int i3 = ArtificialStackFrames + 93;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        Intrinsics.checkNotNullParameter(dialog, "");
        if (i == 4) {
            FragmentActivity activity = xPProgressDialog.getActivity();
            if (activity != null) {
                int i5 = ArtificialStackFrames + 109;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                if (i5 % 2 == 0) {
                    activity.finish();
                    throw null;
                }
                activity.finish();
            }
            dialog.dismiss();
        }
        int i6 = WakelockPlusApiCompanioncodec2 + 3;
        ArtificialStackFrames = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 103;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(inflater, "");
        FlutterError(LoginLegacyLoadingViewBinding.ColorUtils(inflater));
        ConstraintLayout constraintLayoutIsEnabledMessage = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage();
        Intrinsics.checkNotNullExpressionValue(constraintLayoutIsEnabledMessage, "");
        ConstraintLayout constraintLayout = constraintLayoutIsEnabledMessage;
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle savedInstanceState) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, savedInstanceState);
        Context context = getContext();
        if (context != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 23;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(this.Messages_gKt)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage.setBackgroundColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(this.Messages_gKt)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            int i5 = ArtificialStackFrames + 57;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
        }
        CompositeDisposable compositeDisposable = this.FlutterError;
        Completable completableTimer = Completable.timer(this.ToggleMessage, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion());
        Action action = new Action() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i7 = 2 % 2;
                int i8 = FlutterError + 43;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    XPProgressDialog.$r8$lambda$_9JMsXXLR3rxkY_NZQhKn3FFtzQ(this.IsEnabledMessageCompanion);
                    throw null;
                }
                XPProgressDialog.$r8$lambda$_9JMsXXLR3rxkY_NZQhKn3FFtzQ(this.IsEnabledMessageCompanion);
                int i9 = FlutterError + 93;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    throw null;
                }
            }
        };
        final Function1 function1 = new Function1() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i7 = 2 % 2;
                int i8 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i8 % 128;
                Throwable th = (Throwable) obj2;
                if (i8 % 2 != 0) {
                    XPProgressDialog.$r8$lambda$3akbmXpaneFe2AKERQ9KzFpSWYA(th);
                    throw null;
                }
                Unit unit$r8$lambda$3akbmXpaneFe2AKERQ9KzFpSWYA = XPProgressDialog.$r8$lambda$3akbmXpaneFe2AKERQ9KzFpSWYA(th);
                int i9 = IsEnabledMessage + 113;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
                return unit$r8$lambda$3akbmXpaneFe2AKERQ9KzFpSWYA;
            }
        };
        compositeDisposable.ColorUtilsCompanion(completableTimer.subscribe(action, new Consumer() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj2) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 9;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    XPProgressDialog.$r8$lambda$WxBnTx3V12VT3L4IKBbqag1H86g(function1, obj2);
                    throw null;
                }
                XPProgressDialog.$r8$lambda$WxBnTx3V12VT3L4IKBbqag1H86g(function1, obj2);
                int i9 = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
        }));
    }

    private static final void IsEnabledMessageCompanion(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        ColorUtilsCompanion(xPProgressDialog);
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void ColorUtils(final XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        xPProgressDialog.FlutterError.ColorUtilsCompanion(Completable.timer(700L, TimeUnit.MILLISECONDS, AndroidSchedulers.ColorUtilsCompanion()).subscribe(new Action() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Action
            public final void run() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 103;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPProgressDialog.$r8$lambda$wxveC66Tvdcmk9jrVhCQmNQH61Q(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 4 / 0;
                }
            }
        }));
        xPProgressDialog.FlutterError();
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 109;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 67;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 44 / 0;
        }
    }

    private static final Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            View view = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(view, "");
            ViewExtensionsKt.IsEnabledMessage(view, 64.0f, SpringAnimationType.IsEnabledMessageCompanion);
            int i3 = 6 / 0;
        } else {
            View view2 = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage;
            Intrinsics.checkNotNullExpressionValue(view2, "");
            ViewExtensionsKt.IsEnabledMessage(view2, 64.0f, SpringAnimationType.IsEnabledMessageCompanion);
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 53;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 79;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        xPProgressDialog.ColorUtils(i2 % 2 == 0 ? 2.0f : 0.0f);
    }

    private final void ColorUtils(float f) {
        int i = 2 % 2;
        View view = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(view, "");
        AnimationExtensionsKt.IsEnabledMessage(view, f + 360.0f, SpringAnimationType.FlutterError, new DynamicAnimation.OnAnimationEndListener() { // from class: br.com.xp.components.XPProgressDialog$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f2, float f3) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPProgressDialog.$r8$lambda$pGyOR2JJfhUgGqJ_tbimXvX3Dn0(this.ColorUtils, dynamicAnimation, z, f2, f3);
                if (i4 == 0) {
                    int i5 = 91 / 0;
                }
            }
        });
        int i2 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void IsEnabledMessageCompanion(XPProgressDialog xPProgressDialog, float f) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(xPProgressDialog, "");
        if (!xPProgressDialog.ColorUtilsCompanion) {
            xPProgressDialog.ColorUtils(f);
            int i2 = WakelockPlusApiCompanioncodec2 + 65;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return;
        }
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{xPProgressDialog}, 1298624509, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1298624507, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void IsEnabledMessage() {
        ViewPropertyAnimator viewPropertyAnimatorScaleX;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 65;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage.animate();
        if (viewPropertyAnimatorAnimate != null) {
            int i4 = WakelockPlusApiCompanioncodec2 + 67;
            ArtificialStackFrames = i4 % 128;
            if (i4 % 2 != 0) {
                viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(2.0f);
                if (viewPropertyAnimatorScaleX == null) {
                    return;
                }
            } else {
                viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(0.0f);
                if (viewPropertyAnimatorScaleX == null) {
                    return;
                }
            }
            ViewPropertyAnimator listener = viewPropertyAnimatorScaleX.setListener(new Animator.AnimatorListener() { // from class: br.com.xp.components.XPProgressDialog$startDismissAnimation$1
                private static int IsEnabledMessage = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 47;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    this.ColorUtils.dismissAllowingStateLoss();
                    int i8 = IsEnabledMessageCompanion + 67;
                    IsEnabledMessage = i8 % 128;
                    int i9 = i8 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 3;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    int i8 = IsEnabledMessage + 49;
                    IsEnabledMessageCompanion = i8 % 128;
                    if (i8 % 2 == 0) {
                        throw null;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessage + 93;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i7 == 0) {
                        throw null;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    int i5 = 2 % 2;
                    int i6 = IsEnabledMessageCompanion + 103;
                    IsEnabledMessage = i6 % 128;
                    int i7 = i6 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i7 != 0) {
                        throw null;
                    }
                }
            });
            if (listener != null) {
                int i5 = ArtificialStackFrames + 31;
                WakelockPlusApiCompanioncodec2 = i5 % 128;
                int i6 = i5 % 2;
                listener.start();
                if (i6 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    private final void IsEnabledMessageCompanion() {
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        int i = 2 % 2;
        View view = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(view, "");
        float f = this.WakelockPlusApiCompanion;
        View view2 = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(view2, "");
        ViewExtensionsKt.IsEnabledMessage(view, f - (KotlinExtensionsKt.IsEnabledMessageCompanion(view2).top + getResources().getDimension(R.dimen.ColorUtilsCompanion)), SpringAnimationType.WakelockPlusApiCompanion);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion())).IsEnabledMessage.animate();
        if (viewPropertyAnimatorAnimate != null) {
            int i2 = WakelockPlusApiCompanioncodec2 + 99;
            ArtificialStackFrames = i2 % 128;
            if (i2 % 2 != 0) {
                viewPropertyAnimatorAnimate.scaleX(this.ToggleMessageCompanion);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            ViewPropertyAnimator viewPropertyAnimatorScaleX = viewPropertyAnimatorAnimate.scaleX(this.ToggleMessageCompanion);
            if (viewPropertyAnimatorScaleX == null || (duration = viewPropertyAnimatorScaleX.setDuration(750L)) == null || (listener = duration.setListener(new Animator.AnimatorListener() { // from class: br.com.xp.components.XPProgressDialog$startDismissToPositionAnimation$1
                private static int FlutterError = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator p0) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 11;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 != 0) {
                        Intrinsics.checkNotNullParameter(p0, "");
                        this.IsEnabledMessage.dismissAllowingStateLoss();
                        int i5 = 87 / 0;
                    } else {
                        Intrinsics.checkNotNullParameter(p0, "");
                        this.IsEnabledMessage.dismissAllowingStateLoss();
                    }
                    int i6 = IsEnabledMessageCompanion + 93;
                    FlutterError = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 4 / 0;
                    }
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator p0) {
                    int i3 = 2 % 2;
                    int i4 = FlutterError + 77;
                    IsEnabledMessageCompanion = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i5 != 0) {
                        Object obj2 = null;
                        obj2.hashCode();
                        throw null;
                    }
                    int i6 = IsEnabledMessageCompanion + 61;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator p0) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 119;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    int i6 = IsEnabledMessageCompanion + 33;
                    FlutterError = i6 % 128;
                    int i7 = i6 % 2;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator p0) {
                    int i3 = 2 % 2;
                    int i4 = IsEnabledMessageCompanion + 37;
                    FlutterError = i4 % 128;
                    int i5 = i4 % 2;
                    Intrinsics.checkNotNullParameter(p0, "");
                    if (i5 == 0) {
                        throw null;
                    }
                    int i6 = FlutterError + 25;
                    IsEnabledMessageCompanion = i6 % 128;
                    int i7 = i6 % 2;
                }
            })) == null) {
                return;
            }
            int i3 = ArtificialStackFrames + 119;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
            listener.start();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPProgressDialog xPProgressDialog = (XPProgressDialog) objArr[0];
        int i = 2 % 2;
        if (xPProgressDialog.WakelockPlusApiCompanion <= 0.0f || xPProgressDialog.ToggleMessageCompanion <= 0.0f) {
            xPProgressDialog.IsEnabledMessage();
            return null;
        }
        int i2 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        xPProgressDialog.IsEnabledMessageCompanion();
        int i4 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static /* synthetic */ void show$default(XPProgressDialog xPProgressDialog, FragmentManager fragmentManager, boolean z, long j, int i, int i2, Object obj) {
        int i3 = 2 % 2;
        if ((i2 & 2) != 0) {
            int i4 = ArtificialStackFrames + 69;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            z = true;
        }
        boolean z2 = z;
        if ((i2 & 4) != 0) {
            int i6 = WakelockPlusApiCompanioncodec2 + 119;
            ArtificialStackFrames = i6 % 128;
            j = i6 % 2 != 0 ? 1L : 0L;
        }
        long j2 = j;
        if ((i2 & 8) != 0) {
            i = R.color.ArtificialStackFrames;
        }
        xPProgressDialog.ColorUtilsCompanion(fragmentManager, z2, j2, i);
    }

    public final void ColorUtilsCompanion(FragmentManager fragmentManager, boolean z, long j, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2;
        int i4 = i3 + 35;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        this.WakelockPlusApi = z;
        this.ToggleMessage = j;
        this.Messages_gKt = i;
        if (fragmentManager != null) {
            int i6 = i3 + 3;
            ArtificialStackFrames = i6 % 128;
            int i7 = i6 % 2;
            show(fragmentManager, "XPProgressDialog");
            if (i7 != 0) {
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager manager, String tag) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(manager, "");
        BackStackRecord backStackRecord = new BackStackRecord(manager);
        Intrinsics.checkNotNullExpressionValue(backStackRecord, "");
        if (isAdded()) {
            return;
        }
        int i2 = ArtificialStackFrames + 71;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            manager.findFragmentByTag("XPProgressDialog");
            throw null;
        }
        if (manager.findFragmentByTag("XPProgressDialog") == null) {
            backStackRecord.ColorUtils(0, this, tag, 1);
            backStackRecord.IsEnabledMessageCompanion();
            int i3 = ArtificialStackFrames + 53;
            WakelockPlusApiCompanioncodec2 = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissNow() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 79;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessageCompanion = 0.0f;
        this.WakelockPlusApiCompanion = 0.0f;
        this.ColorUtilsCompanion = false;
        this.ToggleMessage = 0L;
        this.WakelockPlusApi = true;
        dismissAllowingStateLoss();
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError.ColorUtilsCompanion();
        try {
            super.dismissAllowingStateLoss();
        } catch (IllegalStateException unused) {
        } catch (Exception e) {
            e.getMessage();
        }
        WakelockPlusApiCompanion();
        int i4 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 121;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroyView();
            this.FlutterError.ColorUtilsCompanion();
            WakelockPlusApiCompanion();
        } else {
            super.onDestroyView();
            this.FlutterError.ColorUtilsCompanion();
            WakelockPlusApiCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPProgressDialog xPProgressDialog = (XPProgressDialog) objArr[0];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 121;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            xPProgressDialog.ToggleMessageCompanion = 1.0f;
        } else {
            xPProgressDialog.ToggleMessageCompanion = 0.0f;
        }
        xPProgressDialog.WakelockPlusApiCompanion = 0.0f;
        xPProgressDialog.ColorUtilsCompanion = true;
        int i4 = i2 + 61;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        throw null;
    }

    private void FlutterError(LoginLegacyLoadingViewBinding loginLegacyLoadingViewBinding) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(loginLegacyLoadingViewBinding, "");
        this.ColorUtils = loginLegacyLoadingViewBinding;
        int i4 = WakelockPlusApiCompanioncodec2 + 35;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle savedInstanceState) {
        return (Dialog) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this, savedInstanceState}, -2021034371, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 2021034371, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private LoginLegacyLoadingViewBinding ToggleMessageCompanion() {
        return (LoginLegacyLoadingViewBinding) FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -1147759413, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 1147759416, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, -2048335943, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 2048335944, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private void WakelockPlusApiCompanion() {
        long j;
        int i = 2 % 2;
        int i2 = ArtificialStackFrames;
        int i3 = i2 + 61;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            this.ToggleMessageCompanion = 2.0f;
            this.WakelockPlusApiCompanion = 2.0f;
            this.ColorUtilsCompanion = false;
            j = 1;
        } else {
            this.ToggleMessageCompanion = 0.0f;
            this.WakelockPlusApiCompanion = 0.0f;
            this.ColorUtilsCompanion = false;
            j = 0;
        }
        this.ToggleMessage = j;
        this.WakelockPlusApi = true;
        int i4 = i2 + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils() {
        FlutterError(FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), new Object[]{this}, 1298624509, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -1298624507, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    static {
        int i = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$wxveC66Tvdcmk9jrVhCQmNQH61Q(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPProgressDialog);
        int i4 = WakelockPlusApiCompanioncodec2 + 41;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 80 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$pGyOR2JJfhUgGqJ_tbimXvX3Dn0(XPProgressDialog xPProgressDialog, DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 111;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(xPProgressDialog, f);
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 113;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$_9JMsXXLR3rxkY_NZQhKn3FFtzQ(XPProgressDialog xPProgressDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 77;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(xPProgressDialog);
        if (i3 != 0) {
            int i4 = 35 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 23;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 48 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$WxBnTx3V12VT3L4IKBbqag1H86g(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(function1, obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 83;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ boolean $r8$lambda$BnfKGr9OYjuI33KE6suVJOoo0IU(XPProgressDialog xPProgressDialog, Dialog dialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanioncodec2 + 111;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 != 0) {
            ColorUtilsCompanion(xPProgressDialog, dialog, i);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean zColorUtilsCompanion = ColorUtilsCompanion(xPProgressDialog, dialog, i);
        int i4 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 47 / 0;
        }
        return zColorUtilsCompanion;
    }

    public static /* synthetic */ Unit $r8$lambda$3akbmXpaneFe2AKERQ9KzFpSWYA(Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 101;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ArtificialStackFrames + 55;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
