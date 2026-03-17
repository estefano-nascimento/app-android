package androidx.media3.common.text;

import android.graphics.Bitmap;
import android.os.Bundle;
import com.google.common.base.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class CueGroup$$ExternalSyntheticLambda0 implements Function {
    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        Cue cue = (Cue) obj;
        Bundle bundleColorUtils = cue.ColorUtils();
        Bitmap bitmap = cue.ColorUtils;
        if (bitmap != null) {
            bundleColorUtils.putParcelable(Cue.IsEnabledMessageCompanion, bitmap);
        }
        return bundleColorUtils;
    }
}
