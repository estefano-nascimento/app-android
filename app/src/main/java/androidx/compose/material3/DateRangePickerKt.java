package androidx.compose.material3;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.material3.DisplayMode;
import androidx.compose.material3.SelectedRangeInfo;
import androidx.compose.material3.Strings;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import androidx.compose.ui.semantics.CustomAccessibilityAction;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.LayoutDirection;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.dynatrace.android.agent.Global;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ak\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\u0015\b\u0002\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012¢\u0006\u0002\b\u00132\u0015\b\u0002\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\u0012¢\u0006\u0002\b\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u0018H\u0007¢\u0006\u0002\u0010\u0019\u001a°\u0001\u0010\u001a\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010.\u001a`\u0010/\u001a\u00020\f2\n\u00100\u001a\u000601j\u0002`22\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010,\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109\u001a½\u0001\u0010:\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010;\u001a\u0002072:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a°\u0001\u0010>\u001a\u00020\n2\u0006\u0010?\u001a\u00020@2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 2!\u0010%\u001a\u001d\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b('\u0012\u0004\u0012\u00020\n0&2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010,\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u0018H\u0003¢\u0006\u0002\u0010A\u001a.\u0010B\u001a\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010\u000b\u001a\u00020@2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020HH\u0002\u001aT\u0010J\u001a\u00020\f2\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010*\u001a\u00020+2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010,\u001a\u00020-H\u0007ø\u0001\u0000¢\u0006\u0004\bK\u0010L\u001ae\u0010M\u001a\u00020\n2\u0006\u0010N\u001a\u00020\u001c2\b\u0010O\u001a\u0004\u0018\u00010\u001c2\b\u0010P\u001a\u0004\u0018\u00010\u001c2:\u0010\u001f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b(#\u0012\u0015\u0012\u0013\u0018\u00010\u001c¢\u0006\f\b!\u0012\b\b\"\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\n0 H\u0002¢\u0006\u0002\u0010Q\u001a&\u0010R\u001a\u00020\n*\u00020S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020WH\u0000ø\u0001\u0000¢\u0006\u0004\bX\u0010Y\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0010\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, d2 = {"CalendarMonthSubheadPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "getCalendarMonthSubheadPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "DateRangePickerHeadlinePadding", "DateRangePickerTitlePadding", "HeaderHeightOffset", "Landroidx/compose/ui/unit/Dp;", CoreConstants.Wrapper.Type.FLUTTER, "DateRangePicker", "", "state", "Landroidx/compose/material3/DateRangePickerState;", "modifier", "Landroidx/compose/ui/Modifier;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "title", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "headline", "showModeToggle", "", "colors", "Landroidx/compose/material3/DatePickerColors;", "(Landroidx/compose/material3/DateRangePickerState;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/DatePickerFormatter;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "DateRangePickerContent", "selectedStartDateMillis", "", "selectedEndDateMillis", "displayedMonthMillis", "onDatesSelectionChange", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "startDateMillis", "endDateMillis", "onDisplayedMonthChange", "Lkotlin/Function1;", "monthInMillis", "calendarModel", "Landroidx/compose/material3/CalendarModel;", "yearRange", "Lkotlin/ranges/IntRange;", "selectableDates", "Landroidx/compose/material3/SelectableDates;", "(Ljava/lang/Long;Ljava/lang/Long;JLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "DateRangePickerState", "locale", "Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "initialSelectedStartDateMillis", "initialSelectedEndDateMillis", "initialDisplayedMonthMillis", "initialDisplayMode", "Landroidx/compose/material3/DisplayMode;", "DateRangePickerState-HVP43zI", "(Ljava/util/Locale;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;)Landroidx/compose/material3/DateRangePickerState;", "SwitchableDateEntryContent", "displayMode", "SwitchableDateEntryContent-RN-2D1Q", "(Ljava/lang/Long;Ljava/lang/Long;JILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;II)V", "VerticalMonthsList", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "(Landroidx/compose/foundation/lazy/LazyListState;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/material3/CalendarModel;Lkotlin/ranges/IntRange;Landroidx/compose/material3/DatePickerFormatter;Landroidx/compose/material3/SelectableDates;Landroidx/compose/material3/DatePickerColors;Landroidx/compose/runtime/Composer;I)V", "customScrollActions", "", "Landroidx/compose/ui/semantics/CustomAccessibilityAction;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "scrollUpLabel", "", "scrollDownLabel", "rememberDateRangePickerState", "rememberDateRangePickerState-IlFM19s", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lkotlin/ranges/IntRange;ILandroidx/compose/material3/SelectableDates;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/DateRangePickerState;", "updateDateSelection", "dateInMillis", "currentStartDateMillis", "currentEndDateMillis", "(JLjava/lang/Long;Ljava/lang/Long;Lkotlin/jvm/functions/Function2;)V", "drawRangeBackground", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "selectedRangeInfo", "Landroidx/compose/material3/SelectedRangeInfo;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "drawRangeBackground-mxwnekA", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;Landroidx/compose/material3/SelectedRangeInfo;J)V", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class DateRangePickerKt {
    private static final PaddingValues FlutterError = PaddingKt.ColorUtils(Dp.FlutterError(24.0f), Dp.FlutterError(20.0f), 0.0f, Dp.FlutterError(8.0f), 4);
    private static final PaddingValues IsEnabledMessageCompanion = PaddingKt.ColorUtils(Dp.FlutterError(64.0f), 0.0f, Dp.FlutterError(12.0f), 0.0f, 10);
    private static final PaddingValues ColorUtilsCompanion = PaddingKt.ColorUtils(Dp.FlutterError(64.0f), 0.0f, Dp.FlutterError(12.0f), Dp.FlutterError(12.0f), 2);
    private static final float IsEnabledMessage = Dp.FlutterError(60.0f);

    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fa  */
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
    public static final void FlutterError(final androidx.compose.material3.DateRangePickerState r19, androidx.compose.ui.Modifier r20, androidx.compose.material3.DatePickerFormatter r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r23, boolean r24, androidx.compose.material3.DatePickerColors r25, androidx.compose.runtime.Composer r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateRangePickerKt.FlutterError(androidx.compose.material3.DateRangePickerState, androidx.compose.ui.Modifier, androidx.compose.material3.DatePickerFormatter, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.material3.DatePickerColors, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ColorUtils(final LazyListState lazyListState, final Long l, final Long l2, final Function2<? super Long, ? super Long, Unit> function2, final Function1<? super Long, Unit> function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(1257365001);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(lazyListState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(l) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(l2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= (16777216 & i) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 536870912 : 268435456;
        }
        int i3 = i2;
        if ((i3 & 306783379) != 306783378 || !composerFlutterError.ICustomTabsServiceDefault()) {
            final CalendarDate calendarDateColorUtils = calendarModel.ColorUtils();
            composerFlutterError.IsEnabledMessage(1454981403);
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
            TextKt.IsEnabledMessageCompanion(TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion, DatePickerModalTokens.Messages_gKt()), ComposableLambdaKt.ColorUtilsCompanion(composer2, 1090773432, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    ColorUtilsCompanion(composer3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(Composer composer3, int i4) {
                    if ((i4 & 3) == 2 && composer3.ICustomTabsServiceDefault()) {
                        composer3.ICustomTabsCallbackStub();
                        return;
                    }
                    composer3.IsEnabledMessage(773894976);
                    composer3.IsEnabledMessage(-492369756);
                    Object objICustomTabsCallback_Parcel2 = composer3.ICustomTabsCallback_Parcel();
                    if (objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                        Object compositionScopedCoroutineScopeCanceller = new CompositionScopedCoroutineScopeCanceller(EffectsKt.ColorUtilsCompanion(EmptyCoroutineContext.INSTANCE, composer3));
                        composer3.FlutterError(compositionScopedCoroutineScopeCanceller);
                        objICustomTabsCallback_Parcel2 = compositionScopedCoroutineScopeCanceller;
                    }
                    composer3.Messages_gKt();
                    CoroutineScope colorUtilsCompanion = ((CompositionScopedCoroutineScopeCanceller) objICustomTabsCallback_Parcel2).getColorUtilsCompanion();
                    composer3.Messages_gKt();
                    Strings.Companion companion = Strings.INSTANCE;
                    String strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IEngagementSignalsCallbackStub), composer3);
                    Strings.Companion companion2 = Strings.INSTANCE;
                    String strIsEnabledMessage2 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.IPostMessageServiceDefault), composer3);
                    composer3.IsEnabledMessage(1645720805);
                    boolean zIsEnabledMessageCompanion2 = composer3.IsEnabledMessageCompanion(l);
                    boolean zIsEnabledMessageCompanion3 = composer3.IsEnabledMessageCompanion(l2);
                    boolean zIsEnabledMessageCompanion4 = composer3.IsEnabledMessageCompanion(function2);
                    final Long l3 = l;
                    final Long l4 = l2;
                    final Function2<Long, Long, Unit> function22 = function2;
                    Object objICustomTabsCallback_Parcel3 = composer3.ICustomTabsCallback_Parcel();
                    if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3 | zIsEnabledMessageCompanion4) || objICustomTabsCallback_Parcel3 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel3 = (Function1) new Function1<Long, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$onDateSelectionChange$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(Long l5) {
                                FlutterError(l5.longValue());
                                return Unit.INSTANCE;
                            }

                            public final void FlutterError(long j) {
                                DateRangePickerKt.IsEnabledMessage(j, l3, l4, function22);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }
                        };
                        composer3.FlutterError(objICustomTabsCallback_Parcel3);
                    }
                    final Function1 function12 = (Function1) objICustomTabsCallback_Parcel3;
                    composer3.Messages_gKt();
                    LazyListState lazyListState2 = lazyListState;
                    final List listListOf = CollectionsKt.listOf((Object[]) new CustomAccessibilityAction[]{new CustomAccessibilityAction(strIsEnabledMessage, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke() {
                            boolean z;
                            if (lazyListState2.FlutterError()) {
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(lazyListState2, null), 3, null);
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DateRangePicker.kt", FlutterError = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollUpAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1064}, ToggleMessage = {}, ToggleMessageCompanion = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            final /* synthetic */ LazyListState FlutterError;
                            int IsEnabledMessage;

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.IsEnabledMessage;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    LazyListState lazyListState = this.FlutterError;
                                    int iColorUtilsCompanion = lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion();
                                    this.IsEnabledMessage = 1;
                                    if (LazyListState.ColorUtilsCompanion(lazyListState, iColorUtilsCompanion - 1, this) == coroutine_suspended) {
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
                                return new AnonymousClass1(this.FlutterError, continuation);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LazyListState lazyListState, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.FlutterError = lazyListState;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    }), new CustomAccessibilityAction(strIsEnabledMessage2, new Function0<Boolean>() { // from class: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1
                        @Override // kotlin.jvm.functions.Function0
                        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke() {
                            boolean z;
                            if (lazyListState2.ColorUtils()) {
                                BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(colorUtilsCompanion, null, null, new AnonymousClass1(lazyListState2, null), 3, null);
                                z = true;
                            } else {
                                z = false;
                            }
                            return Boolean.valueOf(z);
                        }

                        /* JADX INFO: renamed from: androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                        @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "DateRangePicker.kt", FlutterError = "androidx.compose.material3.DateRangePickerKt$customScrollActions$scrollDownAction$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {1074}, ToggleMessage = {}, ToggleMessageCompanion = {})
                        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            int ColorUtils;
                            final /* synthetic */ LazyListState IsEnabledMessage;

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                int i = this.ColorUtils;
                                if (i == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    LazyListState lazyListState = this.IsEnabledMessage;
                                    int iColorUtilsCompanion = lazyListState.WakelockPlusApiCodec.ColorUtilsCompanion();
                                    this.ColorUtils = 1;
                                    if (LazyListState.ColorUtilsCompanion(lazyListState, iColorUtilsCompanion + 1, this) == coroutine_suspended) {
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
                                return new AnonymousClass1(this.IsEnabledMessage, continuation);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            AnonymousClass1(LazyListState lazyListState, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.IsEnabledMessage = lazyListState;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }
                    })});
                    Modifier modifierFlutterError = Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            ColorUtilsCompanion(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.IsEnabledMessageCompanion(semanticsPropertyReceiver, new ScrollAxisRange(new Function0<Float>() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.1
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, new Function0<Float>() { // from class: androidx.compose.material3.DateRangePickerKt.VerticalMonthsList.1.1.2
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                                public final Float invoke() {
                                    return Float.valueOf(0.0f);
                                }
                            }, false, 4, null));
                        }
                    }));
                    LazyListState lazyListState3 = lazyListState;
                    composer3.IsEnabledMessage(1645721776);
                    boolean zIsEnabledMessage = composer3.IsEnabledMessage(intRange);
                    boolean zIsEnabledMessage2 = composer3.IsEnabledMessage(calendarModel);
                    boolean zIsEnabledMessageCompanion5 = composer3.IsEnabledMessageCompanion(calendarMonth);
                    boolean zIsEnabledMessage3 = composer3.IsEnabledMessage(datePickerFormatter);
                    boolean zIsEnabledMessage4 = composer3.IsEnabledMessage(listListOf);
                    boolean zIsEnabledMessageCompanion6 = composer3.IsEnabledMessageCompanion(datePickerColors);
                    boolean zIsEnabledMessageCompanion7 = composer3.IsEnabledMessageCompanion(l);
                    boolean zIsEnabledMessageCompanion8 = composer3.IsEnabledMessageCompanion(l2);
                    boolean zIsEnabledMessageCompanion9 = composer3.IsEnabledMessageCompanion(function12);
                    boolean zIsEnabledMessageCompanion10 = composer3.IsEnabledMessageCompanion(calendarDateColorUtils);
                    boolean zIsEnabledMessageCompanion11 = composer3.IsEnabledMessageCompanion(selectableDates);
                    final IntRange intRange2 = intRange;
                    final CalendarModel calendarModel2 = calendarModel;
                    final CalendarMonth calendarMonth2 = calendarMonth;
                    final Long l5 = l;
                    final Long l6 = l2;
                    final CalendarDate calendarDate = calendarDateColorUtils;
                    final DatePickerFormatter datePickerFormatter2 = datePickerFormatter;
                    final SelectableDates selectableDates2 = selectableDates;
                    final DatePickerColors datePickerColors2 = datePickerColors;
                    Object objICustomTabsCallback_Parcel4 = composer3.ICustomTabsCallback_Parcel();
                    if ((zIsEnabledMessageCompanion11 | zIsEnabledMessage | zIsEnabledMessage2 | zIsEnabledMessageCompanion5 | zIsEnabledMessage3 | zIsEnabledMessage4 | zIsEnabledMessageCompanion6 | zIsEnabledMessageCompanion7 | zIsEnabledMessageCompanion8 | zIsEnabledMessageCompanion9 | zIsEnabledMessageCompanion10) || objICustomTabsCallback_Parcel4 == Composer.Companion.ColorUtils) {
                        objICustomTabsCallback_Parcel4 = (Function1) new Function1<LazyListScope, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1
                            @Override // kotlin.jvm.functions.Function1
                            public final /* synthetic */ Unit invoke(LazyListScope lazyListScope) {
                                IsEnabledMessage(lazyListScope);
                                return Unit.INSTANCE;
                            }

                            public final void IsEnabledMessage(LazyListScope lazyListScope) {
                                int iFlutterError = DatePickerKt.FlutterError(intRange2);
                                final CalendarModel calendarModel3 = calendarModel2;
                                final CalendarMonth calendarMonth3 = calendarMonth2;
                                final Long l7 = l5;
                                final Long l8 = l6;
                                final Function1<Long, Unit> function13 = function12;
                                final CalendarDate calendarDate2 = calendarDate;
                                final DatePickerFormatter datePickerFormatter3 = datePickerFormatter2;
                                final SelectableDates selectableDates3 = selectableDates2;
                                final DatePickerColors datePickerColors3 = datePickerColors2;
                                final List<CustomAccessibilityAction> list = listListOf;
                                lazyListScope.ColorUtils(iFlutterError, null, new Function1() { // from class: androidx.compose.foundation.lazy.LazyListScope$items$1
                                    public final Void ColorUtils(int i5) {
                                        return null;
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public final /* synthetic */ Object invoke(Object obj) {
                                        return ColorUtils(((Number) obj).intValue());
                                    }
                                }, ComposableLambdaKt.FlutterError(-1413501381, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1.1
                                    @Override // kotlin.jvm.functions.Function4
                                    public final /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer4, Integer num2) {
                                        ColorUtils(lazyItemScope, num.intValue(), composer4, num2.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void ColorUtils(LazyItemScope lazyItemScope, int i5, Composer composer4, int i6) {
                                        int i7;
                                        SelectedRangeInfo selectedRangeInfo;
                                        if ((i6 & 6) == 0) {
                                            i7 = i6 | (composer4.IsEnabledMessageCompanion(lazyItemScope) ? 4 : 2);
                                        } else {
                                            i7 = i6;
                                        }
                                        if ((i6 & 48) == 0) {
                                            i7 |= composer4.IsEnabledMessageCompanion(i5) ? 32 : 16;
                                        }
                                        if ((i7 & 147) != 146 || !composer4.ICustomTabsServiceDefault()) {
                                            final CalendarMonth calendarMonthColorUtilsCompanion = calendarModel3.ColorUtilsCompanion(calendarMonth3, i5);
                                            Modifier modifierIsEnabledMessage = lazyItemScope.IsEnabledMessage(Modifier.INSTANCE, 1.0f);
                                            Long l9 = l7;
                                            Long l10 = l8;
                                            Function1<Long, Unit> function14 = function13;
                                            CalendarDate calendarDate3 = calendarDate2;
                                            final DatePickerFormatter datePickerFormatter4 = datePickerFormatter3;
                                            SelectableDates selectableDates4 = selectableDates3;
                                            final DatePickerColors datePickerColors4 = datePickerColors3;
                                            final List<CustomAccessibilityAction> list2 = list;
                                            CalendarModel calendarModel4 = calendarModel3;
                                            composer4.IsEnabledMessage(-483455358);
                                            Arrangement arrangement = Arrangement.INSTANCE;
                                            Arrangement.Vertical verticalWakelockPlusApi = Arrangement.WakelockPlusApi();
                                            Alignment.Companion companion3 = Alignment.INSTANCE;
                                            MeasurePolicy measurePolicyColorUtilsCompanion = ColumnKt.ColorUtilsCompanion(verticalWakelockPlusApi, Alignment.Companion.ArtificialStackFrames(), composer4);
                                            composer4.IsEnabledMessage(-1323940314);
                                            int iFlutterError2 = ComposablesKt.FlutterError(composer4);
                                            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer4.CoroutineDebuggingKt();
                                            ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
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
                                            ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                                            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                                            ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                                            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                                            ComposeUiNode.Companion companion7 = ComposeUiNode.IsEnabledMessage;
                                            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                                            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError2))) {
                                                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError2));
                                                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError2), function2FlutterError);
                                            }
                                            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer4)), composer4, 0);
                                            composer4.IsEnabledMessage(2058660585);
                                            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                                            MaterialTheme materialTheme2 = MaterialTheme.INSTANCE;
                                            Typography typographyIsEnabledMessageCompanion2 = MaterialTheme.IsEnabledMessageCompanion(composer4);
                                            DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.INSTANCE;
                                            TextKt.IsEnabledMessageCompanion(TypographyKt.IsEnabledMessage(typographyIsEnabledMessageCompanion2, DatePickerModalTokens.ICustomTabsCallbackStub()), ComposableLambdaKt.ColorUtilsCompanion(composer4, 1622100276, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1
                                                @Override // kotlin.jvm.functions.Function2
                                                public final /* synthetic */ Unit invoke(Composer composer5, Integer num) {
                                                    IsEnabledMessage(composer5, num.intValue());
                                                    return Unit.INSTANCE;
                                                }

                                                public final void IsEnabledMessage(Composer composer5, int i8) {
                                                    if ((i8 & 3) != 2 || !composer5.ICustomTabsServiceDefault()) {
                                                        DatePickerFormatter datePickerFormatter5 = datePickerFormatter4;
                                                        long isEnabledMessageCompanion = calendarMonthColorUtilsCompanion.getIsEnabledMessageCompanion();
                                                        String strIsEnabledMessage3 = datePickerFormatter5.IsEnabledMessage(Long.valueOf(isEnabledMessageCompanion), ActualAndroid_androidKt.IsEnabledMessageCompanion(composer5));
                                                        if (strIsEnabledMessage3 == null) {
                                                            strIsEnabledMessage3 = Global.HYPHEN;
                                                        }
                                                        String str = strIsEnabledMessage3;
                                                        Modifier modifierFlutterError2 = ClickableKt.FlutterError(PaddingKt.IsEnabledMessage(Modifier.INSTANCE, DateRangePickerKt.FlutterError()), new Function0<Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1.1
                                                            public final void IsEnabledMessage() {
                                                            }

                                                            @Override // kotlin.jvm.functions.Function0
                                                            public final /* synthetic */ Unit invoke() {
                                                                IsEnabledMessage();
                                                                return Unit.INSTANCE;
                                                            }
                                                        });
                                                        composer5.IsEnabledMessage(413139989);
                                                        boolean zIsEnabledMessage5 = composer5.IsEnabledMessage(list2);
                                                        final List<CustomAccessibilityAction> list3 = list2;
                                                        Object objICustomTabsCallback_Parcel5 = composer5.ICustomTabsCallback_Parcel();
                                                        if (zIsEnabledMessage5 || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                                                            objICustomTabsCallback_Parcel5 = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$1$2$1$1$1$1$2$1
                                                                @Override // kotlin.jvm.functions.Function1
                                                                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                    ColorUtilsCompanion(semanticsPropertyReceiver);
                                                                    return Unit.INSTANCE;
                                                                }

                                                                public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                                                                    SemanticsPropertiesKt.IsEnabledMessage(semanticsPropertyReceiver, list3);
                                                                }

                                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                {
                                                                    super(1);
                                                                }
                                                            };
                                                            composer5.FlutterError(objICustomTabsCallback_Parcel5);
                                                        }
                                                        composer5.Messages_gKt();
                                                        TextKt.IsEnabledMessage(str, modifierFlutterError2.FlutterError(new AppendedSemanticsElement(false, (Function1) objICustomTabsCallback_Parcel5)), datePickerColors4.get_CREATION(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer5, 0, 0, 131064);
                                                        return;
                                                    }
                                                    composer5.ICustomTabsCallbackStub();
                                                }

                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(2);
                                                }
                                            }), composer4, 48);
                                            composer4.IsEnabledMessage(-1455463505);
                                            if (l9 == null || l10 == null) {
                                                selectedRangeInfo = null;
                                            } else {
                                                composer4.IsEnabledMessage(-1455463352);
                                                boolean zIsEnabledMessageCompanion12 = composer4.IsEnabledMessageCompanion(l9);
                                                boolean zIsEnabledMessageCompanion13 = composer4.IsEnabledMessageCompanion(l10);
                                                Object objICustomTabsCallback_Parcel5 = composer4.ICustomTabsCallback_Parcel();
                                                if ((zIsEnabledMessageCompanion12 | zIsEnabledMessageCompanion13) || objICustomTabsCallback_Parcel5 == Composer.Companion.ColorUtils) {
                                                    SelectedRangeInfo.Companion companion8 = SelectedRangeInfo.INSTANCE;
                                                    objICustomTabsCallback_Parcel5 = SelectedRangeInfo.Companion.IsEnabledMessage(calendarMonthColorUtilsCompanion, calendarModel4.ColorUtils(l9.longValue()), calendarModel4.ColorUtils(l10.longValue()));
                                                    composer4.FlutterError(objICustomTabsCallback_Parcel5);
                                                }
                                                composer4.Messages_gKt();
                                                selectedRangeInfo = (SelectedRangeInfo) objICustomTabsCallback_Parcel5;
                                            }
                                            composer4.Messages_gKt();
                                            DatePickerKt.ColorUtilsCompanion(calendarMonthColorUtilsCompanion, function14, calendarDate3.getColorUtilsCompanion(), l9, l10, selectedRangeInfo, datePickerFormatter4, selectableDates4, datePickerColors4, composer4, 0);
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
                        composer3.FlutterError(objICustomTabsCallback_Parcel4);
                    }
                    composer3.Messages_gKt();
                    LazyDslKt.ColorUtils(modifierFlutterError, lazyListState3, null, false, null, null, null, false, (Function1) objICustomTabsCallback_Parcel4, composer3, 0, 252);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }
            }), composer2, 48);
            composer2.IsEnabledMessage(1454985957);
            boolean z = (i3 & 14) == 4;
            boolean z2 = (i3 & 57344) == 16384;
            boolean zIsEnabledMessage = composer2.IsEnabledMessage(calendarModel);
            boolean zIsEnabledMessage2 = composer2.IsEnabledMessage(intRange);
            DateRangePickerKt$VerticalMonthsList$2$1 dateRangePickerKt$VerticalMonthsList$2$1ICustomTabsCallback_Parcel = composer2.ICustomTabsCallback_Parcel();
            if ((z | z2 | zIsEnabledMessage | zIsEnabledMessage2) || dateRangePickerKt$VerticalMonthsList$2$1ICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                dateRangePickerKt$VerticalMonthsList$2$1ICustomTabsCallback_Parcel = new DateRangePickerKt$VerticalMonthsList$2$1(lazyListState, function1, calendarModel, intRange, null);
                composer2.FlutterError(dateRangePickerKt$VerticalMonthsList$2$1ICustomTabsCallback_Parcel);
            }
            composer2.Messages_gKt();
            EffectsKt.FlutterError(lazyListState, (Function2) dateRangePickerKt$VerticalMonthsList$2$1ICustomTabsCallback_Parcel, composer2);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
            composer2 = composerFlutterError;
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composer2.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$VerticalMonthsList$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DateRangePickerKt.ColorUtils(lazyListState, l, l2, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final void IsEnabledMessageCompanion(ContentDrawScope contentDrawScope, SelectedRangeInfo selectedRangeInfo, long j) {
        float fIsEnabledMessage;
        float fIsEnabledMessageCompanion = contentDrawScope.IsEnabledMessageCompanion(DatePickerKt.Messages_gKt());
        float fIsEnabledMessageCompanion2 = contentDrawScope.IsEnabledMessageCompanion(DatePickerKt.Messages_gKt());
        DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
        float fIsEnabledMessageCompanion3 = contentDrawScope.IsEnabledMessageCompanion(DatePickerModalTokens.ToggleMessage());
        float f = (fIsEnabledMessageCompanion2 - fIsEnabledMessageCompanion3) / 2.0f;
        float fIsEnabledMessage2 = (Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - (fIsEnabledMessageCompanion * 7.0f)) / 7.0f;
        long isEnabledMessageCompanion = selectedRangeInfo.getIsEnabledMessageCompanion();
        int iColorUtils = IntOffset.ColorUtils(isEnabledMessageCompanion);
        int iIsEnabledMessageCompanion = IntOffset.IsEnabledMessageCompanion(isEnabledMessageCompanion);
        long flutterError = selectedRangeInfo.getFlutterError();
        int iColorUtils2 = IntOffset.ColorUtils(flutterError);
        int iIsEnabledMessageCompanion2 = IntOffset.IsEnabledMessageCompanion(flutterError);
        float f2 = fIsEnabledMessageCompanion + fIsEnabledMessage2;
        float f3 = fIsEnabledMessage2 / 2.0f;
        float fIsEnabledMessage3 = (iColorUtils * f2) + (selectedRangeInfo.getIsEnabledMessage() ? fIsEnabledMessageCompanion / 2.0f : 0.0f) + f3;
        float f4 = (iIsEnabledMessageCompanion * fIsEnabledMessageCompanion2) + f;
        float f5 = iColorUtils2;
        if (selectedRangeInfo.getColorUtils()) {
            fIsEnabledMessageCompanion /= 2.0f;
        }
        float fIsEnabledMessage4 = (f5 * f2) + fIsEnabledMessageCompanion + f3;
        float f6 = iIsEnabledMessageCompanion2;
        boolean z = contentDrawScope.ToggleMessage() == LayoutDirection.Rtl;
        if (z) {
            fIsEnabledMessage3 = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - fIsEnabledMessage3;
            fIsEnabledMessage4 = Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - fIsEnabledMessage4;
        }
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        long jColorUtils = OffsetKt.ColorUtils(fIsEnabledMessage3, f4);
        if (iIsEnabledMessageCompanion == iIsEnabledMessageCompanion2) {
            fIsEnabledMessage = fIsEnabledMessage4 - fIsEnabledMessage3;
        } else {
            fIsEnabledMessage = z ? -fIsEnabledMessage3 : Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) - fIsEnabledMessage3;
        }
        DrawScope.CC.FlutterError(contentDrawScope2, j, jColorUtils, SizeKt.ColorUtils(fIsEnabledMessage, fIsEnabledMessageCompanion3), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120);
        if (iIsEnabledMessageCompanion != iIsEnabledMessageCompanion2) {
            for (int i = (iIsEnabledMessageCompanion2 - iIsEnabledMessageCompanion) - 1; i > 0; i--) {
                DrawScope.CC.FlutterError(contentDrawScope2, j, OffsetKt.ColorUtils(0.0f, (i * fIsEnabledMessageCompanion2) + f4), SizeKt.ColorUtils(Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()), fIsEnabledMessageCompanion3), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120);
            }
            long jColorUtils2 = OffsetKt.ColorUtils(contentDrawScope.ToggleMessage() != LayoutDirection.Ltr ? Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion()) : 0.0f, (f6 * fIsEnabledMessageCompanion2) + f);
            if (z) {
                fIsEnabledMessage4 -= Size.IsEnabledMessage(contentDrawScope.ToggleMessageCompanion());
            }
            DrawScope.CC.FlutterError(contentDrawScope2, j, jColorUtils2, SizeKt.ColorUtils(fIsEnabledMessage4, fIsEnabledMessageCompanion3), 0.0f, (DrawStyle) null, (ColorFilter) null, 0, 120);
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(final Long l, final Long l2, final long j, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerFlutterError = composer.FlutterError(-787063721);
        if ((i & 6) == 0) {
            i2 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(l2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessage(intRange) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= (16777216 & i) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i2 |= composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 536870912 : 268435456;
        }
        if ((306783379 & i2) != 306783378 || !composerFlutterError.ICustomTabsServiceDefault()) {
            CalendarMonth calendarMonthIsEnabledMessageCompanion = calendarModel.IsEnabledMessageCompanion(j);
            LazyListState lazyListStateColorUtils = LazyListStateKt.ColorUtils((((calendarMonthIsEnabledMessageCompanion.WakelockPlusApi - intRange.getFirst()) * 12) + calendarMonthIsEnabledMessageCompanion.ColorUtils) - 1, composerFlutterError, 2);
            Modifier modifierIsEnabledMessageCompanion = PaddingKt.IsEnabledMessageCompanion(Modifier.INSTANCE, DatePickerKt.IsEnabledMessage(), 0.0f, 2);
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
            Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessageCompanion);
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
            DatePickerKt.ColorUtilsCompanion(datePickerColors, calendarModel, composerFlutterError, ((i2 >> 27) & 14) | ((i2 >> 12) & 112));
            int i3 = i2 << 3;
            int i4 = (i3 & 112) | (i3 & 896) | (i2 & 7168) | (57344 & i2) | (458752 & i2) | (3670016 & i2) | (29360128 & i2) | (234881024 & i2) | (1879048192 & i2);
            composer2 = composerFlutterError;
            ColorUtils(lazyListStateColorUtils, l, l2, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, i4);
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
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$DateRangePickerContent$2
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                    DateRangePickerKt.ColorUtilsCompanion(l, l2, j, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer3, RecomposeScopeImplKt.IsEnabledMessageCompanion(i | 1));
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

    public static final /* synthetic */ void IsEnabledMessage(final Long l, final Long l2, final long j, final int i, final Function2 function2, final Function1 function1, final CalendarModel calendarModel, final IntRange intRange, final DatePickerFormatter datePickerFormatter, final SelectableDates selectableDates, final DatePickerColors datePickerColors, Composer composer, final int i2, final int i3) {
        int i4;
        int i5;
        Composer composerFlutterError = composer.FlutterError(-532789335);
        if ((i2 & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(l2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function1) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(calendarModel) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(intRange) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i2) == 0) {
            i4 |= (134217728 & i2) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(selectableDates) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (composerFlutterError.IsEnabledMessageCompanion(datePickerColors) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i6 & 306783379) != 306783378 || (i5 & 3) != 2 || !composerFlutterError.ICustomTabsServiceDefault()) {
            CrossfadeKt.IsEnabledMessage(DisplayMode.ColorUtilsCompanion(i), Modifier.INSTANCE.FlutterError(new AppendedSemanticsElement(false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$1
                @Override // kotlin.jvm.functions.Function1
                public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    ColorUtilsCompanion(semanticsPropertyReceiver);
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                    SemanticsPropertiesKt.Messages_gKt(semanticsPropertyReceiver);
                }
            })), AnimationSpecKt.ColorUtils(0.0f, 0.0f, null, 7), null, ComposableLambdaKt.ColorUtilsCompanion(composerFlutterError, -1026642619, new Function3<DisplayMode, Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$2
                @Override // kotlin.jvm.functions.Function3
                public final /* synthetic */ Unit invoke(DisplayMode displayMode, Composer composer2, Integer num) {
                    ColorUtilsCompanion(displayMode.ColorUtils, composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void ColorUtilsCompanion(int i7, Composer composer2, int i8) {
                    int i9;
                    if ((i8 & 6) == 0) {
                        i9 = i8 | (composer2.IsEnabledMessageCompanion(i7) ? 4 : 2);
                    } else {
                        i9 = i8;
                    }
                    if ((i9 & 19) != 18 || !composer2.ICustomTabsServiceDefault()) {
                        DisplayMode.Companion companion = DisplayMode.INSTANCE;
                        if (DisplayMode.ColorUtilsCompanion(i7, DisplayMode.Companion.ColorUtilsCompanion())) {
                            composer2.IsEnabledMessage(-1168744807);
                            DateRangePickerKt.ColorUtilsCompanion(l, l2, j, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                            composer2.Messages_gKt();
                            return;
                        }
                        DisplayMode.Companion companion2 = DisplayMode.INSTANCE;
                        if (!DisplayMode.ColorUtilsCompanion(i7, DisplayMode.Companion.FlutterError())) {
                            composer2.IsEnabledMessage(-1168743741);
                            composer2.Messages_gKt();
                            return;
                        } else {
                            composer2.IsEnabledMessage(-1168744198);
                            DateRangeInputKt.FlutterError(l, l2, function2, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, 0);
                            composer2.Messages_gKt();
                            return;
                        }
                    }
                    composer2.ICustomTabsCallbackStub();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(3);
                }
            }), composerFlutterError, ((i6 >> 9) & 14) | 24960, 8);
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerKt$SwitchableDateEntryContent$3
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    DateRangePickerKt.IsEnabledMessage(l, l2, j, i, function2, function1, calendarModel, intRange, datePickerFormatter, selectableDates, datePickerColors, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i3));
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

    public static final /* synthetic */ void IsEnabledMessage(long j, Long l, Long l2, Function2 function2) {
        if ((l == null && l2 == null) || (l != null && l2 != null)) {
            function2.invoke(Long.valueOf(j), null);
        } else if (l != null && j >= l.longValue()) {
            function2.invoke(l, Long.valueOf(j));
        } else {
            function2.invoke(Long.valueOf(j), null);
        }
    }

    public static final PaddingValues FlutterError() {
        return FlutterError;
    }
}
