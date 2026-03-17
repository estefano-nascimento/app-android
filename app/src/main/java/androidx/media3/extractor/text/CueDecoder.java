package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.BundleCollectionUtil;
import com.appsamurai.storyly.util.ui.blur.c;
import com.google.common.base.Function;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class CueDecoder {
    public static CuesWithTiming ColorUtilsCompanion(long j, byte[] bArr, int i, int i2) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i, i2);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        return new CuesWithTiming(BundleCollectionUtil.IsEnabledMessageCompanion(new Function() { // from class: androidx.media3.common.text.CueGroup$$ExternalSyntheticLambda1
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return Cue.ColorUtilsCompanion((Bundle) obj);
            }
        }, (ArrayList) Assertions.FlutterError(bundle.getParcelableArrayList(c.c))), j, bundle.getLong("d"));
    }
}
