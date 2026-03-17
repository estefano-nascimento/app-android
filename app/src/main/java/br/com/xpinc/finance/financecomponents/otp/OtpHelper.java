package br.com.xpinc.finance.financecomponents.otp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.finance.financecomponents.view.OtpBottomSheetDismissListener;
import br.com.xpinc.finance.financecomponents.view.OtpBottomSheetFragment;
import br.com.xpinc.mobile.transactionauth.otp.OtpDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeConstructor;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\f\u0010\rR\u0011\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/otp/OtpHelper;", "", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "Lkotlin/Function0;", "", "ColorUtils", "(Lkotlin/jvm/functions/Function0;)V", "", "p1", "IsEnabledMessageCompanion", "(JLkotlin/jvm/functions/Function0;)V", "Landroidx/appcompat/app/AppCompatActivity;", "FlutterError", "Landroidx/fragment/app/FragmentManager;", "ColorUtilsCompanion", "Landroidx/fragment/app/FragmentManager;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OtpHelper {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AppCompatActivity FlutterError;
    private final FragmentManager ColorUtilsCompanion;

    public OtpHelper(AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        this.FlutterError = appCompatActivity;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "");
        this.ColorUtilsCompanion = supportFragmentManager;
    }

    public final void ColorUtils(Function0<Unit> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Object[] objArr = {new OtpDialog(this.FlutterError, 0L, 2, null), this.ColorUtilsCompanion, p0};
        int iColorUtils = ErrorTypeConstructor.ColorUtils();
        OtpDialog.ColorUtils(740591608, -740591608, ErrorTypeConstructor.ColorUtils(), ErrorTypeConstructor.ColorUtils(), objArr, ErrorTypeConstructor.ColorUtils(), iColorUtils);
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public final void IsEnabledMessageCompanion(long p0, final Function0<Unit> p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p1, "");
        OtpBottomSheetFragment.Companion companion = OtpBottomSheetFragment.INSTANCE;
        OtpBottomSheetFragment otpBottomSheetFragmentIsEnabledMessageCompanion = OtpBottomSheetFragment.Companion.IsEnabledMessageCompanion(p0);
        otpBottomSheetFragmentIsEnabledMessageCompanion.IsEnabledMessage(new OtpBottomSheetDismissListener() { // from class: br.com.xpinc.finance.financecomponents.otp.OtpHelper$showBottomSheetDialog$1$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.finance.financecomponents.view.OtpBottomSheetDismissListener
            public final void ColorUtilsCompanion(boolean p02) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 113;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                if (p02) {
                    int i6 = i4 + 123;
                    IsEnabledMessage = i6 % 128;
                    if (i6 % 2 != 0) {
                        p1.invoke();
                    } else {
                        p1.invoke();
                        throw null;
                    }
                }
            }
        });
        otpBottomSheetFragmentIsEnabledMessageCompanion.show(this.ColorUtilsCompanion, otpBottomSheetFragmentIsEnabledMessageCompanion.getTag());
        int i2 = IsEnabledMessageCompanion + 27;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }
}
