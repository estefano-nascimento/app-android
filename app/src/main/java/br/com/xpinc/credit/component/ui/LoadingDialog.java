package br.com.xpinc.credit.component.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.credit.component.R;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00132\b\u0010\u000b\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/component/ui/LoadingDialog;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "dismiss", "dismissAllowingStateLoss"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LoadingDialog extends DialogFragment {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        RelativeLayout relativeLayout = new RelativeLayout(getActivity());
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        final Dialog dialog = new Dialog(activity);
        dialog.requestWindowFeature(1);
        dialog.setContentView(relativeLayout);
        dialog.setCancelable(false);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            int i2 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            window2.setLayout(-1, -1);
        }
        Context context = getContext();
        if (context != null) {
            Window window3 = dialog.getWindow();
            if (window3 != null) {
                window3.addFlags(Integer.MIN_VALUE);
                int i4 = IsEnabledMessageCompanion + 101;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
            }
            Window window4 = dialog.getWindow();
            if (window4 != null) {
                int i6 = IsEnabledMessageCompanion + 7;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                window4.setNavigationBarColor(ContextCompat.getColor(context, R.color.IsEnabledMessage));
            }
        }
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: br.com.xpinc.credit.component.ui.LoadingDialog$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i8, KeyEvent keyEvent) {
                int i9 = 2 % 2;
                int i10 = IsEnabledMessage + 113;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                boolean zIsEnabledMessageCompanion = LoadingDialog.IsEnabledMessageCompanion(this.FlutterError, dialog, i8);
                int i12 = ColorUtils + 35;
                IsEnabledMessage = i12 % 128;
                if (i12 % 2 == 0) {
                    return zIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        return dialog;
    }

    private static final boolean ColorUtils(LoadingDialog loadingDialog, Dialog dialog, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(loadingDialog, "");
        Intrinsics.checkNotNullParameter(dialog, "");
        if (i == 4) {
            int i5 = IsEnabledMessage + 1;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            FragmentActivity activity = loadingDialog.getActivity();
            if (activity != null) {
                activity.finish();
            }
            dialog.dismiss();
            int i7 = IsEnabledMessage + 63;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 5 % 4;
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        View viewInflate = p0.inflate(R.layout.ColorUtilsCompanion, p1, true);
        int i4 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.component.ui.LoadingDialog$show$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<String> {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        public final String IsEnabledMessageCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Class cls = (Class) this.receiver;
            if (i3 != 0) {
                return cls.getName();
            }
            cls.getName();
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ String invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 91;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i4 = ColorUtilsCompanion + 13;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return strIsEnabledMessageCompanion;
        }

        AnonymousClass2(Object obj) {
            super(0, obj, Class.class, "getName", "getName()Ljava/lang/String;", 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BackStackRecord backStackRecord = new BackStackRecord(p0);
        if (!isAdded() && p0.findFragmentByTag(new AnonymousClass2(getClass()).toString()) == null) {
            int i2 = IsEnabledMessage + 43;
            IsEnabledMessageCompanion = i2 % 128;
            backStackRecord.ColorUtils(0, i2 % 2 == 0 ? this : this, p1, 1);
            backStackRecord.IsEnabledMessageCompanion();
        }
        int i3 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.component.ui.LoadingDialog$dismiss$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<String> {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;

        public final String FlutterError() {
            String name;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 119;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                name = ((Class) this.receiver).getName();
                int i3 = 29 / 0;
            } else {
                name = ((Class) this.receiver).getName();
            }
            int i4 = IsEnabledMessageCompanion + 25;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return name;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ String invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 31;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            String strFlutterError = FlutterError();
            int i4 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return strFlutterError;
        }

        AnonymousClass1(Object obj) {
            super(0, obj, Class.class, "getName", "getName()Ljava/lang/String;", 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                super.dismissAllowingStateLoss();
                int i3 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                return;
            }
            super.dismissAllowingStateLoss();
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Exception e) {
            new AnonymousClass1(getClass());
            e.getMessage();
        }
    }

    /* JADX INFO: renamed from: br.com.xpinc.credit.component.ui.LoadingDialog$dismissAllowingStateLoss$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    final /* synthetic */ class C03431 extends FunctionReferenceImpl implements Function0<String> {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        public final String IsEnabledMessage() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                ((Class) this.receiver).getName();
                throw null;
            }
            String name = ((Class) this.receiver).getName();
            int i3 = ColorUtils + 113;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return name;
            }
            throw null;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ String invoke() {
            String strIsEnabledMessage;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 11;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                strIsEnabledMessage = IsEnabledMessage();
                int i3 = 69 / 0;
            } else {
                strIsEnabledMessage = IsEnabledMessage();
            }
            int i4 = ColorUtils + 5;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return strIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        C03431(Object obj) {
            super(0, obj, Class.class, "getName", "getName()Ljava/lang/String;", 0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismissAllowingStateLoss() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        try {
            super.dismissAllowingStateLoss();
            int i4 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Exception e) {
            new C03431(getClass());
            e.getMessage();
        }
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(LoadingDialog loadingDialog, Dialog dialog, int i) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return ColorUtils(loadingDialog, dialog, i);
        }
        ColorUtils(loadingDialog, dialog, i);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
