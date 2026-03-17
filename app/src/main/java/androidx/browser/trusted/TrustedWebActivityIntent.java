package androidx.browser.trusted;

import android.content.Intent;
import android.net.Uri;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class TrustedWebActivityIntent {
    private final List<Uri> ColorUtilsCompanion;
    public final Intent IsEnabledMessageCompanion;

    public TrustedWebActivityIntent(Intent intent, List<Uri> list) {
        this.IsEnabledMessageCompanion = intent;
        this.ColorUtilsCompanion = list;
    }
}
