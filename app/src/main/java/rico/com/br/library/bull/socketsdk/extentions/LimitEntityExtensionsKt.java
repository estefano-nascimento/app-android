package rico.com.br.library.bull.socketsdk.extentions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.Limit;
import rico.com.br.library.model.LimitEntityOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/model/LimitEntityOuterClass$LimitEntity;", "Lrico/com/br/library/bull/socketsdk/data/model/Limit;", "IsEnabledMessage", "(Lrico/com/br/library/model/LimitEntityOuterClass$LimitEntity;)Lrico/com/br/library/bull/socketsdk/data/model/Limit;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class LimitEntityExtensionsKt {
    public static final Limit IsEnabledMessage(LimitEntityOuterClass.LimitEntity limitEntity) {
        Intrinsics.checkNotNullParameter(limitEntity, "");
        return new Limit(limitEntity.getClientCode(), limitEntity.getCurrentAccountBalance(), limitEntity.getWarrantiesAvailable(), limitEntity.getTotalPatrimony(), limitEntity.getDirectionalHazard(), limitEntity.getHedge(), limitEntity.getWarrantiesUsed(), limitEntity.getExposition(), limitEntity.getCheckSpecial());
    }
}
