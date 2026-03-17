package androidx.core.content;

import android.content.ClipData;
import android.content.ComponentName;
import android.net.Uri;
import androidx.core.util.Predicate;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class IntentSanitizer {

    public static final class Builder {
        private Predicate<String> FlutterError = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda11
        };
        private Predicate<Uri> WakelockPlusApiCompanion = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda12
        };
        private Predicate<String> ToggleMessageCompanion = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda13
        };
        private Predicate<String> ColorUtils = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda14
        };
        private Predicate<String> ToggleMessage = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda15
        };
        private Predicate<ComponentName> WakelockPlusApi = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda16
        };
        private Map<String, Predicate<Object>> Messages_gKt = new HashMap();
        private boolean IsEnabledMessageCompanion = false;
        private Predicate<Uri> ColorUtilsCompanion = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda17
        };
        private Predicate<ClipData> IsEnabledMessage = new Predicate() { // from class: androidx.core.content.IntentSanitizer$Builder$$ExternalSyntheticLambda18
        };
    }

    static /* synthetic */ void ColorUtils() {
    }

    private IntentSanitizer() {
    }

    static /* synthetic */ void IsEnabledMessage(String str) {
        throw new SecurityException(str);
    }

    static class Api31Impl {
        private Api31Impl() {
        }
    }

    static class Api29Impl {
        private Api29Impl() {
        }
    }
}
