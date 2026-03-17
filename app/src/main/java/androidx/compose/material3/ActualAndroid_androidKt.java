package androidx.compose.material3;

import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.material3.Locale24;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.os.ConfigurationCompat;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ljava/util/Locale;", "Landroidx/compose/material3/ColorUtilsCompanion;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/Composer;)Ljava/util/Locale;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ActualAndroid_androidKt {
    public static final Locale IsEnabledMessageCompanion(Composer composer) {
        Locale localeIsEnabledMessage;
        if (Build.VERSION.SDK_INT >= 24) {
            composer.IsEnabledMessage(-273864580);
            Locale24.Companion companion = Locale24.INSTANCE;
            localeIsEnabledMessage = Locale24.Companion.IsEnabledMessageCompanion(composer);
        } else {
            composer.IsEnabledMessage(-273864534);
            localeIsEnabledMessage = ConfigurationCompat.IsEnabledMessageCompanion((Configuration) composer.IsEnabledMessage((CompositionLocal) AndroidCompositionLocals_androidKt.FlutterError())).IsEnabledMessage(0);
            if (localeIsEnabledMessage == null) {
                localeIsEnabledMessage = Locale.getDefault();
            }
        }
        composer.Messages_gKt();
        return localeIsEnabledMessage;
    }
}
