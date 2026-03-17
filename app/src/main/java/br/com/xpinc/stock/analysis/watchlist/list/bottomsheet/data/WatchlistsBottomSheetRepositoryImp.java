package br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data;

import br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.service.WatchlistsBottomSheetService;
import br.com.xpinc.stock.analysis.watchlist.list.domain.WatchlistMapper;
import br.com.xpinc.stock.analysis.watchlist.list.domain.exception.WatchlistEmptyException;
import br.com.xpinc.stock.analysis.watchlist.list.domain.model.WatchlistVO;
import br.com.xpinc.stock.commons.exceptions.UnauthorizedException;
import br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Watchlist;
import com.xpinc.soma.progress.R;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J[\u0010\u0006\u001aH\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020\t \u000b*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\b¢\u0006\u0002\b\n \u000b*#\u0012\u001d\u0012\u001b\u0012\u0004\u0012\u00020\t \u000b*\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\b¢\u0006\u0002\b\n\u0018\u00010\u00070\u00072\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eJ\u001c\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0012H\u0002J\u001c\u0010\u0014\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\b0\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepositoryImp;", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/WatchlistsBottomSheetRepository;", "service", "Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/service/WatchlistsBottomSheetService;", "<init>", "(Lbr/com/xpinc/stock/analysis/watchlist/list/bottomsheet/data/service/WatchlistsBottomSheetService;)V", "getWatchListFilter", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/analysis/watchlist/list/domain/model/WatchlistVO;", "Lkotlin/jvm/internal/EnhancedNullability;", "kotlin.jvm.PlatformType", "selectedId", "", "(Ljava/lang/String;)Lio/reactivex/Single;", "validateWatchlistResponseSuccess", "", "response", "Lretrofit2/Response;", "Lbr/com/xpinc/stock/exchange/domain/model/Watchlist;", "isWatchlistResponseSuccess", "analysis_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WatchlistsBottomSheetRepositoryImp implements WatchlistsBottomSheetRepository {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final WatchlistsBottomSheetService FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = ~i5;
        int i9 = i8 | i;
        int i10 = (~(i7 | i8)) | (~(i7 | i)) | (~i9);
        int i11 = ~i;
        int i12 = (~(i5 | i11 | i3)) | (~(i7 | i11 | i8)) | (~(i9 | i3));
        int i13 = ~(i8 | i11 | i3);
        int i14 = i + i3 + i6 + ((-973178360) * i2) + (1542423572 * i4);
        int i15 = i14 * i14;
        int i16 = (((-1657973228) * i) - 1073741824) + ((-187520530) * i3) + ((-735226349) * i10) + (i12 * 735226349) + (735226349 * i13) + ((-922746880) * i6) + (1207959552 * i2) + ((-1275068416) * i4) + (196542464 * i15);
        int i17 = (i * (-490823948)) + 944362368 + (i3 * (-490821954)) + (i10 * (-997)) + (i12 * 997) + (i13 * 997) + (i6 * (-490822951)) + (i2 * 2145288392) + (i4 * 779328756) + (i15 * (-1138819072));
        int i18 = i16 + (i17 * i17 * 1440284672);
        return i18 != 1 ? i18 != 2 ? IsEnabledMessageCompanion(objArr) : ColorUtils(objArr) : FlutterError(objArr);
    }

    @Inject
    public WatchlistsBottomSheetRepositoryImp(WatchlistsBottomSheetService watchlistsBottomSheetService) {
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetService, "");
        this.FlutterError = watchlistsBottomSheetService;
    }

    private static final boolean IsEnabledMessage(WatchlistsBottomSheetRepositoryImp watchlistsBottomSheetRepositoryImp, Response response) throws WatchlistEmptyException, UnauthorizedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(watchlistsBottomSheetRepositoryImp, "");
        Intrinsics.checkNotNullParameter(response, "");
        boolean zColorUtils = ColorUtils((Response<List<Watchlist>>) response);
        int i4 = ColorUtils + 43;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zColorUtils;
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return zBooleanValue;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(response, "");
            return (List) response.body;
        }
        Intrinsics.checkNotNullParameter(response, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final List Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 53;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final List ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List IsEnabledMessage(String str, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (Intrinsics.areEqual(((WatchlistVO) obj).getId(), str)) {
                int i2 = IsEnabledMessageCompanion + 113;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(obj);
                int i4 = IsEnabledMessageCompanion + 59;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }
        WatchlistVO watchlistVO = (WatchlistVO) CollectionsKt.firstOrNull((List) arrayList);
        if (watchlistVO != null) {
            watchlistVO.setSelected(true);
            int i6 = ColorUtils + 73;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        int i8 = ColorUtils + 37;
        IsEnabledMessageCompanion = i8 % 128;
        if (i8 % 2 == 0) {
            return list;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepository
    public final Single<List<WatchlistVO>> FlutterError(final String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Single<Response<List<Watchlist>>> singleColorUtils = this.FlutterError.ColorUtils();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatchlistsBottomSheetRepositoryImp watchlistsBottomSheetRepositoryImp = this.IsEnabledMessageCompanion;
                Response response = (Response) obj;
                if (i4 == 0) {
                    return Boolean.valueOf(WatchlistsBottomSheetRepositoryImp.ColorUtils(watchlistsBottomSheetRepositoryImp, response));
                }
                Boolean.valueOf(WatchlistsBottomSheetRepositoryImp.ColorUtils(watchlistsBottomSheetRepositoryImp, response));
                throw null;
            }
        };
        Maybe<Response<List<Watchlist>>> maybeFilter = singleColorUtils.filter(new Predicate() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 79;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean zColorUtilsCompanion = WatchlistsBottomSheetRepositoryImp.ColorUtilsCompanion(function1, obj);
                int i5 = ColorUtils + 87;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 60 / 0;
                }
                return zColorUtilsCompanion;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 33;
                ColorUtils = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 == 0) {
                    WatchlistsBottomSheetRepositoryImp.FlutterError(response);
                    throw null;
                }
                List listFlutterError = WatchlistsBottomSheetRepositoryImp.FlutterError(response);
                int i4 = IsEnabledMessageCompanion + 115;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return listFlutterError;
            }
        };
        Maybe<R> map = maybeFilter.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) WatchlistsBottomSheetRepositoryImp.ColorUtilsCompanion(717442771, R.ColorUtilsCompanion(), -717442771, new Object[]{function12, obj}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
                int i5 = IsEnabledMessageCompanion + 5;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = WatchlistsBottomSheetRepositoryImp.FlutterError((List) obj);
                int i5 = ColorUtilsCompanion + 107;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return listFlutterError;
                }
                throw null;
            }
        };
        Maybe map2 = map.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda5
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) WatchlistsBottomSheetRepositoryImp.ColorUtilsCompanion(1851679666, R.ColorUtilsCompanion(), -1851679664, new Object[]{function13, obj}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
                int i5 = ColorUtils + 49;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        });
        final Function1 function14 = new Function1() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessageCompanion = WatchlistsBottomSheetRepositoryImp.IsEnabledMessageCompanion(str, (List) obj);
                int i5 = ColorUtilsCompanion + 47;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return listIsEnabledMessageCompanion;
            }
        };
        Single<List<WatchlistVO>> single = map2.map(new Function() { // from class: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp$$ExternalSyntheticLambda7
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List listFlutterError = WatchlistsBottomSheetRepositoryImp.FlutterError(function14, obj);
                int i5 = ColorUtils + 81;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return listFlutterError;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }).toSingle();
        int i2 = ColorUtils + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 / 0;
        }
        return single;
    }

    private static boolean ColorUtils(Response<List<Watchlist>> response) throws WatchlistEmptyException, UnauthorizedException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        if (IsEnabledMessage(response)) {
            int i4 = IsEnabledMessageCompanion + 67;
            int i5 = i4 % 128;
            ColorUtils = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 107;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            return true;
        }
        if (response.rawResponse.code() == 401) {
            throw new UnauthorizedException(ResponseBodyExtensionsKt.FlutterError(response.errorBody), null, 2, null);
        }
        throw new WatchlistEmptyException();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean IsEnabledMessage(retrofit2.Response<java.util.List<br.com.xpinc.stock.exchange.domain.model.Watchlist>> r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp.ColorUtils
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp.IsEnabledMessageCompanion = r2
            int r1 = r1 % r0
            okhttp3.Response r1 = r3.rawResponse
            boolean r1 = r1.isSuccessful()
            if (r1 == 0) goto L24
            T r3 = r3.body
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L24
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            r1 = 1
            r3 = r3 ^ r1
            if (r3 == r1) goto L25
        L24:
            r1 = 0
        L25:
            int r3 = br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp.ColorUtils
            int r3 = r3 + 33
            int r2 = r3 % 128
            br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp.IsEnabledMessageCompanion = r2
            int r3 = r3 % r0
            if (r3 != 0) goto L31
            return r1
        L31:
            r3 = 0
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.analysis.watchlist.list.bottomsheet.data.WatchlistsBottomSheetRepositoryImp.IsEnabledMessage(retrofit2.Response):boolean");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List<Watchlist> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Watchlist watchlist : list2) {
            int i2 = ColorUtils + 29;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            WatchlistMapper watchlistMapper = WatchlistMapper.INSTANCE;
            arrayList.add(WatchlistMapper.ColorUtils(watchlist, CollectionsKt.emptyList()));
            int i4 = IsEnabledMessageCompanion + 5;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        return arrayList;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listWakelockPlusApiCompanion = WakelockPlusApiCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        return listWakelockPlusApiCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listMessages_gKt = Messages_gKt(function1, obj);
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 0 / 0;
        }
        return listMessages_gKt;
    }

    private static final List IsEnabledMessage(List list) {
        return (List) ColorUtilsCompanion(-1360728368, R.ColorUtilsCompanion(), 1360728369, new Object[]{list}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        return (List) ColorUtilsCompanion(1851679666, R.ColorUtilsCompanion(), -1851679664, new Object[]{function1, obj}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(String str, List list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(str, list);
        }
        IsEnabledMessage(str, list);
        throw null;
    }

    public static /* synthetic */ List FlutterError(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(response);
        int i4 = IsEnabledMessageCompanion + 107;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean ColorUtils(WatchlistsBottomSheetRepositoryImp watchlistsBottomSheetRepositoryImp, Response response) throws WatchlistEmptyException, UnauthorizedException {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessage = IsEnabledMessage(watchlistsBottomSheetRepositoryImp, response);
        if (i3 != 0) {
            int i4 = 89 / 0;
        }
        return zIsEnabledMessage;
    }

    public static /* synthetic */ List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ToggleMessage(function1, obj);
            throw null;
        }
        List listToggleMessage = ToggleMessage(function1, obj);
        int i3 = ColorUtils + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return listToggleMessage;
    }

    public static /* synthetic */ List FlutterError(List list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List list2 = (List) ColorUtilsCompanion(-1360728368, R.ColorUtilsCompanion(), 1360728369, new Object[]{list}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
        int i4 = IsEnabledMessageCompanion + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list2;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        return (List) ColorUtilsCompanion(717442771, R.ColorUtilsCompanion(), -717442771, new Object[]{function1, obj}, R.ColorUtilsCompanion(), R.ColorUtilsCompanion(), R.ColorUtilsCompanion());
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 25;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return zIsEnabledMessageCompanion;
    }
}
