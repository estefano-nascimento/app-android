package br.com.xp.productoperations.flow.bankSelector.data;

import br.com.xp.productoperations.redemption.data.model.BankAccount;
import io.reactivex.Single;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/productoperations/flow/bankSelector/data/IBankSelectorCache;", "", "Lio/reactivex/Single;", "", "Lbr/com/xp/productoperations/redemption/data/model/BankAccount;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "", "p0", "", "ColorUtils", "(Ljava/util/List;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IBankSelectorCache {
    void ColorUtils(List<BankAccount> p0);

    Single<List<BankAccount>> ColorUtilsCompanion();
}
