package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material3.SelectableDates;
import androidx.compose.material3.tokens.DatePickerModalTokens;
import androidx.compose.material3.tokens.DividerTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J6\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b'\u0010(J$\u0010)\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020&H\u0007ø\u0001\u0000¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0019H\u0007¢\u0006\u0002\u0010-J\u008e\u0002\u0010,\u001a\u00020\u00192\b\b\u0002\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020/2\b\b\u0002\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020/2\b\b\u0002\u00103\u001a\u00020/2\b\b\u0002\u00104\u001a\u00020/2\b\b\u0002\u00105\u001a\u00020/2\b\b\u0002\u00106\u001a\u00020/2\b\b\u0002\u00107\u001a\u00020/2\b\b\u0002\u00108\u001a\u00020/2\b\b\u0002\u00109\u001a\u00020/2\b\b\u0002\u0010:\u001a\u00020/2\b\b\u0002\u0010;\u001a\u00020/2\b\b\u0002\u0010<\u001a\u00020/2\b\b\u0002\u0010=\u001a\u00020/2\b\b\u0002\u0010>\u001a\u00020/2\b\b\u0002\u0010?\u001a\u00020/2\b\b\u0002\u0010@\u001a\u00020/2\b\b\u0002\u0010A\u001a\u00020/2\b\b\u0002\u0010B\u001a\u00020/2\b\b\u0002\u0010C\u001a\u00020/2\b\b\u0002\u0010D\u001a\u00020/2\b\b\u0002\u0010E\u001a\u00020/2\b\b\u0002\u0010F\u001a\u00020/2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0007ø\u0001\u0000¢\u0006\u0004\bI\u0010JJ$\u0010#\u001a\u00020$2\b\b\u0002\u0010K\u001a\u00020\r2\b\b\u0002\u0010L\u001a\u00020\r2\b\b\u0002\u0010M\u001a\u00020\rJ'\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u000e\b\u0002\u0010R\u001a\b\u0012\u0004\u0012\u00020T0SH\u0001¢\u0006\u0004\bU\u0010VR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u000e\u0010\f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00158G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0019*\u00020\u001a8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006W"}, d2 = {"Landroidx/compose/material3/DatePickerDefaults;", "", "()V", "AllDates", "Landroidx/compose/material3/SelectableDates;", "getAllDates", "()Landroidx/compose/material3/SelectableDates;", "TonalElevation", "Landroidx/compose/ui/unit/Dp;", "getTonalElevation-D9Ej5fM", "()F", CoreConstants.Wrapper.Type.FLUTTER, "YearAbbrMonthDaySkeleton", "", "YearMonthSkeleton", "YearMonthWeekdayDaySkeleton", "YearRange", "Lkotlin/ranges/IntRange;", "getYearRange", "()Lkotlin/ranges/IntRange;", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "defaultDatePickerColors", "Landroidx/compose/material3/DatePickerColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultDatePickerColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "DatePickerHeadline", "", "selectedDateMillis", "", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DatePickerHeadline-3kbWawI", "(Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "DatePickerTitle", "DatePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/DatePickerColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "titleContentColor", "headlineContentColor", "weekdayContentColor", "subheadContentColor", "navigationContentColor", "yearContentColor", "disabledYearContentColor", "currentYearContentColor", "selectedYearContentColor", "disabledSelectedYearContentColor", "selectedYearContainerColor", "disabledSelectedYearContainerColor", "dayContentColor", "disabledDayContentColor", "selectedDayContentColor", "disabledSelectedDayContentColor", "selectedDayContainerColor", "disabledSelectedDayContainerColor", "todayContentColor", "todayDateBorderColor", "dayInSelectionRangeContentColor", "dayInSelectionRangeContainerColor", "dividerColor", "dateTextFieldColors", "Landroidx/compose/material3/TextFieldColors;", "colors-bSRYm20", "(JJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;IIII)Landroidx/compose/material3/DatePickerColors;", "yearSelectionSkeleton", "selectedDateSkeleton", "selectedDateDescriptionSkeleton", "rememberSnapFlingBehavior", "Landroidx/compose/foundation/gestures/FlingBehavior;", "lazyListState", "Landroidx/compose/foundation/lazy/LazyListState;", "decayAnimationSpec", "Landroidx/compose/animation/core/DecayAnimationSpec;", "", "rememberSnapFlingBehavior$material3_release", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/animation/core/DecayAnimationSpec;Landroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/gestures/FlingBehavior;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DatePickerDefaults {
    private static final SelectableDates FlutterError;
    private static final float IsEnabledMessageCompanion;
    public static final DatePickerDefaults IsEnabledMessage = new DatePickerDefaults();
    private static final IntRange ColorUtils = new IntRange(1900, 2100);

    private DatePickerDefaults() {
    }

    public static DatePickerColors FlutterError(Composer composer) {
        composer.IsEnabledMessage(-275219611);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        composer.IsEnabledMessage(1180555308);
        DatePickerColors datePickerColors = colorSchemeFlutterError.WakelockPlusApi;
        if (datePickerColors == null) {
            DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IsEnabledMessageCompanion());
            DatePickerModalTokens datePickerModalTokens2 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ICustomTabsCallback());
            DatePickerModalTokens datePickerModalTokens3 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens._BOUNDARY());
            DatePickerModalTokens datePickerModalTokens4 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallbackStubProxy());
            DatePickerModalTokens datePickerModalTokens5 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ICustomTabsService());
            long iNotificationSideChannelDefault = colorSchemeFlutterError.getINotificationSideChannelDefault();
            DatePickerModalTokens datePickerModalTokens6 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallbackStub());
            DatePickerModalTokens datePickerModalTokens7 = DatePickerModalTokens.INSTANCE;
            long jFlutterError = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallbackStub()), 0.38f);
            DatePickerModalTokens datePickerModalTokens8 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ArtificialStackFrames());
            DatePickerModalTokens datePickerModalTokens9 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallback_Parcel());
            DatePickerModalTokens datePickerModalTokens10 = DatePickerModalTokens.INSTANCE;
            long jFlutterError2 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallback_Parcel()), 0.38f);
            DatePickerModalTokens datePickerModalTokens11 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallback());
            DatePickerModalTokens datePickerModalTokens12 = DatePickerModalTokens.INSTANCE;
            long jFlutterError3 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.IEngagementSignalsCallback()), 0.38f);
            DatePickerModalTokens datePickerModalTokens13 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion10 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.WakelockPlusApiCodec());
            DatePickerModalTokens datePickerModalTokens14 = DatePickerModalTokens.INSTANCE;
            long jFlutterError4 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.WakelockPlusApiCodec()), 0.38f);
            DatePickerModalTokens datePickerModalTokens15 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion11 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ToggleMessageCompanion());
            DatePickerModalTokens datePickerModalTokens16 = DatePickerModalTokens.INSTANCE;
            long jFlutterError5 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ToggleMessageCompanion()), 0.38f);
            DatePickerModalTokens datePickerModalTokens17 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion12 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.WakelockPlusApi());
            DatePickerModalTokens datePickerModalTokens18 = DatePickerModalTokens.INSTANCE;
            long jFlutterError6 = Color.FlutterError(ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.WakelockPlusApi()), 0.38f);
            DatePickerModalTokens datePickerModalTokens19 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion13 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ArtificialStackFrames());
            DatePickerModalTokens datePickerModalTokens20 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion14 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.WakelockPlusApiCompanionExternalSyntheticLambda0());
            DatePickerModalTokens datePickerModalTokens21 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion15 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ICustomTabsServiceStub());
            DatePickerModalTokens datePickerModalTokens22 = DatePickerModalTokens.INSTANCE;
            long jColorUtilsCompanion16 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DatePickerModalTokens.ICustomTabsCallback_Parcel());
            DividerTokens dividerTokens = DividerTokens.INSTANCE;
            long jColorUtilsCompanion17 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, DividerTokens.IsEnabledMessageCompanion());
            OutlinedTextFieldDefaults outlinedTextFieldDefaults = OutlinedTextFieldDefaults.FlutterError;
            datePickerColors = new DatePickerColors(jColorUtilsCompanion, jColorUtilsCompanion2, jColorUtilsCompanion3, jColorUtilsCompanion4, jColorUtilsCompanion5, iNotificationSideChannelDefault, jColorUtilsCompanion6, jFlutterError, jColorUtilsCompanion7, jColorUtilsCompanion8, jFlutterError2, jColorUtilsCompanion9, jFlutterError3, jColorUtilsCompanion10, jFlutterError4, jColorUtilsCompanion11, jFlutterError5, jColorUtilsCompanion12, jFlutterError6, jColorUtilsCompanion13, jColorUtilsCompanion14, jColorUtilsCompanion16, jColorUtilsCompanion15, jColorUtilsCompanion17, OutlinedTextFieldDefaults.ColorUtilsCompanion(colorSchemeFlutterError, composer), null);
            colorSchemeFlutterError.WakelockPlusApi = datePickerColors;
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return datePickerColors;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(final int r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerDefaults.ColorUtilsCompanion(int, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(final java.lang.Long r33, final int r34, final androidx.compose.material3.DatePickerFormatter r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, final int r38, final int r39) {
        /*
            Method dump skipped, instruction units count: 546
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DatePickerDefaults.FlutterError(java.lang.Long, int, androidx.compose.material3.DatePickerFormatter, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static FlingBehavior ColorUtils(LazyListState lazyListState, Composer composer) {
        composer.IsEnabledMessage(-2036003494);
        DecayAnimationSpec decayAnimationSpecIsEnabledMessageCompanion = DecayAnimationSpecKt.IsEnabledMessageCompanion();
        Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        composer.IsEnabledMessage(-1872611444);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(density);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel = new SnapFlingBehavior(lazyListState, decayAnimationSpecIsEnabledMessageCompanion, AnimationSpecKt.ColorUtils(0.0f, 400.0f, null, 5), density);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        composer.Messages_gKt();
        return (SnapFlingBehavior) objICustomTabsCallback_Parcel;
    }

    static {
        DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
        IsEnabledMessageCompanion = DatePickerModalTokens.ColorUtils();
        FlutterError = new SelectableDates() { // from class: androidx.compose.material3.DatePickerDefaults$AllDates$1
            @Override // androidx.compose.material3.SelectableDates
            public final /* synthetic */ boolean IsEnabledMessage() {
                return SelectableDates.CC.FlutterError();
            }

            @Override // androidx.compose.material3.SelectableDates
            public final /* synthetic */ boolean ColorUtilsCompanion() {
                return SelectableDates.CC.IsEnabledMessage();
            }
        };
    }

    public static Shape IsEnabledMessage(Composer composer) {
        composer.IsEnabledMessage(700927667);
        DatePickerModalTokens datePickerModalTokens = DatePickerModalTokens.INSTANCE;
        Shape shapeColorUtilsCompanion = ShapesKt.ColorUtilsCompanion(DatePickerModalTokens.FlutterError(), composer);
        composer.Messages_gKt();
        return shapeColorUtilsCompanion;
    }

    public static /* synthetic */ DatePickerFormatter ColorUtils() {
        return new DatePickerFormatterImpl("yMMMM", "yMMMd", "yMMMMEEEEd");
    }

    public static float FlutterError() {
        return IsEnabledMessageCompanion;
    }
}
