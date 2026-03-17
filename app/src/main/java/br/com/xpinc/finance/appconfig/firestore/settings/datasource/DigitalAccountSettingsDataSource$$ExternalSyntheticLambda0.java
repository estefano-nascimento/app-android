package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import com.google.firebase.firestore.DocumentSnapshot;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class DigitalAccountSettingsDataSource$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = DigitalAccountSettingsDataSource.IsEnabledMessage((DocumentSnapshot) obj);
        int i4 = ColorUtils + 3;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }
}
