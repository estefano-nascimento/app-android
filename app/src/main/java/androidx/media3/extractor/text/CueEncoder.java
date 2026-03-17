package androidx.media3.extractor.text;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.common.base.Function;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class CueEncoder {
    public static byte[] IsEnabledMessageCompanion(List<Cue> list, long j) {
        ArrayList<Bundle> arrayListIsEnabledMessage = BundleCollectionUtil.IsEnabledMessage(list, new Function() { // from class: androidx.media3.extractor.text.CueEncoder$$ExternalSyntheticLambda0
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                Cue cue = (Cue) obj;
                Bundle bundleColorUtils = cue.ColorUtils();
                if (cue.ColorUtils != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    Assertions.FlutterError(cue.ColorUtils.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                    bundleColorUtils.putByteArray(Cue.FlutterError, byteArrayOutputStream.toByteArray());
                }
                return bundleColorUtils;
            }
        });
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(c.c, arrayListIsEnabledMessage);
        bundle.putLong("d", j);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}
