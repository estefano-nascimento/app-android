package br.com.xp.components;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xp.shared.extensions.ContextExtensionKt;
import br.com.xp.shared.extensions.SpringAnimationType;
import br.com.xp.shared.extensions.ViewExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import br.com.xp.xpviewcomponents.databinding.ViewTooltipXpBinding;
import com.appsamurai.storyly.storylypresenter.storylylayer.x;
import com.dynatrace.android.callback.Callback;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n*\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001a2\b\b\u0002\u0010\u000f\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u001d¢\u0006\u0004\b\u001b\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010!R\"\u0010\u001f\u001a\u00020\"8\u0007@\u0007X\u0086.¢\u0006\u0012\n\u0004\b\u001b\u0010#\u001a\u0004\b$\u0010%\"\u0004\b$\u0010&R\"\u0010)\u001a\u00020\u00178\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b\u000b\u0010'\u001a\u0004\b\u001f\u0010(\"\u0004\b\u000b\u0010 R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0016\u0010$\u001a\u00020\u001d8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b$\u0010+R\u0014\u0010-\u001a\u00020\u001d8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010,"}, d2 = {"Lbr/com/xp/components/XPTooltipView;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/Window;", "", "IsEnabledMessage", "(Landroid/view/Window;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/fragment/app/FragmentManager;", "", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "", "FlutterError", "(FF)V", "", "(I)V", "ColorUtils", "(Ljava/lang/String;)V", "(Landroidx/fragment/app/FragmentManager;)V", "Lbr/com/xp/xpviewcomponents/databinding/ViewTooltipXpBinding;", "Lbr/com/xp/xpviewcomponents/databinding/ViewTooltipXpBinding;", "ColorUtilsCompanion", "()Lbr/com/xp/xpviewcomponents/databinding/ViewTooltipXpBinding;", "(Lbr/com/xp/xpviewcomponents/databinding/ViewTooltipXpBinding;)V", "Ljava/lang/String;", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/Float;", "I", "()I", "Messages_gKt", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTooltipView extends DialogFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private Float FlutterError;
    private int ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public ViewTooltipXpBinding ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Float IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = i | i3 | (~i5);
        int i8 = (~((~i) | i3)) | (~(i | i5));
        int i9 = (~(i5 | (~i3))) | i;
        int i10 = i + i3 + i6 + ((-1069702238) * i2) + (1645725337 * i4);
        int i11 = i10 * i10;
        int i12 = ((i * 2084108943) - 1824784384) + (2084108943 * i3) + (i7 * (-929364622)) + (929364622 * i8) + ((-929364622) * i9) + (1154744320 * i6) + ((-1977090048) * i2) + (448004096 * i4) + (1807155200 * i11);
        int i13 = (i * (-999696423)) + 1136243370 + (i3 * (-999696423)) + (i7 * 830) + (i8 * (-830)) + (i9 * 830) + (i6 * (-999695593)) + (i2 * 636963214) + (i4 * (-1077364033)) + (i11 * 980484096);
        int i14 = i12 + (i13 * i13 * 1287192576);
        return i14 != 1 ? i14 != 2 ? IsEnabledMessage(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    private ViewTooltipXpBinding ColorUtilsCompanion() {
        int i = 2 % 2;
        ViewTooltipXpBinding viewTooltipXpBinding = this.ColorUtils;
        if (viewTooltipXpBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i2 = WakelockPlusApi + 21;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 99;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 27 / 0;
        }
        return viewTooltipXpBinding;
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
    
        r1 = r1 + 7;
        br.com.xp.components.XPTooltipView.WakelockPlusApi = r1 % 128;
        r1 = r1 % 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String ColorUtils() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPTooltipView.ToggleMessageCompanion
            int r2 = r1 + 101
            int r3 = r2 % 128
            br.com.xp.components.XPTooltipView.WakelockPlusApi = r3
            int r2 = r2 % r0
            if (r2 != 0) goto L17
            java.lang.String r2 = r4.IsEnabledMessageCompanion
            r3 = 45
            int r3 = r3 / 0
            if (r2 == 0) goto L23
            goto L1b
        L17:
            java.lang.String r2 = r4.IsEnabledMessageCompanion
            if (r2 == 0) goto L23
        L1b:
            int r1 = r1 + 7
            int r3 = r1 % 128
            br.com.xp.components.XPTooltipView.WakelockPlusApi = r3
            int r1 = r1 % r0
            return r2
        L23:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPTooltipView.ColorUtils():java.lang.String");
    }

    private final int IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Dialog dialog = getDialog();
        Intrinsics.checkNotNull(dialog, "");
        int measuredHeight = ((ConstraintLayout) dialog.findViewById(R.id.ITrustedWebActivityCallbackStub)).getMeasuredHeight();
        int i2 = this.ColorUtilsCompanion;
        if (i2 > measuredHeight) {
            int i3 = WakelockPlusApi + 33;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return i2 - measuredHeight;
        }
        if (measuredHeight > i2) {
            return measuredHeight - i2;
        }
        int i5 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return 0;
    }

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
        dialog.setCancelable(true);
        IsEnabledMessage(dialog.getWindow());
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: br.com.xp.components.XPTooltipView$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 125;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                boolean z$r8$lambda$AtyZoZyhRQizFFllgQx3BJ2l2sY = XPTooltipView.$r8$lambda$AtyZoZyhRQizFFllgQx3BJ2l2sY(dialog, dialogInterface, i2, keyEvent);
                int i6 = ColorUtils + 81;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 57 / 0;
                }
                return z$r8$lambda$AtyZoZyhRQizFFllgQx3BJ2l2sY;
            }
        });
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return dialog;
    }

    private static final boolean FlutterError(Dialog dialog, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(dialog, "");
        if (i == 4) {
            int i3 = ToggleMessageCompanion + 125;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            dialog.dismiss();
        }
        int i5 = WakelockPlusApi + 17;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessage(Window window) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 97 / 0;
            if (window == null) {
                return;
            }
        } else if (window == null) {
            return;
        }
        window.clearFlags(2);
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
        Context context = getContext();
        if (context != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(((Integer) ContextExtensionKt.IsEnabledMessage(new Object[]{context, Integer.valueOf(R.color.ICustomTabsService)}, RxAppBarLayout.ColorUtilsCompanion(), -583054264, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion(), 583054265)).intValue());
            int i4 = ToggleMessageCompanion + 15;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 93;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ColorUtilsCompanion((ViewTooltipXpBinding) ContextExtensionKt.IsEnabledMessageCompanion(activity, R.layout.IPostMessageServiceDefault, p1, true));
        ColorUtilsCompanion().ColorUtils(ColorUtils());
        ConstraintLayout constraintLayout = ColorUtilsCompanion().FlutterError;
        int i4 = WakelockPlusApi + 119;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }

    private static final void ColorUtilsCompanion(XPTooltipView xPTooltipView) {
        float width;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 63;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPTooltipView, "");
        Float f = xPTooltipView.FlutterError;
        if (f != null) {
            int i4 = ToggleMessageCompanion + 25;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            float fFloatValue = f.floatValue();
            xPTooltipView.ColorUtilsCompanion().IsEnabledMessage.setY(((fFloatValue - xPTooltipView.ColorUtilsCompanion().IsEnabledMessage.getHeight()) - xPTooltipView.ColorUtilsCompanion().ColorUtilsCompanion.getHeight()) - xPTooltipView.IsEnabledMessageCompanion());
            xPTooltipView.ColorUtilsCompanion().ColorUtilsCompanion.setY(((fFloatValue - xPTooltipView.ColorUtilsCompanion().ColorUtilsCompanion.getHeight()) - xPTooltipView.getResources().getDimension(R.dimen.ColorUtilsCompanion)) - xPTooltipView.IsEnabledMessageCompanion());
        }
        Float f2 = xPTooltipView.IsEnabledMessage;
        if (f2 != null) {
            float fFloatValue2 = f2.floatValue();
            xPTooltipView.ColorUtilsCompanion().ColorUtilsCompanion.setX(fFloatValue2 - (xPTooltipView.ColorUtilsCompanion().ColorUtilsCompanion.getWidth() / 2));
            CardView cardView = xPTooltipView.ColorUtilsCompanion().IsEnabledMessage;
            if (xPTooltipView.ColorUtilsCompanion().IsEnabledMessage.getWidth() / 2 < fFloatValue2) {
                width = xPTooltipView.ColorUtilsCompanion().IsEnabledMessage.getWidth() / 2;
            } else {
                int i6 = ToggleMessageCompanion + 83;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 2 / 4;
                }
                width = fFloatValue2;
            }
            cardView.setX(fFloatValue2 - width);
        }
        ConstraintLayout constraintLayout = xPTooltipView.ColorUtilsCompanion().FlutterError;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "");
        ViewExtensionsKt.IsEnabledMessage(constraintLayout, 1.0f, SpringAnimationType.ColorUtils);
        ConstraintLayout constraintLayout2 = xPTooltipView.ColorUtilsCompanion().FlutterError;
        Intrinsics.checkNotNullExpressionValue(constraintLayout2, "");
        ViewExtensionsKt.IsEnabledMessage(constraintLayout2, 1.0f, SpringAnimationType.ColorUtilsCompanion);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtilsCompanion().IsEnabledMessage.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: br.com.xp.components.XPTooltipView$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                XPTooltipView.$r8$lambda$h3Rh6SwRPTyNHyXB33WaEI4clRc(this.IsEnabledMessageCompanion);
                if (i4 == 0) {
                    int i5 = 57 / 0;
                }
            }
        });
        ColorUtilsCompanion().FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.XPTooltipView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 29;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                XPTooltipView.m124$r8$lambda$ASEAj7OOCPkm7dCudJK9r8_wwY(this.IsEnabledMessage, view);
                if (i4 != 0) {
                    throw null;
                }
            }
        });
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static final void FlutterError(XPTooltipView xPTooltipView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPTooltipView, "");
        xPTooltipView.dismiss();
        int i4 = WakelockPlusApi + 35;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void show(FragmentManager p0, String p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        BackStackRecord backStackRecord = new BackStackRecord(p0);
        if (!isAdded()) {
            int i2 = WakelockPlusApi + 87;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (p0.findFragmentByTag(p1) == null) {
                backStackRecord.ColorUtils(0, this, p1, 1);
                backStackRecord.IsEnabledMessageCompanion();
            }
        }
        int i4 = ToggleMessageCompanion + 49;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void FlutterError$default(XPTooltipView xPTooltipView, float f, float f2, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 19;
        int i4 = i3 % 128;
        WakelockPlusApi = i4;
        int i5 = i3 % 2;
        if ((i & 2) != 0) {
            int i6 = i4 + 27;
            ToggleMessageCompanion = i6 % 128;
            f2 = i6 % 2 != 0 ? 2.0f : 0.0f;
        }
        xPTooltipView.FlutterError(f, f2);
    }

    public final void FlutterError(float p0, float p1) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        this.IsEnabledMessage = Float.valueOf(p0);
        this.FlutterError = Float.valueOf(p1);
        int i4 = WakelockPlusApi + 29;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        XPTooltipView xPTooltipView = (XPTooltipView) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            xPTooltipView.IsEnabledMessage(str);
            return null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        xPTooltipView.IsEnabledMessage(str);
        int i3 = 55 / 0;
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        XPTooltipView xPTooltipView = (XPTooltipView) objArr[0];
        FragmentManager fragmentManager = (FragmentManager) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(fragmentManager, "");
        xPTooltipView.show(fragmentManager, "XPTooltipView");
        int i4 = ToggleMessageCompanion + 61;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xp/components/XPTooltipView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        XPTooltipView xPTooltipView = (XPTooltipView) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        xPTooltipView.ColorUtilsCompanion = iIntValue;
        if (i3 != 0) {
            return null;
        }
        throw null;
    }

    public final void ColorUtils(String p0) {
        FlutterError(-877479785, x.b.ColorUtilsCompanion(), 877479785, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{this, p0}, x.b.ColorUtilsCompanion());
    }

    public final void ColorUtils(FragmentManager p0) {
        FlutterError(-545947890, x.b.ColorUtilsCompanion(), 545947892, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{this, p0}, x.b.ColorUtilsCompanion());
    }

    private void IsEnabledMessage(String str) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 113;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessageCompanion = str;
        int i4 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private void ColorUtilsCompanion(ViewTooltipXpBinding viewTooltipXpBinding) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewTooltipXpBinding, "");
        this.ColorUtils = viewTooltipXpBinding;
        int i4 = WakelockPlusApi + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void FlutterError(int p0) {
        FlutterError(118865505, x.b.ColorUtilsCompanion(), -118865504, x.b.ColorUtilsCompanion(), x.b.ColorUtilsCompanion(), new Object[]{this, Integer.valueOf(p0)}, x.b.ColorUtilsCompanion());
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(XPTooltipView xPTooltipView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(xPTooltipView);
                Callback.onClick_exit();
                throw null;
            }
            FlutterError(xPTooltipView);
            Callback.onClick_exit();
            int i4 = WakelockPlusApi + 7;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = WakelockPlusApiCompanion + 15;
        ToggleMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$h3Rh6SwRPTyNHyXB33WaEI4clRc(XPTooltipView xPTooltipView) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPTooltipView);
        int i4 = WakelockPlusApi + 31;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 47 / 0;
        }
    }

    public static /* synthetic */ boolean $r8$lambda$AtyZoZyhRQizFFllgQx3BJ2l2sY(Dialog dialog, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 101;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean zFlutterError = FlutterError(dialog, i);
        int i5 = WakelockPlusApi + 9;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return zFlutterError;
    }

    /* JADX INFO: renamed from: $r8$lambda$ASEA-j7OOCPkm7dCudJK9r8_wwY, reason: not valid java name */
    public static /* synthetic */ void m124$r8$lambda$ASEAj7OOCPkm7dCudJK9r8_wwY(XPTooltipView xPTooltipView, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(xPTooltipView, view);
        int i4 = WakelockPlusApi + 109;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
