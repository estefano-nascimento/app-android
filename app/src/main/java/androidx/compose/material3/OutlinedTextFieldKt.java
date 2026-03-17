package androidx.compose.material3;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.MathHelpersKt;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.Constants;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÖ\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\u0010-\u001a¨\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\u0010.\u001aÖ\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020/2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\u00100\u001a¨\u0002\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020/2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020\u00070\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0015\b\u0002\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u0018\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0015\b\u0002\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\b\b\u0002\u0010\u001c\u001a\u00020\u000f2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\u000f2\b\b\u0002\u0010$\u001a\u00020%2\b\b\u0002\u0010&\u001a\u00020%2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010+\u001a\u00020,H\u0007¢\u0006\u0002\u00101\u001a\u0080\u0002\u00102\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\r2\u0011\u00103\u001a\r\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u00152\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\u0002\b\u00152\u0013\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0013\u00104\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0013\u00105\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0006\u0010#\u001a\u00020\u000f2\u0006\u00106\u001a\u0002072\u0012\u00108\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u00070\u000b2\u0011\u0010:\u001a\r\u0012\u0004\u0012\u00020\u00070\u0014¢\u0006\u0002\b\u00152\u0013\u0010;\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014¢\u0006\u0002\b\u00152\u0006\u0010<\u001a\u00020=H\u0001¢\u0006\u0002\u0010>\u001ar\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020%2\u0006\u0010A\u001a\u00020%2\u0006\u0010B\u001a\u00020%2\u0006\u0010C\u001a\u00020%2\u0006\u0010D\u001a\u00020%2\u0006\u0010E\u001a\u00020%2\u0006\u0010F\u001a\u00020%2\u0006\u0010G\u001a\u00020%2\u0006\u00106\u001a\u0002072\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u0002072\u0006\u0010<\u001a\u00020=H\u0002ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001aj\u0010M\u001a\u00020%2\u0006\u0010N\u001a\u00020%2\u0006\u0010O\u001a\u00020%2\u0006\u0010P\u001a\u00020%2\u0006\u0010Q\u001a\u00020%2\u0006\u0010R\u001a\u00020%2\u0006\u0010S\u001a\u00020%2\u0006\u0010T\u001a\u00020%2\u0006\u00106\u001a\u0002072\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u0002072\u0006\u0010<\u001a\u00020=H\u0002ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a&\u0010W\u001a\u00020\r*\u00020\r2\u0006\u0010X\u001a\u0002092\u0006\u0010<\u001a\u00020=H\u0000ø\u0001\u0000¢\u0006\u0004\bY\u0010Z\u001a\u009a\u0001\u0010[\u001a\u00020\u0007*\u00020\\2\u0006\u0010]\u001a\u00020%2\u0006\u0010^\u001a\u00020%2\b\u0010_\u001a\u0004\u0018\u00010`2\b\u0010a\u001a\u0004\u0018\u00010`2\b\u0010b\u001a\u0004\u0018\u00010`2\b\u0010c\u001a\u0004\u0018\u00010`2\u0006\u0010d\u001a\u00020`2\b\u0010e\u001a\u0004\u0018\u00010`2\b\u0010f\u001a\u0004\u0018\u00010`2\u0006\u0010g\u001a\u00020`2\b\u0010h\u001a\u0004\u0018\u00010`2\u0006\u00106\u001a\u0002072\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010J\u001a\u0002072\u0006\u0010i\u001a\u00020j2\u0006\u0010<\u001a\u00020=H\u0002\u001a\u0014\u0010k\u001a\u00020%*\u00020%2\u0006\u0010l\u001a\u00020%H\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0016\u0010\u0003\u001a\u00020\u0001X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0002\u001a\u0004\b\u0004\u0010\u0005\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006m"}, d2 = {"OutlinedTextFieldInnerPadding", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "OutlinedTextFieldTopPadding", "getOutlinedTextFieldTopPadding", "()F", "OutlinedTextField", "", "value", "Landroidx/compose/ui/text/input/TextFieldValue;", "onValueChange", "Lkotlin/Function1;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "readOnly", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "label", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "placeholder", "leadingIcon", "trailingIcon", "prefix", DynamicLink.Builder.KEY_SUFFIX, "supportingText", "isError", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "keyboardActions", "Landroidx/compose/foundation/text/KeyboardActions;", "singleLine", "maxLines", "", "minLines", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "shape", "Landroidx/compose/ui/graphics/Shape;", "colors", "Landroidx/compose/material3/TextFieldColors;", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "(Landroidx/compose/ui/text/input/TextFieldValue;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/ui/text/TextStyle;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/foundation/text/KeyboardActions;ZIILandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)V", "OutlinedTextFieldLayout", "textField", "leading", "trailing", "animationProgress", "", "onLabelMeasured", "Landroidx/compose/ui/geometry/Size;", TtmlNode.RUBY_CONTAINER, "supporting", "paddingValues", "Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/runtime/Composer;II)V", "calculateHeight", "leadingHeight", "trailingHeight", "prefixHeight", "suffixHeight", "textFieldHeight", "labelHeight", "placeholderHeight", "supportingHeight", "constraints", "Landroidx/compose/ui/unit/Constraints;", "density", "calculateHeight-mKXJcVc", "(IIIIIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I", "calculateWidth", "leadingPlaceableWidth", "trailingPlaceableWidth", "prefixPlaceableWidth", "suffixPlaceableWidth", "textFieldPlaceableWidth", "labelPlaceableWidth", "placeholderPlaceableWidth", "calculateWidth-DHJA7U0", "(IIIIIIIFJFLandroidx/compose/foundation/layout/PaddingValues;)I", "outlineCutout", "labelSize", "outlineCutout-12SF9DM", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/foundation/layout/PaddingValues;)Landroidx/compose/ui/Modifier;", "place", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "totalHeight", "width", "leadingPlaceable", "Landroidx/compose/ui/layout/Placeable;", "trailingPlaceable", "prefixPlaceable", "suffixPlaceable", "textFieldPlaceable", "labelPlaceable", "placeholderPlaceable", "containerPlaceable", "supportingPlaceable", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "substractConstraintSafely", Constants.MessagePayloadKeys.FROM, "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class OutlinedTextFieldKt {
    private static final float ColorUtilsCompanion = Dp.FlutterError(4.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(8.0f);

    public static final /* synthetic */ int FlutterError(int i, int i2) {
        return i == Integer.MAX_VALUE ? i : i - i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IsEnabledMessage(final java.lang.String r81, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r82, androidx.compose.ui.Modifier r83, boolean r84, boolean r85, androidx.compose.ui.text.TextStyle r86, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r87, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r88, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r92, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r93, boolean r94, androidx.compose.ui.text.input.VisualTransformation r95, androidx.compose.foundation.text.KeyboardOptions r96, androidx.compose.foundation.text.KeyboardActions r97, boolean r98, int r99, int r100, androidx.compose.foundation.interaction.MutableInteractionSource r101, androidx.compose.ui.graphics.Shape r102, androidx.compose.material3.TextFieldColors r103, androidx.compose.runtime.Composer r104, final int r105, final int r106, final int r107, final int r108) {
        /*
            Method dump skipped, instruction units count: 1488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.IsEnabledMessage(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03bb  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03db  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.ui.text.input.TextFieldValue r81, final kotlin.jvm.functions.Function1<? super androidx.compose.ui.text.input.TextFieldValue, kotlin.Unit> r82, androidx.compose.ui.Modifier r83, boolean r84, boolean r85, androidx.compose.ui.text.TextStyle r86, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r87, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r88, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r92, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r93, boolean r94, androidx.compose.ui.text.input.VisualTransformation r95, androidx.compose.foundation.text.KeyboardOptions r96, androidx.compose.foundation.text.KeyboardActions r97, boolean r98, int r99, int r100, androidx.compose.foundation.interaction.MutableInteractionSource r101, androidx.compose.ui.graphics.Shape r102, androidx.compose.material3.TextFieldColors r103, androidx.compose.runtime.Composer r104, final int r105, final int r106, final int r107, final int r108) {
        /*
            Method dump skipped, instruction units count: 1488
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.ColorUtils(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use overload with prefix and suffix parameters")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtilsCompanion(final java.lang.String r52, final kotlin.jvm.functions.Function1 r53, androidx.compose.ui.Modifier r54, boolean r55, boolean r56, androidx.compose.ui.text.TextStyle r57, kotlin.jvm.functions.Function2 r58, kotlin.jvm.functions.Function2 r59, kotlin.jvm.functions.Function2 r60, kotlin.jvm.functions.Function2 r61, kotlin.jvm.functions.Function2 r62, boolean r63, androidx.compose.ui.text.input.VisualTransformation r64, androidx.compose.foundation.text.KeyboardOptions r65, androidx.compose.foundation.text.KeyboardActions r66, boolean r67, int r68, int r69, androidx.compose.foundation.interaction.MutableInteractionSource r70, androidx.compose.ui.graphics.Shape r71, androidx.compose.material3.TextFieldColors r72, androidx.compose.runtime.Composer r73, final int r74, final int r75, final int r76, final int r77) {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.ColorUtilsCompanion(java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Use overload with prefix and suffix parameters")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void IsEnabledMessageCompanion(final androidx.compose.ui.text.input.TextFieldValue r52, final kotlin.jvm.functions.Function1 r53, androidx.compose.ui.Modifier r54, boolean r55, boolean r56, androidx.compose.ui.text.TextStyle r57, kotlin.jvm.functions.Function2 r58, kotlin.jvm.functions.Function2 r59, kotlin.jvm.functions.Function2 r60, kotlin.jvm.functions.Function2 r61, kotlin.jvm.functions.Function2 r62, boolean r63, androidx.compose.ui.text.input.VisualTransformation r64, androidx.compose.foundation.text.KeyboardOptions r65, androidx.compose.foundation.text.KeyboardActions r66, boolean r67, int r68, int r69, androidx.compose.foundation.interaction.MutableInteractionSource r70, androidx.compose.ui.graphics.Shape r71, androidx.compose.material3.TextFieldColors r72, androidx.compose.runtime.Composer r73, final int r74, final int r75, final int r76, final int r77) {
        /*
            Method dump skipped, instruction units count: 1272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.OutlinedTextFieldKt.IsEnabledMessageCompanion(androidx.compose.ui.text.input.TextFieldValue, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.ui.text.TextStyle, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.text.input.VisualTransformation, androidx.compose.foundation.text.KeyboardOptions, androidx.compose.foundation.text.KeyboardActions, boolean, int, int, androidx.compose.foundation.interaction.MutableInteractionSource, androidx.compose.ui.graphics.Shape, androidx.compose.material3.TextFieldColors, androidx.compose.runtime.Composer, int, int, int, int):void");
    }

    public static final void ColorUtilsCompanion(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final Function3<? super Modifier, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final Function2<? super Composer, ? super Integer, Unit> function24, final Function2<? super Composer, ? super Integer, Unit> function25, final Function2<? super Composer, ? super Integer, Unit> function26, final boolean z, final float f, final Function1<? super Size, Unit> function1, final Function2<? super Composer, ? super Integer, Unit> function27, final Function2<? super Composer, ? super Integer, Unit> function28, final PaddingValues paddingValues, Composer composer, final int i, final int i2) {
        int i3;
        int i4;
        PaddingValues paddingValues2;
        float f2;
        Composer composerFlutterError = composer.FlutterError(1408290209);
        if ((i & 6) == 0) {
            i3 = i | (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function3) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function22) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function23) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function24) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function25) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function26) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i3 |= composerFlutterError.FlutterError(z) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= composerFlutterError.FlutterError(f) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessage(function1) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function27) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function28) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            paddingValues2 = paddingValues;
            i4 |= composerFlutterError.IsEnabledMessageCompanion(paddingValues2) ? 2048 : 1024;
        } else {
            paddingValues2 = paddingValues;
        }
        if ((i3 & 306783379) == 306783378 && (i4 & 1171) == 1170 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
        } else {
            composerFlutterError.IsEnabledMessage(-2058767641);
            boolean z2 = (i4 & 14) == 4;
            boolean z3 = (i3 & 234881024) == 67108864;
            boolean z4 = (i3 & 1879048192) == 536870912;
            boolean z5 = (i4 & 7168) == 2048;
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z2 | z3 | z4 | z5) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new OutlinedTextFieldMeasurePolicy(function1, z, f, paddingValues2);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            OutlinedTextFieldMeasurePolicy outlinedTextFieldMeasurePolicy = (OutlinedTextFieldMeasurePolicy) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            LayoutDirection layoutDirection = (LayoutDirection) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi());
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifier);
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
            Updater.ColorUtilsCompanion(composerColorUtils, outlinedTextFieldMeasurePolicy, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            function27.invoke(composerFlutterError, Integer.valueOf((i4 >> 3) & 14));
            composerFlutterError.IsEnabledMessage(1116455313);
            if (function23 != null) {
                Modifier modifierFlutterError = LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Leading").FlutterError(TextFieldImplKt.IsEnabledMessage());
                Alignment.Companion companion5 = Alignment.INSTANCE;
                Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
                composerFlutterError.IsEnabledMessage(733328855);
                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierFlutterError);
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
                ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                    composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                    composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                }
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                function23.invoke(composerFlutterError, Integer.valueOf((i3 >> 12) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1116455598);
            if (function24 != null) {
                Modifier modifierFlutterError2 = LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Trailing").FlutterError(TextFieldImplKt.IsEnabledMessage());
                Alignment.Companion companion10 = Alignment.INSTANCE;
                Alignment alignmentIsEnabledMessageCompanion2 = Alignment.Companion.IsEnabledMessageCompanion();
                composerFlutterError.IsEnabledMessage(733328855);
                MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion2, false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError3 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt3 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion3 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils3 = LayoutKt.ColorUtils(modifierFlutterError2);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion3);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils3 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion12 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils3, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion13 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils3, compositionLocalMapCoroutineDebuggingKt3, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion14 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils3.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils3.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError3))) {
                    composerColorUtils3.FlutterError(Integer.valueOf(iFlutterError3));
                    composerColorUtils3.ColorUtilsCompanion(Integer.valueOf(iFlutterError3), function2FlutterError3);
                }
                function3ColorUtils3.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                function24.invoke(composerFlutterError, Integer.valueOf((i3 >> 15) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            float fFlutterError = PaddingKt.FlutterError(paddingValues2, layoutDirection);
            float fIsEnabledMessage = PaddingKt.IsEnabledMessage(paddingValues2, layoutDirection);
            if (function23 != null) {
                fFlutterError = Dp.FlutterError(RangesKt.coerceAtLeast(Dp.FlutterError(fFlutterError - TextFieldImplKt.ColorUtilsCompanion()), Dp.FlutterError(0.0f)));
            }
            if (function24 != null) {
                fIsEnabledMessage = Dp.FlutterError(RangesKt.coerceAtLeast(Dp.FlutterError(fIsEnabledMessage - TextFieldImplKt.ColorUtilsCompanion()), Dp.FlutterError(0.0f)));
            }
            composerFlutterError.IsEnabledMessage(1116456488);
            if (function25 != null) {
                Modifier modifierIsEnabledMessage = PaddingKt.IsEnabledMessage(SizeKt.ColorUtilsCompanion(SizeKt.FlutterError(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Prefix"), TextFieldImplKt.IsEnabledMessageCompanion(), 0.0f, 2)), fFlutterError, 0.0f, TextFieldImplKt.WakelockPlusApi(), 0.0f, 10);
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion15 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion3 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError4 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt4 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion16 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion4 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils4 = LayoutKt.ColorUtils(modifierIsEnabledMessage);
                f2 = fFlutterError;
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion4);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils4 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion17 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils4, measurePolicyColorUtilsCompanion3, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion18 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils4, compositionLocalMapCoroutineDebuggingKt4, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion19 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError4 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils4.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils4.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError4))) {
                    composerColorUtils4.FlutterError(Integer.valueOf(iFlutterError4));
                    composerColorUtils4.ColorUtilsCompanion(Integer.valueOf(iFlutterError4), function2FlutterError4);
                }
                function3ColorUtils4.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                function25.invoke(composerFlutterError, Integer.valueOf((i3 >> 18) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            } else {
                f2 = fFlutterError;
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1116456887);
            if (function26 != null) {
                Modifier modifierIsEnabledMessage2 = PaddingKt.IsEnabledMessage(SizeKt.ColorUtilsCompanion(SizeKt.FlutterError(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Suffix"), TextFieldImplKt.IsEnabledMessageCompanion(), 0.0f, 2)), TextFieldImplKt.WakelockPlusApi(), 0.0f, fIsEnabledMessage, 0.0f, 10);
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion20 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion4 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError5 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt5 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion21 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion5 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils5 = LayoutKt.ColorUtils(modifierIsEnabledMessage2);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion5);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils5 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion22 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils5, measurePolicyColorUtilsCompanion4, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion23 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils5, compositionLocalMapCoroutineDebuggingKt5, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion24 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError5 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils5.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils5.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError5))) {
                    composerColorUtils5.FlutterError(Integer.valueOf(iFlutterError5));
                    composerColorUtils5.ColorUtilsCompanion(Integer.valueOf(iFlutterError5), function2FlutterError5);
                }
                function3ColorUtils5.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                function26.invoke(composerFlutterError, Integer.valueOf((i3 >> 21) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierColorUtilsCompanion = SizeKt.ColorUtilsCompanion(SizeKt.FlutterError(Modifier.INSTANCE, TextFieldImplKt.IsEnabledMessageCompanion(), 0.0f, 2));
            float fFlutterError2 = function25 != null ? Dp.FlutterError(0.0f) : f2;
            if (function26 != null) {
                fIsEnabledMessage = Dp.FlutterError(0.0f);
            }
            Modifier modifierIsEnabledMessage3 = PaddingKt.IsEnabledMessage(modifierColorUtilsCompanion, fFlutterError2, 0.0f, fIsEnabledMessage, 0.0f, 10);
            composerFlutterError.IsEnabledMessage(1116457597);
            if (function3 != null) {
                function3.invoke(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Hint").FlutterError(modifierIsEnabledMessage3), composerFlutterError, Integer.valueOf((i3 >> 3) & 112));
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierFlutterError3 = LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "TextField").FlutterError(modifierIsEnabledMessage3);
            composerFlutterError.IsEnabledMessage(733328855);
            Alignment.Companion companion25 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion5 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError6 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt6 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion26 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion6 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils6 = LayoutKt.ColorUtils(modifierFlutterError3);
            if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                ComposablesKt.IsEnabledMessageCompanion();
            }
            composerFlutterError.ICustomTabsServiceStubProxy();
            if (composerFlutterError.getICustomTabsCallbackStub()) {
                composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion6);
            } else {
                composerFlutterError.IEngagementSignalsCallback();
            }
            Composer composerColorUtils6 = Updater.ColorUtils(composerFlutterError);
            ComposeUiNode.Companion companion27 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils6, measurePolicyColorUtilsCompanion5, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion28 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils6, compositionLocalMapCoroutineDebuggingKt6, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion29 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError6 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils6.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils6.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError6))) {
                composerColorUtils6.FlutterError(Integer.valueOf(iFlutterError6));
                composerColorUtils6.ColorUtilsCompanion(Integer.valueOf(iFlutterError6), function2FlutterError6);
            }
            function3ColorUtils6.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
            function2.invoke(composerFlutterError, Integer.valueOf((i3 >> 3) & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(1116458015);
            if (function22 != null) {
                Modifier modifierIsEnabledMessage4 = LayoutIdKt.IsEnabledMessage(SizeKt.ColorUtilsCompanion(SizeKt.FlutterError(Modifier.INSTANCE, DpKt.IsEnabledMessageCompanion(TextFieldImplKt.IsEnabledMessageCompanion(), TextFieldImplKt.ColorUtils(), f), 0.0f, 2)), "Label");
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion30 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion6 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError7 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt7 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion31 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion7 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils7 = LayoutKt.ColorUtils(modifierIsEnabledMessage4);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion7);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils7 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion32 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils7, measurePolicyColorUtilsCompanion6, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion33 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils7, compositionLocalMapCoroutineDebuggingKt7, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion34 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError7 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils7.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils7.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError7))) {
                    composerColorUtils7.FlutterError(Integer.valueOf(iFlutterError7));
                    composerColorUtils7.ColorUtilsCompanion(Integer.valueOf(iFlutterError7), function2FlutterError7);
                }
                function3ColorUtils7.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                function22.invoke(composerFlutterError, Integer.valueOf((i3 >> 9) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-2058764244);
            if (function28 != null) {
                Modifier modifierColorUtilsCompanion2 = SizeKt.ColorUtilsCompanion(SizeKt.FlutterError(LayoutIdKt.IsEnabledMessage(Modifier.INSTANCE, "Supporting"), TextFieldImplKt.FlutterError(), 0.0f, 2));
                TextFieldDefaults textFieldDefaults = TextFieldDefaults.ColorUtilsCompanion;
                Modifier modifierIsEnabledMessage5 = PaddingKt.IsEnabledMessage(modifierColorUtilsCompanion2, PaddingKt.IsEnabledMessageCompanion(TextFieldImplKt.WakelockPlusApiCompanion(), TextFieldImplKt.Messages_gKt(), TextFieldImplKt.WakelockPlusApiCompanion(), Dp.FlutterError(0.0f)));
                composerFlutterError.IsEnabledMessage(733328855);
                Alignment.Companion companion35 = Alignment.INSTANCE;
                MeasurePolicy measurePolicyColorUtilsCompanion7 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
                composerFlutterError.IsEnabledMessage(-1323940314);
                int iFlutterError8 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt8 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion36 = ComposeUiNode.IsEnabledMessage;
                Function0<ComposeUiNode> function0IsEnabledMessageCompanion8 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils8 = LayoutKt.ColorUtils(modifierIsEnabledMessage5);
                if (!(composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                    ComposablesKt.IsEnabledMessageCompanion();
                }
                composerFlutterError.ICustomTabsServiceStubProxy();
                if (composerFlutterError.getICustomTabsCallbackStub()) {
                    composerFlutterError.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion8);
                } else {
                    composerFlutterError.IEngagementSignalsCallback();
                }
                Composer composerColorUtils8 = Updater.ColorUtils(composerFlutterError);
                ComposeUiNode.Companion companion37 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils8, measurePolicyColorUtilsCompanion7, ComposeUiNode.Companion.ColorUtilsCompanion());
                ComposeUiNode.Companion companion38 = ComposeUiNode.IsEnabledMessage;
                Updater.ColorUtilsCompanion(composerColorUtils8, compositionLocalMapCoroutineDebuggingKt8, ComposeUiNode.Companion.ToggleMessageCompanion());
                ComposeUiNode.Companion companion39 = ComposeUiNode.IsEnabledMessage;
                Function2<ComposeUiNode, Integer, Unit> function2FlutterError8 = ComposeUiNode.Companion.FlutterError();
                if (composerColorUtils8.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils8.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError8))) {
                    composerColorUtils8.FlutterError(Integer.valueOf(iFlutterError8));
                    composerColorUtils8.ColorUtilsCompanion(Integer.valueOf(iFlutterError8), function2FlutterError8);
                }
                function3ColorUtils8.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
                composerFlutterError.IsEnabledMessage(2058660585);
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                function28.invoke(composerFlutterError, Integer.valueOf((i4 >> 6) & 14));
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$OutlinedTextFieldLayout$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    OutlinedTextFieldKt.ColorUtilsCompanion(modifier, function2, function3, function22, function23, function24, function25, function26, z, f, function1, function27, function28, paddingValues, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i2));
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

    private static final int ColorUtilsCompanion(boolean z, int i, int i2, Placeable placeable, Placeable placeable2) {
        if (z) {
            Alignment.Companion companion = Alignment.INSTANCE;
            i2 = Alignment.Companion.ToggleMessage().FlutterError(placeable2.IsEnabledMessage, i);
        }
        return Math.max(i2, TextFieldImplKt.ColorUtilsCompanion(placeable) / 2);
    }

    public static final Modifier IsEnabledMessageCompanion(Modifier modifier, final long j, final PaddingValues paddingValues) {
        return DrawModifierKt.FlutterError(modifier, new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldKt$outlineCutout$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ContentDrawScope contentDrawScope) {
                ColorUtils(contentDrawScope);
                return Unit.INSTANCE;
            }

            public final void ColorUtils(ContentDrawScope contentDrawScope) {
                float fCoerceAtLeast;
                float fIsEnabledMessage = Size.IsEnabledMessage(j);
                if (fIsEnabledMessage <= 0.0f) {
                    contentDrawScope.FlutterError();
                    return;
                }
                float fIsEnabledMessageCompanion = contentDrawScope.IsEnabledMessageCompanion(OutlinedTextFieldKt.ColorUtilsCompanion);
                float fIsEnabledMessageCompanion2 = contentDrawScope.IsEnabledMessageCompanion(paddingValues.ColorUtilsCompanion(contentDrawScope.ToggleMessage())) - fIsEnabledMessageCompanion;
                float fIsEnabledMessage2 = fIsEnabledMessage + fIsEnabledMessageCompanion2 + (fIsEnabledMessageCompanion * 2.0f);
                if (WhenMappings.$EnumSwitchMapping$0[contentDrawScope.ToggleMessage().ordinal()] == 1) {
                    fCoerceAtLeast = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - fIsEnabledMessage2;
                } else {
                    fCoerceAtLeast = RangesKt.coerceAtLeast(fIsEnabledMessageCompanion2, 0.0f);
                }
                float f = fCoerceAtLeast;
                if (WhenMappings.$EnumSwitchMapping$0[contentDrawScope.ToggleMessage().ordinal()] == 1) {
                    fIsEnabledMessage2 = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - RangesKt.coerceAtLeast(fIsEnabledMessageCompanion2, 0.0f);
                }
                float f2 = fIsEnabledMessage2;
                float fFlutterError = Size.FlutterError(j);
                float f3 = (-fFlutterError) / 2.0f;
                float f4 = fFlutterError / 2.0f;
                ClipOp.Companion companion = ClipOp.INSTANCE;
                int iIsEnabledMessage = ClipOp.Companion.IsEnabledMessage();
                DrawContext flutterError = contentDrawScope.getFlutterError();
                long jColorUtils = flutterError.ColorUtils();
                flutterError.IsEnabledMessageCompanion().IsEnabledMessage();
                flutterError.getColorUtils().IsEnabledMessageCompanion(f, f3, f2, f4, iIsEnabledMessage);
                contentDrawScope.FlutterError();
                flutterError.IsEnabledMessageCompanion().ColorUtilsCompanion();
                flutterError.FlutterError(jColorUtils);
            }

            /* JADX INFO: loaded from: classes6.dex */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[LayoutDirection.values().length];
                    try {
                        iArr[LayoutDirection.Rtl.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        });
    }

    public static final /* synthetic */ int IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, float f, long j, float f2, PaddingValues paddingValues) {
        int iMaxOf = ComparisonsKt.maxOf(i5, i7, i3, i4, MathHelpersKt.IsEnabledMessageCompanion(i6, 0, f));
        float flutterError = paddingValues.getFlutterError() * f2;
        return Math.max(Constraints.ToggleMessage(j), Math.max(i, Math.max(i2, MathKt.roundToInt(MathHelpersKt.FlutterError(flutterError, Math.max(flutterError, i6 / 2.0f), f) + iMaxOf + (paddingValues.getColorUtils() * f2)))) + i8);
    }

    public static final /* synthetic */ int IsEnabledMessage(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, long j, float f2, PaddingValues paddingValues) {
        int i8 = i3 + i4;
        return Math.max(i + Math.max(i5 + i8, Math.max(i7 + i8, MathHelpersKt.IsEnabledMessageCompanion(i6, 0, f))) + i2, Math.max(MathKt.roundToInt((i6 + (Dp.FlutterError(paddingValues.ColorUtilsCompanion(LayoutDirection.Ltr) + paddingValues.IsEnabledMessageCompanion(LayoutDirection.Ltr)) * f2)) * f), Constraints.WakelockPlusApi(j)));
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(Placeable.PlacementScope placementScope, int i, int i2, Placeable placeable, Placeable placeable2, Placeable placeable3, Placeable placeable4, Placeable placeable5, Placeable placeable6, Placeable placeable7, Placeable placeable8, Placeable placeable9, float f, boolean z, float f2, LayoutDirection layoutDirection, PaddingValues paddingValues) {
        int iFlutterError;
        IntOffset.Companion companion = IntOffset.INSTANCE;
        Placeable.PlacementScope.IsEnabledMessage(placeable8, IntOffset.Companion.FlutterError(), 0.0f);
        int iColorUtilsCompanion = i - TextFieldImplKt.ColorUtilsCompanion(placeable9);
        int iRoundToInt = MathKt.roundToInt(paddingValues.getFlutterError() * f2);
        int iRoundToInt2 = MathKt.roundToInt(PaddingKt.FlutterError(paddingValues, layoutDirection) * f2);
        float fColorUtilsCompanion = TextFieldImplKt.ColorUtilsCompanion();
        if (placeable != null) {
            Alignment.Companion companion2 = Alignment.INSTANCE;
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable, 0, Alignment.Companion.ToggleMessage().FlutterError(placeable.IsEnabledMessage, iColorUtilsCompanion));
        }
        if (placeable2 != null) {
            int i3 = placeable2.Messages_gKt;
            Alignment.Companion companion3 = Alignment.INSTANCE;
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable2, i2 - i3, Alignment.Companion.ToggleMessage().FlutterError(placeable2.IsEnabledMessage, iColorUtilsCompanion));
        }
        if (placeable6 != null) {
            if (z) {
                Alignment.Companion companion4 = Alignment.INSTANCE;
                iFlutterError = Alignment.Companion.ToggleMessage().FlutterError(placeable6.IsEnabledMessage, iColorUtilsCompanion);
            } else {
                iFlutterError = iRoundToInt;
            }
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable6, MathKt.roundToInt(placeable == null ? 0.0f : (TextFieldImplKt.ColorUtils(placeable) - (fColorUtilsCompanion * f2)) * (1.0f - f)) + iRoundToInt2, MathHelpersKt.IsEnabledMessageCompanion(iFlutterError, -(placeable6.IsEnabledMessage / 2), f));
        }
        if (placeable3 != null) {
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable3, TextFieldImplKt.ColorUtils(placeable), ColorUtilsCompanion(z, iColorUtilsCompanion, iRoundToInt, placeable6, placeable3));
        }
        if (placeable4 != null) {
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable4, (i2 - TextFieldImplKt.ColorUtils(placeable2)) - placeable4.Messages_gKt, ColorUtilsCompanion(z, iColorUtilsCompanion, iRoundToInt, placeable6, placeable4));
        }
        int iColorUtils = TextFieldImplKt.ColorUtils(placeable) + TextFieldImplKt.ColorUtils(placeable3);
        Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable5, iColorUtils, ColorUtilsCompanion(z, iColorUtilsCompanion, iRoundToInt, placeable6, placeable5));
        if (placeable7 != null) {
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable7, iColorUtils, ColorUtilsCompanion(z, iColorUtilsCompanion, iRoundToInt, placeable6, placeable7));
        }
        if (placeable9 != null) {
            Placeable.PlacementScope.IsEnabledMessage(placementScope, placeable9, 0, iColorUtilsCompanion);
        }
    }

    public static final float ColorUtils() {
        return IsEnabledMessage;
    }
}
