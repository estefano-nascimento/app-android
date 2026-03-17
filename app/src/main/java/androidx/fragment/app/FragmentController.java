package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentController {
    private final FragmentHostCallback<?> ColorUtilsCompanion;

    public static FragmentController FlutterError(FragmentHostCallback<?> fragmentHostCallback) {
        return new FragmentController((FragmentHostCallback) Preconditions.IsEnabledMessageCompanion(fragmentHostCallback, "callbacks == null"));
    }

    private FragmentController(FragmentHostCallback<?> fragmentHostCallback) {
        this.ColorUtilsCompanion = fragmentHostCallback;
    }

    public final FragmentManager Messages_gKt() {
        return this.ColorUtilsCompanion.getFlutterError();
    }

    public final void IsEnabledMessageCompanion(Fragment fragment) {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        FragmentHostCallback<?> fragmentHostCallback = this.ColorUtilsCompanion;
        flutterError.IsEnabledMessage(fragmentHostCallback, fragmentHostCallback, (Fragment) null);
    }

    public final View IsEnabledMessage(View view, String str, Context context, AttributeSet attributeSet) {
        return this.ColorUtilsCompanion.getFlutterError().WakelockPlusApiCompanionExternalSyntheticLambda1.onCreateView(view, str, context, attributeSet);
    }

    public final void WakelockPlusApi() {
        this.ColorUtilsCompanion.getFlutterError().ICustomTabsServiceDefault();
    }

    public final void FlutterError() {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        flutterError.ICustomTabsCallbackStub = false;
        flutterError.ICustomTabsCallbackStubProxy = false;
        flutterError._CREATION.IsEnabledMessageCompanion = false;
        flutterError.ColorUtils(1);
    }

    public final void ColorUtils() {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        flutterError.ICustomTabsCallbackStub = false;
        flutterError.ICustomTabsCallbackStubProxy = false;
        flutterError._CREATION.IsEnabledMessageCompanion = false;
        flutterError.ColorUtils(4);
    }

    public final void WakelockPlusApiCompanion() {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        flutterError.ICustomTabsCallbackStub = false;
        flutterError.ICustomTabsCallbackStubProxy = false;
        flutterError._CREATION.IsEnabledMessageCompanion = false;
        flutterError.ColorUtils(5);
    }

    public final void ColorUtilsCompanion() {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        flutterError.ICustomTabsCallbackStub = false;
        flutterError.ICustomTabsCallbackStubProxy = false;
        flutterError._CREATION.IsEnabledMessageCompanion = false;
        flutterError.ColorUtils(7);
    }

    public final void IsEnabledMessageCompanion() {
        this.ColorUtilsCompanion.getFlutterError().ColorUtils(5);
    }

    public final void ToggleMessage() {
        FragmentManager flutterError = this.ColorUtilsCompanion.getFlutterError();
        flutterError.ICustomTabsCallbackStubProxy = true;
        flutterError._CREATION.IsEnabledMessageCompanion = true;
        flutterError.ColorUtils(4);
    }

    public final void IsEnabledMessage() {
        this.ColorUtilsCompanion.getFlutterError().WakelockPlusApiCompanion();
    }

    public final boolean FlutterError(MenuItem menuItem) {
        return this.ColorUtilsCompanion.getFlutterError().ColorUtils(menuItem);
    }

    public final boolean ToggleMessageCompanion() {
        return this.ColorUtilsCompanion.getFlutterError().FlutterError(true);
    }
}
