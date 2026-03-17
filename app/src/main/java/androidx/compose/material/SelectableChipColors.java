package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\bJ%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/material/SelectableChipColors;", "", "", "p0", "p1", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "FlutterError", "(ZZLandroidx/compose/runtime/Composer;)Landroidx/compose/runtime/State;", "IsEnabledMessageCompanion", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface SelectableChipColors {
    State<Color> ColorUtilsCompanion(boolean z, boolean z2, Composer composer);

    State<Color> FlutterError(boolean z, boolean z2, Composer composer);

    State<Color> IsEnabledMessageCompanion(boolean z, boolean z2, Composer composer);
}
