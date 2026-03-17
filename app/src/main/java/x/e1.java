package x;

import android.content.Context;
import androidx.content.preferences.PreferenceDataStoreFile;
import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends Lambda implements Function0<File> {
    public final /* synthetic */ f1 IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final File invoke() {
        Context applicationContext = this.IsEnabledMessage.IsEnabledMessageCompanion.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "");
        return PreferenceDataStoreFile.IsEnabledMessage(applicationContext, "rdp_app_prefs");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(f1 f1Var) {
        super(0);
        this.IsEnabledMessage = f1Var;
    }
}
