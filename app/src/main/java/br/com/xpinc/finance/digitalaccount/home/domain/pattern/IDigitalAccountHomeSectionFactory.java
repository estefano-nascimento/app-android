package br.com.xpinc.finance.digitalaccount.home.domain.pattern;

import br.com.xpinc.financecomponenents.patterns.IHomeSectionFactory;
import br.com.xpinc.financecomponenents.recycler.home.model.IHomeSection;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH&¢\u0006\u0004\b\u0007\u0010\fJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&¢\u0006\u0004\b\r\u0010\bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IDigitalAccountHomeSectionFactory;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeSectionFactory;", "", "p0", "p1", "", "Lbr/com/xpinc/financecomponenents/recycler/home/model/IHomeSection;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "p2", "p3", "(ZZZZ)Ljava/util/List;", "ColorUtilsCompanion", "FlutterError", "()Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IDigitalAccountHomeSectionFactory extends IHomeSectionFactory {
    List<IHomeSection> ColorUtilsCompanion(String p0, String p1);

    List<IHomeSection> FlutterError();

    List<IHomeSection> IsEnabledMessageCompanion(String p0, String p1);

    List<IHomeSection> IsEnabledMessageCompanion(boolean p0, boolean p1, boolean p2, boolean p3);
}
