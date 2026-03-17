package androidx.compose.foundation.layout;

import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.graphics.Insets;
import androidx.core.view.DisplayCutoutCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 22\u00020\u0001:\u00012B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u000b\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0017\u0010\u000f\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\t\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00148\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u000b\u0010\u0017R\u001a\u0010\u001a\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u000e\u001a\u0004\b\t\u0010\u0010R\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001a\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0013R\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u001a\u0010 \u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u000e\u001a\u0004\b\u001e\u0010\u0010R\u001a\u0010!\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0014\u0010\u001b\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0013R\u001a\u0010\"\u001a\u00020#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0015\u0010&R\u001a\u0010\u0019\u001a\u00020#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b'\u0010%\u001a\u0004\b\r\u0010&R\u001a\u0010\u001f\u001a\u00020#8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010%\u001a\u0004\b \u0010&R\u001a\u0010)\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b)\u0010\u000e\u001a\u0004\b\u001b\u0010\u0010R\u0014\u0010(\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0013R\u001a\u0010$\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b\"\u0010\u0010R\u0014\u0010'\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b,\u0010\u0013R\u001a\u0010*\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R\u0014\u0010,\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b.\u0010\u000eR\u0014\u0010.\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0013R\u001a\u0010/\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b0\u0010\u0013\u001a\u0004\b\u001f\u00101"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder;", "", "Landroidx/core/view/WindowInsetsCompat;", "p0", "Landroid/view/View;", "p1", "<init>", "(Landroidx/core/view/WindowInsetsCompat;Landroid/view/View;)V", "", "ColorUtilsCompanion", "I", "IsEnabledMessage", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "WakelockPlusApiCompanion", "Landroidx/compose/foundation/layout/AndroidWindowInsets;", "ColorUtils", "()Landroidx/compose/foundation/layout/AndroidWindowInsets;", "Landroidx/compose/foundation/layout/ValueInsets;", "Messages_gKt", "Landroidx/compose/foundation/layout/ValueInsets;", "", "WakelockPlusApi", "Z", "()Z", "FlutterError", "WakelockPlusApiCompanionExternalSyntheticLambda1", "IsEnabledMessageCompanion", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/foundation/layout/InsetsListener;", "Landroidx/compose/foundation/layout/InsetsListener;", "ToggleMessageCompanion", "WakelockPlusApiCodec", "ToggleMessage", "ArtificialStackFrames", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/foundation/layout/WindowInsets;", "_BOUNDARY", "Landroidx/compose/foundation/layout/WindowInsets;", "()Landroidx/compose/foundation/layout/WindowInsets;", "ICustomTabsCallback", "CoroutineDebuggingKt", "ICustomTabsCallbackDefault", "_CREATION", "ICustomTabsCallback_Parcel", "ICustomTabsCallbackStub", "ICustomTabsCallbackStubProxy", "ICustomTabsServiceDefault", "ICustomTabsService", "ICustomTabsService_Parcel", "()Landroidx/compose/foundation/layout/ValueInsets;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class WindowInsetsHolder {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final WeakHashMap<View, WindowInsetsHolder> ToggleMessage = new WeakHashMap<>();
    private static boolean ToggleMessageCompanion;
    private final AndroidWindowInsets ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final ValueInsets Messages_gKt;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final WindowInsets WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final ValueInsets WakelockPlusApi;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final WindowInsets WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final AndroidWindowInsets ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final ValueInsets ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final AndroidWindowInsets _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final AndroidWindowInsets _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final ValueInsets ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final AndroidWindowInsets ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private final ValueInsets ICustomTabsService;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final InsetsListener ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ValueInsets ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final boolean FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final AndroidWindowInsets ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final AndroidWindowInsets ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final ValueInsets WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final AndroidWindowInsets IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AndroidWindowInsets WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final WindowInsets WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final ValueInsets CoroutineDebuggingKt;

    private WindowInsetsHolder(WindowInsetsCompat windowInsetsCompat, View view) {
        DisplayCutoutCompat displayCutoutCompatColorUtilsCompanion;
        Insets insetsIsEnabledMessageCompanion;
        this.ColorUtils = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.IsEnabledMessageCompanion(), "captionBar");
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.ColorUtilsCompanion(), "displayCutout");
        this.IsEnabledMessageCompanion = androidWindowInsetsIsEnabledMessageCompanion;
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion2 = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.ColorUtils(), "ime");
        this.WakelockPlusApiCompanion = androidWindowInsetsIsEnabledMessageCompanion2;
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion3 = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.IsEnabledMessage(), "mandatorySystemGestures");
        this.ToggleMessage = androidWindowInsetsIsEnabledMessageCompanion3;
        this.ArtificialStackFrames = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.FlutterError(), "navigationBars");
        this.ICustomTabsCallbackDefault = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.WakelockPlusApi(), "statusBars");
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion4 = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.Messages_gKt(), "systemBars");
        this._BOUNDARY = androidWindowInsetsIsEnabledMessageCompanion4;
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion5 = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.ToggleMessage(), "systemGestures");
        this._CREATION = androidWindowInsetsIsEnabledMessageCompanion5;
        AndroidWindowInsets androidWindowInsetsIsEnabledMessageCompanion6 = Companion.IsEnabledMessageCompanion(windowInsetsCompat, WindowInsetsCompat.Type.WakelockPlusApiCompanion(), "tappableElement");
        this.ICustomTabsCallbackStub = androidWindowInsetsIsEnabledMessageCompanion6;
        ValueInsets valueInsetsColorUtilsCompanion = WindowInsets_androidKt.ColorUtilsCompanion((windowInsetsCompat == null || (displayCutoutCompatColorUtilsCompanion = windowInsetsCompat.ColorUtilsCompanion()) == null || (insetsIsEnabledMessageCompanion = displayCutoutCompatColorUtilsCompanion.IsEnabledMessageCompanion()) == null) ? Insets.ColorUtilsCompanion : insetsIsEnabledMessageCompanion, "waterfall");
        this.ICustomTabsService = valueInsetsColorUtilsCompanion;
        WindowInsets windowInsetsFlutterError = WindowInsetsKt.FlutterError(WindowInsetsKt.FlutterError(androidWindowInsetsIsEnabledMessageCompanion4, androidWindowInsetsIsEnabledMessageCompanion2), androidWindowInsetsIsEnabledMessageCompanion);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = windowInsetsFlutterError;
        WindowInsets windowInsetsFlutterError2 = WindowInsetsKt.FlutterError(WindowInsetsKt.FlutterError(WindowInsetsKt.FlutterError(androidWindowInsetsIsEnabledMessageCompanion6, androidWindowInsetsIsEnabledMessageCompanion3), androidWindowInsetsIsEnabledMessageCompanion5), valueInsetsColorUtilsCompanion);
        this.WakelockPlusApiCodec = windowInsetsFlutterError2;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = WindowInsetsKt.FlutterError(windowInsetsFlutterError, windowInsetsFlutterError2);
        this.ColorUtilsCompanion = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.IsEnabledMessageCompanion(), "captionBarIgnoringVisibility");
        this.WakelockPlusApiCompanioncodec2 = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.FlutterError(), "navigationBarsIgnoringVisibility");
        this.CoroutineDebuggingKt = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.WakelockPlusApi(), "statusBarsIgnoringVisibility");
        this.ICustomTabsCallback = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.Messages_gKt(), "systemBarsIgnoringVisibility");
        this.ICustomTabsServiceDefault = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.WakelockPlusApiCompanion(), "tappableElementIgnoringVisibility");
        this.WakelockPlusApi = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.ColorUtils(), "imeAnimationTarget");
        this.Messages_gKt = Companion.ColorUtils(windowInsetsCompat, WindowInsetsCompat.Type.ColorUtils(), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(androidx.compose.ui.R.id.IEngagementSignalsCallback_Parcel) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.FlutterError = bool != null ? bool.booleanValue() : true;
        this.ToggleMessageCompanion = new InsetsListener(this);
    }

    public static /* synthetic */ void ColorUtilsCompanion(WindowInsetsHolder windowInsetsHolder, WindowInsetsCompat windowInsetsCompat) {
        if (ToggleMessageCompanion) {
            android.view.WindowInsets windowInsetsArtificialStackFrames = windowInsetsCompat.ArtificialStackFrames();
            Intrinsics.checkNotNull(windowInsetsArtificialStackFrames);
            windowInsetsCompat = WindowInsetsCompat.ColorUtilsCompanion(windowInsetsArtificialStackFrames);
        }
        windowInsetsHolder.ColorUtils.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.WakelockPlusApiCompanion.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.IsEnabledMessageCompanion.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.ArtificialStackFrames.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.ICustomTabsCallbackDefault.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder._BOUNDARY.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder._CREATION.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.ICustomTabsCallbackStub.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.ToggleMessage.IsEnabledMessageCompanion(windowInsetsCompat, 0);
        windowInsetsHolder.ColorUtilsCompanion.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.FlutterError(WindowInsetsCompat.Type.IsEnabledMessageCompanion())));
        windowInsetsHolder.WakelockPlusApiCompanioncodec2.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.FlutterError(WindowInsetsCompat.Type.FlutterError())));
        windowInsetsHolder.CoroutineDebuggingKt.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.FlutterError(WindowInsetsCompat.Type.WakelockPlusApi())));
        windowInsetsHolder.ICustomTabsCallback.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.FlutterError(WindowInsetsCompat.Type.Messages_gKt())));
        windowInsetsHolder.ICustomTabsServiceDefault.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(windowInsetsCompat.FlutterError(WindowInsetsCompat.Type.WakelockPlusApiCompanion())));
        DisplayCutoutCompat displayCutoutCompatColorUtilsCompanion = windowInsetsCompat.ColorUtilsCompanion();
        if (displayCutoutCompatColorUtilsCompanion != null) {
            windowInsetsHolder.ICustomTabsService.ColorUtilsCompanion(WindowInsets_androidKt.ColorUtilsCompanion(displayCutoutCompatColorUtilsCompanion.IsEnabledMessageCompanion()));
        }
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot.Companion.ColorUtils();
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsHolder$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "ColorUtilsCompanion", "(Landroidx/compose/runtime/Composer;)Landroidx/compose/foundation/layout/WindowInsetsHolder;", "Landroid/view/View;", "p0", "ColorUtils", "(Landroid/view/View;)Landroidx/compose/foundation/layout/WindowInsetsHolder;", "", "ToggleMessageCompanion", "Z", "IsEnabledMessage", "Ljava/util/WeakHashMap;", "ToggleMessage", "Ljava/util/WeakHashMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static WindowInsetsHolder ColorUtilsCompanion(Composer composer) {
            composer.IsEnabledMessage(-1366542614);
            final View view = (View) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.ToggleMessage());
            final WindowInsetsHolder windowInsetsHolderColorUtils = ColorUtils(view);
            EffectsKt.IsEnabledMessageCompanion(windowInsetsHolderColorUtils, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    WindowInsetsHolder windowInsetsHolder = windowInsetsHolderColorUtils;
                    View view2 = view;
                    if (windowInsetsHolder.IsEnabledMessage == 0) {
                        ViewCompat.ColorUtilsCompanion(view2, (OnApplyWindowInsetsListener) windowInsetsHolder.ToggleMessageCompanion);
                        if (view2.isAttachedToWindow()) {
                            view2.requestApplyInsets();
                        }
                        view2.addOnAttachStateChangeListener(windowInsetsHolder.ToggleMessageCompanion);
                        ViewCompat.ColorUtilsCompanion(view2, (WindowInsetsAnimationCompat.Callback) windowInsetsHolder.ToggleMessageCompanion);
                    }
                    windowInsetsHolder.IsEnabledMessage++;
                    final WindowInsetsHolder windowInsetsHolder2 = windowInsetsHolderColorUtils;
                    final View view3 = view;
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.layout.WindowInsetsHolder$Companion$current$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public final void dispose() {
                            WindowInsetsHolder windowInsetsHolder3 = windowInsetsHolder2;
                            View view4 = view3;
                            int i = windowInsetsHolder3.IsEnabledMessage - 1;
                            windowInsetsHolder3.IsEnabledMessage = i;
                            if (i == 0) {
                                ViewCompat.ColorUtilsCompanion(view4, (OnApplyWindowInsetsListener) null);
                                ViewCompat.ColorUtilsCompanion(view4, (WindowInsetsAnimationCompat.Callback) null);
                                view4.removeOnAttachStateChangeListener(windowInsetsHolder3.ToggleMessageCompanion);
                            }
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            }, composer);
            composer.Messages_gKt();
            return windowInsetsHolderColorUtils;
        }

        private static WindowInsetsHolder ColorUtils(View p0) {
            WindowInsetsHolder windowInsetsHolder;
            synchronized (WindowInsetsHolder.ToggleMessage) {
                WeakHashMap weakHashMap = WindowInsetsHolder.ToggleMessage;
                Object obj = weakHashMap.get(p0);
                Object obj2 = obj;
                if (obj == null) {
                    WindowInsetsHolder windowInsetsHolder2 = new WindowInsetsHolder(null, p0, false ? 1 : 0);
                    weakHashMap.put(p0, windowInsetsHolder2);
                    obj2 = windowInsetsHolder2;
                }
                windowInsetsHolder = (WindowInsetsHolder) obj2;
            }
            return windowInsetsHolder;
        }

        public static final /* synthetic */ AndroidWindowInsets IsEnabledMessageCompanion(WindowInsetsCompat windowInsetsCompat, int i, String str) {
            AndroidWindowInsets androidWindowInsets = new AndroidWindowInsets(i, str);
            if (windowInsetsCompat != null) {
                androidWindowInsets.IsEnabledMessageCompanion(windowInsetsCompat, i);
            }
            return androidWindowInsets;
        }

        public static final /* synthetic */ ValueInsets ColorUtils(WindowInsetsCompat windowInsetsCompat, int i, String str) {
            Insets insetsFlutterError;
            if (windowInsetsCompat == null || (insetsFlutterError = windowInsetsCompat.FlutterError(i)) == null) {
                insetsFlutterError = Insets.ColorUtilsCompanion;
            }
            return WindowInsets_androidKt.ColorUtilsCompanion(insetsFlutterError, str);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from getter */
    public final ValueInsets getICustomTabsService() {
        return this.ICustomTabsService;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from getter */
    public final AndroidWindowInsets get_CREATION() {
        return this._CREATION;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from getter */
    public final AndroidWindowInsets get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final AndroidWindowInsets getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final WindowInsets getWakelockPlusApiCodec() {
        return this.WakelockPlusApiCodec;
    }

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final WindowInsets getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final WindowInsets getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    /* JADX INFO: renamed from: Messages_gKt, reason: from getter */
    public final AndroidWindowInsets getArtificialStackFrames() {
        return this.ArtificialStackFrames;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final AndroidWindowInsets getToggleMessage() {
        return this.ToggleMessage;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final AndroidWindowInsets getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final AndroidWindowInsets getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final boolean getFlutterError() {
        return this.FlutterError;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final AndroidWindowInsets getColorUtils() {
        return this.ColorUtils;
    }

    public /* synthetic */ WindowInsetsHolder(WindowInsetsCompat windowInsetsCompat, View view, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowInsetsCompat, view);
    }
}
