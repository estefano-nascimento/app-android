package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.stock.exchange.domain.extension.BookingSignalRExtensionKt;
import br.com.xpinc.stock.exchange.model.BookItem;
import br.com.xpinc.stock.exchange.model.BookItemType;
import br.com.xpinc.stock.exchange.model.BookResponse;
import br.com.xpinc.stock.exchange.model.BookResponseKt;
import br.com.xpinc.stock.exchange.model.OfferBookEntity;
import com.microsoft.signalr.Action1;
import com.microsoft.signalr.Action2;
import com.microsoft.signalr.HubConnection;
import com.microsoft.signalr.HubConnectionState;
import com.microsoft.signalr.TypeReference;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.MaybeEmitter;
import io.reactivex.MaybeOnSubscribe;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.observable.ObservableMap;
import io.reactivex.processors.PublishProcessor;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000b\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t0\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0011\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u00060\t0\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u000b\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSource;", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "p0", "<init>", "(Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;)V", "", "", "Lio/reactivex/Maybe;", "Lkotlin/Pair;", "Lbr/com/xpinc/stock/exchange/model/OfferBookEntity;", "ColorUtilsCompanion", "(Ljava/util/List;)Lio/reactivex/Maybe;", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Completable;", "Lio/reactivex/Flowable;", "IsEnabledMessage", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "Lio/reactivex/processors/PublishProcessor;", "Lbr/com/xpinc/stock/exchange/model/BookResponse;", "Lio/reactivex/processors/PublishProcessor;", "FlutterError", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/exchange/model/BookResponse;", "", "Lbr/com/xpinc/stock/exchange/model/BookItem;", "Lkotlin/Pair;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeBookSignalRDataSourceImpl implements ExchangeBookSignalRDataSource {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final SignalRConnectManager IsEnabledMessage;
    private Pair<? extends List<BookItem>, ? extends List<BookItem>> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PublishProcessor<BookResponse> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private BookResponse ColorUtils;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = (~(i8 | i6)) | i7;
        int i10 = ~i6;
        int i11 = ~(i8 | i10 | i2);
        int i12 = (~(i6 | i7)) | i8 | (~(i10 | i2));
        int i13 = i2 + i + i5 + (325770565 * i3) + ((-1284996642) * i4);
        int i14 = i13 * i13;
        int i15 = ((789042555 * i2) - 1205338112) + ((-1364710777) * i) + (i9 * 1076876666) + (1076876666 * i11) + ((-1076876666) * i12) + ((-287834112) * i5) + ((-667418624) * i3) + ((-145752064) * i4) + (1116340224 * i14);
        int i16 = (i2 * (-1991011123)) + 595473426 + (i * (-1991009311)) + (i9 * (-906)) + (i11 * (-906)) + (i12 * 906) + (i5 * (-1991010217)) + (i3 * (-1223611789)) + (i4 * (-291900814)) + (i14 * (-1931083776));
        int i17 = i15 + (i16 * i16 * (-1558839296));
        return i17 != 1 ? i17 != 2 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public ExchangeBookSignalRDataSourceImpl(SignalRConnectManager signalRConnectManager) {
        Intrinsics.checkNotNullParameter(signalRConnectManager, "");
        this.IsEnabledMessage = signalRConnectManager;
        PublishProcessor<BookResponse> publishProcessorFlutterError = PublishProcessor.FlutterError();
        Intrinsics.checkNotNullExpressionValue(publishProcessorFlutterError, "");
        this.FlutterError = publishProcessorFlutterError;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        final ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl = (ExchangeBookSignalRDataSourceImpl) objArr[0];
        final List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        if (exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().getConnectionState() == HubConnectionState.DISCONNECTED) {
            exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().start();
        }
        Maybe maybeCreate = Maybe.create(new MaybeOnSubscribe() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.MaybeOnSubscribe
            public final void subscribe(MaybeEmitter maybeEmitter) {
                int i4 = 2 % 2;
                int i5 = FlutterError + 107;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                List list2 = list;
                if (i6 == 0) {
                    ExchangeBookSignalRDataSourceImpl.ColorUtilsCompanion(list2, exchangeBookSignalRDataSourceImpl, maybeEmitter);
                    return;
                }
                ExchangeBookSignalRDataSourceImpl.ColorUtilsCompanion(list2, exchangeBookSignalRDataSourceImpl, maybeEmitter);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "");
        int i4 = ToggleMessageCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return maybeCreate;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void IsEnabledMessageCompanion(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, MaybeEmitter maybeEmitter, BookResponse bookResponse) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeBookSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        exchangeBookSignalRDataSourceImpl.FlutterError.onNext(bookResponse);
        exchangeBookSignalRDataSourceImpl.ColorUtils = bookResponse;
        exchangeBookSignalRDataSourceImpl.ColorUtilsCompanion = new Pair<>(CollectionsKt.toMutableList((Collection) bookResponse.getBids()), CollectionsKt.toMutableList((Collection) bookResponse.getAsks()));
        Intrinsics.checkNotNull(bookResponse);
        maybeEmitter.onSuccess(BookResponseKt.ColorUtilsCompanion(bookResponse));
        int i2 = FlutterError + 1;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 8 / 0;
        }
    }

    private static final void IsEnabledMessageCompanion(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, List list) {
        List<BookItem> first;
        List<BookItem> second;
        List listEmptyList;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeBookSignalRDataSourceImpl, "");
        if (exchangeBookSignalRDataSourceImpl.ColorUtilsCompanion != null) {
            Intrinsics.checkNotNull(list);
            List list2 = list;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                Integer entryType = ((BookItem) obj).getEntryType();
                int code = BookItemType.BID_BUY.getCode();
                if (entryType != null && entryType.intValue() == code) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list2) {
                Integer entryType2 = ((BookItem) obj2).getEntryType();
                int code2 = BookItemType.ASK_SELL.getCode();
                if (entryType2 != null && entryType2.intValue() == code2) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = arrayList3;
            Pair<? extends List<BookItem>, ? extends List<BookItem>> pair = exchangeBookSignalRDataSourceImpl.ColorUtilsCompanion;
            if (pair != null) {
                int i2 = FlutterError + 93;
                ToggleMessageCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    pair.getFirst();
                    list.hashCode();
                    throw null;
                }
                first = pair.getFirst();
            } else {
                first = null;
            }
            Pair<? extends List<BookItem>, ? extends List<BookItem>> pair2 = exchangeBookSignalRDataSourceImpl.ColorUtilsCompanion;
            if (pair2 != null) {
                int i3 = FlutterError + 99;
                ToggleMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                second = pair2.getSecond();
            } else {
                int i5 = ToggleMessageCompanion + 69;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 5 / 3;
                }
                second = null;
            }
            BookingSignalRExtensionKt.ColorUtils(arrayList2, first);
            BookingSignalRExtensionKt.ColorUtils(arrayList4, second);
            PublishProcessor<BookResponse> publishProcessor = exchangeBookSignalRDataSourceImpl.FlutterError;
            if (first != null) {
                int i7 = FlutterError + 91;
                ToggleMessageCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    CollectionsKt.toList(first);
                    throw null;
                }
                listEmptyList = CollectionsKt.toList(first);
            } else {
                listEmptyList = null;
            }
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
                int i8 = FlutterError + 17;
                ToggleMessageCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 5 % 2;
                }
            }
            list = second != null ? CollectionsKt.toList(second) : null;
            if (list == null) {
                int i10 = ToggleMessageCompanion + 111;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                list = CollectionsKt.emptyList();
            }
            publishProcessor.onNext(new BookResponse(listEmptyList, list));
        }
    }

    private static final void FlutterError(List list, final ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, final MaybeEmitter maybeEmitter) {
        Pair<List<OfferBookEntity>, List<OfferBookEntity>> pair;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(exchangeBookSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(maybeEmitter, "");
        String str = (String) CollectionsKt.first(list);
        Type type = new TypeReference<List<? extends BookItem>>() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$subscribe$1$listBook$1
        }.getType();
        if (exchangeBookSignalRDataSourceImpl.FlutterError.IsEnabledMessageCompanion.get().length != 0) {
            BookResponse bookResponse = exchangeBookSignalRDataSourceImpl.ColorUtils;
            if (bookResponse != null) {
                int i2 = ToggleMessageCompanion + 111;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                pair = BookResponseKt.ColorUtilsCompanion(bookResponse);
            } else {
                pair = new Pair<>(CollectionsKt.emptyList(), CollectionsKt.emptyList());
            }
            maybeEmitter.onSuccess(pair);
        } else {
            int i4 = ToggleMessageCompanion + 91;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().on("BookSnapshot", new Action2() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // com.microsoft.signalr.Action2
            public final void invoke(Object obj, Object obj2) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 101;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl2 = this.IsEnabledMessageCompanion;
                if (i8 != 0) {
                    ExchangeBookSignalRDataSourceImpl.IsEnabledMessage(exchangeBookSignalRDataSourceImpl2, maybeEmitter, (BookResponse) obj2);
                } else {
                    ExchangeBookSignalRDataSourceImpl.IsEnabledMessage(exchangeBookSignalRDataSourceImpl2, maybeEmitter, (BookResponse) obj2);
                    int i9 = 34 / 0;
                }
            }
        }, String.class, BookResponse.class);
        exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().on("BookUpdate", new Action1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // com.microsoft.signalr.Action1
            public final void invoke(Object obj) {
                int i6 = 2 % 2;
                int i7 = ColorUtils + 109;
                ColorUtilsCompanion = i7 % 128;
                if (i7 % 2 == 0) {
                    ExchangeBookSignalRDataSourceImpl.ColorUtilsCompanion(-2121234143, 2121234143, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (List) obj}, ObservableMap.ColorUtils());
                    int i8 = 68 / 0;
                } else {
                    ExchangeBookSignalRDataSourceImpl.ColorUtilsCompanion(-2121234143, 2121234143, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this.IsEnabledMessageCompanion, (List) obj}, ObservableMap.ColorUtils());
                }
                int i9 = ColorUtils + 35;
                ColorUtilsCompanion = i9 % 128;
                int i10 = i9 % 2;
            }
        }, type);
        exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().invoke("SubscribeBook", str);
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource
    public final Completable ColorUtils(final List<String> p0) {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 123;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Object objColorUtilsCompanion = ExchangeBookSignalRDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, p0);
                int i5 = ColorUtils + 11;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return objColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = FlutterError + 61;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return completableFromCallable;
        }
        throw null;
    }

    private static final Object FlutterError(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, List list) {
        String str;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeBookSignalRDataSourceImpl, "");
        if (exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().getConnectionState() != HubConnectionState.CONNECTED) {
            return Completable.complete();
        }
        HubConnection hubConnectionColorUtils = exchangeBookSignalRDataSourceImpl.IsEnabledMessage.ColorUtils();
        Object[] objArr = new Object[1];
        if (list != null) {
            int i2 = ToggleMessageCompanion + 115;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = (String) CollectionsKt.first(list);
        } else {
            str = null;
        }
        objArr[0] = str;
        Completable completableInvoke = hubConnectionColorUtils.invoke("UnsubscribeBook", objArr);
        int i4 = ToggleMessageCompanion + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return completableInvoke;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Pair pair;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            pair = (Pair) function1.invoke(obj);
            int i3 = 92 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            pair = (Pair) function1.invoke(obj);
        }
        int i4 = FlutterError + 103;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource
    public final Flowable<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> IsEnabledMessage() {
        int i = 2 % 2;
        Flowable<BookResponse> flowableOnBackpressureLatest = this.FlutterError.onBackpressureLatest();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 37;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessage = ExchangeBookSignalRDataSourceImpl.IsEnabledMessage((BookResponse) obj);
                int i5 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 57 / 0;
                }
                return pairIsEnabledMessage;
            }
        };
        Flowable map = flowableOnBackpressureLatest.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSourceImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 33;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessage = ExchangeBookSignalRDataSourceImpl.IsEnabledMessage(function1, obj);
                int i5 = IsEnabledMessage + 115;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = FlutterError + 113;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final Pair FlutterError(BookResponse bookResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 119;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bookResponse, "");
            return BookResponseKt.ColorUtilsCompanion(bookResponse);
        }
        Intrinsics.checkNotNullParameter(bookResponse, "");
        BookResponseKt.ColorUtilsCompanion(bookResponse);
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeBookSignalRDataSourceImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl = (ExchangeBookSignalRDataSourceImpl) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(exchangeBookSignalRDataSourceImpl, list);
        int i4 = ToggleMessageCompanion + 11;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeBookSignalRDataSource
    public final Maybe<Pair<List<OfferBookEntity>, List<OfferBookEntity>>> ColorUtilsCompanion(List<String> p0) {
        return (Maybe) ColorUtilsCompanion(-939463179, 939463181, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{this, p0}, ObservableMap.ColorUtils());
    }

    private static final Pair FlutterError(Function1 function1, Object obj) {
        return (Pair) ColorUtilsCompanion(85869872, -85869871, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{function1, obj}, ObservableMap.ColorUtils());
    }

    static {
        int i = WakelockPlusApi + 125;
        ToggleMessage = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ Pair IsEnabledMessage(BookResponse bookResponse) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Pair pairFlutterError = FlutterError(bookResponse);
        int i4 = ToggleMessageCompanion + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 92 / 0;
        }
        return pairFlutterError;
    }

    public static /* synthetic */ void IsEnabledMessage(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, MaybeEmitter maybeEmitter, BookResponse bookResponse) {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(exchangeBookSignalRDataSourceImpl, maybeEmitter, bookResponse);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtils = ObservableMap.ColorUtils();
        Pair pair = (Pair) ColorUtilsCompanion(85869872, -85869871, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{function1, obj}, iColorUtils);
        int i4 = FlutterError + 15;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 29 / 0;
        }
        return pair;
    }

    public static /* synthetic */ Object ColorUtilsCompanion(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objFlutterError = FlutterError(exchangeBookSignalRDataSourceImpl, list);
        int i4 = FlutterError + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return objFlutterError;
    }

    public static /* synthetic */ void ColorUtilsCompanion(List list, ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, MaybeEmitter maybeEmitter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(list, exchangeBookSignalRDataSourceImpl, maybeEmitter);
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void ColorUtils(ExchangeBookSignalRDataSourceImpl exchangeBookSignalRDataSourceImpl, List list) {
        int iColorUtils = ObservableMap.ColorUtils();
        ColorUtilsCompanion(-2121234143, 2121234143, ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), ObservableMap.ColorUtils(), new Object[]{exchangeBookSignalRDataSourceImpl, list}, iColorUtils);
    }
}
