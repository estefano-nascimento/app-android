package androidx.compose.material3;

import androidx.compose.material3.tokens.TimePickerTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0002\u0010\tJ\u009e\u0001\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u000b2\b\b\u0002\u0010\u0014\u001a\u00020\u000b2\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u001cH\u0007ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR\u0018\u0010\u0003\u001a\u00020\u0004*\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, d2 = {"Landroidx/compose/material3/TimePickerDefaults;", "", "()V", "defaultTimePickerColors", "Landroidx/compose/material3/TimePickerColors;", "Landroidx/compose/material3/ColorScheme;", "getDefaultTimePickerColors$material3_release", "(Landroidx/compose/material3/ColorScheme;)Landroidx/compose/material3/TimePickerColors;", "colors", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TimePickerColors;", "clockDialColor", "Landroidx/compose/ui/graphics/Color;", "clockDialSelectedContentColor", "clockDialUnselectedContentColor", "selectorColor", "containerColor", "periodSelectorBorderColor", "periodSelectorSelectedContainerColor", "periodSelectorUnselectedContainerColor", "periodSelectorSelectedContentColor", "periodSelectorUnselectedContentColor", "timeSelectorSelectedContainerColor", "timeSelectorUnselectedContainerColor", "timeSelectorSelectedContentColor", "timeSelectorUnselectedContentColor", "colors-u3YEpmA", "(JJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TimePickerColors;", "layoutType", "Landroidx/compose/material3/TimePickerLayoutType;", "layoutType-sDNSZnc", "(Landroidx/compose/runtime/Composer;I)I", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TimePickerDefaults {
    public static final TimePickerDefaults FlutterError = new TimePickerDefaults();

    public static int ColorUtils(Composer composer) {
        return TimePicker_androidKt.FlutterError(composer);
    }

    private TimePickerDefaults() {
    }

    public static TimePickerColors IsEnabledMessageCompanion(Composer composer) {
        composer.IsEnabledMessage(-2085808058);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        ColorScheme colorSchemeFlutterError = MaterialTheme.FlutterError(composer);
        TimePickerColors timePickerColors = colorSchemeFlutterError.IEngagementSignalsCallbackStub;
        if (timePickerColors == null) {
            TimePickerTokens timePickerTokens = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.IsEnabledMessage());
            TimePickerTokens timePickerTokens2 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion2 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ColorUtils());
            TimePickerTokens timePickerTokens3 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion3 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ToggleMessageCompanion());
            TimePickerTokens timePickerTokens4 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion4 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.WakelockPlusApiCompanion());
            TimePickerTokens timePickerTokens5 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion5 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.WakelockPlusApi());
            TimePickerTokens timePickerTokens6 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion6 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.WakelockPlusApiCompanionExternalSyntheticLambda1());
            TimePickerTokens timePickerTokens7 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion7 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ICustomTabsCallback());
            Color.Companion companion = Color.INSTANCE;
            long jIsEnabledMessage = Color.Companion.IsEnabledMessage();
            TimePickerTokens timePickerTokens8 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion8 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens._BOUNDARY());
            TimePickerTokens timePickerTokens9 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion9 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens._CREATION());
            TimePickerTokens timePickerTokens10 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion10 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ICustomTabsServiceDefault());
            TimePickerTokens timePickerTokens11 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion11 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.IEngagementSignalsCallback());
            TimePickerTokens timePickerTokens12 = TimePickerTokens.INSTANCE;
            long jColorUtilsCompanion12 = ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ICustomTabsService_Parcel());
            TimePickerTokens timePickerTokens13 = TimePickerTokens.INSTANCE;
            timePickerColors = new TimePickerColors(jColorUtilsCompanion, jColorUtilsCompanion4, jColorUtilsCompanion5, jColorUtilsCompanion6, jColorUtilsCompanion2, jColorUtilsCompanion3, jColorUtilsCompanion7, jIsEnabledMessage, jColorUtilsCompanion8, jColorUtilsCompanion9, jColorUtilsCompanion10, jColorUtilsCompanion11, jColorUtilsCompanion12, ColorSchemeKt.ColorUtilsCompanion(colorSchemeFlutterError, TimePickerTokens.ICustomTabsServiceStub()), null);
            colorSchemeFlutterError.IEngagementSignalsCallbackStub = timePickerColors;
        }
        composer.Messages_gKt();
        return timePickerColors;
    }
}
