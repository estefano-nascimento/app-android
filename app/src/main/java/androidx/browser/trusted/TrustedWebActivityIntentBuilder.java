package androidx.browser.trusted;

import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.trusted.TrustedWebActivityDisplayMode;
import androidx.browser.trusted.sharing.ShareData;
import androidx.browser.trusted.sharing.ShareTarget;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TrustedWebActivityIntentBuilder {
    public ShareData ColorUtils;
    public List<String> IsEnabledMessage;
    public ShareTarget Messages_gKt;
    public final Uri ToggleMessage;
    public Bundle WakelockPlusApi;
    public final CustomTabsIntent.Builder IsEnabledMessageCompanion = new CustomTabsIntent.Builder();
    public TrustedWebActivityDisplayMode FlutterError = new TrustedWebActivityDisplayMode.DefaultMode();
    public int ColorUtilsCompanion = 0;

    public TrustedWebActivityIntentBuilder(Uri uri) {
        this.ToggleMessage = uri;
    }
}
