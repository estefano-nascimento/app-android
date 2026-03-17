package br.com.xpinc.termspolicy.ui.extensions;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import br.com.xpinc.termspolicy.ui.base.LoadingStateButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u001aD\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\f*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\r"}, d2 = {"Landroid/view/View;", "Landroid/view/LayoutInflater;", "p0", "", "p1", "p2", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "p3", "IsEnabledMessageCompanion", "(Landroid/view/View;Landroid/view/LayoutInflater;IILkotlin/jvm/functions/Function1;)I", "Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton;", "(Landroid/view/View;)Lbr/com/xpinc/termspolicy/ui/base/LoadingStateButton;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    private static final Unit IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(view, "");
        int i3 = 23 / 0;
        return Unit.INSTANCE;
    }

    public static final int IsEnabledMessageCompanion(View view, LayoutInflater layoutInflater, int i, int i2, Function1<? super View, Unit> function1) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion + 33;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(layoutInflater, "");
        Intrinsics.checkNotNullParameter(function1, "");
        View viewInflate = layoutInflater.inflate(i2, (ViewGroup) null);
        int iGenerateViewId = View.generateViewId();
        viewInflate.setId(iGenerateViewId);
        ((ViewGroup) view.findViewById(i)).addView(viewInflate);
        function1.invoke(viewInflate);
        int i6 = IsEnabledMessage + 61;
        ColorUtilsCompanion = i6 % 128;
        int i7 = i6 % 2;
        return iGenerateViewId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final LoadingStateButton IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            boolean z = view instanceof LoadingStateButton;
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        if (!(view instanceof LoadingStateButton)) {
            return null;
        }
        LoadingStateButton loadingStateButton = (LoadingStateButton) view;
        int i3 = IsEnabledMessage + 77;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return loadingStateButton;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(view);
        if (i3 != 0) {
            int i4 = 59 / 0;
        }
        return unitIsEnabledMessage;
    }
}
