package androidx.compose.ui.platform;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.autofill.Autofill;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a2\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\"\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0007¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\n8GX\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\f\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\n8GX\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\f\" \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00130\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\f\u001a\u0004\b\b\u0010\u000e\" \u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0011\u0010\u000e\" \u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u000f\u0010\u000e\" \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u0014\u0010\u000e\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\n8GX\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\f\" \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\f\u001a\u0004\b\u001c\u0010\u000e\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001f0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\f\u001a\u0004\b\u001e\u0010\u000e\" \u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010\f\u001a\u0004\b\u001a\u0010\u000e\"\"\u0010$\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010#0\n8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\"\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\"\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b\u0018\u0010\u000e\"\"\u0010(\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010'0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b$\u0010\f\u001a\u0004\b!\u0010\u000e\" \u0010!\u001a\b\u0012\u0004\u0012\u00020)0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b(\u0010\f\u001a\u0004\b\"\u0010\u000e\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00020\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b*\u0010\f\" \u0010-\u001a\b\u0012\u0004\u0012\u00020,0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b-\u0010\f\u001a\u0004\b$\u0010\u000e\" \u0010/\u001a\b\u0012\u0004\u0012\u00020.0\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b+\u0010\f\u001a\u0004\b(\u0010\u000e"}, d2 = {"Landroidx/compose/ui/node/Owner;", "p0", "Landroidx/compose/ui/platform/UriHandler;", "p1", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "p2", "ColorUtils", "(Landroidx/compose/ui/node/Owner;Landroidx/compose/ui/platform/UriHandler;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/platform/AccessibilityManager;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "ColorUtilsCompanion", "Landroidx/compose/ui/autofill/Autofill;", "IsEnabledMessage", "Landroidx/compose/ui/autofill/AutofillTree;", "Landroidx/compose/ui/platform/ClipboardManager;", "FlutterError", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/focus/FocusManager;", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "WakelockPlusApi", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "Messages_gKt", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "ToggleMessage", "Landroidx/compose/ui/input/InputModeManager;", "Landroidx/compose/ui/unit/LayoutDirection;", "ArtificialStackFrames", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/input/pointer/PointerIconService;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "WakelockPlusApiCodec", "Landroidx/compose/ui/text/input/TextInputService;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/platform/TextToolbar;", "_BOUNDARY", "_CREATION", "Landroidx/compose/ui/platform/ViewConfiguration;", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/platform/WindowInfo;", "ICustomTabsCallback"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class CompositionLocalsKt {
    private static final ProvidableCompositionLocal<AccessibilityManager> ColorUtils = CompositionLocalKt.IsEnabledMessage(new Function0<AccessibilityManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAccessibilityManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final AccessibilityManager invoke() {
            return null;
        }
    });
    private static final ProvidableCompositionLocal<Autofill> IsEnabledMessage = CompositionLocalKt.IsEnabledMessage(new Function0<Autofill>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAutofill$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Autofill invoke() {
            return null;
        }
    });
    private static final ProvidableCompositionLocal<AutofillTree> IsEnabledMessageCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<AutofillTree>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalAutofillTree$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final AutofillTree invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalAutofillTree");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<ClipboardManager> FlutterError = CompositionLocalKt.IsEnabledMessage(new Function0<ClipboardManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalClipboardManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final ClipboardManager invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalClipboardManager");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<Density> ColorUtilsCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<Density>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalDensity$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final Density invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalDensity");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<FocusManager> WakelockPlusApiCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<FocusManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFocusManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final FocusManager invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalFocusManager");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<Font.ResourceLoader> ToggleMessageCompanion = CompositionLocalKt.IsEnabledMessage(new Function0<Font.ResourceLoader>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFontLoader$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final Font.ResourceLoader invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalFontLoader");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<FontFamily.Resolver> WakelockPlusApi = CompositionLocalKt.IsEnabledMessage(new Function0<FontFamily.Resolver>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalFontFamilyResolver$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final FontFamily.Resolver invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalFontFamilyResolver");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<HapticFeedback> ToggleMessage = CompositionLocalKt.IsEnabledMessage(new Function0<HapticFeedback>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalHapticFeedback$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
        public final HapticFeedback invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalHapticFeedback");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<InputModeManager> Messages_gKt = CompositionLocalKt.IsEnabledMessage(new Function0<InputModeManager>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalInputModeManager$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final InputModeManager invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalInputManager");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<LayoutDirection> ArtificialStackFrames = CompositionLocalKt.IsEnabledMessage(new Function0<LayoutDirection>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalLayoutDirection$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final LayoutDirection invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalLayoutDirection");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<TextInputService> WakelockPlusApiCompanionExternalSyntheticLambda1 = CompositionLocalKt.IsEnabledMessage(new Function0<TextInputService>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalTextInputService$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final TextInputService invoke() {
            return null;
        }
    });
    private static final ProvidableCompositionLocal<SoftwareKeyboardController> WakelockPlusApiCodec = CompositionLocalKt.IsEnabledMessage(new Function0<SoftwareKeyboardController>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalSoftwareKeyboardController$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final SoftwareKeyboardController invoke() {
            return null;
        }
    });
    private static final ProvidableCompositionLocal<TextToolbar> WakelockPlusApiCompanionExternalSyntheticLambda0 = CompositionLocalKt.IsEnabledMessage(new Function0<TextToolbar>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalTextToolbar$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final TextToolbar invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalTextToolbar");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<UriHandler> _BOUNDARY = CompositionLocalKt.IsEnabledMessage(new Function0<UriHandler>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalUriHandler$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
        public final UriHandler invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalUriHandler");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<ViewConfiguration> ICustomTabsCallbackDefault = CompositionLocalKt.IsEnabledMessage(new Function0<ViewConfiguration>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalViewConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final ViewConfiguration invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalViewConfiguration");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<WindowInfo> _CREATION = CompositionLocalKt.IsEnabledMessage(new Function0<WindowInfo>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalWindowInfo$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
        public final WindowInfo invoke() {
            CompositionLocalsKt.IsEnabledMessageCompanion("LocalWindowInfo");
            throw new KotlinNothingValueException();
        }
    });
    private static final ProvidableCompositionLocal<PointerIconService> WakelockPlusApiCompanioncodec2 = CompositionLocalKt.IsEnabledMessage(new Function0<PointerIconService>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$LocalPointerIconService$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final PointerIconService invoke() {
            return null;
        }
    });

    public static final void ColorUtils(final Owner owner, final UriHandler uriHandler, Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        final Function2<? super Composer, ? super Integer, Unit> function22;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(874662829);
        if ((i & 14) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(owner) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(uriHandler) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            function22 = function2;
            composer2 = composerFlutterError;
            CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ColorUtils, owner.getWakelockPlusApiCompanion(), true), new ProvidedValue(IsEnabledMessage, owner.IsEnabledMessage(), true), new ProvidedValue(IsEnabledMessageCompanion, owner.getMessages_gKt(), true), new ProvidedValue(FlutterError, owner.getArtificialStackFrames(), true), new ProvidedValue(ColorUtilsCompanion, owner.getWakelockPlusApiCompanioncodec2(), true), new ProvidedValue(WakelockPlusApiCompanion, owner.get_CREATION(), true), new ProvidedValue(ToggleMessageCompanion, owner.getICustomTabsCallback_Parcel(), false), new ProvidedValue(WakelockPlusApi, owner.Messages_gKt(), false), new ProvidedValue(ToggleMessage, owner.getICustomTabsService_Parcel(), true), new ProvidedValue(Messages_gKt, owner.WakelockPlusApiCompanionExternalSyntheticLambda1(), true), new ProvidedValue(ArtificialStackFrames, owner.WakelockPlusApiCodec(), true), new ProvidedValue(WakelockPlusApiCompanionExternalSyntheticLambda1, owner.getMediaBrowserCompatConnectionCallback(), true), new ProvidedValue(WakelockPlusApiCodec, owner.getMediaBrowserCompatApi21Impl(), true), new ProvidedValue(WakelockPlusApiCompanionExternalSyntheticLambda0, owner.getAudioAttributesImplBaseParcelizer(), true), new ProvidedValue(_BOUNDARY, uriHandler, true), new ProvidedValue(ICustomTabsCallbackDefault, owner.getMediaBrowserCompatConnectionCallbackConnectionCallbackApi21(), true), new ProvidedValue(_CREATION, owner.ICustomTabsCallbackStub(), true), new ProvidedValue(WakelockPlusApiCompanioncodec2, owner.getITrustedWebActivityCallbackStubProxy(), true)}, function22, composer2, 8 | ((i2 >> 3) & 112));
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            function22 = function2;
            composer2 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.ui.platform.CompositionLocalsKt$ProvideCommonCompositionLocals$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    CompositionLocalsKt.ColorUtils(owner, uriHandler, function22, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ Void IsEnabledMessageCompanion(String str) {
        StringBuilder sb = new StringBuilder("CompositionLocal ");
        sb.append(str);
        sb.append(" not present");
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final ProvidableCompositionLocal<WindowInfo> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return _CREATION;
    }

    public static final ProvidableCompositionLocal<ViewConfiguration> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return ICustomTabsCallbackDefault;
    }

    public static final ProvidableCompositionLocal<TextToolbar> WakelockPlusApiCompanioncodec2() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static final ProvidableCompositionLocal<TextInputService> ArtificialStackFrames() {
        return WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public static final ProvidableCompositionLocal<SoftwareKeyboardController> ToggleMessageCompanion() {
        return WakelockPlusApiCodec;
    }

    public static final ProvidableCompositionLocal<PointerIconService> WakelockPlusApiCompanion() {
        return WakelockPlusApiCompanioncodec2;
    }

    public static final ProvidableCompositionLocal<LayoutDirection> WakelockPlusApi() {
        return ArtificialStackFrames;
    }

    public static final ProvidableCompositionLocal<InputModeManager> ToggleMessage() {
        return Messages_gKt;
    }

    public static final ProvidableCompositionLocal<HapticFeedback> Messages_gKt() {
        return ToggleMessage;
    }

    public static final ProvidableCompositionLocal<FontFamily.Resolver> FlutterError() {
        return WakelockPlusApi;
    }

    public static final ProvidableCompositionLocal<FocusManager> ColorUtilsCompanion() {
        return WakelockPlusApiCompanion;
    }

    public static final ProvidableCompositionLocal<Density> IsEnabledMessage() {
        return ColorUtilsCompanion;
    }

    public static final ProvidableCompositionLocal<ClipboardManager> ColorUtils() {
        return FlutterError;
    }

    public static final ProvidableCompositionLocal<AccessibilityManager> IsEnabledMessageCompanion() {
        return ColorUtils;
    }
}
