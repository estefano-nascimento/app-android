package br.com.xp.signature.modal.domain;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class SignatureInteractor$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer num$r8$lambda$bozvzLf2SNu3iEeI_xPgm3ca_Pg = SignatureInteractor.$r8$lambda$bozvzLf2SNu3iEeI_xPgm3ca_Pg((Response) obj);
        int i4 = ColorUtilsCompanion + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return num$r8$lambda$bozvzLf2SNu3iEeI_xPgm3ca_Pg;
        }
        throw null;
    }
}
