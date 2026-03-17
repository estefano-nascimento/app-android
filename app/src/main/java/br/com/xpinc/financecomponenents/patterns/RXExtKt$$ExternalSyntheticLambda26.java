package br.com.xpinc.financecomponenents.patterns;

import com.google.firebase.crashlytics.internal.metadata.QueueFile;
import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RXExtKt$$ExternalSyntheticLambda26 implements Consumer {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final /* synthetic */ Function1 IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = {this.IsEnabledMessageCompanion, obj};
        RXExtKt.ColorUtilsCompanion(QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), QueueFile.ElementInputStream.ColorUtilsCompanion(), 1965382530, -1965382525, objArr, QueueFile.ElementInputStream.ColorUtilsCompanion());
        int i4 = ColorUtilsCompanion + 17;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
