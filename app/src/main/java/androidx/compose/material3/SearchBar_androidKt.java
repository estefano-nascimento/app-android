package androidx.compose.material3;

import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.Strings;
import androidx.compose.material3.tokens.MotionTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import br.com.xp.dynamic.component.XPDynamicLineChartView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.android.gms.actions.SearchIntents;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0087\u0002\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0006\u0010(\u001a\u00020)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\"0&2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020)2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020\u00102\b\b\u0002\u00108\u001a\u00020\u00102\b\b\u0002\u00109\u001a\u00020:2\u001c\u0010;\u001a\u0018\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\"0&¢\u0006\u0002\b0¢\u0006\u0002\b=H\u0007ø\u0001\u0000¢\u0006\u0004\b>\u0010?\u001a\u0091\u0002\u0010@\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0006\u0010(\u001a\u00020)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\"0&2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020)2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002062\b\b\u0002\u00107\u001a\u00020\u00102\b\b\u0002\u00108\u001a\u00020\u00102\b\b\u0002\u0010A\u001a\u00020B2\b\b\u0002\u00109\u001a\u00020:2\u001c\u0010;\u001a\u0018\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\"0&¢\u0006\u0002\b0¢\u0006\u0002\b=H\u0007ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001aÆ\u0001\u0010E\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\"0&2\u0006\u0010(\u001a\u00020)2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\"0&2\b\b\u0002\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020)2\u0015\b\u0002\u0010.\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00101\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\u0015\b\u0002\u00102\u001a\u000f\u0012\u0004\u0012\u00020\"\u0018\u00010/¢\u0006\u0002\b02\b\b\u0002\u00105\u001a\u00020F2\b\b\u0002\u00109\u001a\u00020:H\u0003¢\u0006\u0002\u0010G\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\u000f\u001a\u00020\u0010X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012\"\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0018\u001a\u00020\u0010X\u0082\u0004¢\u0006\n\n\u0002\u0010\u0013\u0012\u0004\b\u0019\u0010\u001a\"\u0010\u0010\u001b\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013\"\u0010\u0010\u001c\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0013\"\u0016\u0010\u001d\u001a\u00020\u0010X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001e\u0010\u0012\"\u0016\u0010\u001f\u001a\u00020\u0010X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b \u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006H²\u0006\n\u0010I\u001a\u00020)X\u008a\u0084\u0002²\u0006\n\u0010J\u001a\u00020)X\u008a\u0084\u0002"}, d2 = {"AnimationDelayMillis", "", "AnimationEnterDurationMillis", "AnimationEnterEasing", "Landroidx/compose/animation/core/CubicBezierEasing;", "AnimationEnterFloatSpec", "Landroidx/compose/animation/core/FiniteAnimationSpec;", "", "AnimationEnterSizeSpec", "Landroidx/compose/ui/unit/IntSize;", "AnimationExitDurationMillis", "AnimationExitEasing", "AnimationExitFloatSpec", "AnimationExitSizeSpec", "DockedActiveTableMaxHeightScreenRatio", "DockedActiveTableMinHeight", "Landroidx/compose/ui/unit/Dp;", "getDockedActiveTableMinHeight", "()F", CoreConstants.Wrapper.Type.FLUTTER, "DockedEnterTransition", "Landroidx/compose/animation/EnterTransition;", "DockedExitTransition", "Landroidx/compose/animation/ExitTransition;", "SearchBarCornerRadius", "getSearchBarCornerRadius$annotations", "()V", "SearchBarIconOffsetX", "SearchBarMaxWidth", "SearchBarMinWidth", "getSearchBarMinWidth", "SearchBarVerticalPadding", "getSearchBarVerticalPadding", "DockedSearchBar", "", SearchIntents.EXTRA_QUERY, "", "onQueryChange", "Lkotlin/Function1;", "onSearch", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "", "onActiveChange", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "placeholder", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "leadingIcon", "trailingIcon", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/SearchBarColors;", "tonalElevation", "shadowElevation", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Landroidx/compose/foundation/layout/ColumnScope;", "Lkotlin/ExtensionFunctionType;", "DockedSearchBar-eWTbjVg", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SearchBar", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "SearchBar-WuY5d9Q", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/SearchBarColors;FFLandroidx/compose/foundation/layout/WindowInsets;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "SearchBarInputField", "Landroidx/compose/material3/TextFieldColors;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "material3_release", "useFullScreenShape", "showResults"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SearchBar_androidKt {
    private static final float ArtificialStackFrames;
    private static final FiniteAnimationSpec<Float> ColorUtils;
    private static final CubicBezierEasing ColorUtilsCompanion;
    private static final FiniteAnimationSpec<IntSize> FlutterError;
    private static final CubicBezierEasing IsEnabledMessage;
    private static final FiniteAnimationSpec<Float> IsEnabledMessageCompanion;
    private static final float Messages_gKt;
    private static final float ToggleMessage;
    private static final ExitTransition ToggleMessageCompanion;
    private static final EnterTransition WakelockPlusApi;
    private static final float WakelockPlusApiCodec;
    private static final FiniteAnimationSpec<IntSize> WakelockPlusApiCompanion;
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static final float WakelockPlusApiCompanioncodec2;

    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0574  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:323:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(final java.lang.String r42, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r44, final boolean r45, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r46, androidx.compose.ui.Modifier r47, boolean r48, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.ui.graphics.Shape r52, androidx.compose.material3.SearchBarColors r53, float r54, float r55, androidx.compose.foundation.layout.WindowInsets r56, androidx.compose.foundation.interaction.MutableInteractionSource r57, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.Composer r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instruction units count: 1500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBar_androidKt.ColorUtilsCompanion(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.layout.WindowInsets, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final java.lang.String r43, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r44, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r45, final boolean r46, final kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r47, androidx.compose.ui.Modifier r48, boolean r49, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r50, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r51, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r52, androidx.compose.ui.graphics.Shape r53, androidx.compose.material3.SearchBarColors r54, float r55, float r56, androidx.compose.foundation.interaction.MutableInteractionSource r57, final kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.ColumnScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.Composer r59, final int r60, final int r61, final int r62) {
        /*
            Method dump skipped, instruction units count: 1051
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SearchBar_androidKt.ColorUtils(java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.ui.graphics.Shape, androidx.compose.material3.SearchBarColors, float, float, androidx.compose.foundation.interaction.MutableInteractionSource, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int, int):void");
    }

    static {
        SearchBarDefaults searchBarDefaults = SearchBarDefaults.ColorUtils;
        Messages_gKt = Dp.FlutterError(SearchBarDefaults.IsEnabledMessage() / 2.0f);
        ToggleMessage = Dp.FlutterError(240.0f);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Dp.FlutterError(360.0f);
        WakelockPlusApiCodec = Dp.FlutterError(720.0f);
        ArtificialStackFrames = Dp.FlutterError(8.0f);
        WakelockPlusApiCompanioncodec2 = Dp.FlutterError(4.0f);
        MotionTokens motionTokens = MotionTokens.INSTANCE;
        CubicBezierEasing cubicBezierEasingIsEnabledMessageCompanion = MotionTokens.IsEnabledMessageCompanion();
        IsEnabledMessage = cubicBezierEasingIsEnabledMessageCompanion;
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        ColorUtilsCompanion = cubicBezierEasing;
        CubicBezierEasing cubicBezierEasing2 = cubicBezierEasingIsEnabledMessageCompanion;
        TweenSpec tweenSpecColorUtilsCompanion = AnimationSpecKt.ColorUtilsCompanion(600, 100, cubicBezierEasing2);
        ColorUtils = tweenSpecColorUtilsCompanion;
        CubicBezierEasing cubicBezierEasing3 = cubicBezierEasing;
        TweenSpec tweenSpecColorUtilsCompanion2 = AnimationSpecKt.ColorUtilsCompanion(XPDynamicLineChartView.LINE_CHART_ANIMATION_DURATION, 100, cubicBezierEasing3);
        IsEnabledMessageCompanion = tweenSpecColorUtilsCompanion2;
        TweenSpec tweenSpecColorUtilsCompanion3 = AnimationSpecKt.ColorUtilsCompanion(600, 100, cubicBezierEasing2);
        FlutterError = tweenSpecColorUtilsCompanion3;
        TweenSpec tweenSpecColorUtilsCompanion4 = AnimationSpecKt.ColorUtilsCompanion(XPDynamicLineChartView.LINE_CHART_ANIMATION_DURATION, 100, cubicBezierEasing3);
        WakelockPlusApiCompanion = tweenSpecColorUtilsCompanion4;
        WakelockPlusApi = EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) tweenSpecColorUtilsCompanion, 0.0f, 2).FlutterError(EnterExitTransitionKt.IsEnabledMessage(tweenSpecColorUtilsCompanion3, null, false, null, 14));
        ToggleMessageCompanion = EnterExitTransitionKt.ColorUtils(tweenSpecColorUtilsCompanion2, 2).IsEnabledMessageCompanion(EnterExitTransitionKt.FlutterError((FiniteAnimationSpec) tweenSpecColorUtilsCompanion4, (Alignment.Vertical) null, false, (Function1) null, 14));
    }

    public static final /* synthetic */ void IsEnabledMessage(final String str, final Function1 function1, final Function1 function12, final boolean z, final Function1 function13, Modifier modifier, boolean z2, Function2 function2, Function2 function22, Function2 function23, TextFieldColors textFieldColors, MutableInteractionSource mutableInteractionSource, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Function2 function24;
        int i5;
        TextFieldColors textFieldColorsFlutterError;
        MutableInteractionSource mutableInteractionSource2;
        Function2 function25;
        Function2 function26;
        Modifier modifier2;
        MutableInteractionSource mutableInteractionSource3;
        Function2 function27;
        int i6;
        boolean z3;
        TextFieldColors textFieldColors2;
        Composer composer2;
        final TextFieldColors textFieldColors3;
        final Modifier modifier3;
        final boolean z4;
        final Function2 function28;
        final Function2 function29;
        final Function2 function210;
        final MutableInteractionSource mutableInteractionSource4;
        Composer composerFlutterError = composer.FlutterError(496394889);
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessageCompanion((Object) str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function1) ? 32 : 16;
        }
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function12) ? 256 : 128;
        }
        if ((i3 & 8) != 0) {
            i4 |= 3072;
        } else if ((i & 3072) == 0) {
            i4 |= composerFlutterError.FlutterError(z) ? 2048 : 1024;
        }
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function13) ? 16384 : 8192;
        }
        int i7 = i3 & 32;
        if (i7 != 0) {
            i4 |= 196608;
        } else if ((i & 196608) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i8 = i3 & 64;
        if (i8 != 0) {
            i4 |= 1572864;
        } else if ((i & 1572864) == 0) {
            i4 |= composerFlutterError.FlutterError(z2) ? 1048576 : 524288;
        }
        int i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= 12582912;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i & 12582912) == 0) {
                i4 |= composerFlutterError.IsEnabledMessage(function24) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
            }
        }
        int i10 = i3 & 256;
        if (i10 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function22) ? 67108864 : 33554432;
        }
        int i11 = i3 & 512;
        if (i11 != 0) {
            i4 |= C.ENCODING_PCM_32BIT;
        } else if ((i & C.ENCODING_PCM_32BIT) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function23) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i5 = i2 | (((i3 & 1024) == 0 && composerFlutterError.IsEnabledMessageCompanion(textFieldColors)) ? 4 : 2);
        } else {
            i5 = i2;
        }
        int i12 = i3 & 2048;
        if (i12 != 0) {
            i5 |= 48;
        } else if ((i2 & 48) == 0) {
            i5 |= composerFlutterError.IsEnabledMessageCompanion(mutableInteractionSource) ? 32 : 16;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 19) == 18 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
            modifier3 = modifier;
            z4 = z2;
            function29 = function22;
            function210 = function23;
            textFieldColors3 = textFieldColors;
            mutableInteractionSource4 = mutableInteractionSource;
            composer2 = composerFlutterError;
            function28 = function24;
        } else {
            composerFlutterError.ICustomTabsCallbackStubProxy();
            if ((i & 1) == 0 || composerFlutterError._CREATION()) {
                Modifier.Companion companion = i7 != 0 ? Modifier.INSTANCE : modifier;
                boolean z5 = i8 != 0 ? true : z2;
                if (i9 != 0) {
                    function24 = null;
                }
                Function2 function211 = i10 != 0 ? null : function22;
                Function2 function212 = i11 != 0 ? null : function23;
                if ((i3 & 1024) != 0) {
                    SearchBarDefaults searchBarDefaults = SearchBarDefaults.ColorUtils;
                    textFieldColorsFlutterError = SearchBarDefaults.FlutterError(composerFlutterError, 24576);
                    i5 &= -15;
                } else {
                    textFieldColorsFlutterError = textFieldColors;
                }
                if (i12 != 0) {
                    composerFlutterError.IsEnabledMessage(462567468);
                    Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                    if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
                        composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
                    }
                    mutableInteractionSource2 = (MutableInteractionSource) objICustomTabsCallback_Parcel;
                    composerFlutterError.Messages_gKt();
                } else {
                    mutableInteractionSource2 = mutableInteractionSource;
                }
                function25 = function212;
                function26 = function211;
                modifier2 = companion;
                mutableInteractionSource3 = mutableInteractionSource2;
                function27 = function24;
                i6 = i5;
                z3 = z5;
                textFieldColors2 = textFieldColorsFlutterError;
            } else {
                composerFlutterError.ICustomTabsCallbackStub();
                if ((i3 & 1024) != 0) {
                    i5 &= -15;
                }
                modifier2 = modifier;
                function26 = function22;
                function25 = function23;
                textFieldColors2 = textFieldColors;
                mutableInteractionSource3 = mutableInteractionSource;
                function27 = function24;
                i6 = i5;
                z3 = z2;
            }
            composerFlutterError.ColorUtilsCompanion();
            composerFlutterError.IsEnabledMessage(462567538);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = new FocusRequester();
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            final FocusRequester focusRequester = (FocusRequester) objICustomTabsCallback_Parcel2;
            composerFlutterError.Messages_gKt();
            Strings.Companion companion2 = Strings.INSTANCE;
            final String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IPostMessageService_Parcel), composerFlutterError);
            Strings.Companion companion3 = Strings.INSTANCE;
            final String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityCallback_Parcel), composerFlutterError);
            composerFlutterError.IsEnabledMessage(462567758);
            long isEnabledMessageCompanion = ((TextStyle) composerFlutterError.IsEnabledMessage((CompositionLocal) TextKt.ColorUtils())).ColorUtils.WakelockPlusApiCodec.getIsEnabledMessageCompanion();
            Color.Companion companion4 = Color.INSTANCE;
            if (isEnabledMessageCompanion == Color.Companion.FlutterError()) {
                isEnabledMessageCompanion = textFieldColors2.IsEnabledMessage(z3, false, mutableInteractionSource3, composerFlutterError, ((i6 << 9) & 7168) | ((i6 << 3) & 896) | ((i4 >> 18) & 14) | 48).getIsEnabledMessage().Messages_gKt;
            }
            long j = isEnabledMessageCompanion;
            composerFlutterError.Messages_gKt();
            SearchBarDefaults searchBarDefaults2 = SearchBarDefaults.ColorUtils;
            Modifier modifierIsEnabledMessageCompanion = FocusRequesterModifierKt.IsEnabledMessageCompanion(SizeKt.IsEnabledMessageCompanion(modifier2, SearchBarDefaults.IsEnabledMessage()).FlutterError(SizeKt.ColorUtils), focusRequester);
            composerFlutterError.IsEnabledMessage(462568122);
            boolean z6 = (57344 & i4) == 16384;
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z6 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<FocusState, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$2$1
                    public final void FlutterError(FocusState focusState) {
                        if (focusState.IsEnabledMessage()) {
                            function13.invoke(Boolean.TRUE);
                        }
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(FocusState focusState) {
                        FlutterError(focusState);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierColorUtils = FocusChangedModifierKt.ColorUtils(modifierIsEnabledMessageCompanion, (Function1) objICustomTabsCallback_Parcel3);
            composerFlutterError.IsEnabledMessage(462568188);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion((Object) strIsEnabledMessage);
            boolean z7 = (i4 & 7168) == 2048;
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion((Object) strIsEnabledMessage2);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z7 | zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        FlutterError(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, strIsEnabledMessage);
                        if (z) {
                            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, strIsEnabledMessage2);
                        }
                        final FocusRequester focusRequester2 = focusRequester;
                        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$3$1.1
                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke() {
                                focusRequester2.IsEnabledMessage();
                                return Boolean.TRUE;
                            }

                            {
                                super(0);
                            }
                        });
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierFlutterError = modifierColorUtils.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel4));
            TextStyle textStyleColorUtils = ((TextStyle) composerFlutterError.IsEnabledMessage((CompositionLocal) TextKt.ColorUtils())).ColorUtils(new TextStyle(j, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null));
            SolidColor solidColor = new SolidColor(textFieldColors2.IsEnabledMessageCompanion(false, composerFlutterError).getIsEnabledMessage().Messages_gKt, null);
            ImeAction.Companion companion5 = ImeAction.INSTANCE;
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, 0, ImeAction.Companion.Messages_gKt(), null, 23, null);
            composerFlutterError.IsEnabledMessage(462568831);
            boolean z8 = (i4 & 896) == 256;
            int i13 = i4 & 14;
            boolean z9 = i13 == 4;
            Object objICustomTabsCallback_Parcel5 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z8 | z9) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel5 = (Function1) new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$4$1
                    public final void ColorUtilsCompanion(KeyboardActionScope keyboardActionScope) {
                        function12.invoke(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                        ColorUtilsCompanion(keyboardActionScope);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel5);
            }
            composerFlutterError.Messages_gKt();
            final boolean z10 = z3;
            final MutableInteractionSource mutableInteractionSource5 = mutableInteractionSource3;
            final Function2 function213 = function27;
            final Function2 function214 = function26;
            final Function2 function215 = function25;
            final TextFieldColors textFieldColors4 = textFieldColors2;
            int i14 = i4;
            composer2 = composerFlutterError;
            BasicTextFieldKt.FlutterError(str, function1, modifierFlutterError, z3, false, textStyleColorUtils, keyboardOptions, new KeyboardActions(null, null, null, null, (Function1) objICustomTabsCallback_Parcel5, null, 47, null), true, 0, 0, null, null, mutableInteractionSource3, solidColor, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -951844929, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(Function2<? super Composer, ? super Integer, ? extends Unit> function216, Composer composer3, Integer num) {
                    IsEnabledMessage(function216, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Function2<? super Composer, ? super Integer, Unit> function216, Composer composer3, int i15) {
                    int i16;
                    if ((i15 & 6) == 0) {
                        i16 = i15 | (composer3.IsEnabledMessage(function216) ? 4 : 2);
                    } else {
                        i16 = i15;
                    }
                    if ((i16 & 19) != 18 || !composer3.ICustomTabsServiceDefault()) {
                        TextFieldDefaults textFieldDefaults = TextFieldDefaults.ColorUtilsCompanion;
                        String str2 = str;
                        boolean z11 = z10;
                        VisualTransformation.Companion companion6 = VisualTransformation.INSTANCE;
                        VisualTransformation visualTransformationColorUtils = VisualTransformation.Companion.ColorUtils();
                        MutableInteractionSource mutableInteractionSource6 = mutableInteractionSource5;
                        Function2<Composer, Integer, Unit> function217 = function213;
                        final Function2<Composer, Integer, Unit> function218 = function214;
                        ComposableLambda composableLambdaColorUtilsCompanion = function218 != null ? ComposableLambdaKt.ColorUtilsCompanion(composer3, -1030845367, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                IsEnabledMessageCompanion(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessageCompanion(Composer composer4, int i17) {
                                if ((i17 & 3) == 2 && composer4.ICustomTabsServiceDefault()) {
                                    composer4.ICustomTabsCallbackStub();
                                    return;
                                }
                                Modifier modifierFlutterError2 = OffsetKt.FlutterError(Modifier.INSTANCE, SearchBar_androidKt.WakelockPlusApiCompanioncodec2, 0.0f, 2);
                                Function2<Composer, Integer, Unit> function219 = function218;
                                composer4.IsEnabledMessage(733328855);
                                Alignment.Companion companion7 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer4);
                                composer4.IsEnabledMessage(-1323940314);
                                int iFlutterError = ComposablesKt.FlutterError(composer4);
                                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer4.CoroutineDebuggingKt();
                                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                                Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError2);
                                if (!(composer4.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                    ComposablesKt.IsEnabledMessageCompanion();
                                }
                                composer4.ICustomTabsServiceStubProxy();
                                if (composer4.getICustomTabsCallbackStub()) {
                                    composer4.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                                } else {
                                    composer4.IEngagementSignalsCallback();
                                }
                                Composer composerColorUtils = Updater.ColorUtils(composer4);
                                ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                                Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                                Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                                Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                                if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                                    composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                                    composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                                }
                                function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer4)), composer4, 0);
                                composer4.IsEnabledMessage(2058660585);
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                function219.invoke(composer4, 0);
                                composer4.Messages_gKt();
                                composer4.ToggleMessageCompanion();
                                composer4.Messages_gKt();
                                composer4.Messages_gKt();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }) : null;
                        final Function2<Composer, Integer, Unit> function219 = function215;
                        ComposableLambda composableLambdaColorUtilsCompanion2 = function219 != null ? ComposableLambdaKt.ColorUtilsCompanion(composer3, -1558904811, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$5$2$1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                ColorUtilsCompanion(composer4, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtilsCompanion(Composer composer4, int i17) {
                                if ((i17 & 3) == 2 && composer4.ICustomTabsServiceDefault()) {
                                    composer4.ICustomTabsCallbackStub();
                                    return;
                                }
                                Modifier modifierFlutterError2 = OffsetKt.FlutterError(Modifier.INSTANCE, Dp.FlutterError(-SearchBar_androidKt.WakelockPlusApiCompanioncodec2), 0.0f, 2);
                                Function2<Composer, Integer, Unit> function220 = function219;
                                composer4.IsEnabledMessage(733328855);
                                Alignment.Companion companion7 = Alignment.INSTANCE;
                                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer4);
                                composer4.IsEnabledMessage(-1323940314);
                                int iFlutterError = ComposablesKt.FlutterError(composer4);
                                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer4.CoroutineDebuggingKt();
                                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                                Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError2);
                                if (!(composer4.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                    ComposablesKt.IsEnabledMessageCompanion();
                                }
                                composer4.ICustomTabsServiceStubProxy();
                                if (composer4.getICustomTabsCallbackStub()) {
                                    composer4.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                                } else {
                                    composer4.IEngagementSignalsCallback();
                                }
                                Composer composerColorUtils = Updater.ColorUtils(composer4);
                                ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                                Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                                Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                                Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                                if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                                    composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                                    composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                                }
                                function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer4)), composer4, 0);
                                composer4.IsEnabledMessage(2058660585);
                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                function220.invoke(composer4, 0);
                                composer4.Messages_gKt();
                                composer4.ToggleMessageCompanion();
                                composer4.Messages_gKt();
                                composer4.Messages_gKt();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }) : null;
                        SearchBarDefaults searchBarDefaults3 = SearchBarDefaults.ColorUtils;
                        Shape shapeIsEnabledMessage = SearchBarDefaults.IsEnabledMessage(composer3);
                        TextFieldColors textFieldColors5 = textFieldColors4;
                        TextFieldDefaults textFieldDefaults2 = TextFieldDefaults.ColorUtilsCompanion;
                        PaddingValues paddingValuesColorUtils = TextFieldDefaults.ColorUtils();
                        ComposableSingletons$SearchBar_androidKt composableSingletons$SearchBar_androidKt = ComposableSingletons$SearchBar_androidKt.ColorUtils;
                        textFieldDefaults.FlutterError(str2, function216, z11, true, visualTransformationColorUtils, mutableInteractionSource6, false, null, function217, composableLambdaColorUtilsCompanion, composableLambdaColorUtilsCompanion2, null, null, null, shapeIsEnabledMessage, textFieldColors5, paddingValuesColorUtils, ComposableSingletons$SearchBar_androidKt.FlutterError(), composer3, ((i16 << 3) & 112) | 27648, 113246208, 14528);
                        return;
                    }
                    composer3.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }
            }), composer2, i13 | 102236160 | (i14 & 112) | ((i14 >> 9) & 7168), ((i6 << 6) & 7168) | 196608, 7696);
            textFieldColors3 = textFieldColors2;
            modifier3 = modifier2;
            z4 = z3;
            function28 = function27;
            function29 = function26;
            function210 = function25;
            mutableInteractionSource4 = mutableInteractionSource3;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SearchBar_androidKt$SearchBarInputField$6
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    SearchBar_androidKt.IsEnabledMessage(str, function1, function12, z, function13, modifier3, z4, function28, function29, function210, textFieldColors3, mutableInteractionSource4, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i2), i3);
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

    public static final float WakelockPlusApi() {
        return ArtificialStackFrames;
    }

    public static final float ToggleMessageCompanion() {
        return WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static final float ToggleMessage() {
        return ToggleMessage;
    }
}
