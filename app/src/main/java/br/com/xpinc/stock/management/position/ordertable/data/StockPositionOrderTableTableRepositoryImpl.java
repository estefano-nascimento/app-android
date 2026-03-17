package br.com.xpinc.stock.management.position.ordertable.data;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import br.com.xpinc.mobile.commons.session.customer.data.model.Customer;
import br.com.xpinc.stock.management.position.ordertable.domain.model.OrderTable;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import com.google.android.gms.internal.gtm.zzqq;
import com.google.firebase.firestore.DocumentSnapshot;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ9\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\"\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0012J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\bH\u0016¢\u0006\u0004\b\u0013\u0010\fJ%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\b2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0013\u0010\u0016J\u001d\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t0\bH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019R\u0014\u0010\u0013\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableTableRepositoryImpl;", "Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableRepository;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;)V", "Lio/reactivex/Single;", "", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "ColorUtilsCompanion", "()Lio/reactivex/Single;", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/IsEnabledMessage;", "", "(Ljava/util/HashMap;)Lio/reactivex/Single;", "ColorUtils", "Lcom/google/firebase/firestore/DocumentSnapshot;", "IsEnabledMessage", "(Lcom/google/firebase/firestore/DocumentSnapshot;)Lio/reactivex/Single;", "FlutterError", "(Lcom/google/firebase/firestore/DocumentSnapshot;)Ljava/util/List;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionOrderTableTableRepositoryImpl implements StockPositionOrderTableRepository {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    private final IFirestore IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final CustomerCache ColorUtils;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~i;
        int i9 = ~(i7 | i8 | i3);
        int i10 = ~i3;
        int i11 = i9 | (~(i7 | i10 | i));
        int i12 = (~(i3 | i8)) | i7 | (~(i10 | i));
        int i13 = i2 + i + i6 + (1112421973 * i5) + ((-1897213938) * i4);
        int i14 = i13 * i13;
        int i15 = ((1216318437 * i2) - 781189120) + ((-1395624931) * i) + (i11 * (-1305971684)) + ((-1305971684) * i8) + (1305971684 * i12) + ((-89653248) * i6) + ((-1446510592) * i5) + (892338176 * i4) + ((-1657864192) * i14);
        int i16 = (i2 * 2010092721) + 1217064380 + (i * 2010090761) + (i11 * (-980)) + (i8 * (-980)) + (i12 * 980) + (i6 * 2010091741) + (i5 * (-1378896031)) + (i4 * 856652822) + (i14 * 563281920);
        int i17 = i15 + (i16 * i16 * (-1077346304));
        return i17 != 1 ? i17 != 2 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr) : FlutterError(objArr);
    }

    @Inject
    public StockPositionOrderTableTableRepositoryImpl(IFirestore iFirestore, CustomerCache customerCache) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        this.IsEnabledMessage = iFirestore;
        this.ColorUtils = customerCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/ordertable/data/StockPositionOrderTableTableRepositoryImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final SingleSource ColorUtilsCompanion(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockPositionOrderTableTableRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            return stockPositionOrderTableTableRepositoryImpl.IsEnabledMessage(documentSnapshot);
        }
        Intrinsics.checkNotNullParameter(stockPositionOrderTableTableRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        Single<List<StockPositionTypeColumnEnum>> singleIsEnabledMessage = stockPositionOrderTableTableRepositoryImpl.IsEnabledMessage(documentSnapshot);
        int i3 = 33 / 0;
        return singleIsEnabledMessage;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl r5 = (br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl) r5
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.mobile.commons.firestore.IFirestore r1 = r5.IsEnabledMessage
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r5.ColorUtils
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            if (r2 == 0) goto L2c
            int r3 = br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl.ColorUtilsCompanion
            int r3 = r3 + 61
            int r4 = r3 % 128
            br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl.ColorUtils = r4
            int r3 = r3 % r0
            if (r3 != 0) goto L24
            java.lang.String r2 = r2.getAccount()
            if (r2 != 0) goto L37
            goto L2c
        L24:
            r2.getAccount()
            r5 = 0
            r5.hashCode()
            throw r5
        L2c:
            int r2 = br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl.ColorUtils
            int r2 = r2 + 29
            int r3 = r2 % 128
            br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            java.lang.String r2 = "xpStockTablePrefs/defaultPreferences"
        L37:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "xpStockTablePrefs/"
            r0.<init>(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            io.reactivex.Single r0 = r1.ColorUtils(r0)
            br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda5 r1 = new br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda5
            br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda4 r2 = new br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda4
            r2.<init>()
            r1.<init>()
            io.reactivex.Single r5 = r0.flatMap(r1)
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 109;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository
    public final Single<Boolean> ColorUtilsCompanion(HashMap<String, Object> p0) {
        String account;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        IFirestore iFirestore = this.IsEnabledMessage;
        Customer customerColorUtils = this.ColorUtils.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = "xpStockTablePrefs/defaultPreferences";
        }
        Single<Boolean> singleFlutterError = iFirestore.FlutterError("xpStockTablePrefs/", account, p0);
        int i4 = ColorUtils + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return singleFlutterError;
    }

    private static final SingleSource Messages_gKt(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stockPositionOrderTableTableRepositoryImpl, "");
            Intrinsics.checkNotNullParameter(documentSnapshot, "");
            return ColorUtils(documentSnapshot);
        }
        Intrinsics.checkNotNullParameter(stockPositionOrderTableTableRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        ColorUtils(documentSnapshot);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final SingleSource ToggleMessage(Function1 function1, Object obj) {
        SingleSource singleSource;
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 88 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = ColorUtils + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository
    public final Single<Boolean> ColorUtils() {
        String account;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        ColorUtils = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.ColorUtils.ColorUtils();
            obj.hashCode();
            throw null;
        }
        IFirestore iFirestore = this.IsEnabledMessage;
        Customer customerColorUtils = this.ColorUtils.ColorUtils();
        if (customerColorUtils == null || (account = customerColorUtils.getAccount()) == null) {
            account = "xpStockTablePrefs/defaultPreferences";
        }
        StringBuilder sb = new StringBuilder("xpStockTablePrefs/");
        sb.append(account);
        Single<DocumentSnapshot> singleColorUtils = iFirestore.ColorUtils(sb.toString());
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                SingleSource singleSourceIsEnabledMessageCompanion;
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 123;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    singleSourceIsEnabledMessageCompanion = StockPositionOrderTableTableRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (DocumentSnapshot) obj2);
                    int i5 = 11 / 0;
                } else {
                    singleSourceIsEnabledMessageCompanion = StockPositionOrderTableTableRepositoryImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (DocumentSnapshot) obj2);
                }
                int i6 = IsEnabledMessageCompanion + 63;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return singleSourceIsEnabledMessageCompanion;
            }
        };
        Single singleFlatMap = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 73;
                IsEnabledMessage = i4 % 128;
                Object obj3 = null;
                if (i4 % 2 != 0) {
                    StockPositionOrderTableTableRepositoryImpl.FlutterError(function1, obj2);
                    obj3.hashCode();
                    throw null;
                }
                SingleSource singleSourceFlutterError = StockPositionOrderTableTableRepositoryImpl.FlutterError(function1, obj2);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i3 = ColorUtils + 111;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return singleFlatMap;
        }
        throw null;
    }

    private final Single<List<StockPositionTypeColumnEnum>> IsEnabledMessage(DocumentSnapshot p0) {
        Single<List<StockPositionTypeColumnEnum>> singleIsEnabledMessage;
        int i;
        int i2 = 2 % 2;
        int i3 = ColorUtils + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            p0.exists();
            throw null;
        }
        if (p0.exists()) {
            int i4 = ColorUtils + 1;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            singleIsEnabledMessage = Single.just(FlutterError(p0));
            Intrinsics.checkNotNull(singleIsEnabledMessage);
            i = ColorUtils + 53;
            ColorUtilsCompanion = i % 128;
        } else {
            singleIsEnabledMessage = IsEnabledMessage();
            i = ColorUtilsCompanion + 53;
            ColorUtils = i % 128;
        }
        int i6 = i % 2;
        return singleIsEnabledMessage;
    }

    private static Single<Boolean> ColorUtils(DocumentSnapshot p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 61;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Single<Boolean> singleJust = Single.just(Boolean.valueOf(p0.exists()));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 23;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleJust;
        }
        obj.hashCode();
        throw null;
    }

    private static final List ColorUtilsCompanion(Function1 function1, Object obj) {
        List list;
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
            int i3 = 11 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            list = (List) function1.invoke(obj);
        }
        int i4 = ColorUtilsCompanion + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private final Single<List<StockPositionTypeColumnEnum>> IsEnabledMessage() {
        int i = 2 % 2;
        Single map = this.IsEnabledMessage.ColorUtils("xpStockTablePrefs/defaultPreferences").map(new StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda3(new Function1() { // from class: br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableTableRepositoryImpl$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = StockPositionOrderTableTableRepositoryImpl.ColorUtils(this.ColorUtils, (DocumentSnapshot) obj);
                int i5 = IsEnabledMessage + 95;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return listColorUtils;
            }
        }));
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final List IsEnabledMessage(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionOrderTableTableRepositoryImpl, "");
        Intrinsics.checkNotNullParameter(documentSnapshot, "");
        List<StockPositionTypeColumnEnum> listFlutterError = FlutterError(documentSnapshot);
        int i4 = ColorUtilsCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return listFlutterError;
    }

    private static List<StockPositionTypeColumnEnum> FlutterError(DocumentSnapshot p0) {
        List<String> orderTable;
        int i = 2 % 2;
        OrderTable orderTable2 = (OrderTable) p0.toObject(OrderTable.class);
        Object obj = null;
        if (orderTable2 == null || (orderTable = orderTable2.getOrderTable()) == null) {
            return null;
        }
        List<String> list = orderTable;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i2 = ColorUtils + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        for (String str : list) {
            int i4 = ColorUtilsCompanion + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            StockPositionTypeColumnEnum[] stockPositionTypeColumnEnumArrValues = StockPositionTypeColumnEnum.values();
            int i6 = ColorUtils + 117;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            for (StockPositionTypeColumnEnum stockPositionTypeColumnEnum : stockPositionTypeColumnEnumArrValues) {
                if (StringsKt.equals(stockPositionTypeColumnEnum.name(), str, true)) {
                    int i8 = ColorUtilsCompanion + 97;
                    ColorUtils = i8 % 128;
                    if (i8 % 2 != 0) {
                        arrayList.add(stockPositionTypeColumnEnum);
                        obj.hashCode();
                        throw null;
                    }
                    arrayList.add(stockPositionTypeColumnEnum);
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        return arrayList;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = ColorUtils + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return listColorUtilsCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.ordertable.data.StockPositionOrderTableRepository
    public final Single<List<StockPositionTypeColumnEnum>> ColorUtilsCompanion() {
        return (Single) IsEnabledMessageCompanion(842561949, new Object[]{this}, -842561947, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        return (SingleSource) IsEnabledMessageCompanion(262298211, new Object[]{function1, obj}, -262298210, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }

    static {
        int i = FlutterError + 105;
        Messages_gKt = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ List ColorUtils(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(stockPositionOrderTableTableRepositoryImpl, documentSnapshot);
        }
        IsEnabledMessage(stockPositionOrderTableTableRepositoryImpl, documentSnapshot);
        throw null;
    }

    public static /* synthetic */ SingleSource FlutterError(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(stockPositionOrderTableTableRepositoryImpl, documentSnapshot);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceColorUtilsCompanion = ColorUtilsCompanion(stockPositionOrderTableTableRepositoryImpl, documentSnapshot);
        int i3 = ColorUtilsCompanion + 3;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtilsCompanion;
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(StockPositionOrderTableTableRepositoryImpl stockPositionOrderTableTableRepositoryImpl, DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceMessages_gKt = Messages_gKt(stockPositionOrderTableTableRepositoryImpl, documentSnapshot);
        if (i3 == 0) {
            int i4 = 14 / 0;
        }
        return singleSourceMessages_gKt;
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceToggleMessage = ToggleMessage(function1, obj);
        int i4 = ColorUtils + 41;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSourceToggleMessage;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (SingleSource) IsEnabledMessageCompanion(262298211, new Object[]{function1, obj}, -262298210, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
        }
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (List) IsEnabledMessageCompanion(-1510699212, new Object[]{function1, obj}, 1510699212, zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion(), zzqq.ColorUtilsCompanion());
    }
}
