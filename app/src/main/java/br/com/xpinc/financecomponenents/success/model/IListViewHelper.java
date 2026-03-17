package br.com.xpinc.financecomponenents.success.model;

import android.net.Uri;
import android.widget.ListView;
import br.com.xpinc.financecomponenents.headerView.HeaderView;
import br.com.xpinc.financecomponenents.success.adapter.ReceiptAdapter;
import io.reactivex.Single;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J-\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/financecomponenents/success/model/IListViewHelper;", "", "Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "headerView", "Landroid/widget/ListView;", "listView", "Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;", "receiptAdapter", "Lio/reactivex/Single;", "Landroid/net/Uri;", "generateImageToShare", "(Lbr/com/xpinc/financecomponenents/headerView/HeaderView;Landroid/widget/ListView;Lbr/com/xpinc/financecomponenents/success/adapter/ReceiptAdapter;)Lio/reactivex/Single;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IListViewHelper {
    Single<Uri> generateImageToShare(HeaderView headerView, ListView listView, ReceiptAdapter receiptAdapter);
}
