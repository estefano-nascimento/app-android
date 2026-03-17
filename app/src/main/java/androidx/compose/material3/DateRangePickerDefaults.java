package androidx.compose.material3;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.DisplayMode;
import androidx.compose.material3.Strings;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.LiveRegionMode;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J@\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0087\u0001\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u00040\u0014¢\u0006\u0002\b\u0015H\u0003ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\rH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/DateRangePickerDefaults;", "", "()V", "DateRangePickerHeadline", "", "selectedStartDateMillis", "", "selectedEndDateMillis", "displayMode", "Landroidx/compose/material3/DisplayMode;", "dateFormatter", "Landroidx/compose/material3/DatePickerFormatter;", "modifier", "Landroidx/compose/ui/Modifier;", "DateRangePickerHeadline-v84Udv0", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "startDateText", "", "endDateText", "startDatePlaceholder", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "endDatePlaceholder", "datesDelimiter", "DateRangePickerHeadline-0YIUgSQ", "(Ljava/lang/Long;Ljava/lang/Long;ILandroidx/compose/material3/DatePickerFormatter;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "DateRangePickerTitle", "DateRangePickerTitle-hOD91z4", "(ILandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class DateRangePickerDefaults {
    public static final DateRangePickerDefaults ColorUtils = new DateRangePickerDefaults();

    private DateRangePickerDefaults() {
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
    public final void IsEnabledMessage(final int r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, final int r33, final int r34) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateRangePickerDefaults.IsEnabledMessage(int, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(final java.lang.Long r22, final java.lang.Long r23, final int r24, final androidx.compose.material3.DatePickerFormatter r25, androidx.compose.ui.Modifier r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.DateRangePickerDefaults.FlutterError(java.lang.Long, java.lang.Long, int, androidx.compose.material3.DatePickerFormatter, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ColorUtils(final Long l, final Long l2, final int i, final DatePickerFormatter datePickerFormatter, final Modifier modifier, final String str, final String str2, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function22, final Function2<? super Composer, ? super Integer, Unit> function23, Composer composer, final int i2, final int i3) {
        int i4;
        Composer composerFlutterError = composer.FlutterError(-820363420);
        if ((i2 & 6) == 0) {
            i4 = (composerFlutterError.IsEnabledMessageCompanion(l) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(l2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= (i2 & 4096) == 0 ? composerFlutterError.IsEnabledMessageCompanion(datePickerFormatter) : composerFlutterError.IsEnabledMessage(datePickerFormatter) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion(modifier) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion((Object) str) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessageCompanion((Object) str2) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function2) ? 8388608 : ErrorCode.YT_SDK_VERIFY_ERROR;
        }
        if ((100663296 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function22) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= composerFlutterError.IsEnabledMessage(function23) ? 536870912 : 268435456;
        }
        if ((306783379 & i4) != 306783378 || (i3 & 1) != 0 || !composerFlutterError.ICustomTabsServiceDefault()) {
            Locale localeIsEnabledMessageCompanion = ActualAndroid_androidKt.IsEnabledMessageCompanion(composerFlutterError);
            String strIsEnabledMessageCompanion = datePickerFormatter.IsEnabledMessageCompanion(l, localeIsEnabledMessageCompanion, false);
            String strIsEnabledMessageCompanion2 = datePickerFormatter.IsEnabledMessageCompanion(l2, localeIsEnabledMessageCompanion, false);
            String strIsEnabledMessageCompanion3 = datePickerFormatter.IsEnabledMessageCompanion(l, localeIsEnabledMessageCompanion, true);
            composerFlutterError.IsEnabledMessage(-1212631660);
            String strIsEnabledMessage = "";
            if (strIsEnabledMessageCompanion3 == null) {
                DisplayMode.Companion companion = DisplayMode.INSTANCE;
                if (DisplayMode.ColorUtilsCompanion(i, DisplayMode.Companion.ColorUtilsCompanion())) {
                    composerFlutterError.IsEnabledMessage(-1212631439);
                    Strings.Companion companion2 = Strings.INSTANCE;
                    strIsEnabledMessageCompanion3 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.CoroutineDebuggingKt), composerFlutterError);
                    composerFlutterError.Messages_gKt();
                } else {
                    DisplayMode.Companion companion3 = DisplayMode.INSTANCE;
                    if (DisplayMode.ColorUtilsCompanion(i, DisplayMode.Companion.FlutterError())) {
                        composerFlutterError.IsEnabledMessage(-1212631354);
                        Strings.Companion companion4 = Strings.INSTANCE;
                        strIsEnabledMessageCompanion3 = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApiCodec), composerFlutterError);
                        composerFlutterError.Messages_gKt();
                    } else {
                        composerFlutterError.IsEnabledMessage(1063135767);
                        composerFlutterError.Messages_gKt();
                        strIsEnabledMessageCompanion3 = "";
                    }
                }
            }
            composerFlutterError.Messages_gKt();
            String strIsEnabledMessageCompanion4 = datePickerFormatter.IsEnabledMessageCompanion(l2, localeIsEnabledMessageCompanion, true);
            composerFlutterError.IsEnabledMessage(-1212631233);
            if (strIsEnabledMessageCompanion4 == null) {
                DisplayMode.Companion companion5 = DisplayMode.INSTANCE;
                if (DisplayMode.ColorUtilsCompanion(i, DisplayMode.Companion.ColorUtilsCompanion())) {
                    composerFlutterError.IsEnabledMessage(-1212631014);
                    Strings.Companion companion6 = Strings.INSTANCE;
                    strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.CoroutineDebuggingKt), composerFlutterError);
                    composerFlutterError.Messages_gKt();
                } else {
                    DisplayMode.Companion companion7 = DisplayMode.INSTANCE;
                    if (DisplayMode.ColorUtilsCompanion(i, DisplayMode.Companion.FlutterError())) {
                        composerFlutterError.IsEnabledMessage(-1212630929);
                        Strings.Companion companion8 = Strings.INSTANCE;
                        strIsEnabledMessage = Strings_androidKt.IsEnabledMessage(Strings.ColorUtilsCompanion(R.string.WakelockPlusApiCodec), composerFlutterError);
                        composerFlutterError.Messages_gKt();
                    } else {
                        composerFlutterError.IsEnabledMessage(1063148942);
                        composerFlutterError.Messages_gKt();
                    }
                }
            } else {
                strIsEnabledMessage = strIsEnabledMessageCompanion4;
            }
            composerFlutterError.Messages_gKt();
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(": ");
            sb.append(strIsEnabledMessageCompanion3);
            final String string = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(": ");
            sb2.append(strIsEnabledMessage);
            final String string2 = sb2.toString();
            composerFlutterError.IsEnabledMessage(-1212630615);
            boolean zIsEnabledMessageCompanion = composerFlutterError.IsEnabledMessageCompanion((Object) string);
            boolean zIsEnabledMessageCompanion2 = composerFlutterError.IsEnabledMessageCompanion((Object) string2);
            Object objICustomTabsCallback_Parcel = composerFlutterError.ICustomTabsCallback_Parcel();
            if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = (Function1) new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$4$1
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        ColorUtilsCompanion(semanticsPropertyReceiver);
                        return Unit.INSTANCE;
                    }

                    public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                        LiveRegionMode.Companion companion9 = LiveRegionMode.INSTANCE;
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, LiveRegionMode.Companion.ColorUtils());
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(string);
                        sb3.append(", ");
                        sb3.append(string2);
                        SemanticsPropertiesKt.ColorUtils(semanticsPropertyReceiver, sb3.toString());
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }
                };
                composerFlutterError.FlutterError(objICustomTabsCallback_Parcel);
            }
            composerFlutterError.Messages_gKt();
            Modifier modifierIsEnabledMessage = SemanticsModifierKt.IsEnabledMessage(modifier, (Function1) objICustomTabsCallback_Parcel);
            Alignment.Companion companion9 = Alignment.INSTANCE;
            Alignment.Vertical verticalToggleMessage = Alignment.Companion.ToggleMessage();
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.HorizontalOrVertical horizontalOrVerticalColorUtilsCompanion = Arrangement.ColorUtilsCompanion(Dp.FlutterError(4.0f));
            composerFlutterError.IsEnabledMessage(693286680);
            MeasurePolicy measurePolicyColorUtils = RowKt.ColorUtils(horizontalOrVerticalColorUtilsCompanion, verticalToggleMessage, composerFlutterError);
            composerFlutterError.IsEnabledMessage(-1323940314);
            int iFlutterError = ComposablesKt.FlutterError(composerFlutterError);
            CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composerFlutterError.CoroutineDebuggingKt();
            ComposeUiNode.Companion companion10 = ComposeUiNode.IsEnabledMessage;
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
            ComposeUiNode.Companion companion11 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtils, ComposeUiNode.Companion.ColorUtilsCompanion());
            ComposeUiNode.Companion companion12 = ComposeUiNode.IsEnabledMessage;
            Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
            ComposeUiNode.Companion companion13 = ComposeUiNode.IsEnabledMessage;
            Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
            if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
            }
            function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composerFlutterError)), composerFlutterError, 0);
            composerFlutterError.IsEnabledMessage(2058660585);
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            if (strIsEnabledMessageCompanion != null) {
                composerFlutterError.IsEnabledMessage(1922100124);
                TextKt.IsEnabledMessage(strIsEnabledMessageCompanion, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerFlutterError, 0, 0, 131070);
                composerFlutterError.Messages_gKt();
            } else {
                composerFlutterError.IsEnabledMessage(1922100193);
                function2.invoke(composerFlutterError, Integer.valueOf((i4 >> 21) & 14));
                composerFlutterError.Messages_gKt();
            }
            function23.invoke(composerFlutterError, Integer.valueOf((i4 >> 27) & 14));
            if (strIsEnabledMessageCompanion2 != null) {
                composerFlutterError.IsEnabledMessage(1922100319);
                TextKt.IsEnabledMessage(strIsEnabledMessageCompanion2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerFlutterError, 0, 0, 131070);
                composerFlutterError.Messages_gKt();
            } else {
                composerFlutterError.IsEnabledMessage(1922100386);
                function22.invoke(composerFlutterError, Integer.valueOf((i4 >> 24) & 14));
                composerFlutterError.Messages_gKt();
            }
            composerFlutterError.Messages_gKt();
            composerFlutterError.ToggleMessageCompanion();
            composerFlutterError.Messages_gKt();
            composerFlutterError.Messages_gKt();
        } else {
            composerFlutterError.ICustomTabsCallbackStub();
        }
        ScopeUpdateScope scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 = composerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1();
        if (scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
            scopeUpdateScopeWakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.DateRangePickerDefaults$DateRangePickerHeadline$6
                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(l, l2, i, datePickerFormatter, modifier, str, str2, function2, function22, function23, composer2, RecomposeScopeImplKt.IsEnabledMessageCompanion(i2 | 1), RecomposeScopeImplKt.IsEnabledMessageCompanion(i3));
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
}
