package br.com.xpinc.financecomponenents.patterns;

import androidx.view.MutableLiveData;
import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ MutableLiveData FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {this.FlutterError};
            unit = (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -75526452, 75526456, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
            int i3 = 97 / 0;
        } else {
            Object[] objArr2 = {this.FlutterError};
            unit = (Unit) RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), -75526452, 75526456, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
        }
        int i4 = ColorUtils + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }
}
