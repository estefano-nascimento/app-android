package br.com.xpinc.financecomponenents.patterns;

import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda9 implements Consumer {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Object[] objArr = {this.IsEnabledMessage, obj};
            RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 830304597, -830304597, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        } else {
            Object[] objArr2 = {this.IsEnabledMessage, obj};
            RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 830304597, -830304597, objArr2, QueueFile.ElementInputStream.ColorUtilsCompanion());
            throw null;
        }
    }
}
