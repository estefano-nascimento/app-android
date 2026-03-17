package br.com.xpinc.mobile.soma.toast;

import android.view.View;
import android.widget.PopupWindow;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/soma/toast/SomaXpToast;", "", "", "IsEnabledMessage", "()V", "Lkotlin/Function0;", "ColorUtilsCompanion", "Lkotlin/jvm/functions/Function0;", "IsEnabledMessageCompanion", "Landroid/widget/PopupWindow;", "ColorUtils", "Landroid/widget/PopupWindow;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpToast {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private PopupWindow FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public Function0<Unit> IsEnabledMessageCompanion;

    private static final Unit FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 73;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final void ColorUtilsCompanion(SomaXpToast somaXpToast) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 13;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpToast, "");
        somaXpToast.IsEnabledMessage();
        somaXpToast.IsEnabledMessageCompanion.invoke();
        int i4 = IsEnabledMessageCompanion + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private void IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (this.FlutterError.isShowing()) {
            this.FlutterError.dismiss();
            int i4 = FlutterError + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private static /* synthetic */ void ColorUtilsCompanion(SomaXpToast somaXpToast, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtilsCompanion(somaXpToast);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 59;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[Alignment.values().length];
            try {
                iArr[Alignment.IsEnabledMessageCompanion.ordinal()] = 1;
                int i = IsEnabledMessage + 105;
                ColorUtils = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Alignment.IsEnabledMessage.ordinal()] = 2;
                int i4 = ColorUtils + 67;
                IsEnabledMessage = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Alignment.FlutterError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ Unit ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(SomaXpToast somaXpToast, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpToast, view);
        if (i3 != 0) {
            int i4 = 80 / 0;
        }
    }
}
