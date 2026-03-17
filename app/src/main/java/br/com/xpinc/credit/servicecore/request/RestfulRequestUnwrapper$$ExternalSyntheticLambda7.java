package br.com.xpinc.credit.servicecore.request;

import io.flutter.plugins.pathprovider.Messages$PathProviderApi$$ExternalSyntheticLambda6;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import java.util.Set;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class RestfulRequestUnwrapper$$ExternalSyntheticLambda7 implements SingleTransformer {
    private static int ColorUtils = 0;
    private static int ToggleMessageCompanion = 1;
    public final /* synthetic */ Set ColorUtilsCompanion;
    public final /* synthetic */ Set FlutterError;
    public final /* synthetic */ RestfulRequestUnwrapper IsEnabledMessage;
    public final /* synthetic */ KClass IsEnabledMessageCompanion;

    @Override // io.reactivex.SingleTransformer
    public final SingleSource apply(Single single) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) RestfulRequestUnwrapper.IsEnabledMessageCompanion(Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), -420275029, 420275029, Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), Messages$PathProviderApi$$ExternalSyntheticLambda6.IsEnabledMessageCompanion(), new Object[]{this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, this.IsEnabledMessage, single});
        int i4 = ColorUtils + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        throw null;
    }
}
