package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.Strings;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/material/Strings;", "p0", "", "ColorUtilsCompanion", "(ILandroidx/compose/runtime/Composer;)Ljava/lang/String;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Strings_androidKt {
    public static final String ColorUtilsCompanion(int i, Composer composer) {
        String string;
        composer.IsEnabledMessage(-726638443);
        composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError());
        Resources resources = ((Context) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.IsEnabledMessageCompanion())).getResources();
        Strings.Companion companion = Strings.INSTANCE;
        if (Strings.ColorUtils(i, Strings.Companion.ColorUtilsCompanion())) {
            string = resources.getString(androidx.compose.ui.R.string.WakelockPlusApi);
        } else {
            Strings.Companion companion2 = Strings.INSTANCE;
            if (Strings.ColorUtils(i, Strings.Companion.ColorUtils())) {
                string = resources.getString(androidx.compose.ui.R.string.IsEnabledMessage);
            } else {
                Strings.Companion companion3 = Strings.INSTANCE;
                if (Strings.ColorUtils(i, Strings.Companion.FlutterError())) {
                    string = resources.getString(androidx.compose.ui.R.string.ColorUtils);
                } else {
                    Strings.Companion companion4 = Strings.INSTANCE;
                    if (Strings.ColorUtils(i, Strings.Companion.IsEnabledMessageCompanion())) {
                        string = resources.getString(androidx.compose.ui.R.string.IsEnabledMessageCompanion);
                    } else {
                        Strings.Companion companion5 = Strings.INSTANCE;
                        if (Strings.ColorUtils(i, Strings.Companion.IsEnabledMessage())) {
                            string = resources.getString(androidx.compose.ui.R.string.ColorUtilsCompanion);
                        } else {
                            Strings.Companion companion6 = Strings.INSTANCE;
                            if (Strings.ColorUtils(i, Strings.Companion.WakelockPlusApi())) {
                                string = resources.getString(androidx.compose.ui.R.string.WakelockPlusApiCompanioncodec2);
                            } else {
                                Strings.Companion companion7 = Strings.INSTANCE;
                                string = Strings.ColorUtils(i, Strings.Companion.ToggleMessage()) ? resources.getString(androidx.compose.ui.R.string.ArtificialStackFrames) : "";
                            }
                        }
                    }
                }
            }
        }
        composer.Messages_gKt();
        return string;
    }
}
