package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.Selection;
import androidx.compose.material3.Strings;
import androidx.compose.material3.tokens.TimeInputTokens;
import androidx.compose.material3.tokens.TimePickerTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.CompositionTracer;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.ZIndexModifierKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.BlendMode;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import br.com.xp.dynamic.component.XPDynamicLineChartView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\u001a7\u0010\u0018\u001a\u00020\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00012\u0011\u0010\u001d\u001a\r\u0012\u0004\u0012\u00020\u00190\u001e¢\u0006\u0002\b\u001fH\u0003ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a\u001d\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'\u001a%\u0010(\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\u0010+\u001a-\u0010,\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010)\u001a\u00020*H\u0003¢\u0006\u0002\u0010.\u001a\u0015\u0010/\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003¢\u0006\u0002\u00100\u001a\u001d\u00101\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'\u001a%\u00102\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u00103\u001a1\u00104\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\u00105\u001a=\u00106\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:H\u0003¢\u0006\u0002\u0010<\u001a)\u0010=\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020&H\u0007¢\u0006\u0002\u0010>\u001a%\u0010?\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020&2\u0006\u0010#\u001a\u00020$H\u0003¢\u0006\u0002\u0010@\u001a8\u0010A\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010B\u001a\u00020CH\u0007ø\u0001\u0000¢\u0006\u0004\bD\u0010E\u001ab\u0010F\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020G2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020G\u0012\u0004\u0012\u00020\u00190I2\u0006\u0010#\u001a\u00020$2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010L\u001a\u00020M2\b\b\u0002\u0010N\u001a\u00020O2\u0006\u0010%\u001a\u00020&H\u0003ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a:\u0010R\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$2\u0006\u0010J\u001a\u00020K2\u0006\u0010%\u001a\u00020&H\u0003ø\u0001\u0000¢\u0006\u0004\bS\u0010T\u001aQ\u0010U\u001a\u00020\u00192\u0006\u0010V\u001a\u00020*2\u0006\u0010W\u001a\u00020:2\f\u0010X\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\u0006\u0010%\u001a\u00020&2\u001c\u0010\u001d\u001a\u0018\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00190I¢\u0006\u0002\b\u001f¢\u0006\u0002\bZH\u0003¢\u0006\u0002\u0010[\u001a\u001d\u0010\\\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u0010'\u001a%\u0010]\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0003¢\u0006\u0002\u00103\u001a1\u0010^\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010\u001a\u001a\u00020\u001b2\b\b\u0002\u0010%\u001a\u00020&2\u0006\u0010)\u001a\u00020*H\u0001¢\u0006\u0002\u00105\u001a\u0018\u0010_\u001a\u00020\t2\u0006\u0010`\u001a\u00020\t2\u0006\u0010a\u001a\u00020\tH\u0002\u001a(\u0010b\u001a\u00020\t2\u0006\u0010c\u001a\u00020\t2\u0006\u0010d\u001a\u00020\t2\u0006\u0010e\u001a\u00020\u00072\u0006\u0010f\u001a\u00020\u0007H\u0002\u001a*\u0010g\u001a\u00020h2\u0006\u0010J\u001a\u00020K2\u0006\u0010i\u001a\u00020*2\u0006\u0010j\u001a\u00020\u0007H\u0001ø\u0001\u0000¢\u0006\u0004\bk\u0010l\u001a+\u0010m\u001a\u00020$2\b\b\u0002\u0010n\u001a\u00020\u00072\b\b\u0002\u0010o\u001a\u00020\u00072\b\b\u0002\u0010i\u001a\u00020*H\u0007¢\u0006\u0002\u0010p\u001a]\u0010q\u001a\u00020\u00192\u0006\u0010J\u001a\u00020K2\u0006\u0010#\u001a\u00020$2\u0006\u0010-\u001a\u00020G2\u0006\u0010r\u001a\u00020G2\u0006\u0010s\u001a\u00020\u00072!\u0010t\u001a\u001d\u0012\u0013\u0012\u00110G¢\u0006\f\bu\u0012\b\bv\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u00190IH\u0002ø\u0001\u0000¢\u0006\u0004\bw\u0010x\u001a$\u0010y\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0z2\u0006\u0010{\u001a\u00020\t2\u0006\u0010|\u001a\u00020\tH\u0002\u001a\u001c\u0010}\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002\u001a\u0014\u0010~\u001a\u00020\u001b*\u00020\u001b2\u0006\u0010~\u001a\u00020*H\u0003\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000b\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\r\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0010\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0011\u001a\u00020\u0012X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0013\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0016\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0017\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u007f²\u0006\u000b\u0010\u0080\u0001\u001a\u00020*X\u008a\u0084\u0002²\u0006\u000b\u0010\u0081\u0001\u001a\u00020GX\u008a\u008e\u0002²\u0006\u000b\u0010\u0082\u0001\u001a\u00020GX\u008a\u008e\u0002²\u0006\f\u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u008a\u008e\u0002"}, d2 = {"ClockDisplayBottomMargin", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "ClockFaceBottomMargin", "DisplaySeparatorWidth", "ExtraHours", "", "", "FullCircle", "", "Hours", "InnerCircleRadius", "MaxDistance", "MinimumInteractiveSize", "Minutes", "OuterCircleSizeRadius", "PeriodToggleMargin", "QuarterCircle", "", "RadiansPerHour", "RadiansPerMinute", "SeparatorZIndex", "SupportLabelTop", "TimeInputBottomPadding", "CircularLayout", "", "modifier", "Landroidx/compose/ui/Modifier;", "radius", "content", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "CircularLayout-uFdPcIQ", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "ClockDisplayNumbers", "state", "Landroidx/compose/material3/TimePickerState;", "colors", "Landroidx/compose/material3/TimePickerColors;", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "ClockFace", "autoSwitchToMinute", "", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;I)V", "ClockText", "value", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;IZLandroidx/compose/runtime/Composer;I)V", "DisplaySeparator", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "HorizontalClockDisplay", "HorizontalPeriodToggle", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "HorizontalTimePicker", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ZLandroidx/compose/runtime/Composer;II)V", "PeriodToggleImpl", "measurePolicy", "Landroidx/compose/ui/layout/MeasurePolicy;", "startShape", "Landroidx/compose/ui/graphics/Shape;", "endShape", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerState;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/ui/layout/MeasurePolicy;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;I)V", "TimeInput", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "TimeInputImpl", "(Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/material3/TimePickerState;Landroidx/compose/runtime/Composer;I)V", "TimePicker", "layoutType", "Landroidx/compose/material3/TimePickerLayoutType;", "TimePicker-mT9BvqQ", "(Landroidx/compose/material3/TimePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TimePickerColors;ILandroidx/compose/runtime/Composer;II)V", "TimePickerTextField", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "selection", "Landroidx/compose/material3/Selection;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "TimePickerTextField-lxUZ_iY", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/TimePickerState;ILandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;Landroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;II)V", "TimeSelector", "TimeSelector-uXwN82Y", "(Landroidx/compose/ui/Modifier;ILandroidx/compose/material3/TimePickerState;ILandroidx/compose/material3/TimePickerColors;Landroidx/compose/runtime/Composer;I)V", "ToggleItem", "checked", "shape", "onClick", "Landroidx/compose/foundation/layout/RowScope;", "Lkotlin/ExtensionFunctionType;", "(ZLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/TimePickerColors;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "VerticalClockDisplay", "VerticalPeriodToggle", "VerticalTimePicker", "atan", "y", "x", "dist", "x1", "y1", "x2", "y2", "numberContentDescription", "", "is24Hour", "number", "numberContentDescription-YKJpE6Y", "(IZILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "rememberTimePickerState", "initialHour", "initialMinute", "(IIZLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/TimePickerState;", "timeInputOnChange", "prevValue", "max", "onNewValue", "Lkotlin/ParameterName;", "name", "timeInputOnChange-gIWD5Rc", "(ILandroidx/compose/material3/TimePickerState;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/TextFieldValue;ILkotlin/jvm/functions/Function1;)V", "valuesForAnimation", "Lkotlin/Pair;", "current", "new", "drawSelector", "visible", "material3_release", "touchExplorationServicesEnabled", "hourValue", "minuteValue", TtmlNode.CENTER, "Landroidx/compose/ui/geometry/Offset;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimePickerKt {
    private static final List<Integer> ColorUtilsCompanion;
    private static final List<Integer> FlutterError;
    private static final float WakelockPlusApiCompanionExternalSyntheticLambda1;
    private static final float ToggleMessageCompanion = Dp.FlutterError(101.0f);
    private static final float ToggleMessage = Dp.FlutterError(69.0f);
    private static final float IsEnabledMessageCompanion = Dp.FlutterError(36.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(24.0f);
    private static final float ColorUtils = Dp.FlutterError(24.0f);
    private static final float ArtificialStackFrames = Dp.FlutterError(7.0f);
    private static final float WakelockPlusApiCompanioncodec2 = Dp.FlutterError(24.0f);
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(74.0f);
    private static final float WakelockPlusApi = Dp.FlutterError(48.0f);
    private static final List<Integer> Messages_gKt = CollectionsKt.listOf((Object[]) new Integer[]{0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55});

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessageCompanion(final androidx.compose.material3.TimePickerState r8, androidx.compose.ui.Modifier r9, androidx.compose.material3.TimePickerColors r10, int r11, androidx.compose.runtime.Composer r12, final int r13, final int r14) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt.IsEnabledMessageCompanion(androidx.compose.material3.TimePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.TimePickerColors, int, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.material3.TimePickerState r6, androidx.compose.ui.Modifier r7, androidx.compose.material3.TimePickerColors r8, androidx.compose.runtime.Composer r9, final int r10, final int r11) {
        /*
            r0 = -760850373(0xffffffffd2a6583b, float:-3.5722242E11)
            androidx.compose.runtime.Composer r9 = r9.FlutterError(r0)
            r0 = r11 & 1
            if (r0 == 0) goto Le
            r0 = r10 | 6
            goto L1e
        Le:
            r0 = r10 & 6
            if (r0 != 0) goto L1d
            boolean r0 = r9.IsEnabledMessageCompanion(r6)
            if (r0 == 0) goto L1a
            r0 = 4
            goto L1b
        L1a:
            r0 = 2
        L1b:
            r0 = r0 | r10
            goto L1e
        L1d:
            r0 = r10
        L1e:
            r1 = r11 & 2
            if (r1 == 0) goto L25
            r0 = r0 | 48
            goto L35
        L25:
            r2 = r10 & 48
            if (r2 != 0) goto L35
            boolean r2 = r9.IsEnabledMessageCompanion(r7)
            if (r2 == 0) goto L32
            r2 = 32
            goto L34
        L32:
            r2 = 16
        L34:
            r0 = r0 | r2
        L35:
            r2 = r10 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L49
            r2 = r11 & 4
            if (r2 != 0) goto L46
            boolean r2 = r9.IsEnabledMessageCompanion(r8)
            if (r2 == 0) goto L46
            r2 = 256(0x100, float:3.59E-43)
            goto L48
        L46:
            r2 = 128(0x80, float:1.8E-43)
        L48:
            r0 = r0 | r2
        L49:
            r2 = r0 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L59
            boolean r2 = r9.ICustomTabsServiceDefault()
            if (r2 == 0) goto L59
            r9.ICustomTabsCallbackStub()
            goto L9a
        L59:
            r9.ICustomTabsCallbackStubProxy()
            r2 = r10 & 1
            if (r2 == 0) goto L6e
            boolean r2 = r9._CREATION()
            if (r2 != 0) goto L6e
            r9.ICustomTabsCallbackStub()
            r1 = r11 & 4
            if (r1 == 0) goto L80
            goto L7e
        L6e:
            if (r1 == 0) goto L74
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.INSTANCE
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
        L74:
            r1 = r11 & 4
            if (r1 == 0) goto L80
            androidx.compose.material3.TimePickerDefaults r8 = androidx.compose.material3.TimePickerDefaults.FlutterError
            androidx.compose.material3.TimePickerColors r8 = androidx.compose.material3.TimePickerDefaults.IsEnabledMessageCompanion(r9)
        L7e:
            r0 = r0 & (-897(0xfffffffffffffc7f, float:NaN))
        L80:
            r9.ColorUtilsCompanion()
            int r1 = r0 >> 3
            r2 = r1 & 112(0x70, float:1.57E-43)
            r1 = r1 & 14
            r1 = r1 | r2
            int r0 = r0 << 6
            r0 = r0 & 896(0x380, float:1.256E-42)
            r0 = r0 | r1
            ColorUtilsCompanion(r7, r8, r6, r9, r0)
            androidx.compose.runtime.CompositionTracer r0 = androidx.compose.runtime.ComposerKt.FlutterError
            if (r0 == 0) goto L9a
            boolean r0 = r0.ColorUtilsCompanion()
        L9a:
            r2 = r7
            r3 = r8
            androidx.compose.runtime.ScopeUpdateScope r7 = r9.WakelockPlusApiCompanionExternalSyntheticLambda1()
            if (r7 == 0) goto Lb0
            androidx.compose.material3.TimePickerKt$TimeInput$1 r8 = new androidx.compose.material3.TimePickerKt$TimeInput$1
            r0 = r8
            r1 = r6
            r4 = r10
            r5 = r11
            r0.<init>()
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r7.ColorUtils(r8)
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt.ColorUtils(androidx.compose.material3.TimePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.TimePickerColors, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.material3.TimePickerState r7, androidx.compose.ui.Modifier r8, androidx.compose.material3.TimePickerColors r9, final boolean r10, androidx.compose.runtime.Composer r11, final int r12, final int r13) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt.ColorUtils(androidx.compose.material3.TimePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.TimePickerColors, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void FlutterError(final androidx.compose.material3.TimePickerState r7, androidx.compose.ui.Modifier r8, androidx.compose.material3.TimePickerColors r9, final boolean r10, androidx.compose.runtime.Composer r11, final int r12, final int r13) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt.FlutterError(androidx.compose.material3.TimePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.TimePickerColors, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtilsCompanion(final Modifier modifier, final TimePickerColors timePickerColors, final TimePickerState timePickerState, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-475657989);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Object[] objArr = new Object[0];
            TextFieldValue.Companion companion = TextFieldValue.INSTANCE;
            Saver<TextFieldValue, Object> saverIsEnabledMessageCompanion = TextFieldValue.Companion.IsEnabledMessageCompanion();
            composerFlutterError.IsEnabledMessage(565122579);
            int i4 = i3 & 896;
            boolean z = i4 == 256;
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function0) new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$hourValue$2$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                    public final MutableState<TextFieldValue> invoke() {
                        TimePickerState timePickerState2 = timePickerState;
                        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new TextFieldValue(ActualJvm_jvmKt.ColorUtilsCompanion(timePickerState2.IsEnabledMessageCompanion(TimePickerState.ColorUtilsCompanion(timePickerState2.ColorUtilsCompanion()) + (timePickerState2.IsEnabledMessage() ? 12 : 0)), 2, 0, 6), 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    }

                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final MutableState mutableStateIsEnabledMessage = RememberSaveableKt.IsEnabledMessage(objArr, saverIsEnabledMessageCompanion, (Function0) objICustomTabsCallback_Parcel, composerFlutterError);
            Object[] objArr2 = new Object[0];
            TextFieldValue.Companion companion2 = TextFieldValue.INSTANCE;
            Saver<TextFieldValue, Object> saverIsEnabledMessageCompanion2 = TextFieldValue.Companion.IsEnabledMessageCompanion();
            composerFlutterError.IsEnabledMessage(565122759);
            boolean z2 = i4 == 256;
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z2 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function0) new Function0<MutableState<TextFieldValue>>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$minuteValue$2$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final MutableState<TextFieldValue> invoke() {
                        return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(new TextFieldValue(ActualJvm_jvmKt.ColorUtilsCompanion(TimePickerState.FlutterError(timePickerState.ColorUtils()), 2, 0, 6), 0L, (TextRange) null, 6, (DefaultConstructorMarker) null), null, 2, null);
                    }

                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            final MutableState mutableStateIsEnabledMessage2 = RememberSaveableKt.IsEnabledMessage(objArr2, saverIsEnabledMessageCompanion2, (Function0) objICustomTabsCallback_Parcel2, composerFlutterError);
            Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(modifier, 0.0f, 0.0f, 0.0f, WakelockPlusApiCompanioncodec2, 7);
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment.Vertical verticalWakelockPlusApiCompanionExternalSyntheticLambda1 = Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1();
            composerFlutterError.IsEnabledMessage(693286680);
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(Arrangement.ToggleMessage(), verticalWakelockPlusApiCompanionExternalSyntheticLambda1, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            TimeInputTokens timeInputTokens = TimeInputTokens.INSTANCE;
            TextStyle textStyleIsEnabledMessage = TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, TimeInputTokens.WakelockPlusApiCompanion());
            TextAlign.Companion companion8 = TextAlign.INSTANCE;
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(TextKt.ColorUtils(), TextStyle.ColorUtilsCompanion(textStyleIsEnabledMessage, timePickerColors.ArtificialStackFrames, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, TextAlign.Companion.FlutterError(), 0, 0L, null, null, null, 0, 0, null, 16744446), true), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1306700887, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtilsCompanion(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer2, int i5) {
                    if ((i5 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        Modifier.Companion companion9 = Modifier.INSTANCE;
                        composer2.IsEnabledMessage(-1645133303);
                        boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(mutableStateIsEnabledMessage);
                        boolean zIsEnabledMessageCompanion2 = composer2.IsEnabledMessageCompanion(timePickerState);
                        final TimePickerState timePickerState2 = timePickerState;
                        final MutableState<TextFieldValue> mutableState = mutableStateIsEnabledMessage;
                        Object objICustomTabsCallback_Parcel3 = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel3 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$1$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                    return ColorUtils(keyEvent.ColorUtils);
                                }

                                public final Boolean ColorUtils(android.view.KeyEvent keyEvent) {
                                    int iFlutterError2 = KeyEvent_androidKt.FlutterError(keyEvent);
                                    if (48 <= iFlutterError2 && iFlutterError2 < 58 && TextRange.Messages_gKt(TimePickerKt.IsEnabledMessage(mutableState).getIsEnabledMessage()) == 2 && TimePickerKt.IsEnabledMessage(mutableState).ColorUtilsCompanion.getColorUtils().length() == 2) {
                                        TimePickerState timePickerState3 = timePickerState2;
                                        Selection.Companion companion10 = Selection.INSTANCE;
                                        timePickerState3.IsEnabledMessage(Selection.Companion.ColorUtils());
                                    }
                                    return Boolean.FALSE;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel3);
                        }
                        composer2.Messages_gKt();
                        Modifier modifierFlutterError = KeyInputModifierKt.FlutterError(companion9, (Function1) objICustomTabsCallback_Parcel3);
                        TextFieldValue textFieldValueIsEnabledMessage = TimePickerKt.IsEnabledMessage(mutableStateIsEnabledMessage);
                        composer2.IsEnabledMessage(-1645132823);
                        boolean zIsEnabledMessageCompanion3 = composer2.IsEnabledMessageCompanion(timePickerState);
                        boolean zIsEnabledMessageCompanion4 = composer2.IsEnabledMessageCompanion(mutableStateIsEnabledMessage);
                        final TimePickerState timePickerState3 = timePickerState;
                        final MutableState<TextFieldValue> mutableState2 = mutableStateIsEnabledMessage;
                        Object objICustomTabsCallback_Parcel4 = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel4 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    ColorUtils(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(TextFieldValue textFieldValue) {
                                    Selection.Companion companion10 = Selection.INSTANCE;
                                    int iColorUtilsCompanion = Selection.Companion.ColorUtilsCompanion();
                                    TimePickerState timePickerState4 = timePickerState3;
                                    TextFieldValue textFieldValueIsEnabledMessage2 = TimePickerKt.IsEnabledMessage(mutableState2);
                                    int i6 = timePickerState3.getColorUtils() ? 23 : 12;
                                    final MutableState<TextFieldValue> mutableState3 = mutableState2;
                                    TimePickerKt.FlutterError(iColorUtilsCompanion, timePickerState4, textFieldValue, textFieldValueIsEnabledMessage2, i6, new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$2$1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                            IsEnabledMessageCompanion(textFieldValue2);
                                            return Unit.INSTANCE;
                                        }

                                        public final void IsEnabledMessageCompanion(TextFieldValue textFieldValue2) {
                                            mutableState3.IsEnabledMessage(textFieldValue2);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }
                                    });
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel4);
                        }
                        Function1 function1 = (Function1) objICustomTabsCallback_Parcel4;
                        composer2.Messages_gKt();
                        TimePickerState timePickerState4 = timePickerState;
                        Selection.Companion companion10 = Selection.INSTANCE;
                        int iColorUtilsCompanion = Selection.Companion.ColorUtilsCompanion();
                        ImeAction.Companion companion11 = ImeAction.INSTANCE;
                        int iIsEnabledMessage = ImeAction.Companion.IsEnabledMessage();
                        KeyboardType.Companion companion12 = KeyboardType.INSTANCE;
                        KeyboardOptions keyboardOptions = new KeyboardOptions(0, false, KeyboardType.Companion.ColorUtils(), iIsEnabledMessage, null, 19, null);
                        composer2.IsEnabledMessage(-1645132161);
                        boolean zIsEnabledMessageCompanion5 = composer2.IsEnabledMessageCompanion(timePickerState);
                        final TimePickerState timePickerState5 = timePickerState;
                        Object objICustomTabsCallback_Parcel5 = composer2.ICustomTabsCallback_Parcel();
                        if (zIsEnabledMessageCompanion5 || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel5 = (Function1) new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$3$1
                                public final void FlutterError(KeyboardActionScope keyboardActionScope) {
                                    TimePickerState timePickerState6 = timePickerState5;
                                    Selection.Companion companion13 = Selection.INSTANCE;
                                    timePickerState6.IsEnabledMessage(Selection.Companion.ColorUtils());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                                    FlutterError(keyboardActionScope);
                                    return Unit.INSTANCE;
                                }

                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel5);
                        }
                        composer2.Messages_gKt();
                        TimePickerKt.ColorUtils(modifierFlutterError, textFieldValueIsEnabledMessage, function1, timePickerState4, iColorUtilsCompanion, keyboardOptions, new KeyboardActions(null, null, (Function1) objICustomTabsCallback_Parcel5, null, null, null, 59, null), timePickerColors, composer2, 24576, 0);
                        Modifier.Companion companion13 = Modifier.INSTANCE;
                        float f = TimePickerKt.ColorUtils;
                        TimeInputTokens timeInputTokens2 = TimeInputTokens.INSTANCE;
                        TimePickerKt.FlutterError(SizeKt.IsEnabledMessage(companion13, f, TimeInputTokens.IsEnabledMessageCompanion()), composer2, 6);
                        Modifier.Companion companion14 = Modifier.INSTANCE;
                        composer2.IsEnabledMessage(-1645131867);
                        boolean zIsEnabledMessageCompanion6 = composer2.IsEnabledMessageCompanion(mutableStateIsEnabledMessage2);
                        boolean zIsEnabledMessageCompanion7 = composer2.IsEnabledMessageCompanion(timePickerState);
                        final TimePickerState timePickerState6 = timePickerState;
                        final MutableState<TextFieldValue> mutableState3 = mutableStateIsEnabledMessage2;
                        Object objICustomTabsCallback_Parcel6 = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion6 | zIsEnabledMessageCompanion7) || objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel6 = (Function1) new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$4$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                                    return ColorUtils(keyEvent.ColorUtils);
                                }

                                public final Boolean ColorUtils(android.view.KeyEvent keyEvent) {
                                    boolean z3 = KeyEvent_androidKt.FlutterError(keyEvent) == 0 && TextRange.Messages_gKt(TimePickerKt.FlutterError(mutableState3).getIsEnabledMessage()) == 0;
                                    if (z3) {
                                        TimePickerState timePickerState7 = timePickerState6;
                                        Selection.Companion companion15 = Selection.INSTANCE;
                                        timePickerState7.IsEnabledMessage(Selection.Companion.ColorUtilsCompanion());
                                    }
                                    return Boolean.valueOf(z3);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel6);
                        }
                        composer2.Messages_gKt();
                        Modifier modifierColorUtilsCompanion = KeyInputModifierKt.ColorUtilsCompanion(companion14, (Function1) objICustomTabsCallback_Parcel6);
                        TextFieldValue textFieldValueFlutterError = TimePickerKt.FlutterError(mutableStateIsEnabledMessage2);
                        composer2.IsEnabledMessage(-1645131419);
                        boolean zIsEnabledMessageCompanion8 = composer2.IsEnabledMessageCompanion(timePickerState);
                        boolean zIsEnabledMessageCompanion9 = composer2.IsEnabledMessageCompanion(mutableStateIsEnabledMessage2);
                        final TimePickerState timePickerState7 = timePickerState;
                        final MutableState<TextFieldValue> mutableState4 = mutableStateIsEnabledMessage2;
                        Object objICustomTabsCallback_Parcel7 = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion8 | zIsEnabledMessageCompanion9) || objICustomTabsCallback_Parcel7 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel7 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    ColorUtils(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(TextFieldValue textFieldValue) {
                                    Selection.Companion companion15 = Selection.INSTANCE;
                                    int iColorUtils = Selection.Companion.ColorUtils();
                                    TimePickerState timePickerState8 = timePickerState7;
                                    TextFieldValue textFieldValueFlutterError2 = TimePickerKt.FlutterError(mutableState4);
                                    final MutableState<TextFieldValue> mutableState5 = mutableState4;
                                    TimePickerKt.FlutterError(iColorUtils, timePickerState8, textFieldValue, textFieldValueFlutterError2, 59, new Function1<TextFieldValue, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$5$1.1
                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                            IsEnabledMessage(textFieldValue2);
                                            return Unit.INSTANCE;
                                        }

                                        public final void IsEnabledMessage(TextFieldValue textFieldValue2) {
                                            mutableState5.IsEnabledMessage(textFieldValue2);
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }
                                    });
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel7);
                        }
                        Function1 function12 = (Function1) objICustomTabsCallback_Parcel7;
                        composer2.Messages_gKt();
                        TimePickerState timePickerState8 = timePickerState;
                        Selection.Companion companion15 = Selection.INSTANCE;
                        int iColorUtils = Selection.Companion.ColorUtils();
                        ImeAction.Companion companion16 = ImeAction.INSTANCE;
                        int iColorUtilsCompanion2 = ImeAction.Companion.ColorUtilsCompanion();
                        KeyboardType.Companion companion17 = KeyboardType.INSTANCE;
                        KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, false, KeyboardType.Companion.ColorUtils(), iColorUtilsCompanion2, null, 19, null);
                        composer2.IsEnabledMessage(-1645130777);
                        boolean zIsEnabledMessageCompanion10 = composer2.IsEnabledMessageCompanion(timePickerState);
                        final TimePickerState timePickerState9 = timePickerState;
                        Object objICustomTabsCallback_Parcel8 = composer2.ICustomTabsCallback_Parcel();
                        if (zIsEnabledMessageCompanion10 || objICustomTabsCallback_Parcel8 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel8 = (Function1) new Function1<KeyboardActionScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$1$1$6$1
                                public final void ColorUtils(KeyboardActionScope keyboardActionScope) {
                                    TimePickerState timePickerState10 = timePickerState9;
                                    Selection.Companion companion18 = Selection.INSTANCE;
                                    timePickerState10.IsEnabledMessage(Selection.Companion.ColorUtils());
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(KeyboardActionScope keyboardActionScope) {
                                    ColorUtils(keyboardActionScope);
                                    return Unit.INSTANCE;
                                }

                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel8);
                        }
                        composer2.Messages_gKt();
                        TimePickerKt.ColorUtils(modifierColorUtilsCompanion, textFieldValueFlutterError, function12, timePickerState8, iColorUtils, keyboardOptions2, new KeyboardActions(null, null, (Function1) objICustomTabsCallback_Parcel8, null, null, null, 59, null), timePickerColors, composer2, 24576, 0);
                        return;
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), composerFlutterError, ProvidedValue.ColorUtils | 48);
            composerFlutterError.IsEnabledMessage(565126032);
            if (!timePickerState.getColorUtils()) {
                Modifier modifierIsEnabledMessage2 = PaddingKt.IsEnabledMessage(Modifier.INSTANCE, WakelockPlusApiCompanionExternalSyntheticLambda1, 0.0f, 0.0f, 0.0f, 14);
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion9 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessage2);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils2 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion12 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion13 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                    composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                    composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                }
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion14 = Modifier.INSTANCE;
                TimeInputTokens timeInputTokens2 = TimeInputTokens.INSTANCE;
                float fIsEnabledMessage = TimeInputTokens.IsEnabledMessage();
                TimeInputTokens timeInputTokens3 = TimeInputTokens.INSTANCE;
                IsEnabledMessage(SizeKt.IsEnabledMessage(companion14, fIsEnabledMessage, TimeInputTokens.IsEnabledMessageCompanion()), timePickerState, timePickerColors, composerFlutterError, ((i3 >> 3) & 112) | 6 | ((i3 << 3) & 896));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeInputImpl$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.ColorUtilsCompanion(modifier, timePickerColors, timePickerState, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessageCompanion(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(755539561);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalIsEnabledMessage = Arrangement.IsEnabledMessage();
            composerFlutterError.IsEnabledMessage(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(horizontalOrVerticalIsEnabledMessage, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ColorUtilsCompanion(timePickerState, timePickerColors, composerFlutterError, (i2 & 14) | (i2 & 112));
            composerFlutterError.IsEnabledMessage(-552392411);
            if (!timePickerState.getColorUtils()) {
                Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(Modifier.INSTANCE, 0.0f, WakelockPlusApiCompanionExternalSyntheticLambda1, 0.0f, 0.0f, 13);
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion7 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessage);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils2 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                    composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                    composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                }
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion12 = Modifier.INSTANCE;
                TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
                float fWakelockPlusApiCodec = TimePickerTokens.WakelockPlusApiCodec();
                TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
                int i3 = i2 << 3;
                IsEnabledMessageCompanion(SizeKt.IsEnabledMessage(companion12, fWakelockPlusApiCodec, TimePickerTokens.ArtificialStackFrames()), timePickerState, timePickerColors, composerFlutterError, (i3 & 112) | 6 | (i3 & 896));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalClockDisplay$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.IsEnabledMessageCompanion(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Messages_gKt(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(2054675515);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalIsEnabledMessage = Arrangement.IsEnabledMessage();
            composerFlutterError.IsEnabledMessage(693286680);
            Modifier.Companion companion = Modifier.INSTANCE;
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalIsEnabledMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ColorUtilsCompanion(timePickerState, timePickerColors, composerFlutterError, (i2 & 14) | (i2 & 112));
            composerFlutterError.IsEnabledMessage(952914149);
            if (!timePickerState.getColorUtils()) {
                Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(Modifier.INSTANCE, WakelockPlusApiCompanionExternalSyntheticLambda1, 0.0f, 0.0f, 0.0f, 14);
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion7 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierIsEnabledMessage);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils2 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                    composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                    composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                }
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                Modifier.Companion companion12 = Modifier.INSTANCE;
                TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
                float fICustomTabsCallbackDefault = TimePickerTokens.ICustomTabsCallbackDefault();
                TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
                int i3 = i2 << 3;
                IsEnabledMessage(SizeKt.IsEnabledMessage(companion12, fICustomTabsCallbackDefault, TimePickerTokens.CoroutineDebuggingKt()), timePickerState, timePickerColors, composerFlutterError, (i3 & 112) | 6 | (i3 & 896));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalClockDisplay$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.Messages_gKt(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtilsCompanion(final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-934561141);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            ProvidableCompositionLocal<TextStyle> providableCompositionLocalColorUtils = TextKt.ColorUtils();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(providableCompositionLocalColorUtils, TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, TimePickerTokens.ICustomTabsService()), true), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -477913269, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtils(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer2, int i3) {
                    if ((i3 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    TimePickerState timePickerState2 = timePickerState;
                    TimePickerColors timePickerColors2 = timePickerColors;
                    composer2.IsEnabledMessage(693286680);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Arrangement arrangement = Arrangement.INSTANCE;
                    Arrangement.Horizontal horizontalToggleMessage = Arrangement.ToggleMessage();
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalToggleMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                        composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                        composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                    }
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    Modifier.Companion companion7 = Modifier.INSTANCE;
                    TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
                    float fICustomTabsCallback_Parcel = TimePickerTokens.ICustomTabsCallback_Parcel();
                    TimePickerTokens timePickerTokens3 = TimePickerTokens.INSTANCE;
                    Modifier modifierIsEnabledMessage = SizeKt.IsEnabledMessage(companion7, fICustomTabsCallback_Parcel, TimePickerTokens.ICustomTabsCallbackStub());
                    int iIsEnabledMessageCompanion = timePickerState2.IsEnabledMessageCompanion(TimePickerState.ColorUtilsCompanion(timePickerState2.ColorUtilsCompanion()) + (timePickerState2.IsEnabledMessage() ? 12 : 0));
                    Selection.Companion companion8 = Selection.INSTANCE;
                    TimePickerKt.ColorUtilsCompanion(modifierIsEnabledMessage, iIsEnabledMessageCompanion, timePickerState2, Selection.Companion.ColorUtilsCompanion(), timePickerColors2, composer2, 3078);
                    Modifier.Companion companion9 = Modifier.INSTANCE;
                    float f = TimePickerKt.ColorUtils;
                    TimePickerTokens timePickerTokens4 = TimePickerTokens.INSTANCE;
                    TimePickerKt.FlutterError(SizeKt.IsEnabledMessage(companion9, f, TimePickerTokens.CoroutineDebuggingKt()), composer2, 6);
                    Modifier.Companion companion10 = Modifier.INSTANCE;
                    TimePickerTokens timePickerTokens5 = TimePickerTokens.INSTANCE;
                    float fICustomTabsCallback_Parcel2 = TimePickerTokens.ICustomTabsCallback_Parcel();
                    TimePickerTokens timePickerTokens6 = TimePickerTokens.INSTANCE;
                    Modifier modifierIsEnabledMessage2 = SizeKt.IsEnabledMessage(companion10, fICustomTabsCallback_Parcel2, TimePickerTokens.ICustomTabsCallbackStub());
                    int iFlutterError2 = TimePickerState.FlutterError(timePickerState2.ColorUtils());
                    Selection.Companion companion11 = Selection.INSTANCE;
                    TimePickerKt.ColorUtilsCompanion(modifierIsEnabledMessage2, iFlutterError2, timePickerState2, Selection.Companion.ColorUtils(), timePickerColors2, composer2, 3078);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), composerFlutterError, ProvidedValue.ColorUtils | 48);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockDisplayNumbers$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.ColorUtilsCompanion(timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessageCompanion(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(1261215927);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.IsEnabledMessage(759555873);
            TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1 timePickerKt$HorizontalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (timePickerKt$HorizontalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                timePickerKt$HorizontalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Measurable measurable = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable), "Spacer")) {
                                TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
                                final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, measureScope.ColorUtils(TimePickerTokens.WakelockPlusApiCompanionExternalSyntheticLambda0()), 0, 0, 12));
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    Measurable measurable2 = list.get(i4);
                                    if (!Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable2), "Spacer")) {
                                        arrayList.add(measurable2);
                                    }
                                }
                                ArrayList arrayList2 = arrayList;
                                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                                int size3 = arrayList2.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    arrayList3.add(((Measurable) arrayList2.get(i5)).ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, Constraints.WakelockPlusApiCompanion(j) / 2, 0, 0, 12)));
                                }
                                final ArrayList arrayList4 = arrayList3;
                                return measureScope.IsEnabledMessage(Constraints.WakelockPlusApiCompanion(j), Constraints.Messages_gKt(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        ColorUtilsCompanion(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void ColorUtilsCompanion(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.IsEnabledMessage(arrayList4.get(0), 0, 0, 0.0f);
                                        Placeable.PlacementScope.IsEnabledMessage(arrayList4.get(1), arrayList4.get(0).Messages_gKt, 0, 0.0f);
                                        Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, arrayList4.get(0).Messages_gKt - (placeableColorUtilsCompanion.Messages_gKt / 2), 0, 0.0f);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }
                                });
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i3);
                    }
                };
                composerFlutterError.FlutterError(timePickerKt$HorizontalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) timePickerKt$HorizontalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(TimePickerTokens.WakelockPlusApiCompanioncodec2(), composerFlutterError);
            Intrinsics.checkNotNull(shapeColorUtilsCompanion, "");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeColorUtilsCompanion;
            IsEnabledMessageCompanion(modifier, timePickerState, timePickerColors, measurePolicy, ShapesKt.IsEnabledMessageCompanion(cornerBasedShape), ShapesKt.FlutterError(cornerBasedShape), composerFlutterError, (i2 & 14) | 3072 | (i2 & 112) | (i2 & 896));
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$HorizontalPeriodToggle$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.IsEnabledMessageCompanion(modifier, timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessage(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1898918107);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 256 : 128;
        }
        if ((i2 & 147) == 146 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.IsEnabledMessage(-2030104119);
            TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1 timePickerKt$VerticalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (timePickerKt$VerticalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                timePickerKt$VerticalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, long j) {
                        int size = list.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            Measurable measurable = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable), "Spacer")) {
                                TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
                                final Placeable placeableColorUtilsCompanion = measurable.ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, measureScope.ColorUtils(TimePickerTokens.WakelockPlusApiCompanionExternalSyntheticLambda0()), 3));
                                ArrayList arrayList = new ArrayList(list.size());
                                int size2 = list.size();
                                for (int i4 = 0; i4 < size2; i4++) {
                                    Measurable measurable2 = list.get(i4);
                                    if (!Intrinsics.areEqual(LayoutIdKt.ColorUtils(measurable2), "Spacer")) {
                                        arrayList.add(measurable2);
                                    }
                                }
                                ArrayList arrayList2 = arrayList;
                                ArrayList arrayList3 = new ArrayList(arrayList2.size());
                                int size3 = arrayList2.size();
                                for (int i5 = 0; i5 < size3; i5++) {
                                    arrayList3.add(((Measurable) arrayList2.get(i5)).ColorUtilsCompanion(Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, Constraints.Messages_gKt(j) / 2, 3)));
                                }
                                final ArrayList arrayList4 = arrayList3;
                                return measureScope.IsEnabledMessage(Constraints.WakelockPlusApiCompanion(j), Constraints.Messages_gKt(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1.1
                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                        FlutterError(placementScope);
                                        return Unit.INSTANCE;
                                    }

                                    public final void FlutterError(Placeable.PlacementScope placementScope) {
                                        Placeable.PlacementScope.IsEnabledMessage(arrayList4.get(0), 0, 0, 0.0f);
                                        Placeable.PlacementScope.IsEnabledMessage(arrayList4.get(1), 0, arrayList4.get(0).IsEnabledMessage, 0.0f);
                                        Placeable.PlacementScope.IsEnabledMessage(placeableColorUtilsCompanion, 0, arrayList4.get(0).IsEnabledMessage - (placeableColorUtilsCompanion.IsEnabledMessage / 2), 0.0f);
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    /* JADX WARN: Multi-variable type inference failed */
                                    {
                                        super(1);
                                    }
                                });
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i3);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i3) {
                        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i3);
                    }
                };
                composerFlutterError.FlutterError(timePickerKt$VerticalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) timePickerKt$VerticalPeriodToggle$measurePolicy$1$1ICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(TimePickerTokens.WakelockPlusApiCompanioncodec2(), composerFlutterError);
            Intrinsics.checkNotNull(shapeColorUtilsCompanion, "");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeColorUtilsCompanion;
            IsEnabledMessageCompanion(modifier, timePickerState, timePickerColors, measurePolicy, ShapesKt.ColorUtils(cornerBasedShape), ShapesKt.IsEnabledMessage(cornerBasedShape), composerFlutterError, (i2 & 14) | 3072 | (i2 & 112) | (i2 & 896));
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$VerticalPeriodToggle$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.IsEnabledMessage(modifier, timePickerState, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessageCompanion(final Modifier modifier, final TimePickerState timePickerState, final TimePickerColors timePickerColors, final MeasurePolicy measurePolicy, final Shape shape, final Shape shape2, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(1374241901);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(measurePolicy) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(shape) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(shape2) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i2) != 74898 || !composerFlutterError.ICustomTabsServiceDefault()) {
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            BorderStroke borderStrokeIsEnabledMessageCompanion = BorderStrokeKt.IsEnabledMessageCompanion(TimePickerTokens.WakelockPlusApiCompanionExternalSyntheticLambda0(), timePickerColors.getIsEnabledMessage());
            TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
            Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(TimePickerTokens.WakelockPlusApiCompanioncodec2(), composerFlutterError);
            Intrinsics.checkNotNull(shapeColorUtilsCompanion, "");
            CornerBasedShape cornerBasedShape = (CornerBasedShape) shapeColorUtilsCompanion;
            Strings.Companion companion = Strings.INSTANCE;
            final String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.INotificationSideChannel_Parcel), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-2008454294);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion((Object) strIsEnabledMessage);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ColorUtils(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver);
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, strIsEnabledMessage);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierColorUtilsCompanion = BorderKt.ColorUtilsCompanion(SelectableGroupKt.FlutterError(modifier.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel))), borderStrokeIsEnabledMessageCompanion, cornerBasedShape);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierColorUtilsCompanion);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            boolean zMessages_gKt = timePickerState.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1654477599);
            int i3 = i2 & 112;
            boolean z = i3 == 32;
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$1$1
                    public final void IsEnabledMessage() {
                        timePickerState.ColorUtils(false);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessage();
                        return Unit.INSTANCE;
                    }

                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            ComposableSingletons$TimePickerKt composableSingletons$TimePickerKt = ComposableSingletons$TimePickerKt.ColorUtilsCompanion;
            int i4 = (i2 << 3) & 7168;
            IsEnabledMessage(!zMessages_gKt, shape, (Function0) objICustomTabsCallback_Parcel2, timePickerColors, ComposableSingletons$TimePickerKt.IsEnabledMessage(), composerFlutterError, ((i2 >> 9) & 112) | 24576 | i4);
            SpacerKt.IsEnabledMessageCompanion(BackgroundKt.IsEnabledMessage(ZIndexModifierKt.IsEnabledMessageCompanion(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Spacer"), 2.0f).FlutterError(SizeKt.IsEnabledMessageCompanion), timePickerColors.getIsEnabledMessage(), RectangleShapeKt.ColorUtilsCompanion()), composerFlutterError);
            boolean zMessages_gKt2 = timePickerState.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1654478145);
            boolean z2 = i3 == 32;
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z2 || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$2$2$1
                    public final void ColorUtils() {
                        timePickerState.ColorUtils(true);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtils();
                        return Unit.INSTANCE;
                    }

                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            Function0 function0 = (Function0) objICustomTabsCallback_Parcel3;
            composerFlutterError.Messages_gKt();
            ComposableSingletons$TimePickerKt composableSingletons$TimePickerKt2 = ComposableSingletons$TimePickerKt.ColorUtilsCompanion;
            IsEnabledMessage(zMessages_gKt2, shape2, function0, timePickerColors, ComposableSingletons$TimePickerKt.FlutterError(), composerFlutterError, ((i2 >> 12) & 112) | 24576 | i4);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$PeriodToggleImpl$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.IsEnabledMessageCompanion(modifier, timePickerState, timePickerColors, measurePolicy, shape, shape2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void IsEnabledMessage(final boolean z, final Shape shape, final Function0<Unit> function0, final TimePickerColors timePickerColors, final Function3<? super RowScope, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1937408098);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.FlutterError(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(shape) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function3) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            long j = z ? timePickerColors.ToggleMessage : timePickerColors.WakelockPlusApiCompanion;
            long j2 = z ? timePickerColors.WakelockPlusApi : timePickerColors.Messages_gKt;
            Modifier modifierFlutterError = ZIndexModifierKt.IsEnabledMessageCompanion(Modifier.INSTANCE, z ? 0.0f : 1.0f).FlutterError(SizeKt.IsEnabledMessageCompanion);
            composerFlutterError.IsEnabledMessage(526522672);
            boolean z2 = (i2 & 14) == 4;
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z2 || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$1$1
                    public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, z);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessage(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierFlutterError2 = modifierFlutterError.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel));
            PaddingValues paddingValuesIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(Dp.FlutterError(0.0f));
            ButtonDefaults buttonDefaults = ButtonDefaults.IsEnabledMessage;
            ButtonKt.IsEnabledMessageCompanion(function0, modifierFlutterError2, false, shape, ButtonDefaults.IsEnabledMessage(j2, j, 0L, 0L, composerFlutterError, 12), null, null, paddingValuesIsEnabledMessageCompanion, null, function3, composerFlutterError, ((i2 >> 6) & 14) | 12582912 | ((i2 << 6) & 7168) | ((i2 << 15) & 1879048192), 356);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ToggleItem$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.IsEnabledMessage(z, shape, function0, timePickerColors, function3, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtilsCompanion(final Modifier modifier, final int i, final TimePickerState timePickerState, final int i2, final TimePickerColors timePickerColors, Composer composer, final int i3) {
        int i4;
        int iColorUtilsCompanion;
        Composer composerFlutterError = composer.FlutterError(21099367);
        if ((i3 & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 16384 : 8192;
        }
        if ((i4 & 9363) != 9362 || !composerFlutterError.ICustomTabsServiceDefault()) {
            boolean zColorUtils = Selection.ColorUtils(timePickerState.ToggleMessageCompanion(), i2);
            Selection.Companion companion = Selection.INSTANCE;
            if (Selection.ColorUtils(i2, Selection.Companion.ColorUtilsCompanion())) {
                Strings.Companion companion2 = Strings.INSTANCE;
                iColorUtilsCompanion = Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityServiceStub);
            } else {
                Strings.Companion companion3 = Strings.INSTANCE;
                iColorUtilsCompanion = Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityService_Parcel);
            }
            final String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(iColorUtilsCompanion, composerFlutterError);
            long j = zColorUtils ? timePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda1 : timePickerColors.WakelockPlusApiCodec;
            final long j2 = zColorUtils ? timePickerColors.ArtificialStackFrames : timePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda0;
            composerFlutterError.IsEnabledMessage(773894976);
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composerFlutterError));
                composerFlutterError.FlutterError(compositionScopedCoroutineScopeCanceller);
                objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
            }
            composerFlutterError.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-633372797);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion((Object) strIsEnabledMessage);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ColorUtilsCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        Role.Companion companion4 = Role.INSTANCE;
                        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, Role.Companion.FlutterError());
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, strIsEnabledMessage);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(modifier, true, (Function1) objICustomTabsCallback_Parcel2);
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(TimePickerTokens.ICustomTabsCallbackStubProxy(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-633372653);
            boolean z = (i4 & 7168) == 2048;
            boolean z2 = (i4 & 896) == 256;
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(colorUtilsCompanion);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage | z2 | z) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$2$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion() {
                        if (Selection.ColorUtils(i2, timePickerState.ToggleMessageCompanion())) {
                            return;
                        }
                        timePickerState.IsEnabledMessage(i2);
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(timePickerState, null), 3, null);
                    }

                    /* JADX INFO: renamed from: androidx.compose.material3.TimePickerKt$TimeSelector$2$1$1, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerKt$TimeSelector$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1218}, ToggleMessage = {}, ToggleMessageCompanion = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int ColorUtilsCompanion;
                        final /* synthetic */ TimePickerState IsEnabledMessageCompanion;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.ColorUtilsCompanion;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.ColorUtilsCompanion = 1;
                                if (this.IsEnabledMessageCompanion.IsEnabledMessage(this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.IsEnabledMessageCompanion, continuation);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(TimePickerState timePickerState, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.IsEnabledMessageCompanion = timePickerState;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            SurfaceKt.FlutterError(zColorUtils, (Function0) objICustomTabsCallback_Parcel3, modifierIsEnabledMessage, false, shapeColorUtilsCompanion, j, 0L, 0.0f, 0.0f, null, null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1338709103, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    IsEnabledMessageCompanion(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(Composer composer2, int i5) {
                    if ((i5 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        final String strIsEnabledMessageCompanion = TimePickerKt.IsEnabledMessageCompanion(i2, timePickerState.getColorUtils(), i, composer2);
                        Alignment.Companion companion4 = Alignment.INSTANCE;
                        Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
                        int i6 = i;
                        long j3 = j2;
                        composer2.IsEnabledMessage(733328855);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, false, composer2);
                        composer2.IsEnabledMessage(-1323940314);
                        int iFlutterError = ComposablesKt.FlutterError(composer2);
                        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                        ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                        Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(companion5);
                        if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                            ComposablesKt.IsEnabledMessageCompanion();
                        }
                        composer2.ICustomTabsServiceStubProxy();
                        if (composer2.getICustomTabsCallbackStub()) {
                            composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                        } else {
                            composer2.IEngagementSignalsCallback();
                        }
                        Composer composerColorUtils = Updater.ColorUtils(composer2);
                        ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                        ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                        ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                        Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                        if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                            composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                            composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                        }
                        function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                        composer2.IsEnabledMessage(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        composer2.IsEnabledMessage(992582240);
                        boolean zIsEnabledMessageCompanion2 = composer2.IsEnabledMessageCompanion((Object) strIsEnabledMessageCompanion);
                        Object objICustomTabsCallback_Parcel4 = composer2.ICustomTabsCallback_Parcel();
                        if (zIsEnabledMessageCompanion2 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel4 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$3$1$1$1
                                public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, strIsEnabledMessageCompanion);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                    ColorUtilsCompanion(semanticsPropertyReceiver);
                                    return Unit.INSTANCE;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel4);
                        }
                        composer2.Messages_gKt();
                        TextKt.IsEnabledMessage(ActualJvm_jvmKt.ColorUtilsCompanion(i6, 2, 0, 6), companion10.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel4)), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 131064);
                        composer2.Messages_gKt();
                        composer2.ToggleMessageCompanion();
                        composer2.Messages_gKt();
                        composer2.Messages_gKt();
                        return;
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            }), composerFlutterError, 0, 1992);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$TimeSelector$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.ColorUtilsCompanion(modifier, i, timePickerState, i2, timePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i3 | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final void FlutterError(final TimePickerState timePickerState, final TimePickerColors timePickerColors, final boolean z, Composer composer, final int i) {
        int i2;
        List<Integer> list;
        Composer composerFlutterError = composer.FlutterError(-1525091100);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(timePickerColors) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 256 : 128;
        }
        if ((i2 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Modifier modifierIsEnabledMessage = BackgroundKt.IsEnabledMessage(Modifier.INSTANCE, timePickerColors.getFlutterError(), RoundedCornerShapeKt.ColorUtils());
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            Modifier modifierFlutterError = SizeKt.ToggleMessageCompanion(modifierIsEnabledMessage, TimePickerTokens.IsEnabledMessageCompanion()).FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$1
                public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver);
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    IsEnabledMessageCompanion(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }
            }));
            int iToggleMessageCompanion = timePickerState.ToggleMessageCompanion();
            Selection.Companion companion = Selection.INSTANCE;
            if (Selection.ColorUtils(iToggleMessageCompanion, Selection.Companion.ColorUtils())) {
                list = Messages_gKt;
            } else {
                list = ColorUtilsCompanion;
            }
            CrossfadeKt.IsEnabledMessage(list, modifierFlutterError, AnimationSpecKt.ColorUtilsCompanion(XPDynamicLineChartView.LINE_CHART_ANIMATION_DURATION, 0, (Easing) null, 6), null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1628166511, new Function3<List<? extends Integer>, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(List<? extends Integer> list2, Composer composer2, Integer num) {
                    IsEnabledMessage(list2, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(final List<Integer> list2, Composer composer2, int i3) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    ClockDialModifier clockDialModifier = new ClockDialModifier(timePickerState, z);
                    TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
                    Modifier modifierFlutterError2 = DrawModifierKt.FlutterError(SizeKt.ToggleMessageCompanion(clockDialModifier, TimePickerTokens.IsEnabledMessageCompanion()), new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$drawSelector$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                            IsEnabledMessage(contentDrawScope);
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
                            long jColorUtils = OffsetKt.ColorUtils(contentDrawScope.IsEnabledMessageCompanion(DpOffset.FlutterError(timePickerState.WakelockPlusApiCompanion())), contentDrawScope.IsEnabledMessageCompanion(DpOffset.ColorUtils(timePickerState.WakelockPlusApiCompanion())));
                            TimePickerTokens timePickerTokens3 = TimePickerTokens.INSTANCE;
                            float fIsEnabledMessageCompanion = contentDrawScope.IsEnabledMessageCompanion(TimePickerTokens.ToggleMessage()) / 2.0f;
                            long toggleMessageCompanion = timePickerColors.getToggleMessageCompanion();
                            Color.Companion companion3 = Color.INSTANCE;
                            long jIsEnabledMessageCompanion = Color.Companion.IsEnabledMessageCompanion();
                            BlendMode.Companion companion4 = BlendMode.INSTANCE;
                            ContentDrawScope contentDrawScope2 = contentDrawScope;
                            DrawScope.CC.FlutterError(contentDrawScope2, jIsEnabledMessageCompanion, fIsEnabledMessageCompanion, jColorUtils, 0.0f, null, BlendMode.Companion.IsEnabledMessage(), 56);
                            contentDrawScope.FlutterError();
                            BlendMode.Companion companion5 = BlendMode.INSTANCE;
                            DrawScope.CC.FlutterError(contentDrawScope2, toggleMessageCompanion, fIsEnabledMessageCompanion, jColorUtils, 0.0f, null, BlendMode.Companion.ICustomTabsService_Parcel(), 56);
                            TimePickerTokens timePickerTokens4 = TimePickerTokens.INSTANCE;
                            float fIsEnabledMessageCompanion2 = contentDrawScope.IsEnabledMessageCompanion(TimePickerTokens.Messages_gKt());
                            long jColorUtilsCompanion = Offset.ColorUtilsCompanion(jColorUtils, OffsetKt.ColorUtils(((float) Math.cos(((Number) timePickerState.IsEnabledMessageCompanion().ColorUtils.getIsEnabledMessage()).floatValue())) * fIsEnabledMessageCompanion, ((float) Math.sin(((Number) timePickerState.IsEnabledMessageCompanion().ColorUtils.getIsEnabledMessage()).floatValue())) * fIsEnabledMessageCompanion));
                            long jIsEnabledMessageCompanion2 = androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(contentDrawScope.ToggleMessageCompanion());
                            BlendMode.Companion companion6 = BlendMode.INSTANCE;
                            DrawScope.CC.IsEnabledMessageCompanion(contentDrawScope2, toggleMessageCompanion, jIsEnabledMessageCompanion2, jColorUtilsCompanion, fIsEnabledMessageCompanion2, 0, 0.0f, BlendMode.Companion.ICustomTabsServiceStub(), PsExtractor.VIDEO_STREAM_MASK);
                            TimePickerTokens timePickerTokens5 = TimePickerTokens.INSTANCE;
                            DrawScope.CC.FlutterError(contentDrawScope2, toggleMessageCompanion, contentDrawScope.IsEnabledMessageCompanion(TimePickerTokens.ColorUtilsCompanion()) / 2.0f, androidx.compose.ui.geometry.SizeKt.IsEnabledMessageCompanion(contentDrawScope.ToggleMessageCompanion()), 0.0f, null, 0, 120);
                            long j = timePickerColors.ColorUtilsCompanion;
                            BlendMode.Companion companion7 = BlendMode.INSTANCE;
                            DrawScope.CC.FlutterError(contentDrawScope2, j, fIsEnabledMessageCompanion, jColorUtils, 0.0f, null, BlendMode.Companion.WakelockPlusApiCompanioncodec2(), 56);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    });
                    float f = TimePickerKt.ToggleMessageCompanion;
                    final TimePickerColors timePickerColors2 = timePickerColors;
                    final TimePickerState timePickerState2 = timePickerState;
                    final boolean z2 = z;
                    TimePickerKt.ColorUtils(modifierFlutterError2, f, ComposableLambdaKt.ColorUtilsCompanion(composer2, -1385633737, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$2.1
                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            IsEnabledMessage(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage(Composer composer3, int i4) {
                            if ((i4 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                ProvidedValue providedValue = new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(timePickerColors2.ColorUtils), true);
                                final List<Integer> list3 = list2;
                                final TimePickerState timePickerState3 = timePickerState2;
                                final boolean z3 = z2;
                                CompositionLocalKt.ColorUtilsCompanion(providedValue, ComposableLambdaKt.ColorUtilsCompanion(composer3, -2018362505, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt.ClockFace.2.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                        IsEnabledMessageCompanion(composer4, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                                    */
                                    public final void IsEnabledMessageCompanion(androidx.compose.runtime.Composer r11, int r12) {
                                        /*
                                            Method dump skipped, instruction units count: 233
                                            To view this dump change 'Code comments level' option to 'DEBUG'
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt$ClockFace$2.AnonymousClass1.C00731.IsEnabledMessageCompanion(androidx.compose.runtime.Composer, int):void");
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }
                                }), composer3, ProvidedValue.ColorUtils | 48);
                                return;
                            }
                            composer3.ICustomTabsCallbackStub();
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }
                    }), composer2, 432, 0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            }), composerFlutterError, 24576, 8);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockFace$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.FlutterError(timePickerState, timePickerColors, z, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final String IsEnabledMessageCompanion(int i, boolean z, int i2, Composer composer) {
        int iColorUtilsCompanion;
        Selection.Companion companion = Selection.INSTANCE;
        if (Selection.ColorUtils(i, Selection.Companion.ColorUtils())) {
            Strings.Companion companion2 = Strings.INSTANCE;
            iColorUtilsCompanion = Strings.ColorUtilsCompanion(R.string.INotificationSideChannelStub);
        } else if (z) {
            Strings.Companion companion3 = Strings.INSTANCE;
            iColorUtilsCompanion = Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityCallbackStubProxy);
        } else {
            Strings.Companion companion4 = Strings.INSTANCE;
            iColorUtilsCompanion = Strings.ColorUtilsCompanion(R.string.ITrustedWebActivityServiceStubProxy);
        }
        return Strings_androidKt.FlutterError(iColorUtilsCompanion, new Object[]{Integer.valueOf(i2)}, composer);
    }

    static {
        List<Integer> listListOf = CollectionsKt.listOf((Object[]) new Integer[]{12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11});
        ColorUtilsCompanion = listListOf;
        ArrayList arrayList = new ArrayList(listListOf.size());
        int size = listListOf.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(Integer.valueOf((listListOf.get(i).intValue() % 12) + 12));
        }
        FlutterError = arrayList;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = Dp.FlutterError(12.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ TextFieldValue IsEnabledMessage(MutableState mutableState) {
        return (TextFieldValue) mutableState.getIsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ TextFieldValue FlutterError(MutableState mutableState) {
        return (TextFieldValue) mutableState.getIsEnabledMessage();
    }

    public static final /* synthetic */ void FlutterError(final Modifier modifier, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(2100674302);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            TextStyle textStyle = (TextStyle) composerFlutterError.IsEnabledMessage((CompositionLocal) TextKt.ColorUtils());
            TextAlign.Companion companion = TextAlign.INSTANCE;
            int iFlutterError = TextAlign.Companion.FlutterError();
            LineHeightStyle.Alignment.Companion companion2 = LineHeightStyle.Alignment.INSTANCE;
            float fColorUtilsCompanion = LineHeightStyle.Alignment.Companion.ColorUtilsCompanion();
            LineHeightStyle.Trim.Companion companion3 = LineHeightStyle.Trim.INSTANCE;
            TextStyle textStyleColorUtilsCompanion = TextStyle.ColorUtilsCompanion(textStyle, 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, iFlutterError, 0, 0L, null, null, new LineHeightStyle(fColorUtilsCompanion, LineHeightStyle.Trim.Companion.ColorUtils(), null), 0, 0, null, 15695871);
            Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(modifier, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$1
                public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                }

                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    IsEnabledMessageCompanion(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }
            });
            Alignment.Companion companion4 = Alignment.INSTANCE;
            Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
            composerFlutterError.IsEnabledMessage(733328855);
            MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError2));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            TimeInputTokens timeInputTokens = TimeInputTokens.INSTANCE;
            TextKt.IsEnabledMessage(Global.COLON, null, ColorSchemeKt.ColorUtilsCompanion(TimeInputTokens.ToggleMessageCompanion(), composerFlutterError), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleColorUtilsCompanion, composerFlutterError, 6, 0, 65530);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$DisplaySeparator$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.FlutterError(modifier, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    public static final /* synthetic */ void ColorUtilsCompanion(final Modifier modifier, final TimePickerState timePickerState, final int i, final boolean z, Composer composer, final int i2) {
        int i3;
        boolean zAreEqual;
        String str;
        ?? r5;
        Composer composerFlutterError = composer.FlutterError(-1420123631);
        if ((i2 & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(timePickerState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerFlutterError.FlutterError(z) ? 2048 : 1024;
        }
        if ((i3 & 1171) != 1170 || !composerFlutterError.ICustomTabsServiceDefault()) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            TextStyle textStyleIsEnabledMessage = TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, TimePickerTokens.FlutterError());
            final float fIsEnabledMessageCompanion = ((Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).IsEnabledMessageCompanion(WakelockPlusApiCompanion);
            composerFlutterError.IsEnabledMessage(-1652988653);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                Offset.Companion companion = Offset.ColorUtilsCompanion;
                objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Offset.ColorUtilsCompanion(Offset.Companion.IsEnabledMessageCompanion()), null, 2, null);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(773894976);
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                CompositionScopedCoroutineScopeCanceller compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composerFlutterError));
                composerFlutterError.FlutterError(compositionScopedCoroutineScopeCanceller);
                objICustomTabsCallback_Parcel2 = compositionScopedCoroutineScopeCanceller;
            }
            composerFlutterError.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel2).getColorUtilsCompanion();
            composerFlutterError.Messages_gKt();
            final String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(timePickerState.ToggleMessageCompanion(), timePickerState.getColorUtils(), i, composerFlutterError);
            String strColorUtilsCompanion = ActualJvm_jvmKt.ColorUtilsCompanion(i, 0, 0, 7);
            int iToggleMessageCompanion = timePickerState.ToggleMessageCompanion();
            Selection.Companion companion2 = Selection.INSTANCE;
            if (Selection.ColorUtils(iToggleMessageCompanion, Selection.Companion.ColorUtils())) {
                zAreEqual = Intrinsics.areEqual(ActualJvm_jvmKt.ColorUtilsCompanion(TimePickerState.FlutterError(timePickerState.ColorUtils()), 0, 0, 7), strColorUtilsCompanion);
            } else {
                zAreEqual = Intrinsics.areEqual(ActualJvm_jvmKt.ColorUtilsCompanion(TimePickerState.ColorUtilsCompanion(timePickerState.ColorUtilsCompanion()) + (timePickerState.IsEnabledMessage() ? 12 : 0), 0, 0, 7), strColorUtilsCompanion);
            }
            final boolean z2 = zAreEqual;
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
            Modifier modifierToggleMessageCompanion = SizeKt.ToggleMessageCompanion(InteractiveComponentSizeKt.IsEnabledMessageCompanion(modifier), WakelockPlusApi);
            composerFlutterError.IsEnabledMessage(-1652987978);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function1) new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$1$1
                    public final void ColorUtils(LayoutCoordinates layoutCoordinates) {
                        MutableState<Offset> mutableState2 = mutableState;
                        Rect rectIsEnabledMessageCompanion = LayoutCoordinatesKt.IsEnabledMessageCompanion(layoutCoordinates);
                        mutableState2.IsEnabledMessage(Offset.ColorUtilsCompanion(OffsetKt.ColorUtils(rectIsEnabledMessageCompanion.ColorUtils + ((rectIsEnabledMessageCompanion.IsEnabledMessageCompanion - rectIsEnabledMessageCompanion.ColorUtils) / 2.0f), rectIsEnabledMessageCompanion.FlutterError + ((rectIsEnabledMessageCompanion.IsEnabledMessage - rectIsEnabledMessageCompanion.FlutterError) / 2.0f))));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(LayoutCoordinates layoutCoordinates) {
                        ColorUtils(layoutCoordinates);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierIsEnabledMessageCompanion = FocusableKt.IsEnabledMessageCompanion(OnGloballyPositionedModifierKt.FlutterError(modifierToggleMessageCompanion, (Function1) objICustomTabsCallback_Parcel3), true, null);
            composerFlutterError.IsEnabledMessage(-1652987865);
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(colorUtilsCompanion);
            boolean z3 = (i3 & 112) == 32;
            boolean zFlutterError = composerFlutterError.FlutterError(fIsEnabledMessageCompanion);
            boolean z4 = (i3 & 7168) == 2048;
            boolean zFlutterError2 = composerFlutterError.FlutterError(z2);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (((z3 | zIsEnabledMessage | zFlutterError | z4) || zFlutterError2) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                str = strColorUtilsCompanion;
                r5 = 0;
                objICustomTabsCallback_Parcel4 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ColorUtilsCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        final CoroutineScope coroutineScope = colorUtilsCompanion;
                        final TimePickerState timePickerState2 = timePickerState;
                        final float f = fIsEnabledMessageCompanion;
                        final boolean z5 = z;
                        final MutableState<Offset> mutableState2 = mutableState;
                        SemanticsPropertiesKt.ToggleMessageCompanion(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$2$1.1

                            /* JADX INFO: renamed from: androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1, reason: invalid class name and collision with other inner class name */
                            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TimePicker.kt", FlutterError = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1496}, ToggleMessage = {}, ToggleMessageCompanion = {})
                            static final class C00741 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ MutableState<Offset> ColorUtils;
                                final /* synthetic */ float ColorUtilsCompanion;
                                final /* synthetic */ boolean FlutterError;
                                int IsEnabledMessage;
                                final /* synthetic */ TimePickerState IsEnabledMessageCompanion;

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.IsEnabledMessage;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        this.IsEnabledMessage = 1;
                                        if (this.IsEnabledMessageCompanion.ColorUtils(Offset.ToggleMessage(((Offset) this.ColorUtils.getIsEnabledMessage()).ColorUtils), Offset.Messages_gKt(((Offset) this.ColorUtils.getIsEnabledMessage()).ColorUtils), this.ColorUtilsCompanion, this.FlutterError, this) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } else {
                                        if (i != 1) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        ResultKt.throwOnFailure(obj);
                                    }
                                    return Unit.INSTANCE;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                    return ((C00741) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                }

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                    return new C00741(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError, this.ColorUtils, continuation);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                C00741(TimePickerState timePickerState, float f, boolean z, MutableState<Offset> mutableState, Continuation<? super C00741> continuation) {
                                    super(2, continuation);
                                    this.IsEnabledMessageCompanion = timePickerState;
                                    this.ColorUtilsCompanion = f;
                                    this.FlutterError = z;
                                    this.ColorUtils = mutableState;
                                }
                            }

                            @Override // kotlin.jvm.functions.Function0
                            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke() {
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new C00741(timePickerState2, f, z5, mutableState2, null), 3, null);
                                return Boolean.TRUE;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }
                        });
                        SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, z2);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            } else {
                str = strColorUtilsCompanion;
                r5 = 0;
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(modifierIsEnabledMessageCompanion, true, (Function1) objICustomTabsCallback_Parcel4);
            composerFlutterError.IsEnabledMessage(733328855);
            MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, (boolean) r5, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, Integer.valueOf((int) r5));
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier.Companion companion8 = Modifier.INSTANCE;
            composerFlutterError.IsEnabledMessage(859631475);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion((Object) strIsEnabledMessageCompanion);
            Object objICustomTabsCallback_Parcel5 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel5 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$3$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessageCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, strIsEnabledMessageCompanion);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel5);
            }
            composerFlutterError.Messages_gKt();
            TextKt.IsEnabledMessage(str, SemanticsModifierKt.IsEnabledMessage(companion8, (Function1) objICustomTabsCallback_Parcel5), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleIsEnabledMessage, composerFlutterError, 0, 0, 65532);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$ClockText$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.ColorUtilsCompanion(modifier, timePickerState, i, z, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public static final /* synthetic */ void FlutterError(int i, TimePickerState timePickerState, TextFieldValue textFieldValue, TextFieldValue textFieldValue2, int i2, Function1 function1) {
        int iDigitToInt;
        if (Intrinsics.areEqual(textFieldValue.ColorUtilsCompanion.getColorUtils(), textFieldValue2.ColorUtilsCompanion.getColorUtils())) {
            function1.invoke(textFieldValue);
            return;
        }
        if (textFieldValue.ColorUtilsCompanion.getColorUtils().length() == 0) {
            Selection.Companion companion = Selection.INSTANCE;
            if (Selection.ColorUtils(i, Selection.Companion.ColorUtilsCompanion())) {
                timePickerState.ColorUtils(0);
            } else {
                timePickerState.ToggleMessageCompanion(-1.5707964f);
            }
            function1.invoke(TextFieldValue.IsEnabledMessageCompanion(textFieldValue, ""));
            return;
        }
        try {
            if (textFieldValue.ColorUtilsCompanion.getColorUtils().length() == 3 && TextRange.Messages_gKt(textFieldValue.getIsEnabledMessage()) == 1) {
                iDigitToInt = CharsKt.digitToInt(textFieldValue.ColorUtilsCompanion.getColorUtils().charAt(0));
            } else {
                iDigitToInt = Integer.parseInt(textFieldValue.ColorUtilsCompanion.getColorUtils());
            }
            if (iDigitToInt <= i2) {
                Selection.Companion companion2 = Selection.INSTANCE;
                if (!Selection.ColorUtils(i, Selection.Companion.ColorUtilsCompanion())) {
                    timePickerState.ToggleMessageCompanion((iDigitToInt * 0.10471976f) - 1.5707964f);
                } else {
                    timePickerState.ColorUtils(iDigitToInt);
                    if (iDigitToInt > 1 && !timePickerState.getColorUtils()) {
                        Selection.Companion companion3 = Selection.INSTANCE;
                        timePickerState.IsEnabledMessage(Selection.Companion.ColorUtils());
                    }
                }
                if (textFieldValue.ColorUtilsCompanion.getColorUtils().length() > 2) {
                    textFieldValue = TextFieldValue.IsEnabledMessageCompanion(textFieldValue, String.valueOf(textFieldValue.ColorUtilsCompanion.getColorUtils().charAt(0)));
                }
                function1.invoke(textFieldValue);
            }
        } catch (NumberFormatException | IllegalArgumentException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e1 A[PHI: r18
      0x00e1: PHI (r18v1 int) = (r18v0 int), (r18v5 int), (r18v6 int) binds: [B:75:0x00cf, B:82:0x00df, B:81:0x00dc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtils(final androidx.compose.ui.Modifier r117, final androidx.compose.ui.text.input.TextFieldValue r118, final kotlin.jvm.functions.Function1 r119, final androidx.compose.material3.TimePickerState r120, final int r121, androidx.compose.foundation.text.KeyboardOptions r122, androidx.compose.foundation.text.KeyboardActions r123, final androidx.compose.material3.TimePickerColors r124, androidx.compose.runtime.Composer r125, final int r126, final int r127) {
        /*
            Method dump skipped, instruction units count: 1715
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.TimePickerKt.ColorUtils(androidx.compose.ui.Modifier, androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.material3.TimePickerState, int, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, androidx.compose.material3.TimePickerColors, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final /* synthetic */ void ColorUtils(Modifier modifier, final float f, final Function2 function2, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(1548175696);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerFlutterError.FlutterError(f) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            composerFlutterError.IsEnabledMessage(1651957759);
            boolean z = (i3 & 112) == 32;
            MeasurePolicy measurePolicyICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z || measurePolicyICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                measurePolicyICustomTabsCallback_Parcel = new MeasurePolicy() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1
                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final MeasureResult IsEnabledMessage(MeasureScope measureScope, List<? extends Measurable> list, final long j) {
                        Measurable measurable;
                        Measurable measurable2;
                        final float fIsEnabledMessageCompanion = measureScope.IsEnabledMessageCompanion(f);
                        int i5 = 0;
                        long jIsEnabledMessageCompanion = Constraints.IsEnabledMessageCompanion(j, 0, 0, 0, 0, 10);
                        ArrayList arrayList = new ArrayList(list.size());
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            Measurable measurable3 = list.get(i6);
                            Measurable measurable4 = measurable3;
                            if (LayoutIdKt.ColorUtils(measurable4) != LayoutId.Selector && LayoutIdKt.ColorUtils(measurable4) != LayoutId.InnerCircle) {
                                arrayList.add(measurable3);
                            }
                        }
                        ArrayList arrayList2 = arrayList;
                        ArrayList arrayList3 = new ArrayList(arrayList2.size());
                        int size2 = arrayList2.size();
                        for (int i7 = 0; i7 < size2; i7++) {
                            arrayList3.add(((Measurable) arrayList2.get(i7)).ColorUtilsCompanion(jIsEnabledMessageCompanion));
                        }
                        final ArrayList arrayList4 = arrayList3;
                        int size3 = list.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size3) {
                                measurable = null;
                                break;
                            }
                            measurable = list.get(i8);
                            if (LayoutIdKt.ColorUtils(measurable) == LayoutId.Selector) {
                                break;
                            }
                            i8++;
                        }
                        Measurable measurable5 = measurable;
                        int size4 = list.size();
                        while (true) {
                            if (i5 >= size4) {
                                measurable2 = null;
                                break;
                            }
                            measurable2 = list.get(i5);
                            if (LayoutIdKt.ColorUtils(measurable2) == LayoutId.InnerCircle) {
                                break;
                            }
                            i5++;
                        }
                        Measurable measurable6 = measurable2;
                        final float size5 = 6.2831855f / arrayList4.size();
                        final Placeable placeableColorUtilsCompanion = measurable5 != null ? measurable5.ColorUtilsCompanion(jIsEnabledMessageCompanion) : null;
                        final Placeable placeableColorUtilsCompanion2 = measurable6 != null ? measurable6.ColorUtilsCompanion(jIsEnabledMessageCompanion) : null;
                        return measureScope.IsEnabledMessage(Constraints.WakelockPlusApi(j), Constraints.ToggleMessage(j), MapsKt.emptyMap(), new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$1$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                                ColorUtils(placementScope);
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtils(Placeable.PlacementScope placementScope) {
                                Placeable placeable = placeableColorUtilsCompanion;
                                int i9 = 0;
                                if (placeable != null) {
                                    Placeable.PlacementScope.IsEnabledMessage(placeable, 0, 0, 0.0f);
                                }
                                List<Placeable> list2 = arrayList4;
                                long j2 = j;
                                float f2 = fIsEnabledMessageCompanion;
                                float f3 = size5;
                                int size6 = list2.size();
                                while (i9 < size6) {
                                    Placeable placeable2 = list2.get(i9);
                                    int iWakelockPlusApiCompanion = Constraints.WakelockPlusApiCompanion(j2) / 2;
                                    int i10 = placeable2.Messages_gKt / 2;
                                    int iMessages_gKt = Constraints.Messages_gKt(j2) / 2;
                                    int i11 = placeable2.IsEnabledMessage / 2;
                                    double d = f2;
                                    long j3 = j2;
                                    double d2 = ((double) (i9 * f3)) - 1.5707963267948966d;
                                    Placeable.PlacementScope.IsEnabledMessage(placeable2, MathKt.roundToInt((Math.cos(d2) * d) + ((double) (iWakelockPlusApiCompanion - i10))), MathKt.roundToInt((d * Math.sin(d2)) + ((double) (iMessages_gKt - i11))), 0.0f);
                                    i9++;
                                    j2 = j3;
                                }
                                Placeable placeable3 = placeableColorUtilsCompanion2;
                                if (placeable3 != null) {
                                    Placeable.PlacementScope.IsEnabledMessage(placeable3, (Constraints.WakelockPlusApi(j) - placeableColorUtilsCompanion2.Messages_gKt) / 2, (Constraints.ToggleMessage(j) - placeableColorUtilsCompanion2.IsEnabledMessage) / 2, 0.0f);
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }
                        });
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return MeasurePolicy.CC.FlutterError(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return MeasurePolicy.CC.IsEnabledMessageCompanion(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return MeasurePolicy.CC.ColorUtilsCompanion(this, intrinsicMeasureScope, list, i5);
                    }

                    @Override // androidx.compose.ui.layout.MeasurePolicy
                    public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i5) {
                        return MeasurePolicy.CC.IsEnabledMessage(this, intrinsicMeasureScope, list, i5);
                    }
                };
                composerFlutterError.FlutterError(measurePolicyICustomTabsCallback_Parcel);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) measurePolicyICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifier);
            int i5 = (((((i3 << 3) & 112) | ((i3 >> 6) & 14)) << 9) & 7168) | 6;
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            function2.invoke(composerFlutterError, Integer.valueOf((i5 >> 9) & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TimePickerKt$CircularLayout$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    TimePickerKt.ColorUtils(modifier2, f, function2, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), i2);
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

    public static final /* synthetic */ Pair ColorUtils(float f, float f2) {
        if (Math.abs(f - f2) <= 3.141592653589793d) {
            return new Pair(Float.valueOf(f), Float.valueOf(f2));
        }
        double d = f;
        if (d > 3.141592653589793d && f2 < 3.141592653589793d) {
            f2 += 6.2831855f;
        } else if (d < 3.141592653589793d && f2 > 3.141592653589793d) {
            f += 6.2831855f;
        }
        return new Pair(Float.valueOf(f), Float.valueOf(f2));
    }

    public static final /* synthetic */ float FlutterError(float f, float f2, int i, int i2) {
        return (float) Math.hypot(i - f, i2 - f2);
    }

    public static final /* synthetic */ float IsEnabledMessage(float f, float f2) {
        float fAtan2 = ((float) Math.atan2(f, f2)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + 6.2831855f : fAtan2;
    }
}
