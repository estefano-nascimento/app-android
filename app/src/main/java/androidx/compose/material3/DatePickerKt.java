package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ContentTransform;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.lazy.grid.GridCells;
import androidx.compose.foundation.lazy.grid.LazyGridDslKt;
import androidx.compose.foundation.lazy.grid.LazyGridItemInfo;
import androidx.compose.foundation.lazy.grid.LazyGridItemScope;
import androidx.compose.foundation.lazy.grid.LazyGridScope;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.LazyGridStateKt;
import androidx.compose.material3.DisplayMode;
import androidx.compose.material3.Strings;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.material3.tokens.MotionTokens;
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
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001a\u0084\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0013\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0013\u0010\u001b\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#\u001ak\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020&2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010'\u001a\u00020(2\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0015\b\u0002\u0010\u001a\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\b\b\u0002\u0010)\u001a\u00020*2\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u0007¢\u0006\u0002\u0010+\u001a\u008d\u0001\u0010,\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020.2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010=\u001aZ\u0010>\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0018¢\u0006\u0002\b\u00192\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@2\u0006\u0010B\u001a\u00020\u00032\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0001ø\u0001\u0000¢\u0006\u0004\bC\u0010D\u001aT\u0010E\u001a\u00020&2\n\u0010F\u001a\u00060Gj\u0002`H2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010.2\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010;\u001a\u00020<H\u0007ø\u0001\u0000¢\u0006\u0004\bM\u0010N\u001an\u0010O\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010P\u001a\u00020*2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010R\u001a\u00020*2\u0006\u0010S\u001a\u00020*2\u0006\u0010T\u001a\u00020*2\u0006\u0010U\u001a\u00020*2\u0006\u0010V\u001a\u00020W2\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010X\u001a6\u0010Y\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010Z\u001a\u00020L2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020L\u0012\u0004\u0012\u00020\u001401H\u0001ø\u0001\u0000¢\u0006\u0004\b\\\u0010]\u001a\u008d\u0001\u0010^\u001a\u00020\u00142\u0006\u0010_\u001a\u00020`2\b\u0010-\u001a\u0004\u0018\u00010.2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010a\u001av\u0010b\u001a\u00020\u00142\u0006\u0010c\u001a\u00020d2!\u00100\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012\u0006\u0010e\u001a\u00020.2\b\u0010f\u001a\u0004\u0018\u00010.2\b\u0010g\u001a\u0004\u0018\u00010.2\b\u0010h\u001a\u0004\u0018\u00010i2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0001¢\u0006\u0002\u0010j\u001ag\u0010k\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010l\u001a\u00020*2\u0006\u0010m\u001a\u00020*2\u0006\u0010n\u001a\u00020*2\u0006\u0010o\u001a\u00020W2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\f\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010s\u001a\u009c\u0001\u0010t\u001a\u00020\u00142\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u00020.2\u0006\u0010Z\u001a\u00020L2#\u00100\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u0014012!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010'\u001a\u00020(2\u0006\u0010;\u001a\u00020<2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003ø\u0001\u0000¢\u0006\u0004\bu\u0010v\u001a\u001d\u0010w\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00107\u001a\u000208H\u0001¢\u0006\u0002\u0010x\u001a^\u0010y\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010P\u001a\u00020*2\u0006\u0010z\u001a\u00020*2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0006\u0010S\u001a\u00020*2\u0006\u0010V\u001a\u00020W2\u0006\u0010\u001c\u001a\u00020\u001d2\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0002\u0010{\u001a`\u0010|\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010/\u001a\u00020.2!\u0010}\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(~\u0012\u0004\u0012\u00020\u0014012\u0006\u0010;\u001a\u00020<2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010\u001c\u001a\u00020\u001dH\u0003¢\u0006\u0002\u0010\u007f\u001aC\u0010\u0080\u0001\u001a\u00020\u00142\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00140\u00182\u0007\u0010\u0081\u0001\u001a\u00020*2\b\b\u0002\u0010\u0015\u001a\u00020\u00162\u0011\u0010!\u001a\r\u0012\u0004\u0012\u00020\u00140\u0018¢\u0006\u0002\b\u0019H\u0003¢\u0006\u0003\u0010\u0082\u0001\u001a6\u0010\u0083\u0001\u001a\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u00012\u0007\u0010%\u001a\u00030\u0086\u00012\b\u0010\u0087\u0001\u001a\u00030\u0088\u00012\u0007\u0010\u0089\u0001\u001a\u00020W2\u0007\u0010\u008a\u0001\u001a\u00020WH\u0002\u001a>\u0010\u008b\u0001\u001a\u0004\u0018\u00010W2\u0007\u0010\u008c\u0001\u001a\u00020*2\u0007\u0010\u008d\u0001\u001a\u00020*2\u0007\u0010\u008e\u0001\u001a\u00020*2\u0007\u0010\u008f\u0001\u001a\u00020*2\u0007\u0010\u0090\u0001\u001a\u00020*H\u0003¢\u0006\u0003\u0010\u0091\u0001\u001a\u0011\u0010\u0092\u0001\u001a\u00020\f2\u0006\u00109\u001a\u00020:H\u0000\u001aK\u0010\u0093\u0001\u001a\u00020&2\n\b\u0002\u0010I\u001a\u0004\u0018\u00010.2\n\b\u0002\u0010J\u001a\u0004\u0018\u00010.2\b\b\u0002\u00109\u001a\u00020:2\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010;\u001a\u00020<H\u0007ø\u0001\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001\u001aK\u0010\u0096\u0001\u001a\u00020\u00142\u0006\u0010_\u001a\u00020`2!\u00105\u001a\u001d\u0012\u0013\u0012\u00110.¢\u0006\f\b2\u0012\b\b3\u0012\u0004\b\b(6\u0012\u0004\u0012\u00020\u0014012\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0080@¢\u0006\u0003\u0010\u0097\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\"\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u0016\u0010\r\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u000e\u0010\u0005\"\u0016\u0010\u000f\u001a\u00020\u0003X\u0080\u0004¢\u0006\n\n\u0002\u0010\u0006\u001a\u0004\b\u0010\u0010\u0005\"\u000e\u0010\u0011\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0098\u0001²\u0006\n\u0010n\u001a\u00020*X\u008a\u008e\u0002"}, d2 = {"DatePickerHeadlinePadding", "Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerHorizontalPadding", "Landroidx/compose/ui/unit/Dp;", "getDatePickerHorizontalPadding", "()F", CoreConstants.Wrapper.Type.FLUTTER, "DatePickerModeTogglePadding", "getDatePickerModeTogglePadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "DatePickerTitlePadding", "MaxCalendarRows", "", "MonthYearHeight", "getMonthYearHeight", "RecommendedSizeForAccessibility", "getRecommendedSizeForAccessibility", "YearsInRow", "YearsVerticalPadding", "DateEntryContainer", "", "modifier", "Landroidx/compose/ui/Modifier;", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "headline", "modeToggleButton", "colors", "Landroidx/compose/material3/DatePickerColors;", "headlineTextStyle", "Landroidx/compose/ui/text/TextStyle;", "headerMinHeight", "content", "DateEntryContainer-au3_HiA", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/ui/text/TextStyle;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DatePicker", "state", "Landroidx/compose/material3/DatePickerState;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "showModeToggle", "", "(Landroidx/compose/material3/DatePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "DatePickerContent", "selectedDateMillis", "", "displayedMonthMillis", "onDateSelectionChange", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "dateInMillis", "onDisplayedMonthChange", "monthInMillis", "calendarModel", "Landroidx/compose/material3/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "(Ljava/lang/Long;JLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DatePickerHeader", "titleContentColor", "Landroidx/compose/ui/graphics/Color;", "headlineContentColor", "minHeight", "DatePickerHeader-pc5RIQQ", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;JJFLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DatePickerState", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "initialSelectedDateMillis", "initialDisplayedMonthMillis", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "DatePickerState-sHin3Bw", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;)Landroidx/compose/material3/DatePickerState;", "Day", "selected", "onClick", "animateChecked", "enabled", "today", "inRange", "description", "", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function0;ZZZZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "DisplayModeToggleButton", "displayMode", "onDisplayModeChange", "DisplayModeToggleButton-tER2X8s", "(Landroidx/compose/ui/Modifier;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "HorizontalMonthsList", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "Month", "month", "Landroidx/compose/material3/CalendarMonth;", "todayMillis", "startDateMillis", "endDateMillis", "rangeSelectionInfo", "Landroidx/compose/material3/SelectedRangeInfo;", "(Landroidx/compose/material3/CalendarMonth;Lkotlin/jvm/functions/Function1;JLjava/lang/Long;Ljava/lang/Long;Landroidx/compose/material3/SelectedRangeInfo;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "MonthsNavigation", "nextAvailable", "previousAvailable", "yearPickerVisible", "yearPickerText", "onNextClicked", "onPreviousClicked", "onYearPickerButtonClicked", "(Landroidx/compose/ui/Modifier;ZZZLjava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "SwitchableDateEntryContent", "SwitchableDateEntryContent-d7iavvg", "(Ljava/lang/Long;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "WeekDays", "(Landroidx/compose/material3/DatePickerColors;Landroidx/compose/material3/CalendarModel;Landroidx/compose/runtime/Composer;I)V", "Year", "currentYear", "(Landroidx/compose/ui/Modifier;ZZLkotlin/jvm/functions/Function0;ZLjava/lang/String;Landroidx/compose/material3/DatePickerColors;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "YearPicker", "onYearSelected", "year", "(Landroidx/compose/ui/Modifier;JLkotlin/jvm/functions/Function1;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "YearPickerMenuButton", "expanded", "(Lkotlin/jvm/functions/Function0;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "customScrollActions", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scrollUpLabel", "scrollDownLabel", "dayContentDescription", "rangeSelectionEnabled", "isToday", "isStartDate", "isEndDate", "isInRange", "(ZZZZZLandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "numberOfMonthsInRange", "rememberDatePickerState", "rememberDatePickerState-EU0dCGE", "(Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/DatePickerState;", "updateDisplayedMonth", "(Landroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DatePickerKt {
    private static final float WakelockPlusApiCompanion = Dp.FlutterError(48.0f);
    private static final float FlutterError = Dp.FlutterError(56.0f);
    private static final float IsEnabledMessage = Dp.FlutterError(12.0f);
    private static final PaddingValues IsEnabledMessageCompanion = PaddingKt.ColorUtils(0.0f, 0.0f, Dp.FlutterError(12.0f), Dp.FlutterError(12.0f), 3);
    private static final PaddingValues ColorUtilsCompanion = PaddingKt.ColorUtils(Dp.FlutterError(24.0f), Dp.FlutterError(16.0f), Dp.FlutterError(12.0f), 0.0f, 8);
    private static final PaddingValues ColorUtils = PaddingKt.ColorUtils(Dp.FlutterError(24.0f), 0.0f, Dp.FlutterError(12.0f), Dp.FlutterError(12.0f), 2);
    private static final float Messages_gKt = Dp.FlutterError(16.0f);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.material3.DatePickerState r19, androidx.compose.ui.Modifier r20, androidx.compose.material3.DatePickerFormatter r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, boolean r24, androidx.compose.material3.DatePickerColors r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerKt.ColorUtils(androidx.compose.material3.DatePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.DatePickerFormatter, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.DatePickerColors, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ColorUtilsCompanion(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, final DatePickerColors datePickerColors, final TextStyle textStyle, final float f, final Function2<? super Composer, ? super Integer, Unit> function24, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(1507356255);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function23) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(textStyle) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.FlutterError(f) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function24) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        int i3 = i2;
        if ((i3 & 4793491) != 4793490 || !composerFlutterError.ICustomTabsServiceDefault()) {
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            Modifier modifierFlutterError = SizeKt.IsEnabledMessageCompanion(modifier, DatePickerModalTokens.ColorUtilsCompanion(), 0.0f, 0.0f, 0.0f, 14).FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    IsEnabledMessage(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.Messages_gKt(semanticsPropertyReceiver);
                }
            }));
            composerFlutterError.IsEnabledMessage(-483455358);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical verticalWakelockPlusApi = Arrangement.WakelockPlusApi();
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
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
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            FlutterError(Modifier.INSTANCE, function2, datePickerColors.getICustomTabsCallbackStubProxy(), datePickerColors.getWakelockPlusApiCodec(), f, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -229007058, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    IsEnabledMessage(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessage(Composer composer2, int i4) {
                    Arrangement.HorizontalOrVertical horizontalOrVerticalIsEnabledMessageCompanion;
                    if ((i4 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                        composer2.ICustomTabsCallbackStub();
                        return;
                    }
                    Modifier modifierFlutterError2 = Modifier.INSTANCE.FlutterError(SizeKt.ColorUtils);
                    final Function2<Composer, Integer, Unit> function25 = function22;
                    Function2<Composer, Integer, Unit> function26 = function23;
                    Function2<Composer, Integer, Unit> function27 = function2;
                    DatePickerColors datePickerColors2 = datePickerColors;
                    TextStyle textStyle2 = textStyle;
                    composer2.IsEnabledMessage(-483455358);
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    Arrangement.Vertical verticalWakelockPlusApi2 = Arrangement.WakelockPlusApi();
                    Alignment.Companion companion6 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion2 = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi2, Alignment.Companion.ArtificialStackFrames(), composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError2 = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(modifierFlutterError2);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils2 = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                        composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                        composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                    }
                    function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                    if (function25 != null && function26 != null) {
                        Arrangement arrangement3 = Arrangement.INSTANCE;
                        horizontalOrVerticalIsEnabledMessageCompanion = Arrangement.ColorUtilsCompanion();
                    } else if (function25 != null) {
                        Arrangement arrangement4 = Arrangement.INSTANCE;
                        horizontalOrVerticalIsEnabledMessageCompanion = Arrangement.ToggleMessage();
                    } else {
                        Arrangement arrangement5 = Arrangement.INSTANCE;
                        horizontalOrVerticalIsEnabledMessageCompanion = Arrangement.IsEnabledMessageCompanion();
                    }
                    Modifier modifierFlutterError3 = Modifier.INSTANCE.FlutterError(SizeKt.ColorUtils);
                    Alignment.Companion companion11 = Alignment.INSTANCE;
                    Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
                    composer2.IsEnabledMessage(693286680);
                    MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalIsEnabledMessageCompanion, verticalToggleMessage, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError3 = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt3 = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion12 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion3 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils3 = LayoutKt.ColorUtils(modifierFlutterError3);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion3);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils3 = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion13 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils3, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion14 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils3, compositionLocalMapCoroutineDebuggingKt3, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion15 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils3.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils3.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError3))) {
                        composerColorUtils3.FlutterError(Integer.valueOf(iFlutterError3));
                        composerColorUtils3.ColorUtilsCompanion(Integer.valueOf(iFlutterError3), function2FlutterError3);
                    }
                    function3ColorUtils3.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    final RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    composer2.IsEnabledMessage(-1011363262);
                    if (function25 != null) {
                        TextKt.IsEnabledMessageCompanion(textStyle2, ComposableLambdaKt.ColorUtilsCompanion(composer2, -962031352, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$2$1$1$1$1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                ColorUtils(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtils(Composer composer3, int i5) {
                                if ((i5 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                    Modifier modifierIsEnabledMessage = rowScopeInstance.IsEnabledMessage(Modifier.INSTANCE, 1.0f, true);
                                    Function2<Composer, Integer, Unit> function28 = function25;
                                    composer3.IsEnabledMessage(733328855);
                                    Alignment.Companion companion16 = Alignment.INSTANCE;
                                    MeasurePolicy measurePolicyColorUtilsCompanion3 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer3);
                                    composer3.IsEnabledMessage(-1323940314);
                                    int iFlutterError4 = ComposablesKt.FlutterError(composer3);
                                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt4 = composer3.CoroutineDebuggingKt();
                                    ComposeUiNode.Companion companion17 = ComposeUiNode.IsEnabledMessage;
                                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion4 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils4 = LayoutKt.ColorUtils(modifierIsEnabledMessage);
                                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                                        ComposablesKt.IsEnabledMessageCompanion();
                                    }
                                    composer3.ICustomTabsServiceStubProxy();
                                    if (composer3.getICustomTabsCallbackStub()) {
                                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion4);
                                    } else {
                                        composer3.IEngagementSignalsCallback();
                                    }
                                    Composer composerColorUtils4 = Updater.ColorUtils(composer3);
                                    ComposeUiNode.Companion companion18 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils4, measurePolicyColorUtilsCompanion3, ComposeUiNode.Companion.ColorUtilsCompanion());
                                    ComposeUiNode.Companion companion19 = ComposeUiNode.IsEnabledMessage;
                                    Updater.ColorUtilsCompanion(composerColorUtils4, compositionLocalMapCoroutineDebuggingKt4, ComposeUiNode.Companion.ToggleMessageCompanion());
                                    ComposeUiNode.Companion companion20 = ComposeUiNode.IsEnabledMessage;
                                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError4 = ComposeUiNode.Companion.FlutterError();
                                    if (composerColorUtils4.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils4.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError4))) {
                                        composerColorUtils4.FlutterError(Integer.valueOf(iFlutterError4));
                                        composerColorUtils4.ColorUtilsCompanion(Integer.valueOf(iFlutterError4), function2FlutterError4);
                                    }
                                    function3ColorUtils4.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                                    composer3.IsEnabledMessage(2058660585);
                                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                    function28.invoke(composer3, 0);
                                    composer3.Messages_gKt();
                                    composer3.ToggleMessageCompanion();
                                    composer3.Messages_gKt();
                                    composer3.Messages_gKt();
                                    return;
                                }
                                composer3.ICustomTabsCallbackStub();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(2);
                            }
                        }), composer2, 48);
                    }
                    composer2.Messages_gKt();
                    composer2.IsEnabledMessage(1449827808);
                    if (function26 != null) {
                        function26.invoke(composer2, 0);
                    }
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    composer2.IsEnabledMessage(1680523079);
                    if (function27 != null || function25 != null || function26 != null) {
                        DividerKt.IsEnabledMessage(null, 0.0f, datePickerColors2.getWakelockPlusApiCompanionExternalSyntheticLambda0(), composer2, 0, 3);
                    }
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, (i3 & 112) | 196614 | (57344 & (i3 >> 6)));
            function24.invoke(composerFlutterError, Integer.valueOf((i3 >> 21) & 14));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DateEntryContainer$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.ColorUtilsCompanion(modifier, function2, function22, function23, datePickerColors, textStyle, f, function24, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final void IsEnabledMessage(final Modifier modifier, final int i, final Function1<? super DisplayMode, Unit> function1, Composer composer, final int i2) {
        int i3;
        boolean z;
        Composer composerFlutterError = composer.FlutterError(1393846115);
        if ((i2 & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i3 & 147) != 146 || !composerFlutterError.ICustomTabsServiceDefault()) {
            DisplayMode.Companion companion = DisplayMode.INSTANCE;
            if (!DisplayMode.ColorUtilsCompanion(i, DisplayMode.Companion.ColorUtilsCompanion())) {
                composerFlutterError.IsEnabledMessage(-1814955404);
                composerFlutterError.IsEnabledMessage(-1814955373);
                z = (i3 & 896) == 256;
                Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                if (z || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$2$1
                        public final void FlutterError() {
                            Function1<DisplayMode, Unit> function12 = function1;
                            DisplayMode.Companion companion2 = DisplayMode.INSTANCE;
                            function12.invoke(DisplayMode.ColorUtilsCompanion(DisplayMode.Companion.ColorUtilsCompanion()));
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            FlutterError();
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }
                    };
                    composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
                }
                composerFlutterError.Messages_gKt();
                ComposableSingletons$DatePickerKt composableSingletons$DatePickerKt = ComposableSingletons$DatePickerKt.IsEnabledMessage;
                IconButtonKt.IsEnabledMessage((Function0) objICustomTabsCallback_Parcel, modifier, false, null, null, ComposableSingletons$DatePickerKt.IsEnabledMessage(), composerFlutterError, ((i3 << 3) & 112) | 196608, 28);
                composerFlutterError.Messages_gKt();
            } else {
                composerFlutterError.IsEnabledMessage(-1814955688);
                composerFlutterError.IsEnabledMessage(-1814955657);
                z = (i3 & 896) == 256;
                Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
                if (z || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$1$1
                        public final void FlutterError() {
                            Function1<DisplayMode, Unit> function12 = function1;
                            DisplayMode.Companion companion2 = DisplayMode.INSTANCE;
                            function12.invoke(DisplayMode.ColorUtilsCompanion(DisplayMode.Companion.FlutterError()));
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final /* synthetic */ Unit invoke() {
                            FlutterError();
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }
                    };
                    composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composerFlutterError.Messages_gKt();
                ComposableSingletons$DatePickerKt composableSingletons$DatePickerKt2 = ComposableSingletons$DatePickerKt.IsEnabledMessage;
                IconButtonKt.IsEnabledMessage((Function0) objICustomTabsCallback_Parcel2, modifier, false, null, null, ComposableSingletons$DatePickerKt.FlutterError(), composerFlutterError, ((i3 << 3) & 112) | 196608, 28);
                composerFlutterError.Messages_gKt();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DisplayModeToggleButton$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.IsEnabledMessage(modifier, i, function1, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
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

    public static final void FlutterError(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, final long j, final long j2, final float f, final Function2<? super Composer, ? super Integer, Unit> function22, Composer composer, final int i) {
        int i2;
        Modifier.Companion companionIsEnabledMessageCompanion;
        Composer composerFlutterError = composer.FlutterError(-996037719);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.FlutterError(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function22) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((74899 & i2) != 74898 || !composerFlutterError.ICustomTabsServiceDefault()) {
            if (function2 != null) {
                companionIsEnabledMessageCompanion = SizeKt.IsEnabledMessageCompanion(Modifier.INSTANCE, 0.0f, f, 1);
            } else {
                companionIsEnabledMessageCompanion = Modifier.INSTANCE;
            }
            Modifier modifierFlutterError = modifier.FlutterError(SizeKt.ColorUtils).FlutterError(companionIsEnabledMessageCompanion);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtilsCompanion = Arrangement.ColorUtilsCompanion();
            composerFlutterError.IsEnabledMessage(-483455358);
            Alignment.Companion companion = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(horizontalOrVerticalColorUtilsCompanion, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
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
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            composerFlutterError.IsEnabledMessage(1127544336);
            if (function2 != null) {
                MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
                DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
                ProvideContentColorTextStyleKt.IsEnabledMessage(j, TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, DatePickerModalTokens._CREATION()), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1936268514, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$1$1
                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        IsEnabledMessageCompanion(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion(Composer composer2, int i3) {
                        if ((i3 & 3) == 2 && composer2.ICustomTabsServiceDefault()) {
                            composer2.ICustomTabsCallbackStub();
                            return;
                        }
                        Alignment.Companion companion6 = Alignment.INSTANCE;
                        Alignment alignmentIsEnabledMessage = Alignment.Companion.IsEnabledMessage();
                        Function2<Composer, Integer, Unit> function23 = function2;
                        composer2.IsEnabledMessage(733328855);
                        Modifier.Companion companion7 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessage, false, composer2);
                        composer2.IsEnabledMessage(-1323940314);
                        int iFlutterError2 = ComposablesKt.FlutterError(composer2);
                        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer2.CoroutineDebuggingKt();
                        ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                        Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(companion7);
                        if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                            ComposablesKt.IsEnabledMessageCompanion();
                        }
                        composer2.ICustomTabsServiceStubProxy();
                        if (composer2.getICustomTabsCallbackStub()) {
                            composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                        } else {
                            composer2.IEngagementSignalsCallback();
                        }
                        Composer composerColorUtils2 = Updater.ColorUtils(composer2);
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
                        function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                        composer2.IsEnabledMessage(2058660585);
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        function23.invoke(composer2, 0);
                        composer2.Messages_gKt();
                        composer2.ToggleMessageCompanion();
                        composer2.Messages_gKt();
                        composer2.Messages_gKt();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }
                }), composerFlutterError, ((i2 >> 6) & 14) | 384);
            }
            composerFlutterError.Messages_gKt();
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(j2), true), function22, composerFlutterError, ProvidedValue.ColorUtils | ((i2 >> 12) & 112));
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerHeader$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.FlutterError(modifier, function2, j, j2, f, function22, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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
    public static final void ColorUtils(final LazyListState lazyListState, final Long l, final Function1<? super Long, Unit> function1, final Function1<? super Long, Unit> function12, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(-1994757941);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(lazyListState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(l) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function12) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if ((38347923 & i3) != 38347922 || !composerFlutterError.ICustomTabsServiceDefault()) {
            final CalendarDate calendarDateColorUtils = calendarModel.ColorUtils();
            composerFlutterError.IsEnabledMessage(1346192500);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(intRange);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = calendarModel.IsEnabledMessageCompanion(intRange.getFirst(), 1);
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            final CalendarMonth calendarMonth = (CalendarMonth) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            composer2 = composerFlutterError;
            TextKt.IsEnabledMessageCompanion(TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, DatePickerModalTokens.Messages_gKt()), ComposableLambdaKt.ColorUtilsCompanion(composer2, 1504086906, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    ColorUtilsCompanion(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer3, int i4) {
                    if ((i4 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                        Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                ColorUtilsCompanion(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(0.0f);
                                    }
                                }, new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.HorizontalMonthsList.1.1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(0.0f);
                                    }
                                }, false, 4, null));
                            }
                        }));
                        LazyListState lazyListState2 = lazyListState;
                        DatePickerDefaults datePickerDefaults = DatePickerDefaults.IsEnabledMessage;
                        FlingBehavior flingBehaviorColorUtils = DatePickerDefaults.ColorUtils(lazyListState, composer3);
                        composer3.IsEnabledMessage(1286688325);
                        boolean zIsEnabledMessage = composer3.IsEnabledMessage(intRange);
                        boolean zIsEnabledMessage2 = composer3.IsEnabledMessage(calendarModel);
                        boolean zIsEnabledMessageCompanion2 = composer3.IsEnabledMessageCompanion(calendarMonth);
                        boolean zIsEnabledMessageCompanion3 = composer3.IsEnabledMessageCompanion(function1);
                        boolean zIsEnabledMessageCompanion4 = composer3.IsEnabledMessageCompanion(calendarDateColorUtils);
                        boolean zIsEnabledMessageCompanion5 = composer3.IsEnabledMessageCompanion(l);
                        boolean zIsEnabledMessage3 = composer3.IsEnabledMessage(datePickerFormatter);
                        boolean zIsEnabledMessageCompanion6 = composer3.IsEnabledMessageCompanion(selectableDates);
                        boolean zIsEnabledMessageCompanion7 = composer3.IsEnabledMessageCompanion(datePickerColors);
                        final IntRange intRange2 = intRange;
                        final CalendarModel calendarModel2 = calendarModel;
                        final CalendarMonth calendarMonth2 = calendarMonth;
                        final Function1<Long, Unit> function13 = function1;
                        final CalendarDate calendarDate = calendarDateColorUtils;
                        final Long l2 = l;
                        final DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
                        final SelectableDates selectableDates2 = selectableDates;
                        final DatePickerColors datePickerColors2 = datePickerColors;
                        Object objICustomTabsCallback_Parcel2 = composer3.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessage | zIsEnabledMessage2 | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5 | zIsEnabledMessage3 | zIsEnabledMessageCompanion6 | zIsEnabledMessageCompanion7) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel2 = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                                    ColorUtilsCompanion(lazyListScope);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtilsCompanion(LazyListScope lazyListScope) {
                                    int iFlutterError = DatePickerKt.FlutterError(intRange2);
                                    final CalendarModel calendarModel3 = calendarModel2;
                                    final CalendarMonth calendarMonth3 = calendarMonth2;
                                    final Function1<Long, Unit> function14 = function13;
                                    final CalendarDate calendarDate2 = calendarDate;
                                    final Long l3 = l2;
                                    final DatePickerFormatter datePickerFormatter3 = datePickerFormatter2;
                                    final SelectableDates selectableDates3 = selectableDates2;
                                    final DatePickerColors datePickerColors3 = datePickerColors2;
                                    lazyListScope.ColorUtils(iFlutterError, null, new Function1() { // from class: androidx.compose.foundation.lazy.LazyListScope$items$1
                                        public final Void ColorUtils(int i5) {
                                            return null;
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Object invoke(Object obj) {
                                            return ColorUtils(((Number) obj).intValue());
                                        }
                                    }, ComposableLambdaKt.FlutterError(1137566309, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$1$2$1.1
                                        @Override // kotlin.jvm.functions.Function4
                                        public final /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer4, Integer num2) {
                                            ColorUtils(lazyItemScope, num.intValue(), composer4, num2.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void ColorUtils(LazyItemScope lazyItemScope, int i5, Composer composer4, int i6) {
                                            int i7;
                                            if ((i6 & 6) == 0) {
                                                i7 = i6 | (composer4.IsEnabledMessageCompanion(lazyItemScope) ? 4 : 2);
                                            } else {
                                                i7 = i6;
                                            }
                                            if ((i6 & 48) == 0) {
                                                i7 |= composer4.IsEnabledMessageCompanion(i5) ? 32 : 16;
                                            }
                                            if ((i7 & 147) != 146 || !composer4.ICustomTabsServiceDefault()) {
                                                CalendarMonth calendarMonthColorUtilsCompanion = calendarModel3.ColorUtilsCompanion(calendarMonth3, i5);
                                                Modifier modifierIsEnabledMessage = lazyItemScope.IsEnabledMessage(Modifier.INSTANCE, 1.0f);
                                                Function1<Long, Unit> function15 = function14;
                                                CalendarDate calendarDate3 = calendarDate2;
                                                Long l4 = l3;
                                                DatePickerFormatter datePickerFormatter4 = datePickerFormatter3;
                                                SelectableDates selectableDates4 = selectableDates3;
                                                DatePickerColors datePickerColors4 = datePickerColors3;
                                                composer4.IsEnabledMessage(733328855);
                                                Alignment.Companion companion = Alignment.INSTANCE;
                                                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composer4);
                                                composer4.IsEnabledMessage(-1323940314);
                                                int iFlutterError2 = ComposablesKt.FlutterError(composer4);
                                                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer4.CoroutineDebuggingKt();
                                                ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                                                Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                                                Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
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
                                                ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                                                Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                                ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                                                Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                                                ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                                                Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                                                if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                                                    composerColorUtils.FlutterError(Integer.valueOf(iFlutterError2));
                                                    composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError);
                                                }
                                                function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer4)), composer4, 0);
                                                composer4.IsEnabledMessage(2058660585);
                                                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                                                DatePickerKt.ColorUtilsCompanion(calendarMonthColorUtilsCompanion, function15, calendarDate3.getColorUtilsCompanion(), l4, null, null, datePickerFormatter4, selectableDates4, datePickerColors4, composer4, 221184);
                                                composer4.Messages_gKt();
                                                composer4.ToggleMessageCompanion();
                                                composer4.Messages_gKt();
                                                composer4.Messages_gKt();
                                                return;
                                            }
                                            composer4.ICustomTabsCallbackStub();
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(4);
                                        }
                                    }));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }
                            };
                            composer3.FlutterError(objICustomTabsCallback_Parcel2);
                        }
                        composer3.Messages_gKt();
                        LazyDslKt.IsEnabledMessage(modifierFlutterError, lazyListState2, null, false, null, null, flingBehaviorColorUtils, false, (Function1) objICustomTabsCallback_Parcel2, composer3, 0, 188);
                        return;
                    }
                    composer3.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composer2, 48);
            composer2.IsEnabledMessage(1346194369);
            boolean z = (i3 & 14) == 4;
            boolean z2 = (i3 & 7168) == 2048;
            boolean zIsEnabledMessage = composer2.IsEnabledMessage(calendarModel);
            boolean zIsEnabledMessage2 = composer2.IsEnabledMessage(intRange);
            DatePickerKt$HorizontalMonthsList$2$1 datePickerKt$HorizontalMonthsList$2$1ICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
            if ((z | z2 | zIsEnabledMessage | zIsEnabledMessage2) || datePickerKt$HorizontalMonthsList$2$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                datePickerKt$HorizontalMonthsList$2$1ICustomTabsCallback_Parcel = new DatePickerKt$HorizontalMonthsList$2$1(lazyListState, function12, calendarModel, intRange, null);
                composer2.FlutterError(datePickerKt$HorizontalMonthsList$2$1ICustomTabsCallback_Parcel);
            }
            composer2.Messages_gKt();
            EffectsKt.FlutterError(lazyListState, (Function2) datePickerKt$HorizontalMonthsList$2$1ICustomTabsCallback_Parcel, composer2);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            composer2 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$HorizontalMonthsList$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DatePickerKt.ColorUtils(lazyListState, l, function1, function12, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final Object IsEnabledMessageCompanion(final LazyListState lazyListState, final Function1<? super Long, Unit> function1, final CalendarModel calendarModel, final IntRange intRange, Continuation<? super Unit> continuation) {
        Object objCollect = SnapshotStateKt.ColorUtilsCompanion(new Function0<Integer>() { // from class: androidx.compose.material3.DatePickerKt$updateDisplayedMonth$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Integer invoke() {
                return Integer.valueOf(lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion());
            }

            {
                super(0);
            }
        }).collect(new FlowCollector() { // from class: androidx.compose.material3.DatePickerKt$updateDisplayedMonth$3
            @Override // kotlinx.coroutines.flow.FlowCollector
            public final /* synthetic */ Object emit(Object obj, Continuation continuation2) {
                return ColorUtilsCompanion(((Number) obj).intValue(), continuation2);
            }

            public final Object ColorUtilsCompanion(int i, Continuation<? super Unit> continuation2) {
                function1.invoke(Boxing.boxLong(calendarModel.IsEnabledMessageCompanion(intRange.getFirst() + (lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion() / 12), (lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion() % 12) + 1).getIsEnabledMessageCompanion()));
                return Unit.INSTANCE;
            }
        }, continuation);
        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r35v0 */
    /* JADX WARN: Type inference failed for: r35v1 */
    public static final void ColorUtilsCompanion(final DatePickerColors datePickerColors, final CalendarModel calendarModel, Composer composer, final int i) {
        Composer composerFlutterError = composer.FlutterError(-1849465391);
        int i2 = (i & 6) == 0 ? (composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 32 : 16;
        }
        if ((i2 & 19) != 18 || !composerFlutterError.ICustomTabsServiceDefault()) {
            int isEnabledMessageCompanion = calendarModel.getIsEnabledMessageCompanion();
            List<Pair<String, String>> listColorUtilsCompanion = calendarModel.ColorUtilsCompanion();
            ArrayList arrayList = new ArrayList();
            int i3 = isEnabledMessageCompanion - 1;
            int size = listColorUtilsCompanion.size();
            for (int i4 = i3; i4 < size; i4++) {
                arrayList.add(listColorUtilsCompanion.get(i4));
            }
            ?? r15 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                arrayList.add(listColorUtilsCompanion.get(i5));
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            TextStyle textStyleIsEnabledMessage = TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, DatePickerModalTokens.IPostMessageServiceDefault());
            Modifier modifierFlutterError = SizeKt.IsEnabledMessageCompanion(Modifier.INSTANCE, 0.0f, WakelockPlusApiCompanion, 1).FlutterError(SizeKt.ColorUtils);
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtils = Arrangement.ColorUtils();
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
            composerFlutterError.IsEnabledMessage(693286680);
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalColorUtils, verticalToggleMessage, composerFlutterError);
            int i6 = -1323940314;
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3 function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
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
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            int i7 = 2058660585;
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            composerFlutterError.IsEnabledMessage(-971954356);
            ArrayList arrayList2 = arrayList;
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                final Pair pair = (Pair) arrayList2.get(i8);
                Modifier.Companion companion6 = Modifier.INSTANCE;
                composerFlutterError.IsEnabledMessage(784223355);
                boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(pair);
                Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$1$1$1$1
                        public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, pair.getFirst());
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
                Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(companion6, (Function1) objICustomTabsCallback_Parcel);
                float f = WakelockPlusApiCompanion;
                Modifier modifierIsEnabledMessage2 = SizeKt.IsEnabledMessage(modifierIsEnabledMessage, f, f);
                Alignment.Companion companion7 = Alignment.INSTANCE;
                Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
                composerFlutterError.IsEnabledMessage(733328855);
                MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, (boolean) r15, composerFlutterError);
                composerFlutterError.IsEnabledMessage(i6);
                int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
                CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
                ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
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
                function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, Integer.valueOf((int) r15));
                composerFlutterError.IsEnabledMessage(i7);
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                String str = (String) pair.getSecond();
                Modifier modifierFlutterError2 = SizeKt.FlutterError(Modifier.INSTANCE, (Alignment) null, 3);
                long iCustomTabsService = datePickerColors.getICustomTabsService();
                TextAlign.Companion companion12 = TextAlign.INSTANCE;
                TextKt.IsEnabledMessage(str, modifierFlutterError2, iCustomTabsService, 0L, null, null, null, 0L, null, TextAlign.IsEnabledMessageCompanion(TextAlign.Companion.FlutterError()), 0L, 0, false, 0, 0, null, textStyleIsEnabledMessage, composerFlutterError, 48, 0, 65016);
                composerFlutterError.Messages_gKt();
                composerFlutterError.ToggleMessageCompanion();
                composerFlutterError.Messages_gKt();
                composerFlutterError.Messages_gKt();
                i8++;
                size2 = size2;
                arrayList2 = arrayList2;
                i7 = i7;
                i6 = -1323940314;
                r15 = r15 == true ? 1 : 0;
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            CompositionTracer compositionTracer = ComposerKt.FlutterError;
            if (compositionTracer != null) {
                compositionTracer.ColorUtilsCompanion();
            }
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$WeekDays$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.ColorUtilsCompanion(datePickerColors, calendarModel, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:163:0x0346  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtilsCompanion(final androidx.compose.material3.CalendarMonth r32, final kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r33, final long r34, final java.lang.Long r36, final java.lang.Long r37, final androidx.compose.material3.SelectedRangeInfo r38, final androidx.compose.material3.DatePickerFormatter r39, final androidx.compose.material3.SelectableDates r40, final androidx.compose.material3.DatePickerColors r41, androidx.compose.runtime.Composer r42, final int r43) {
        /*
            Method dump skipped, instruction units count: 1436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerKt.ColorUtilsCompanion(androidx.compose.material3.CalendarMonth, kotlin.jvm.functions.Function1, long, java.lang.Long, java.lang.Long, androidx.compose.material3.SelectedRangeInfo, androidx.compose.material3.DatePickerFormatter, androidx.compose.material3.SelectableDates, androidx.compose.material3.DatePickerColors, androidx.compose.runtime.Composer, int):void");
    }

    public static final int FlutterError(IntRange intRange) {
        return ((intRange.getLast() - intRange.getFirst()) + 1) * 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ColorUtils(final androidx.compose.ui.Modifier r25, final boolean r26, final kotlin.jvm.functions.Function0<kotlin.Unit> r27, final boolean r28, final boolean r29, final boolean r30, final boolean r31, final java.lang.String r32, final androidx.compose.material3.DatePickerColors r33, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r34, androidx.compose.runtime.Composer r35, final int r36) {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerKt.ColorUtils(androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function0, boolean, boolean, boolean, boolean, java.lang.String, androidx.compose.material3.DatePickerColors, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FlutterError(final Modifier modifier, final boolean z, final boolean z2, final boolean z3, final String str, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtilsCompanion;
        Composer composerFlutterError = composer.FlutterError(-773929258);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.FlutterError(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.FlutterError(z3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion((Object) str) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function02) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function03) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 67108864 : 33554432;
        }
        if ((i2 & 38347923) != 38347922 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Modifier modifierColorUtilsCompanion = SizeKt.ColorUtilsCompanion(modifier.FlutterError(SizeKt.ColorUtils), FlutterError);
            if (z3) {
                Arrangement arrangement = Arrangement.INSTANCE;
                horizontalOrVerticalColorUtilsCompanion = Arrangement.ToggleMessage();
            } else {
                Arrangement arrangement2 = Arrangement.INSTANCE;
                horizontalOrVerticalColorUtilsCompanion = Arrangement.ColorUtilsCompanion();
            }
            Alignment.Companion companion = Alignment.INSTANCE;
            Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
            composerFlutterError.IsEnabledMessage(693286680);
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalColorUtilsCompanion, verticalToggleMessage, composerFlutterError);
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
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            CompositionLocalKt.ColorUtilsCompanion(new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(datePickerColors.getArtificialStackFrames()), true), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -962805198, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtils(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(Composer composer2, int i3) {
                    if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        Function0<Unit> function04 = function03;
                        boolean z4 = z3;
                        final String str2 = str;
                        DatePickerKt.ColorUtilsCompanion(function04, z4, null, ComposableLambdaKt.ColorUtilsCompanion(composer2, 1377272806, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1.1
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                ColorUtils(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void ColorUtils(Composer composer3, int i4) {
                                if ((i4 & 3) != 2 || !composer3.ICustomTabsServiceDefault()) {
                                    String str3 = str2;
                                    Modifier.Companion companion6 = Modifier.INSTANCE;
                                    composer3.IsEnabledMessage(1090374478);
                                    boolean zIsEnabledMessageCompanion = composer3.IsEnabledMessageCompanion((Object) str2);
                                    final String str4 = str2;
                                    Object objICustomTabsCallback_Parcel = composer3.ICustomTabsCallback_Parcel();
                                    if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                                        objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$1$1$1$1$1
                                            @Override // kotlin.jvm.functions.Function1
                                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                ColorUtils(semanticsPropertyReceiver);
                                                return Unit.INSTANCE;
                                            }

                                            public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                LiveRegionMode.Companion companion7 = LiveRegionMode.INSTANCE;
                                                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, LiveRegionMode.Companion.ColorUtils());
                                                SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, str4);
                                            }

                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(1);
                                            }
                                        };
                                        composer3.FlutterError(objICustomTabsCallback_Parcel);
                                    }
                                    composer3.Messages_gKt();
                                    TextKt.IsEnabledMessage(str3, companion6.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel)), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 131068);
                                    return;
                                }
                                composer3.ICustomTabsCallbackStub();
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }
                        }), composer2, 3072, 4);
                        if (z3) {
                            return;
                        }
                        Function0<Unit> function05 = function02;
                        boolean z5 = z2;
                        Function0<Unit> function06 = function0;
                        boolean z6 = z;
                        composer2.IsEnabledMessage(693286680);
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        Arrangement arrangement3 = Arrangement.INSTANCE;
                        Arrangement.Horizontal horizontalToggleMessage = Arrangement.ToggleMessage();
                        Alignment.Companion companion7 = Alignment.INSTANCE;
                        MeasurePolicy measurePolicyColorUtils2 = RowKt.ColorUtils(horizontalToggleMessage, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1(), composer2);
                        composer2.IsEnabledMessage(-1323940314);
                        int iFlutterError2 = ComposablesKt.FlutterError(composer2);
                        CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composer2.CoroutineDebuggingKt();
                        ComposeUiNode.Companion companion8 = ComposeUiNode.IsEnabledMessage;
                        Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                        Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(companion6);
                        if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                            ComposablesKt.IsEnabledMessageCompanion();
                        }
                        composer2.ICustomTabsServiceStubProxy();
                        if (composer2.getICustomTabsCallbackStub()) {
                            composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion2);
                        } else {
                            composer2.IEngagementSignalsCallback();
                        }
                        Composer composerColorUtils2 = Updater.ColorUtils(composer2);
                        ComposeUiNode.Companion companion9 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtils2, ComposeUiNode.Companion.ColorUtilsCompanion());
                        ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
                        Updater.ColorUtilsCompanion(composerColorUtils2, compositionLocalMapCoroutineDebuggingKt2, ComposeUiNode.Companion.ToggleMessageCompanion());
                        ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
                        Function2<ComposeUiNode, Integer, Unit> function2FlutterError2 = ComposeUiNode.Companion.FlutterError();
                        if (composerColorUtils2.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils2.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                            composerColorUtils2.FlutterError(Integer.valueOf(iFlutterError2));
                            composerColorUtils2.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError2);
                        }
                        function3ColorUtils2.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                        composer2.IsEnabledMessage(2058660585);
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposableSingletons$DatePickerKt composableSingletons$DatePickerKt = ComposableSingletons$DatePickerKt.IsEnabledMessage;
                        IconButtonKt.IsEnabledMessage(function05, null, z5, null, null, ComposableSingletons$DatePickerKt.ColorUtils(), composer2, 196608, 26);
                        ComposableSingletons$DatePickerKt composableSingletons$DatePickerKt2 = ComposableSingletons$DatePickerKt.IsEnabledMessage;
                        IconButtonKt.IsEnabledMessage(function06, null, z6, null, null, ComposableSingletons$DatePickerKt.ColorUtilsCompanion(), composer2, 196608, 26);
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
            }), composerFlutterError, ProvidedValue.ColorUtils | 48);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$MonthsNavigation$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.FlutterError(modifier, z, z2, z3, str, function0, function02, function03, datePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
                    return Unit.INSTANCE;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ void IsEnabledMessageCompanion(final Long l, final long j, final Function1 function1, final Function1 function12, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(-434467002);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function12) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= (2097152 & i) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 67108864 : 33554432;
        }
        if ((38347923 & i2) != 38347922 || !composerFlutterError.ICustomTabsServiceDefault()) {
            final CalendarMonth calendarMonthIsEnabledMessageCompanion = calendarModel.IsEnabledMessageCompanion(j);
            final LazyListState lazyListStateColorUtils = LazyListStateKt.ColorUtils((((calendarMonthIsEnabledMessageCompanion.WakelockPlusApi - intRange.getFirst()) * 12) + calendarMonthIsEnabledMessageCompanion.ColorUtils) - 1, composerFlutterError, 2);
            composerFlutterError.IsEnabledMessage(773894976);
            composerFlutterError.IsEnabledMessage(-492369756);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composerFlutterError));
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
            composerFlutterError.Messages_gKt();
            final MutableState mutableState = (MutableState) RememberSaveableKt.ColorUtilsCompanion(new Object[0], null, null, new Function0<MutableState<Boolean>>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$yearPickerVisible$2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final MutableState<Boolean> invoke() {
                    return SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(Boolean.FALSE, null, 2, null);
                }
            }, composerFlutterError, 6);
            Locale localeIsEnabledMessageCompanion = ActualAndroid_androidKt.IsEnabledMessageCompanion(composerFlutterError);
            composerFlutterError.IsEnabledMessage(-483455358);
            Modifier.Companion companion = Modifier.INSTANCE;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical verticalWakelockPlusApi = Arrangement.WakelockPlusApi();
            Alignment.Companion companion2 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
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
            Modifier.Companion companion7 = Modifier.INSTANCE;
            float f = IsEnabledMessage;
            Modifier modifierIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(companion7, f, 0.0f, 2);
            boolean zColorUtils = lazyListStateColorUtils.ColorUtils();
            boolean zFlutterError = lazyListStateColorUtils.FlutterError();
            MutableState mutableState2 = mutableState;
            boolean zBooleanValue = ((Boolean) mutableState2.getIsEnabledMessage()).booleanValue();
            String strIsEnabledMessage = datePickerFormatter.IsEnabledMessage(Long.valueOf(j), localeIsEnabledMessageCompanion);
            if (strIsEnabledMessage == null) {
                strIsEnabledMessage = Global.HYPHEN;
            }
            String str = strIsEnabledMessage;
            composerFlutterError.IsEnabledMessage(-269656881);
            boolean zIsEnabledMessage = composerFlutterError.IsEnabledMessage(colorUtilsCompanion);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(lazyListStateColorUtils);
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage | zIsEnabledMessageCompanion) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatePicker.kt", FlutterError = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1498}, ToggleMessage = {}, ToggleMessageCompanion = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int ColorUtils;
                        final /* synthetic */ LazyListState FlutterError;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.ColorUtils;
                            try {
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    LazyListState lazyListState = this.FlutterError;
                                    int iColorUtilsCompanion = lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion();
                                    this.ColorUtils = 1;
                                    if (LazyListState.IsEnabledMessage(lazyListState, iColorUtilsCompanion + 1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                }
                            } catch (IllegalArgumentException unused) {
                            }
                            return Unit.INSTANCE;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            return new AnonymousClass1(this.FlutterError, continuation);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        AnonymousClass1(LazyListState lazyListState, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.FlutterError = lazyListState;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessage();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage() {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(lazyListStateColorUtils, null), 3, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel2);
            }
            Function0 function0 = (Function0) objICustomTabsCallback_Parcel2;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-269656336);
            boolean zIsEnabledMessage2 = composerFlutterError.IsEnabledMessage(colorUtilsCompanion);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion(lazyListStateColorUtils);
            Object objICustomTabsCallback_Parcel3 = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessage2 | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel3 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1

                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatePicker.kt", FlutterError = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$2$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1510}, ToggleMessage = {}, ToggleMessageCompanion = {})
                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        int FlutterError;
                        final /* synthetic */ LazyListState IsEnabledMessageCompanion;

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.FlutterError;
                            try {
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    LazyListState lazyListState = this.IsEnabledMessageCompanion;
                                    int iColorUtilsCompanion = lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion();
                                    this.FlutterError = 1;
                                    if (LazyListState.IsEnabledMessage(lazyListState, iColorUtilsCompanion - 1, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                } else {
                                    if (i != 1) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    ResultKt.throwOnFailure(obj);
                                }
                            } catch (IllegalArgumentException unused) {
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
                        AnonymousClass1(LazyListState lazyListState, Continuation<? super AnonymousClass1> continuation) {
                            super(2, continuation);
                            this.IsEnabledMessageCompanion = lazyListState;
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        IsEnabledMessageCompanion();
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessageCompanion() {
                        BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(lazyListStateColorUtils, null), 3, null);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel3);
            }
            Function0 function02 = (Function0) objICustomTabsCallback_Parcel3;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(-269655774);
            boolean zIsEnabledMessageCompanion3 = composerFlutterError.IsEnabledMessageCompanion(mutableState);
            Object objICustomTabsCallback_Parcel4 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion3 || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel4 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$3$1
                    public final void ColorUtilsCompanion() {
                        mutableState.IsEnabledMessage(Boolean.valueOf(!((Boolean) r0.getIsEnabledMessage()).booleanValue()));
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel4);
            }
            composerFlutterError.Messages_gKt();
            int i3 = i2 & 234881024;
            int i4 = i2;
            FlutterError(modifierIsEnabledMessageCompanion, zColorUtils, zFlutterError, zBooleanValue, str, function0, function02, (Function0) objICustomTabsCallback_Parcel4, datePickerColors, composerFlutterError, i3 | 6);
            composerFlutterError.IsEnabledMessage(733328855);
            Modifier.Companion companion8 = Modifier.INSTANCE;
            Alignment.Companion companion9 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion2 = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), false, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError2 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt2 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion2 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils2 = LayoutKt.ColorUtils(companion8);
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
            Updater.ColorUtilsCompanion(composerColorUtils2, measurePolicyColorUtilsCompanion2, ComposeUiNode.Companion.ColorUtilsCompanion());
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
            Modifier modifierIsEnabledMessageCompanion2 = PaddingKt.IsEnabledMessageCompanion(Modifier.INSTANCE, f, 0.0f, 2);
            composerFlutterError.IsEnabledMessage(-483455358);
            Arrangement arrangement2 = Arrangement.INSTANCE;
            Arrangement.Vertical verticalWakelockPlusApi2 = Arrangement.WakelockPlusApi();
            Alignment.Companion companion14 = Alignment.INSTANCE;
            MeasurePolicy measurePolicyColorUtilsCompanion3 = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi2, Alignment.Companion.ArtificialStackFrames(), composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError3 = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt3 = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion15 = ComposeUiNode.IsEnabledMessage;
            Function0<ComposeUiNode> function0IsEnabledMessageCompanion3 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils3 = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion2);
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
            ComposeUiNode.Companion companion16 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils3, measurePolicyColorUtilsCompanion3, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion17 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils3, compositionLocalMapCoroutineDebuggingKt3, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion18 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError3 = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils3.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils3.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError3))) {
                composerColorUtils3.FlutterError(Integer.valueOf(iFlutterError3));
                composerColorUtils3.ColorUtilsCompanion(Integer.valueOf(iFlutterError3), function2FlutterError3);
            }
            function3ColorUtils3.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ColorUtilsCompanion(datePickerColors, calendarModel, composerFlutterError, ((i4 >> 24) & 14) | ((i4 >> 9) & 112));
            ColorUtils(lazyListStateColorUtils, l, function1, function12, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composerFlutterError, ((i4 << 3) & 112) | (i4 & 896) | (i4 & 7168) | (57344 & i4) | (458752 & i4) | (3670016 & i4) | (29360128 & i4) | i3);
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
            composer2 = composerFlutterError;
            AnimatedVisibilityKt.IsEnabledMessage(((Boolean) mutableState2.getIsEnabledMessage()).booleanValue(), ClipKt.IsEnabledMessageCompanion(Modifier.INSTANCE), EnterExitTransitionKt.IsEnabledMessage(null, null, false, null, 15).FlutterError(EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 0.6f, 1)), EnterExitTransitionKt.FlutterError((FiniteAnimationSpec) null, (Alignment.Vertical) null, false, (Function1) null, 15).IsEnabledMessageCompanion(EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) null, 3)), null, ComposableLambdaKt.ColorUtilsCompanion(composer2, 1193716082, new Function3<AnimatedVisibilityScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, Integer num) {
                    FlutterError(animatedVisibilityScope, composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void FlutterError(AnimatedVisibilityScope animatedVisibilityScope, Composer composer3, int i5) {
                    Strings.Companion companion19 = Strings.INSTANCE;
                    final String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsServiceStub), composer3);
                    Modifier.Companion companion20 = Modifier.INSTANCE;
                    composer3.IsEnabledMessage(1247395025);
                    boolean zIsEnabledMessageCompanion4 = composer3.IsEnabledMessageCompanion((Object) strIsEnabledMessage2);
                    Object objICustomTabsCallback_Parcel5 = composer3.ICustomTabsCallback_Parcel();
                    if (zIsEnabledMessageCompanion4 || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel5 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$1$1
                            public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.ColorUtilsCompanion(semanticsPropertyReceiver, strIsEnabledMessage2);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                FlutterError(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer3.FlutterError(objICustomTabsCallback_Parcel5);
                    }
                    composer3.Messages_gKt();
                    Modifier modifierFlutterError = companion20.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel5));
                    long j2 = j;
                    final MutableState<Boolean> mutableState3 = mutableState;
                    final CoroutineScope coroutineScope = colorUtilsCompanion;
                    final LazyListState lazyListState = lazyListStateColorUtils;
                    final IntRange intRange2 = intRange;
                    final CalendarMonth calendarMonth = calendarMonthIsEnabledMessageCompanion;
                    SelectableDates selectableDates2 = selectableDates;
                    CalendarModel calendarModel2 = calendarModel;
                    DatePickerColors datePickerColors2 = datePickerColors;
                    composer3.IsEnabledMessage(-483455358);
                    Arrangement arrangement3 = Arrangement.INSTANCE;
                    Arrangement.Vertical verticalWakelockPlusApi3 = Arrangement.WakelockPlusApi();
                    Alignment.Companion companion21 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion4 = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi3, Alignment.Companion.ArtificialStackFrames(), composer3);
                    composer3.IsEnabledMessage(-1323940314);
                    int iFlutterError4 = ComposablesKt.FlutterError(composer3);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt4 = composer3.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion22 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion4 = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils4 = LayoutKt.ColorUtils(modifierFlutterError);
                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer3.ICustomTabsServiceStubProxy();
                    if (composer3.getICustomTabsCallbackStub()) {
                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion4);
                    } else {
                        composer3.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils4 = Updater.ColorUtils(composer3);
                    ComposeUiNode.Companion companion23 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils4, measurePolicyColorUtilsCompanion4, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion24 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils4, compositionLocalMapCoroutineDebuggingKt4, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion25 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError4 = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils4.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils4.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError4))) {
                        composerColorUtils4.FlutterError(Integer.valueOf(iFlutterError4));
                        composerColorUtils4.ColorUtilsCompanion(Integer.valueOf(iFlutterError4), function2FlutterError4);
                    }
                    function3ColorUtils4.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                    composer3.IsEnabledMessage(2058660585);
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    Modifier.Companion companion26 = Modifier.INSTANCE;
                    float fFlutterError = Dp.FlutterError(DatePickerKt.Messages_gKt() * 7.0f);
                    DividerDefaults dividerDefaults = DividerDefaults.INSTANCE;
                    Modifier modifierIsEnabledMessageCompanion3 = PaddingKt.IsEnabledMessageCompanion(SizeKt.ColorUtilsCompanion(companion26, Dp.FlutterError(fFlutterError - DividerDefaults.ColorUtilsCompanion())), DatePickerKt.IsEnabledMessage(), 0.0f, 2);
                    composer3.IsEnabledMessage(-1036317591);
                    boolean zIsEnabledMessageCompanion5 = composer3.IsEnabledMessageCompanion(mutableState3);
                    boolean zIsEnabledMessage3 = composer3.IsEnabledMessage(coroutineScope);
                    boolean zIsEnabledMessageCompanion6 = composer3.IsEnabledMessageCompanion(lazyListState);
                    boolean zIsEnabledMessage4 = composer3.IsEnabledMessage(intRange2);
                    boolean zIsEnabledMessageCompanion7 = composer3.IsEnabledMessageCompanion(calendarMonth);
                    Object objICustomTabsCallback_Parcel6 = composer3.ICustomTabsCallback_Parcel();
                    if ((zIsEnabledMessageCompanion5 | zIsEnabledMessage3 | zIsEnabledMessageCompanion6 | zIsEnabledMessage4 | zIsEnabledMessageCompanion7) || objICustomTabsCallback_Parcel6 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel6 = (Function1) new Function1<Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Integer num) {
                                IsEnabledMessage(num.intValue());
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1, reason: invalid class name */
                            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatePicker.kt", FlutterError = "androidx.compose.material3.DatePickerKt$DatePickerContent$1$4$2$2$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1568}, ToggleMessage = {}, ToggleMessageCompanion = {})
                            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                final /* synthetic */ int ColorUtils;
                                final /* synthetic */ IntRange ColorUtilsCompanion;
                                int FlutterError;
                                final /* synthetic */ LazyListState IsEnabledMessage;
                                final /* synthetic */ CalendarMonth IsEnabledMessageCompanion;

                                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object obj) {
                                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    int i = this.FlutterError;
                                    if (i == 0) {
                                        ResultKt.throwOnFailure(obj);
                                        LazyListState lazyListState = this.IsEnabledMessage;
                                        int i2 = this.ColorUtils;
                                        int first = this.ColorUtilsCompanion.getFirst();
                                        int colorUtils = this.IsEnabledMessageCompanion.getColorUtils();
                                        this.FlutterError = 1;
                                        if (LazyListState.ColorUtilsCompanion(lazyListState, (((i2 - first) * 12) + colorUtils) - 1, this) == coroutine_suspended) {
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
                                    return new AnonymousClass1(this.IsEnabledMessage, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, continuation);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                AnonymousClass1(LazyListState lazyListState, int i, IntRange intRange, CalendarMonth calendarMonth, Continuation<? super AnonymousClass1> continuation) {
                                    super(2, continuation);
                                    this.IsEnabledMessage = lazyListState;
                                    this.ColorUtils = i;
                                    this.ColorUtilsCompanion = intRange;
                                    this.IsEnabledMessageCompanion = calendarMonth;
                                }
                            }

                            public final void IsEnabledMessage(int i6) {
                                mutableState3.IsEnabledMessage(Boolean.valueOf(!((Boolean) r0.getIsEnabledMessage()).booleanValue()));
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope, null, null, new AnonymousClass1(lazyListState, i6, intRange2, calendarMonth, null), 3, null);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }
                        };
                        composer3.FlutterError(objICustomTabsCallback_Parcel6);
                    }
                    composer3.Messages_gKt();
                    DatePickerKt.IsEnabledMessageCompanion(modifierIsEnabledMessageCompanion3, j2, (Function1) objICustomTabsCallback_Parcel6, selectableDates2, calendarModel2, intRange2, datePickerColors2, composer3, 6);
                    DividerKt.IsEnabledMessage(null, 0.0f, datePickerColors2.getWakelockPlusApiCompanionExternalSyntheticLambda0(), composer3, 0, 3);
                    composer3.Messages_gKt();
                    composer3.ToggleMessageCompanion();
                    composer3.Messages_gKt();
                    composer3.Messages_gKt();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            }), composer2, 200112, 16);
            composer2.Messages_gKt();
            composer2.ToggleMessageCompanion();
            composer2.Messages_gKt();
            composer2.Messages_gKt();
            composer2.Messages_gKt();
            composer2.ToggleMessageCompanion();
            composer2.Messages_gKt();
            composer2.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            composer2 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$DatePickerContent$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DatePickerKt.IsEnabledMessageCompanion(l, j, function1, function12, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final /* synthetic */ void ColorUtils(final Long l, final long j, final int i, final Function1 function1, final Function1 function12, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i2) {
        int i3;
        Composer composerFlutterError = composer.FlutterError(-895379221);
        if ((i2 & 6) == 0) {
            i3 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function1) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(function12) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i3 |= composerFlutterError.IsEnabledMessage(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= (16777216 & i2) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i2) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i3 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 536870912 : 268435456;
        }
        int i4 = i3;
        if ((i4 & 306783379) != 306783378 || !composerFlutterError.ICustomTabsServiceDefault()) {
            final int i5 = -((Density) composerFlutterError.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).ColorUtils(Dp.FlutterError(48.0f));
            DisplayMode displayModeColorUtilsCompanion = DisplayMode.ColorUtilsCompanion(i);
            Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    ColorUtils(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                public final void ColorUtils(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.Messages_gKt(semanticsPropertyReceiver);
                }
            }));
            composerFlutterError.IsEnabledMessage(1777156755);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion(i5);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function1) new Function1<AnimatedContentTransitionScope<DisplayMode>, ContentTransform>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                    public final ContentTransform invoke(AnimatedContentTransitionScope<DisplayMode> animatedContentTransitionScope) {
                        ContentTransform contentTransformColorUtilsCompanion;
                        int i6 = animatedContentTransitionScope.ColorUtils().ColorUtils;
                        DisplayMode.Companion companion = DisplayMode.INSTANCE;
                        if (DisplayMode.ColorUtilsCompanion(i6, DisplayMode.Companion.FlutterError())) {
                            EnterTransition enterTransitionFlutterError = EnterExitTransitionKt.IsEnabledMessageCompanion(new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.1
                                public final Integer ColorUtils(int i7) {
                                    return Integer.valueOf(i7);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Integer invoke(Integer num) {
                                    return ColorUtils(num.intValue());
                                }
                            }).FlutterError(EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) AnimationSpecKt.ColorUtilsCompanion(100, 100, (Easing) null, 4), 0.0f, 2));
                            ExitTransition exitTransitionColorUtils = EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), 2);
                            final int i7 = i5;
                            contentTransformColorUtilsCompanion = AnimatedContentKt.ColorUtilsCompanion(enterTransitionFlutterError, exitTransitionColorUtils.IsEnabledMessageCompanion(EnterExitTransitionKt.ColorUtilsCompanion(new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.2
                                public final Integer FlutterError(int i8) {
                                    return Integer.valueOf(i7);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Integer invoke(Integer num) {
                                    return FlutterError(num.intValue());
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            })));
                        } else {
                            TweenSpec tweenSpecColorUtilsCompanion = AnimationSpecKt.ColorUtilsCompanion(0, 50, (Easing) null, 5);
                            final int i8 = i5;
                            contentTransformColorUtilsCompanion = AnimatedContentKt.ColorUtilsCompanion(EnterExitTransitionKt.FlutterError(tweenSpecColorUtilsCompanion, new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.3
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Integer invoke(Integer num) {
                                    return IsEnabledMessageCompanion(num.intValue());
                                }

                                public final Integer IsEnabledMessageCompanion(int i9) {
                                    return Integer.valueOf(i8);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }
                            }).FlutterError(EnterExitTransitionKt.ColorUtils((FiniteAnimationSpec) AnimationSpecKt.ColorUtilsCompanion(100, 100, (Easing) null, 4), 0.0f, 2)), EnterExitTransitionKt.ColorUtilsCompanion(new Function1<Integer, Integer>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.4
                                public final Integer IsEnabledMessage(int i9) {
                                    return Integer.valueOf(i9);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Integer invoke(Integer num) {
                                    return IsEnabledMessage(num.intValue());
                                }
                            }).IsEnabledMessageCompanion(EnterExitTransitionKt.ColorUtils(AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), 2)));
                        }
                        return animatedContentTransitionScope.FlutterError(contentTransformColorUtilsCompanion, AnimatedContentKt.ColorUtilsCompanion(true, (Function2<? super IntSize, ? super IntSize, ? extends FiniteAnimationSpec<IntSize>>) new Function2<IntSize, IntSize, FiniteAnimationSpec<IntSize>>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$2$1.5
                            @Override // kotlin.jvm.functions.Function2
                            public final /* synthetic */ FiniteAnimationSpec<IntSize> invoke(IntSize intSize, IntSize intSize2) {
                                return IsEnabledMessage(intSize.ColorUtils, intSize2.ColorUtils);
                            }

                            public final FiniteAnimationSpec<IntSize> IsEnabledMessage(long j2, long j3) {
                                MotionTokens motionTokens = MotionTokens.INSTANCE;
                                return AnimationSpecKt.ColorUtilsCompanion(500, 0, MotionTokens.IsEnabledMessageCompanion(), 2);
                            }
                        }));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            AnimatedContentKt.IsEnabledMessageCompanion(displayModeColorUtilsCompanion, modifierFlutterError, (Function1) objICustomTabsCallback_Parcel, null, "DatePickerDisplayModeAnimation", null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -459778869, new Function4<AnimatedContentScope, DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$3
                @Override // kotlin.jvm.functions.Function4
                public final /* synthetic */ Unit invoke(AnimatedContentScope animatedContentScope, DisplayMode displayMode, Composer composer2, Integer num) {
                    IsEnabledMessageCompanion(animatedContentScope, displayMode.ColorUtils, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void IsEnabledMessageCompanion(AnimatedContentScope animatedContentScope, int i6, Composer composer2, int i7) {
                    DisplayMode.Companion companion = DisplayMode.INSTANCE;
                    if (DisplayMode.ColorUtilsCompanion(i6, DisplayMode.Companion.ColorUtilsCompanion())) {
                        composer2.IsEnabledMessage(-1168710170);
                        DatePickerKt.IsEnabledMessageCompanion(l, j, function1, function12, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.Messages_gKt();
                        return;
                    }
                    DisplayMode.Companion companion2 = DisplayMode.INSTANCE;
                    if (!DisplayMode.ColorUtilsCompanion(i6, DisplayMode.Companion.FlutterError())) {
                        composer2.IsEnabledMessage(-1168709264);
                        composer2.Messages_gKt();
                    } else {
                        composer2.IsEnabledMessage(-1168709641);
                        DateInputKt.ColorUtils(l, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                        composer2.Messages_gKt();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(4);
                }
            }), composerFlutterError, ((i4 >> 6) & 14) | 1597440, 40);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$SwitchableDateEntryContent$4
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.ColorUtils(l, j, i, function1, function12, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1));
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

    public static final /* synthetic */ void IsEnabledMessageCompanion(final Modifier modifier, final long j, final Function1 function1, final SelectableDates selectableDates, final CalendarModel calendarModel, final IntRange intRange, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Composer composerFlutterError = composer.FlutterError(-1286899812);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 1048576 : 524288;
        }
        if ((i2 & 599187) != 599186 || !composerFlutterError.ICustomTabsServiceDefault()) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            Typography typographyIsEnabledMessageCompanion = MaterialTheme.IsEnabledMessageCompanion(composerFlutterError);
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            TextKt.IsEnabledMessageCompanion(TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, DatePickerModalTokens.ICustomTabsService_Parcel()), ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, 1301915789, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    ColorUtilsCompanion(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer2, int i3) {
                    if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                        CalendarModel calendarModel2 = calendarModel;
                        final int wakelockPlusApi = calendarModel2.ColorUtils(calendarModel2.ColorUtils()).getWakelockPlusApi();
                        final int wakelockPlusApi2 = calendarModel.IsEnabledMessageCompanion(j).getWakelockPlusApi();
                        final LazyGridState lazyGridStateColorUtilsCompanion = LazyGridStateKt.ColorUtilsCompanion(Math.max(0, (wakelockPlusApi2 - intRange.getFirst()) - 3), composer2, 2);
                        MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                        long jColorUtils = ColorSchemeKt.ColorUtils(MaterialTheme.FlutterError(composer2), datePickerColors.getColorUtils(), ((Dp) composer2.IsEnabledMessage((CompositionLocal) SurfaceKt.IsEnabledMessage())).FlutterError, composer2);
                        composer2.IsEnabledMessage(773894976);
                        composer2.IsEnabledMessage(-492369756);
                        Object objICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
                        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                            Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer2));
                            composer2.FlutterError(compositionScopedCoroutineScopeCanceller);
                            objICustomTabsCallback_Parcel = compositionScopedCoroutineScopeCanceller;
                        }
                        composer2.Messages_gKt();
                        final CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel).getColorUtilsCompanion();
                        composer2.Messages_gKt();
                        Strings.Companion companion = Strings.INSTANCE;
                        final String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsCallbackDefault), composer2);
                        Strings.Companion companion2 = Strings.INSTANCE;
                        final String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string._CREATION), composer2);
                        GridCells.Fixed fixed = new GridCells.Fixed();
                        Modifier modifierFlutterError = BackgroundKt.IsEnabledMessage(modifier, jColorUtils, RectangleShapeKt.ColorUtilsCompanion()).FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                FlutterError(semanticsPropertyReceiver);
                                return Unit.INSTANCE;
                            }

                            public final void FlutterError(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.1
                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(0.0f);
                                    }
                                }, new Function0<Float>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.1.2
                                    @Override // kotlin.jvm.functions.Function0
                                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                                    public final Float invoke() {
                                        return Float.valueOf(0.0f);
                                    }
                                }, false, 4, null));
                            }
                        }));
                        Arrangement arrangement = Arrangement.INSTANCE;
                        Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtils = Arrangement.ColorUtils();
                        Arrangement arrangement2 = Arrangement.INSTANCE;
                        GridCells.Fixed fixed2 = fixed;
                        Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtilsCompanion = Arrangement.ColorUtilsCompanion(DatePickerKt.Messages_gKt);
                        Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalColorUtils;
                        composer2.IsEnabledMessage(-969328877);
                        boolean zIsEnabledMessage = composer2.IsEnabledMessage(intRange);
                        boolean zIsEnabledMessageCompanion = composer2.IsEnabledMessageCompanion(lazyGridStateColorUtilsCompanion);
                        boolean zIsEnabledMessage2 = composer2.IsEnabledMessage(colorUtilsCompanion);
                        boolean zIsEnabledMessageCompanion2 = composer2.IsEnabledMessageCompanion((Object) strIsEnabledMessage);
                        boolean zIsEnabledMessageCompanion3 = composer2.IsEnabledMessageCompanion((Object) strIsEnabledMessage2);
                        boolean zIsEnabledMessageCompanion4 = composer2.IsEnabledMessageCompanion(wakelockPlusApi2);
                        boolean zIsEnabledMessageCompanion5 = composer2.IsEnabledMessageCompanion(wakelockPlusApi);
                        boolean zIsEnabledMessageCompanion6 = composer2.IsEnabledMessageCompanion(function1);
                        boolean zIsEnabledMessageCompanion7 = composer2.IsEnabledMessageCompanion(selectableDates);
                        boolean zIsEnabledMessageCompanion8 = composer2.IsEnabledMessageCompanion(datePickerColors);
                        final IntRange intRange2 = intRange;
                        final Function1<Integer, Unit> function12 = function1;
                        final SelectableDates selectableDates2 = selectableDates;
                        final DatePickerColors datePickerColors2 = datePickerColors;
                        Object objICustomTabsCallback_Parcel2 = composer2.ICustomTabsCallback_Parcel();
                        if ((zIsEnabledMessageCompanion8 | zIsEnabledMessage | zIsEnabledMessageCompanion | zIsEnabledMessage2 | zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4 | zIsEnabledMessageCompanion5 | zIsEnabledMessageCompanion6 | zIsEnabledMessageCompanion7) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                            objICustomTabsCallback_Parcel2 = (Function1) new Function1<LazyGridScope, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public final /* synthetic */ Unit invoke(LazyGridScope lazyGridScope) {
                                    ColorUtils(lazyGridScope);
                                    return Unit.INSTANCE;
                                }

                                public final void ColorUtils(LazyGridScope lazyGridScope) {
                                    int iCount = CollectionsKt.count(intRange2);
                                    final IntRange intRange3 = intRange2;
                                    final LazyGridState lazyGridState = lazyGridStateColorUtilsCompanion;
                                    final CoroutineScope coroutineScope = colorUtilsCompanion;
                                    final String str = strIsEnabledMessage;
                                    final String str2 = strIsEnabledMessage2;
                                    final int i4 = wakelockPlusApi2;
                                    final int i5 = wakelockPlusApi;
                                    final Function1<Integer, Unit> function13 = function12;
                                    final SelectableDates selectableDates3 = selectableDates2;
                                    final DatePickerColors datePickerColors3 = datePickerColors2;
                                    lazyGridScope.FlutterError(iCount, null, null, new Function1() { // from class: androidx.compose.foundation.lazy.grid.LazyGridScope$items$1
                                        public final Void ColorUtils(int i6) {
                                            return null;
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public final /* synthetic */ Object invoke(Object obj) {
                                            return ColorUtils(((Number) obj).intValue());
                                        }
                                    }, ComposableLambdaKt.FlutterError(1040623618, true, new Function4<LazyGridItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1.1
                                        @Override // kotlin.jvm.functions.Function4
                                        public final /* synthetic */ Unit invoke(LazyGridItemScope lazyGridItemScope, Integer num, Composer composer3, Integer num2) {
                                            IsEnabledMessageCompanion(lazyGridItemScope, num.intValue(), composer3, num2.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void IsEnabledMessageCompanion(LazyGridItemScope lazyGridItemScope, final int i6, Composer composer3, int i7) {
                                            int i8;
                                            if ((i7 & 48) == 0) {
                                                i8 = i7 | (composer3.IsEnabledMessageCompanion(i6) ? 32 : 16);
                                            } else {
                                                i8 = i7;
                                            }
                                            if ((i8 & 145) != 144 || !composer3.ICustomTabsServiceDefault()) {
                                                final int first = i6 + intRange3.getFirst();
                                                final String strColorUtilsCompanion = ActualJvm_jvmKt.ColorUtilsCompanion(first, 0, 0, 7);
                                                Modifier.Companion companion3 = Modifier.INSTANCE;
                                                DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.INSTANCE;
                                                float fICustomTabsServiceStubProxy = DatePickerModalTokens.ICustomTabsServiceStubProxy();
                                                DatePickerModalTokens datePickerModalTokens3 = DatePickerModalTokens.INSTANCE;
                                                Modifier modifierIsEnabledMessageCompanion = SizeKt.IsEnabledMessageCompanion(companion3, fICustomTabsServiceStubProxy, DatePickerModalTokens.IEngagementSignalsCallbackDefault());
                                                composer3.IsEnabledMessage(-1669466775);
                                                boolean zIsEnabledMessageCompanion9 = composer3.IsEnabledMessageCompanion(lazyGridState);
                                                boolean z = (i8 & 112) == 32;
                                                boolean zIsEnabledMessage3 = composer3.IsEnabledMessage(coroutineScope);
                                                boolean zIsEnabledMessageCompanion10 = composer3.IsEnabledMessageCompanion((Object) str);
                                                boolean zIsEnabledMessageCompanion11 = composer3.IsEnabledMessageCompanion((Object) str2);
                                                final LazyGridState lazyGridState2 = lazyGridState;
                                                final CoroutineScope coroutineScope2 = coroutineScope;
                                                final String str3 = str;
                                                final String str4 = str2;
                                                Object objICustomTabsCallback_Parcel3 = composer3.ICustomTabsCallback_Parcel();
                                                if ((z | zIsEnabledMessageCompanion9 | zIsEnabledMessage3 | zIsEnabledMessageCompanion10 | zIsEnabledMessageCompanion11) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                                                    objICustomTabsCallback_Parcel3 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$1$1
                                                        @Override // kotlin.jvm.functions.Function1
                                                        public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                            IsEnabledMessageCompanion(semanticsPropertyReceiver);
                                                            return Unit.INSTANCE;
                                                        }

                                                        public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                            List listListOf;
                                                            LazyGridItemInfo lazyGridItemInfo;
                                                            if (lazyGridState2.WakelockPlusApi.ColorUtils() != i6 && ((lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.lastOrNull((List) lazyGridState2.IsEnabledMessage.getIsEnabledMessage().WakelockPlusApi())) == null || lazyGridItemInfo.getICustomTabsCallback() != i6)) {
                                                                listListOf = CollectionsKt.emptyList();
                                                            } else {
                                                                LazyGridState lazyGridState3 = lazyGridState2;
                                                                CoroutineScope coroutineScope3 = coroutineScope2;
                                                                listListOf = CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{new CustomAccessibilityAction(str3, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                                                                    public final Boolean invoke() {
                                                                        boolean z2;
                                                                        if (lazyGridState3.FlutterError()) {
                                                                            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope3, null, null, new AnonymousClass1(lazyGridState3, null), 3, null);
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        return Boolean.valueOf(z2);
                                                                    }

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                                                                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                                                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatePicker.kt", FlutterError = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollUpAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {2228}, ToggleMessage = {}, ToggleMessageCompanion = {})
                                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                        final /* synthetic */ LazyGridState ColorUtils;
                                                                        int FlutterError;

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                            int i = this.FlutterError;
                                                                            if (i == 0) {
                                                                                ResultKt.throwOnFailure(obj);
                                                                                LazyGridState lazyGridState = this.ColorUtils;
                                                                                int iColorUtils = lazyGridState.WakelockPlusApi.ColorUtils();
                                                                                this.FlutterError = 1;
                                                                                if (LazyGridState.IsEnabledMessage(lazyGridState, iColorUtils - 3, this) == coroutine_suspended) {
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
                                                                            return new AnonymousClass1(this.ColorUtils, continuation);
                                                                        }

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        AnonymousClass1(LazyGridState lazyGridState, Continuation<? super AnonymousClass1> continuation) {
                                                                            super(2, continuation);
                                                                            this.ColorUtils = lazyGridState;
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }
                                                                }), new CustomAccessibilityAction(str4, new Function0<Boolean>() { // from class: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                                                                    public final Boolean invoke() {
                                                                        boolean z2;
                                                                        if (lazyGridState3.ColorUtils()) {
                                                                            BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(coroutineScope3, null, null, new AnonymousClass1(lazyGridState3, null), 3, null);
                                                                            z2 = true;
                                                                        } else {
                                                                            z2 = false;
                                                                        }
                                                                        return Boolean.valueOf(z2);
                                                                    }

                                                                    /* JADX INFO: renamed from: androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                                                                    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                                                                    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DatePicker.kt", FlutterError = "androidx.compose.material3.DatePickerKt$customScrollActions$scrollDownAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {2238}, ToggleMessage = {}, ToggleMessageCompanion = {})
                                                                    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                                                        int ColorUtils;
                                                                        final /* synthetic */ LazyGridState ColorUtilsCompanion;

                                                                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                                                        public final Object invokeSuspend(Object obj) {
                                                                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                                                            int i = this.ColorUtils;
                                                                            if (i == 0) {
                                                                                ResultKt.throwOnFailure(obj);
                                                                                LazyGridState lazyGridState = this.ColorUtilsCompanion;
                                                                                int iColorUtils = lazyGridState.WakelockPlusApi.ColorUtils();
                                                                                this.ColorUtils = 1;
                                                                                if (LazyGridState.IsEnabledMessage(lazyGridState, iColorUtils + 3, this) == coroutine_suspended) {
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
                                                                            return new AnonymousClass1(this.ColorUtilsCompanion, continuation);
                                                                        }

                                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                        AnonymousClass1(LazyGridState lazyGridState, Continuation<? super AnonymousClass1> continuation) {
                                                                            super(2, continuation);
                                                                            this.ColorUtilsCompanion = lazyGridState;
                                                                        }
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }
                                                                })});
                                                            }
                                                            SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, (List<CustomAccessibilityAction>) listListOf);
                                                        }

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(1);
                                                        }
                                                    };
                                                    composer3.FlutterError(objICustomTabsCallback_Parcel3);
                                                }
                                                composer3.Messages_gKt();
                                                Modifier modifierFlutterError2 = modifierIsEnabledMessageCompanion.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel3));
                                                boolean z2 = first == i4;
                                                boolean z3 = first == i5;
                                                composer3.IsEnabledMessage(-1669465643);
                                                boolean zIsEnabledMessageCompanion12 = composer3.IsEnabledMessageCompanion(function13);
                                                boolean zIsEnabledMessageCompanion13 = composer3.IsEnabledMessageCompanion(first);
                                                final Function1<Integer, Unit> function14 = function13;
                                                Object objICustomTabsCallback_Parcel4 = composer3.ICustomTabsCallback_Parcel();
                                                if ((zIsEnabledMessageCompanion12 | zIsEnabledMessageCompanion13) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                                                    objICustomTabsCallback_Parcel4 = (Function0) new Function0<Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$1$2$1$1$2$1
                                                        public final void IsEnabledMessage() {
                                                            function14.invoke(Integer.valueOf(first));
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final /* synthetic */ Unit invoke() {
                                                            IsEnabledMessage();
                                                            return Unit.INSTANCE;
                                                        }

                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        /* JADX WARN: Multi-variable type inference failed */
                                                        {
                                                            super(0);
                                                        }
                                                    };
                                                    composer3.FlutterError(objICustomTabsCallback_Parcel4);
                                                }
                                                composer3.Messages_gKt();
                                                boolean zIsEnabledMessage4 = selectableDates3.IsEnabledMessage();
                                                Strings.Companion companion4 = Strings.INSTANCE;
                                                String str5 = String.format(Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.ICustomTabsCallback), composer3), Arrays.copyOf(new Object[]{strColorUtilsCompanion}, 1));
                                                Intrinsics.checkNotNullExpressionValue(str5, "");
                                                DatePickerKt.ColorUtilsCompanion(modifierFlutterError2, z2, z3, (Function0) objICustomTabsCallback_Parcel4, zIsEnabledMessage4, str5, datePickerColors3, ComposableLambdaKt.ColorUtilsCompanion(composer3, 882189459, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final /* synthetic */ Unit invoke(Composer composer4, Integer num) {
                                                        IsEnabledMessageCompanion(composer4, num.intValue());
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void IsEnabledMessageCompanion(Composer composer4, int i9) {
                                                        if ((i9 & 3) != 2 || !composer4.ICustomTabsServiceDefault()) {
                                                            String str6 = strColorUtilsCompanion;
                                                            Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(Modifier.INSTANCE, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt.YearPicker.1.2.1.1.3.1
                                                                public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                }

                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                    IsEnabledMessageCompanion(semanticsPropertyReceiver);
                                                                    return Unit.INSTANCE;
                                                                }
                                                            });
                                                            TextAlign.Companion companion5 = TextAlign.INSTANCE;
                                                            TextKt.IsEnabledMessage(str6, modifierIsEnabledMessage, 0L, 0L, null, null, null, 0L, null, TextAlign.IsEnabledMessageCompanion(TextAlign.Companion.FlutterError()), 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 130556);
                                                            return;
                                                        }
                                                        composer4.ICustomTabsCallbackStub();
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(2);
                                                    }
                                                }), composer3, 12582912);
                                                return;
                                            }
                                            composer3.ICustomTabsCallbackStub();
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        {
                                            super(4);
                                        }
                                    }));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }
                            };
                            composer2.FlutterError(objICustomTabsCallback_Parcel2);
                        }
                        composer2.Messages_gKt();
                        LazyGridDslKt.FlutterError(fixed2, modifierFlutterError, lazyGridStateColorUtilsCompanion, null, false, horizontalOrVerticalColorUtilsCompanion, horizontalOrVertical, null, false, (Function1) objICustomTabsCallback_Parcel2, composer2, 1769472, 408);
                        return;
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composerFlutterError, 48);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$YearPicker$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DatePickerKt.IsEnabledMessageCompanion(modifier, j, function1, selectableDates, calendarModel, intRange, datePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final /* synthetic */ void ColorUtilsCompanion(final Modifier modifier, final boolean z, final boolean z2, final Function0 function0, final boolean z3, final String str, final DatePickerColors datePickerColors, final Function2 function2, Composer composer, final int i) {
        int i2;
        long jIsEnabledMessage;
        long j;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(238547184);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.FlutterError(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.FlutterError(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage((Object) function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.FlutterError(z3) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion((Object) str) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((4793491 & i2) == 4793490 && composerFlutterError.ICustomTabsServiceDefault()) {
            composerFlutterError.ICustomTabsCallbackStub();
            composer2 = composerFlutterError;
        } else {
            composerFlutterError.IsEnabledMessage(84263149);
            boolean z4 = (i2 & 896) == 256;
            boolean z5 = (i2 & 112) == 32;
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((z4 | z5) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                if (!z2 || z) {
                    objICustomTabsCallback_Parcel = null;
                } else {
                    DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
                    objICustomTabsCallback_Parcel = BorderStrokeKt.IsEnabledMessageCompanion(DatePickerModalTokens.WakelockPlusApiCompanioncodec2(), datePickerColors.getICustomTabsCallbackStub());
                }
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            BorderStroke borderStroke = (BorderStroke) objICustomTabsCallback_Parcel;
            composerFlutterError.Messages_gKt();
            composerFlutterError.IsEnabledMessage(84263865);
            boolean z6 = (458752 & i2) == 131072;
            Object objICustomTabsCallback_Parcel2 = composerFlutterError.ICustomTabsCallback_Parcel();
            if (z6 || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel2 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$1$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        IsEnabledMessage(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void IsEnabledMessage(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, new AnnotatedString(str, null, null, 6, null));
                        Role.Companion companion = Role.INSTANCE;
                        SemanticsPropertiesKt.FlutterError(semanticsPropertyReceiver, Role.Companion.IsEnabledMessageCompanion());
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
            DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.INSTANCE;
            Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(DatePickerModalTokens.IPostMessageService(), composerFlutterError);
            int i3 = i2 >> 3;
            int i4 = i3 & 14;
            composerFlutterError.IsEnabledMessage(-1306331107);
            if (z) {
                jIsEnabledMessage = z3 ? datePickerColors.ICustomTabsCallbackDefault : datePickerColors.ToggleMessage;
            } else {
                Color.Companion companion = Color.INSTANCE;
                jIsEnabledMessage = Color.Companion.IsEnabledMessage();
            }
            State<Color> stateColorUtilsCompanion = SingleValueAnimationKt.ColorUtilsCompanion(jIsEnabledMessage, AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), null, composerFlutterError, 0, 12);
            composerFlutterError.Messages_gKt();
            long j2 = stateColorUtilsCompanion.getIsEnabledMessage().Messages_gKt;
            int i5 = i2 >> 6;
            composerFlutterError.IsEnabledMessage(874111097);
            if (z && z3) {
                j = datePickerColors.CoroutineDebuggingKt;
            } else {
                j = (!z || z3) ? z2 ? datePickerColors.ColorUtilsCompanion : z3 ? datePickerColors.ICustomTabsCallback_Parcel : datePickerColors.WakelockPlusApiCompanionExternalSyntheticLambda1 : datePickerColors.WakelockPlusApiCompanioncodec2;
            }
            State<Color> stateColorUtilsCompanion2 = SingleValueAnimationKt.ColorUtilsCompanion(j, AnimationSpecKt.ColorUtilsCompanion(100, 0, (Easing) null, 6), null, composerFlutterError, 0, 12);
            composerFlutterError.Messages_gKt();
            composer2 = composerFlutterError;
            SurfaceKt.FlutterError(z, function0, modifierIsEnabledMessage, z3, shapeColorUtilsCompanion, j2, stateColorUtilsCompanion2.getIsEnabledMessage().Messages_gKt, 0.0f, 0.0f, borderStroke, null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1573188346, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    ColorUtilsCompanion(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer3, int i6) {
                    if ((i6 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                        composer3.ICustomTabsCallbackStub();
                        return;
                    }
                    Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(SizeKt.ColorUtils);
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    Alignment alignmentIsEnabledMessageCompanion = Alignment.Companion.IsEnabledMessageCompanion();
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer3.IsEnabledMessage(733328855);
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(alignmentIsEnabledMessageCompanion, false, composer3);
                    composer3.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer3);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer3.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
                    if (!(composer3.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer3.ICustomTabsServiceStubProxy();
                    if (composer3.getICustomTabsCallbackStub()) {
                        composer3.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer3.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer3);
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
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer3)), composer3, 0);
                    composer3.IsEnabledMessage(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer3, 0);
                    composer3.Messages_gKt();
                    composer3.ToggleMessageCompanion();
                    composer3.Messages_gKt();
                    composer3.Messages_gKt();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composer2, i4 | (i5 & 112) | (i3 & 7168), 1408);
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DatePickerKt$Year$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DatePickerKt.ColorUtilsCompanion(modifier, z, z2, function0, z3, str, datePickerColors, function2, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ void ColorUtilsCompanion(final kotlin.jvm.functions.Function0 r20, final boolean r21, androidx.compose.ui.Modifier r22, final kotlin.jvm.functions.Function2 r23, androidx.compose.runtime.Composer r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerKt.ColorUtilsCompanion(kotlin.jvm.functions.Function0, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final float Messages_gKt() {
        return WakelockPlusApiCompanion;
    }

    public static final PaddingValues ColorUtilsCompanion() {
        return IsEnabledMessageCompanion;
    }

    public static final float IsEnabledMessage() {
        return IsEnabledMessage;
    }
}
