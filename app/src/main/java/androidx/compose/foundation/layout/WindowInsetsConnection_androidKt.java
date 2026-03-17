package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsetsAnimationController;
import androidx.compose.foundation.layout.SideCalculator;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\t\"\u0014\u0010\b\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/layout/AndroidWindowInsets;", "p0", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "p1", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "ColorUtils", "(Landroidx/compose/foundation/layout/AndroidWindowInsets;ILandroidx/compose/runtime/Composer;)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "IsEnabledMessageCompanion", "D", "ColorUtilsCompanion", "FlutterError", "", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsConnection_androidKt {
    private static final double ColorUtilsCompanion;
    private static final float IsEnabledMessage = ViewConfiguration.getScrollFriction();
    private static final double IsEnabledMessageCompanion;

    public static final NestedScrollConnection ColorUtils(AndroidWindowInsets androidWindowInsets, int i, Composer composer) {
        composer.IsEnabledMessage(-1011341039);
        if (Build.VERSION.SDK_INT < 30) {
            DoNothingNestedScrollConnection doNothingNestedScrollConnection = DoNothingNestedScrollConnection.INSTANCE;
            composer.Messages_gKt();
            return doNothingNestedScrollConnection;
        }
        LayoutDirection layoutDirection = (LayoutDirection) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
        SideCalculator.Companion companion = SideCalculator.IsEnabledMessage;
        SideCalculator sideCalculatorColorUtils = SideCalculator.Companion.ColorUtils(i, layoutDirection);
        View view = (View) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage());
        Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        Object[] objArr = {androidWindowInsets, view, sideCalculatorColorUtils, density};
        composer.IsEnabledMessage(-568225417);
        boolean zIsEnabledMessageCompanion = false;
        for (int i2 = 0; i2 < 4; i2++) {
            zIsEnabledMessageCompanion |= composer.IsEnabledMessageCompanion(objArr[i2]);
        }
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new WindowInsetsNestedScrollConnection(androidWindowInsets, view, sideCalculatorColorUtils, density);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = (WindowInsetsNestedScrollConnection) objICustomTabsCallback_Parcel;
        EffectsKt.IsEnabledMessageCompanion(windowInsetsNestedScrollConnection, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection2 = windowInsetsNestedScrollConnection;
                return new DisposableEffectResult() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public final void dispose() {
                        WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection3 = windowInsetsNestedScrollConnection2;
                        CancellableContinuation<? super WindowInsetsAnimationController> cancellableContinuation = windowInsetsNestedScrollConnection3.ColorUtils;
                        if (cancellableContinuation != null) {
                            cancellableContinuation.FlutterError(null, new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$dispose$1
                                public final void IsEnabledMessageCompanion(Throwable th) {
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(Throwable th) {
                                    IsEnabledMessageCompanion(th);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                        Job job = windowInsetsNestedScrollConnection3.IsEnabledMessage;
                        if (job != null) {
                            job.cancel((CancellationException) null);
                        }
                        WindowInsetsAnimationController windowInsetsAnimationController = windowInsetsNestedScrollConnection3.IsEnabledMessageCompanion;
                        if (windowInsetsAnimationController != null) {
                            windowInsetsAnimationController.finish(!Intrinsics.areEqual(windowInsetsAnimationController.getCurrentInsets(), windowInsetsAnimationController.getHiddenStateInsets()));
                        }
                    }
                };
            }

            {
                super(1);
            }
        }, composer);
        composer.Messages_gKt();
        return windowInsetsNestedScrollConnection;
    }

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        ColorUtilsCompanion = dLog;
        IsEnabledMessageCompanion = dLog - 1.0d;
    }
}
