package br.com.xpinc.stock.exchange.model;

import br.com.xpinc.stock.exchange.model.BookItemAction;
import br.com.xpinc.stock.exchange.model.BookType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a)\u0010\u0007\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0005*\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/stock/exchange/model/BookItem;", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "FlutterError", "(Lbr/com/xpinc/stock/exchange/model/BookItem;)Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "Lbr/com/xpinc/stock/exchange/model/BookResponse;", "Lkotlin/Pair;", "", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/model/BookResponse;)Lkotlin/Pair;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class BookResponseKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    private static OfferBookEntity FlutterError(BookItem bookItem) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bookItem, "");
        Integer position = bookItem.getPosition();
        Double price = bookItem.getPrice();
        Double qty = bookItem.getQty();
        String orderId = bookItem.getOrderId();
        String broker = bookItem.getBroker();
        BookItemAction.Companion companion = BookItemAction.INSTANCE;
        String updateAction = bookItem.getUpdateAction();
        Integer numValueOf = null;
        if (updateAction != null) {
            int i4 = IsEnabledMessageCompanion + 21;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                Integer.valueOf(Integer.parseInt(updateAction));
                numValueOf.hashCode();
                throw null;
            }
            numValueOf = Integer.valueOf(Integer.parseInt(updateAction));
        }
        BookItemAction bookItemActionColorUtilsCompanion = BookItemAction.Companion.ColorUtilsCompanion(numValueOf);
        BookType.Companion companion2 = BookType.INSTANCE;
        return new OfferBookEntity(broker, BookType.Companion.FlutterError(bookItem.getEntryType()), qty, price, null, bookItemActionColorUtilsCompanion, position, orderId, null, 272, null);
    }

    public static final Pair<List<OfferBookEntity>, List<OfferBookEntity>> ColorUtilsCompanion(BookResponse bookResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bookResponse, "");
        List<BookItem> bids = bookResponse.getBids();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bids, 10));
        Iterator<T> it = bids.iterator();
        while (it.hasNext()) {
            int i2 = IsEnabledMessageCompanion + 31;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            arrayList.add(FlutterError((BookItem) it.next()));
        }
        ArrayList arrayList2 = arrayList;
        List<BookItem> asks = bookResponse.getAsks();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(asks, 10));
        Iterator<T> it2 = asks.iterator();
        while (!(!it2.hasNext())) {
            int i4 = FlutterError + 123;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                arrayList3.add(FlutterError((BookItem) it2.next()));
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            arrayList3.add(FlutterError((BookItem) it2.next()));
            int i5 = FlutterError + 105;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        return new Pair<>(arrayList2, arrayList3);
    }
}
