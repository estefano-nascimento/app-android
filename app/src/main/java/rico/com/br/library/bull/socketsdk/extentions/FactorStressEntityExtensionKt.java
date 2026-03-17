package rico.com.br.library.bull.socketsdk.extentions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.FactorStress;
import rico.com.br.library.model.FactorStressPublicationOuterClass;
import rico.com.br.library.model.FactorStressResponseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lrico/com/br/library/model/FactorStressResponseOuterClass$FactorStressResponse;", "Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "IsEnabledMessage", "(Lrico/com/br/library/model/FactorStressResponseOuterClass$FactorStressResponse;)Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;", "Lrico/com/br/library/model/FactorStressPublicationOuterClass$FactorStressPublication;", "IsEnabledMessageCompanion", "(Lrico/com/br/library/model/FactorStressPublicationOuterClass$FactorStressPublication;)Lrico/com/br/library/bull/socketsdk/data/model/FactorStress;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class FactorStressEntityExtensionKt {
    public static final FactorStress IsEnabledMessage(FactorStressResponseOuterClass.FactorStressResponse factorStressResponse) {
        Intrinsics.checkNotNullParameter(factorStressResponse, "");
        return new FactorStress(factorStressResponse.getStock(), Double.valueOf(factorStressResponse.getStress()), Double.valueOf(factorStressResponse.getValueCerm()), Integer.valueOf(factorStressResponse.getCodeFactorCERM()), Double.valueOf(factorStressResponse.getFactorCERM()));
    }

    public static final FactorStress IsEnabledMessageCompanion(FactorStressPublicationOuterClass.FactorStressPublication factorStressPublication) {
        Intrinsics.checkNotNullParameter(factorStressPublication, "");
        return new FactorStress(factorStressPublication.getStock(), Double.valueOf(factorStressPublication.getStress()), Double.valueOf(factorStressPublication.getValueCerm()), Integer.valueOf(factorStressPublication.getCodeFactorCERM()), Double.valueOf(factorStressPublication.getFactorCERM()));
    }
}
