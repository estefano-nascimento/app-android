package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.material3.TimePickerLayoutType;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0003\u001a\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/material3/TimePickerLayoutType;", "FlutterError", "(Landroidx/compose/runtime/Composer;)I", "IsEnabledMessageCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TimePicker_androidKt {
    public static final int FlutterError(Composer composer) {
        Configuration configuration = (Configuration) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError());
        if (configuration.screenHeightDp < configuration.screenWidthDp) {
            TimePickerLayoutType.Companion companion = TimePickerLayoutType.INSTANCE;
            return TimePickerLayoutType.Companion.ColorUtilsCompanion();
        }
        TimePickerLayoutType.Companion companion2 = TimePickerLayoutType.INSTANCE;
        return TimePickerLayoutType.Companion.IsEnabledMessage();
    }
}
