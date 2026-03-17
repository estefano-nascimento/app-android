package br.com.xpinc.stock.management.position.positiontab.domain.mock;

import android.content.res.Resources;
import br.com.xp.signature.screen.presentation.ElectronicSignaturePresenter$$ExternalSyntheticLambda7;
import br.com.xpinc.commons.shared.sse.model.AccountData;
import br.com.xpinc.commons.shared.sse.model.ConnectionInfo;
import br.com.xpinc.stock.commons.extensions.KotlinExtensionsKt;
import br.com.xpinc.stock.dynamic.data.model.OptionFilterVO;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.StockExchangeConnectionStateResult;
import br.com.xpinc.stock.exchange.domain.model.ConnectionResult;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockCustodyResponse;
import br.com.xpinc.stock.exchange.domain.model.StockPosition;
import br.com.xpinc.stock.management.R;
import br.com.xpinc.stock.management.position.positiontab.data.StockPositionRepository;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor;
import br.com.xpinc.stock.management.position.positiontab.domain.StockPositionSSEStateConnection;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockFooterPosition;
import br.com.xpinc.stock.management.position.positiontab.domain.model.StockPositionTypeColumnEnum;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.reactivex.Completable;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import rico.com.br.library.bull.socketsdk.extentions.DoubleExtentionKt;
import x.u;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 J2\u00020\u0001:\u0001JJ\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0007\u0010\u0016J+\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00172\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u0002H\u0016¢\u0006\u0004\b\u001d\u0010\u0005J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010\u0004\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\"H\u0016¢\u0006\u0004\b\u0004\u0010'J\u0017\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0013H\u0016¢\u0006\u0004\b)\u0010*J)\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0\u00140\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\"0\u0014H\u0016¢\u0006\u0004\b\u0007\u0010,J\u001b\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0\u00140\u0002H\u0016¢\u0006\u0004\b.\u0010\u0005J7\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020-0\u00142\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020+0\u0014H\u0016¢\u0006\u0004\b\u0004\u0010/J)\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001500012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001500H\u0016¢\u0006\u0004\b\u001b\u00102J)\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0014012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u001500H\u0016¢\u0006\u0004\b\u0004\u00102J\u000f\u00103\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\bJ\u000f\u00105\u001a\u000204H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u000204H\u0002¢\u0006\u0004\b7\u00106J\u001f\u0010\u001b\u001a\b\u0012\u0004\u0012\u0002090\u00142\b\u0010\u0012\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b\u001b\u0010:J\u0017\u0010\u001b\u001a\u0002082\u0006\u0010\u0012\u001a\u00020\"H\u0016¢\u0006\u0004\b\u001b\u0010;J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020<0\u0014H\u0016¢\u0006\u0004\b\u001b\u0010=J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020<0\u0014H\u0016¢\u0006\u0004\b>\u0010=J\u0015\u0010?\u001a\b\u0012\u0004\u0012\u00020<0\u0014H\u0016¢\u0006\u0004\b?\u0010=J\u001b\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00140\u0002H\u0016¢\u0006\u0004\b%\u0010\u0005J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00190\u0002H\u0016¢\u0006\u0004\b@\u0010\u0005J\u001d\u0010%\u001a\u00020\u00192\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b%\u0010AJ\u000f\u0010B\u001a\u000204H\u0002¢\u0006\u0004\bB\u00106R\u0014\u0010\u0007\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010DR\u0014\u0010.\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010FR\u0014\u0010\u001b\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010GR \u0010%\u001a\b\u0012\u0004\u0012\u00020\u0015008\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010H\u001a\u0004\bI\u0010=R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010H"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/mock/StockPositionInteractorMock;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionInteractor;", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/ConnectionResult;", "FlutterError", "()Lio/reactivex/Single;", "Lio/reactivex/Completable;", "IsEnabledMessage", "()Lio/reactivex/Completable;", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockExchangeConnectionStateResult;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "()Lio/reactivex/Observable;", "", "WakelockPlusApiCompanioncodec2", "()V", "WakelockPlusApiCodec", "Lio/reactivex/Scheduler;", "p0", "Lio/reactivex/Flowable;", "", "Lbr/com/xpinc/stock/exchange/domain/model/StockPosition;", "(Lio/reactivex/Scheduler;)Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "Lkotlin/Function1;", "", "p1", "ColorUtilsCompanion", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;Lkotlin/jvm/functions/Function1;)V", "ToggleMessage", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "ArtificialStackFrames", "()Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "WakelockPlusApi", "", "WakelockPlusApiCompanion", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "(Ljava/lang/String;)Z", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/management/position/positiontab/domain/StockPositionSSEStateConnection;", "CoroutineDebuggingKt", "()Lio/reactivex/Flowable;", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "(Ljava/util/List;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockCustodyResponse;", "ColorUtils", "(Ljava/util/List;Ljava/util/List;)Lio/reactivex/Single;", "", "Lio/reactivex/Maybe;", "(Ljava/util/List;)Lio/reactivex/Maybe;", "ICustomTabsCallback", "", "ICustomTabsCallbackDefault", "()D", "_BOUNDARY", "Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "(Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;)Ljava/util/List;", "(Ljava/lang/String;)Lbr/com/xpinc/stock/dynamic/data/model/OptionFilterVO;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockPositionTypeColumnEnum;", "()Ljava/util/List;", "ToggleMessageCompanion", "Messages_gKt", "WakelockPlusApiCompanionExternalSyntheticLambda0", "(Ljava/util/List;)Z", "_CREATION", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "Lbr/com/xpinc/stock/management/position/positiontab/data/StockPositionRepository;", "Landroid/content/res/Resources;", "Landroid/content/res/Resources;", "Lbr/com/xpinc/stock/management/position/positiontab/domain/model/StockFooterPosition;", "Ljava/util/List;", "ICustomTabsCallbackStubProxy", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StockPositionInteractorMock implements StockPositionInteractor {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final StockFooterPosition ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<StockPosition> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Resources ColorUtils;
    private final StockPositionRepository IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<StockPosition> FlutterError;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i2;
        int i8 = ~(i7 | i6);
        int i9 = ~i6;
        int i10 = i8 | (~(i9 | i5));
        int i11 = (~(i6 | i5)) | (~((~i5) | i7 | i9));
        int i12 = i7 | i5 | i9;
        int i13 = i5 + i2 + i4 + (1362283521 * i) + ((-853422242) * i3);
        int i14 = i13 * i13;
        int i15 = ((1713903284 * i5) - 1228931072) + ((-782767794) * i2) + (i10 * 1248335539) + (1248335539 * i11) + ((-1248335539) * i12) + (i4 * 465567744) + (465567744 * i) + (1887436800 * i3) + ((-1154482176) * i14);
        int i16 = ((i5 * 722868660) - 41817558) + (i2 * 722869710) + (i10 * (-525)) + (i11 * (-525)) + (i12 * 525) + (i4 * 722869185) + (i * 1172694977) + (i3 * (-747618338)) + (i14 * 791674880);
        switch (i15 + (i16 * i16 * 751828992)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return FlutterError(objArr);
            case 3:
                return ColorUtils(objArr);
            case 4:
                return ColorUtilsCompanion(objArr);
            case 5:
                int i17 = 2 % 2;
                int i18 = WakelockPlusApi + 113;
                Messages_gKt = i18 % 128;
                int i19 = i18 % 2;
                Observable observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "");
                int i20 = Messages_gKt + 17;
                WakelockPlusApi = i20 % 128;
                int i21 = i20 % 2;
                return observableEmpty;
            case 6:
                List list = (List) objArr[1];
                List list2 = (List) objArr[2];
                int i22 = 2 % 2;
                int i23 = Messages_gKt + 81;
                WakelockPlusApi = i23 % 128;
                int i24 = i23 % 2;
                Intrinsics.checkNotNullParameter(list, "");
                Intrinsics.checkNotNullParameter(list2, "");
                Single singleJust = Single.just(CollectionsKt.emptyList());
                Intrinsics.checkNotNullExpressionValue(singleJust, "");
                int i25 = WakelockPlusApi + 79;
                Messages_gKt = i25 % 128;
                int i26 = i25 % 2;
                return singleJust;
            case 7:
                return ToggleMessageCompanion(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessage(objArr);
            case 10:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<ConnectionResult> FlutterError() {
        int i = 2 % 2;
        Single<ConnectionResult> singleJust = Single.just(new ConnectionResult(true, "serverA", null, 4, null));
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i2 = WakelockPlusApi + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return singleJust;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Completable IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Completable.complete(), "");
            throw null;
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i3 = WakelockPlusApi + 91;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return completableComplete;
        }
        throw null;
    }

    private static final Pair WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = WakelockPlusApi + 67;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(Ref.BooleanRef booleanRef, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(booleanRef, "");
            booleanRef.element = z;
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(booleanRef, "");
        booleanRef.element = z;
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 55;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 52 / 0;
        }
        return unit2;
    }

    private static final Pair IsEnabledMessage(StockPositionInteractorMock stockPositionInteractorMock, Long l) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorMock, "");
        Intrinsics.checkNotNullParameter(l, "");
        int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
        double dDoubleValue = ((Double) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -682663059, u.IsEnabledMessageCompanion(), new Object[0], u.IsEnabledMessageCompanion(), 682663061, iIsEnabledMessageCompanion)).doubleValue();
        Double dValueOf = Double.valueOf(1.0d);
        Quote quote = new Quote(null, null, null, null, null, null, "PETR4", Double.valueOf(dDoubleValue), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, dValueOf, null, null, null, null, -193, 507903, null);
        int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
        Quote quote2 = new Quote(null, null, null, null, null, null, "VVAR3", Double.valueOf(((Double) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -682663059, u.IsEnabledMessageCompanion(), new Object[0], u.IsEnabledMessageCompanion(), 682663061, iIsEnabledMessageCompanion2)).doubleValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, dValueOf, null, null, null, null, -193, 507903, null);
        int iIsEnabledMessageCompanion3 = u.IsEnabledMessageCompanion();
        Quote quote3 = new Quote(null, null, null, null, null, null, "ZIG", Double.valueOf(((Double) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -682663059, u.IsEnabledMessageCompanion(), new Object[0], u.IsEnabledMessageCompanion(), 682663061, iIsEnabledMessageCompanion3)).doubleValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, dValueOf, null, null, null, null, -193, 507903, null);
        int iIsEnabledMessageCompanion4 = u.IsEnabledMessageCompanion();
        List listDistinct = CollectionsKt.distinct(CollectionsKt.reversed(CollectionsKt.listOf((Object[]) new Quote[]{quote, quote2, quote3, new Quote(null, null, null, null, null, null, "LAILA", Double.valueOf(((Double) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -682663059, u.IsEnabledMessageCompanion(), new Object[0], u.IsEnabledMessageCompanion(), 682663061, iIsEnabledMessageCompanion4)).doubleValue()), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, dValueOf, null, null, null, null, -193, 507903, null)})));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator it = listDistinct.iterator();
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        while (it.hasNext()) {
            stockPositionInteractorMock.ColorUtilsCompanion((Quote) it.next(), new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda5
                private static int FlutterError = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i4 = 2 % 2;
                    int i5 = IsEnabledMessageCompanion + 121;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                    Unit unitIsEnabledMessageCompanion = StockPositionInteractorMock.IsEnabledMessageCompanion(booleanRef, ((Boolean) obj).booleanValue());
                    int i7 = FlutterError + 101;
                    IsEnabledMessageCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return unitIsEnabledMessageCompanion;
                }
            });
        }
        return new Pair(Boolean.valueOf(booleanRef.element), stockPositionInteractorMock.ICustomTabsCallbackStubProxy());
    }

    private static final boolean IsEnabledMessageCompanion(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            return ((Boolean) pair.getFirst()).booleanValue();
        }
        Intrinsics.checkNotNullParameter(pair, "");
        ((Boolean) pair.getFirst()).booleanValue();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final boolean Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = Messages_gKt + 3;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return zBooleanValue;
    }

    private static final List ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i3 = WakelockPlusApi + 89;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return list;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        final StockPositionInteractorMock stockPositionInteractorMock = (StockPositionInteractorMock) objArr[0];
        Scheduler scheduler = (Scheduler) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(scheduler, "");
        Flowable<Long> flowableInterval = Flowable.interval(1L, TimeUnit.SECONDS, scheduler);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairIsEnabledMessageCompanion = StockPositionInteractorMock.IsEnabledMessageCompanion(this.ColorUtils, (Long) obj);
                int i5 = IsEnabledMessage + 109;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return pairIsEnabledMessageCompanion;
            }
        };
        Flowable<R> map = flowableInterval.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 29;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return StockPositionInteractorMock.ColorUtilsCompanion(function12, obj);
                }
                StockPositionInteractorMock.ColorUtilsCompanion(function12, obj);
                throw null;
            }
        });
        final Function1 function12 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda10
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Boolean boolValueOf = Boolean.valueOf(StockPositionInteractorMock.IsEnabledMessage((Pair) obj));
                if (i4 != 0) {
                    int i5 = 64 / 0;
                }
                return boolValueOf;
            }
        };
        Flowable flowableFilter = map.filter(new Predicate() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda11
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 5;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                boolean zFlutterError = StockPositionInteractorMock.FlutterError(function12, obj);
                int i5 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 49 / 0;
                }
                return zFlutterError;
            }
        });
        final Function1 function13 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 21;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                List list = (List) StockPositionInteractorMock.ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 1558048395, u.IsEnabledMessageCompanion(), new Object[]{(Pair) obj}, u.IsEnabledMessageCompanion(), -1558048395, u.IsEnabledMessageCompanion());
                int i5 = FlutterError + 23;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return list;
            }
        };
        Flowable map2 = flowableFilter.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionInteractorMock.ColorUtils(function13, obj);
                    throw null;
                }
                List listColorUtils = StockPositionInteractorMock.ColorUtils(function13, obj);
                int i4 = ColorUtils + 105;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                return listColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map2, "");
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
        return map2;
    }

    private static final List ColorUtils(Pair pair) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pair, "");
            return (List) pair.getSecond();
        }
        Intrinsics.checkNotNullParameter(pair, "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(Quote p0, Function1<? super Boolean, Unit> p1) {
        Object next;
        Double lastPrice;
        int i = 2 % 2;
        Iterator<T> it = ICustomTabsCallbackStubProxy().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            int i2 = Messages_gKt + 111;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            next = it.next();
            if (Intrinsics.areEqual(((StockPosition) next).getStock(), p0.getName())) {
                break;
            }
        }
        StockPosition stockPosition = (StockPosition) next;
        if (DoubleExtentionKt.FlutterError(p0.getValue())) {
            int i4 = WakelockPlusApi;
            int i5 = i4 + 71;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            if (stockPosition != null) {
                int i7 = i4 + 117;
                Messages_gKt = i7 % 128;
                int i8 = i7 % 2;
                lastPrice = stockPosition.getLastPrice();
            } else {
                int i9 = i4 + 113;
                Messages_gKt = i9 % 128;
                int i10 = i9 % 2;
                lastPrice = null;
            }
            if (!Intrinsics.areEqual(lastPrice, p0.getValue())) {
                int i11 = Messages_gKt + 33;
                WakelockPlusApi = i11 % 128;
                int i12 = i11 % 2;
                int iIndexOf = CollectionsKt.indexOf((List<? extends StockPosition>) ICustomTabsCallbackStubProxy(), stockPosition);
                StockPosition stockPositionUpdateQuote = stockPosition != null ? stockPosition.updateQuote(p0) : null;
                if (stockPositionUpdateQuote != null) {
                    ICustomTabsCallbackStubProxy().set(iIndexOf, stockPositionUpdateQuote);
                    p1.invoke(Boolean.TRUE);
                }
            }
        }
    }

    private static final SingleSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 73;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = WakelockPlusApi + 97;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPosition>> ToggleMessage() {
        int i = 2 % 2;
        Maybe maybeJust = Maybe.just(this.FlutterError);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) StockPositionInteractorMock.ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1589901165, u.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage, (List) obj}, u.IsEnabledMessageCompanion(), 1589901166, u.IsEnabledMessageCompanion());
                int i5 = FlutterError + 95;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSource;
            }
        };
        Single<List<StockPosition>> singleFlatMapSingle = maybeJust.flatMapSingle(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda7
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 65;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = StockPositionInteractorMock.IsEnabledMessage(function1, obj);
                int i5 = FlutterError + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 36 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMapSingle, "");
        int i2 = WakelockPlusApi + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMapSingle;
    }

    private static final List IsEnabledMessage(StockPositionInteractorMock stockPositionInteractorMock, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorMock, "");
        Intrinsics.checkNotNullParameter(list, "");
        stockPositionInteractorMock.ICustomTabsCallbackStubProxy().clear();
        stockPositionInteractorMock.ICustomTabsCallbackStubProxy().addAll(list);
        List<StockPosition> listICustomTabsCallbackStubProxy = stockPositionInteractorMock.ICustomTabsCallbackStubProxy();
        int i4 = WakelockPlusApi + 31;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return listICustomTabsCallbackStubProxy;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final SingleSource FlutterError(final StockPositionInteractorMock stockPositionInteractorMock, final List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stockPositionInteractorMock, "");
        Intrinsics.checkNotNullParameter(list, "");
        Single singleFromCallable = Single.fromCallable(new Callable() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 91;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    StockPositionInteractorMock.IsEnabledMessageCompanion(this.FlutterError, list);
                    throw null;
                }
                List listIsEnabledMessageCompanion = StockPositionInteractorMock.IsEnabledMessageCompanion(this.FlutterError, list);
                int i4 = IsEnabledMessage + 67;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return listIsEnabledMessageCompanion;
                }
                throw null;
            }
        });
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 75;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                List listColorUtils = StockPositionInteractorMock.ColorUtils((List) obj);
                int i5 = IsEnabledMessage + 121;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 68 / 0;
                }
                return listColorUtils;
            }
        };
        Single map = singleFromCallable.map(new Function() { // from class: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                List listIsEnabledMessageCompanion = StockPositionInteractorMock.IsEnabledMessageCompanion(function1, obj);
                int i5 = IsEnabledMessageCompanion + 81;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 22 / 0;
                }
                return listIsEnabledMessageCompanion;
            }
        });
        int i2 = Messages_gKt + 89;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        List list = (List) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 121;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        List list2 = CollectionsKt.toList(list);
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return list2;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final StockFooterPosition ArtificialStackFrames() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StockFooterPosition stockFooterPosition = this.ColorUtilsCompanion;
        stockFooterPosition.setTotalPL(Double.valueOf(ICustomTabsCallbackDefault()));
        Object[] objArr = {stockFooterPosition.getTotalPL()};
        stockFooterPosition.setTotalPLString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
        stockFooterPosition.setTotalPosition(Double.valueOf(_BOUNDARY()));
        Object[] objArr2 = {stockFooterPosition.getTotalPosition()};
        stockFooterPosition.setTotalPositionString((String) KotlinExtensionsKt.ColorUtils(-1074518110, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion(), 1074518112, objArr2, ElectronicSignaturePresenter$$ExternalSyntheticLambda7.ColorUtilsCompanion()));
        int i4 = WakelockPlusApi + 15;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return stockFooterPosition;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final StockFooterPosition WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            StockFooterPosition stockFooterPosition = this.ColorUtilsCompanion;
            stockFooterPosition.setTotalPLString(this.ColorUtils.getString(R.string.ICustomTabsServiceStubProxy));
            stockFooterPosition.setTotalPositionString(this.ColorUtils.getString(R.string.ICustomTabsServiceStubProxy));
            return stockFooterPosition;
        }
        StockFooterPosition stockFooterPosition2 = this.ColorUtilsCompanion;
        stockFooterPosition2.setTotalPLString(this.ColorUtils.getString(R.string.ICustomTabsServiceStubProxy));
        stockFooterPosition2.setTotalPositionString(this.ColorUtils.getString(R.string.ICustomTabsServiceStubProxy));
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = this.IsEnabledMessage.ColorUtils("CURRENT_OPTION_FILTER_POSITION");
        if (strColorUtils != null) {
            return strColorUtils;
        }
        int i4 = WakelockPlusApi + 23;
        int i5 = i4 % 128;
        Messages_gKt = i5;
        if (i4 % 2 == 0) {
            int i6 = 96 / 0;
        }
        int i7 = i5 + 111;
        WakelockPlusApi = i7 % 128;
        int i8 = i7 % 2;
        return CoreConstants.Wrapper.Type.CORDOVA;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Flowable<StockPositionSSEStateConnection> CoroutineDebuggingKt() {
        int i = 2 % 2;
        Flowable<StockPositionSSEStateConnection> flowableJust = Flowable.just(new StockPositionSSEStateConnection.Connected(new ConnectionInfo("", true, new AccountData("", ""))));
        Intrinsics.checkNotNullExpressionValue(flowableJust, "");
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return flowableJust;
        }
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<SecurityListResponse>> IsEnabledMessage(List<String> p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<List<SecurityListResponse>> singleJust = Single.just(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = WakelockPlusApi + 103;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return singleJust;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockCustodyResponse>> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Single<List<StockCustodyResponse>> singleJust = Single.just(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = Messages_gKt + 103;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 60 / 0;
        }
        return singleJust;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Maybe<List<StockPosition>> ColorUtilsCompanion(List<StockPosition> p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Maybe<List<StockPosition>> maybeJust = Maybe.just(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(maybeJust, "");
        int i2 = WakelockPlusApi + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return maybeJust;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(list, "");
            Maybe maybeJust = Maybe.just(CollectionsKt.emptyList());
            Intrinsics.checkNotNullExpressionValue(maybeJust, "");
            return maybeJust;
        }
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullExpressionValue(Maybe.just(CollectionsKt.emptyList()), "");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Completable ICustomTabsCallback() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 97;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullExpressionValue(Completable.complete(), "");
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Completable completableComplete = Completable.complete();
        Intrinsics.checkNotNullExpressionValue(completableComplete, "");
        int i3 = WakelockPlusApi + 123;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return completableComplete;
    }

    private final double _BOUNDARY() {
        double dDoubleValue;
        int i = 2 % 2;
        List<StockPosition> listICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listICustomTabsCallbackStubProxy, 10));
        Iterator<T> it = listICustomTabsCallbackStubProxy.iterator();
        int i2 = Messages_gKt + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        while (true) {
            boolean zHasNext = it.hasNext();
            dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!zHasNext) {
                break;
            }
            Double totalProfitLoss = ((StockPosition) it.next()).getTotalProfitLoss();
            if (totalProfitLoss != null) {
                dDoubleValue = totalProfitLoss.doubleValue();
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
        Iterator it2 = arrayList.iterator();
        int i4 = Messages_gKt + 89;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        while (!(!it2.hasNext())) {
            int i6 = WakelockPlusApi + 25;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            dDoubleValue += ((Number) it2.next()).doubleValue();
        }
        return KotlinExtensionsKt.FlutterError(dDoubleValue, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0199  */
    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.stock.dynamic.data.model.SimpleVO> ColorUtilsCompanion(br.com.xpinc.stock.dynamic.data.model.OptionFilterVO r31) {
        /*
            Method dump skipped, instruction units count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.management.position.positiontab.domain.mock.StockPositionInteractorMock.ColorUtilsCompanion(br.com.xpinc.stock.dynamic.data.model.OptionFilterVO):java.util.List");
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final OptionFilterVO ColorUtilsCompanion(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        List listIsEnabledMessage = StockPositionInteractor.DefaultImpls.IsEnabledMessage(this);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listIsEnabledMessage, 10));
        Iterator it = listIsEnabledMessage.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                Iterator it2 = arrayList2.iterator();
                int i2 = WakelockPlusApi + 45;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (Intrinsics.areEqual(((OptionFilterVO) next).getValue(), p0)) {
                        obj = next;
                        break;
                    }
                }
                OptionFilterVO optionFilterVO = (OptionFilterVO) obj;
                if (optionFilterVO != null) {
                    return optionFilterVO;
                }
                int i4 = Messages_gKt + 23;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                return (OptionFilterVO) CollectionsKt.first((List) arrayList2);
            }
            int i6 = Messages_gKt + 117;
            WakelockPlusApi = i6 % 128;
            if (i6 % 2 != 0) {
                SimpleVO simpleVO = (SimpleVO) it.next();
                Intrinsics.checkNotNull(simpleVO, "");
                arrayList.add((OptionFilterVO) simpleVO);
                throw null;
            }
            SimpleVO simpleVO2 = (SimpleVO) it.next();
            Intrinsics.checkNotNull(simpleVO2, "");
            arrayList.add((OptionFilterVO) simpleVO2);
        }
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StockPositionInteractorMock stockPositionInteractorMock = (StockPositionInteractorMock) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listIsEnabledMessageCompanion = stockPositionInteractorMock.IsEnabledMessage.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApi + 3;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return listIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List<StockPositionTypeColumnEnum> listIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        int i4 = WakelockPlusApi + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 80 / 0;
        }
        return listIsEnabledMessage;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> Messages_gKt() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.FlutterError();
            throw null;
        }
        List<StockPositionTypeColumnEnum> listFlutterError = this.IsEnabledMessage.FlutterError();
        int i3 = Messages_gKt + 99;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return listFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPositionTypeColumnEnum>> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 61;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Single<List<StockPositionTypeColumnEnum>> singleJust = Single.just(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i4 = WakelockPlusApi + 21;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 17 / 0;
        }
        return singleJust;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<Boolean> WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(Single.just(Boolean.FALSE), "");
            throw null;
        }
        Single<Boolean> singleJust = Single.just(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(singleJust, "");
        int i3 = Messages_gKt + 7;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return singleJust;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/management/position/positiontab/domain/mock/StockPositionInteractorMock$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Random.Companion companion = Random.INSTANCE;
        if (i3 != 0) {
            return Double.valueOf(companion.nextDouble(-100.0d, 50.0d));
        }
        companion.nextDouble(-100.0d, 50.0d);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final double ICustomTabsCallbackDefault() {
        int i = 2 % 2;
        List<StockPosition> listICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listICustomTabsCallbackStubProxy, 10));
        Iterator<T> it = listICustomTabsCallbackStubProxy.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            if (!zHasNext) {
                Iterator it2 = arrayList.iterator();
                int i2 = WakelockPlusApi + 25;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                while (it2.hasNext()) {
                    dDoubleValue += ((Number) it2.next()).doubleValue();
                }
                return dDoubleValue;
            }
            Double totalPosition = ((StockPosition) it.next()).getTotalPosition();
            if (totalPosition != null) {
                int i4 = WakelockPlusApi + 1;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    totalPosition.doubleValue();
                    throw null;
                }
                dDoubleValue = totalPosition.doubleValue();
            }
            arrayList.add(Double.valueOf(dDoubleValue));
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        return false;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StockPositionInteractorMock stockPositionInteractorMock = (StockPositionInteractorMock) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(stockPositionInteractorMock, list);
        if (i3 != 0) {
            int i4 = 94 / 0;
        }
        int i5 = Messages_gKt + 45;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 49 / 0;
        }
        return singleSourceFlutterError;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Pair pair = (Pair) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtils = ColorUtils(pair);
        int i4 = Messages_gKt + 125;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return listColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final boolean IsEnabledMessageCompanion(List<StockPosition> p0) {
        return ((Boolean) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1097267409, u.IsEnabledMessageCompanion(), new Object[]{this, p0}, u.IsEnabledMessageCompanion(), 1097267413, u.IsEnabledMessageCompanion())).booleanValue();
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Maybe<List<Quote>> FlutterError(List<StockPosition> p0) {
        return (Maybe) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 251699395, u.IsEnabledMessageCompanion(), new Object[]{this, p0}, u.IsEnabledMessageCompanion(), -251699385, u.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Flowable<List<StockPosition>> IsEnabledMessage(Scheduler p0) {
        return (Flowable) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1151760336, u.IsEnabledMessageCompanion(), new Object[]{this, p0}, u.IsEnabledMessageCompanion(), 1151760344, u.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void WakelockPlusApiCodec() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Observable<StockExchangeConnectionStateResult> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return (Observable) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 1476733079, u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion(), -1476733074, u.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final boolean IsEnabledMessageCompanion(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        return i3 != 0;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private List<StockPosition> ICustomTabsCallbackStubProxy() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 51;
        Messages_gKt = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        List<StockPosition> list = this.IsEnabledMessageCompanion;
        int i4 = i2 + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final List<StockPositionTypeColumnEnum> ColorUtilsCompanion() {
        return (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 464220071, u.IsEnabledMessageCompanion(), new Object[]{this}, u.IsEnabledMessageCompanion(), -464220064, u.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final void FlutterError(String p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        int i4 = Messages_gKt + 101;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.stock.management.position.positiontab.domain.StockPositionInteractor
    public final Single<List<StockPosition>> FlutterError(List<StockCustodyResponse> p0, List<SecurityListResponse> p1) {
        return (Single) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 726160253, u.IsEnabledMessageCompanion(), new Object[]{this, p0, p1}, u.IsEnabledMessageCompanion(), -726160247, u.IsEnabledMessageCompanion());
    }

    private static double _CREATION() {
        int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
        return ((Double) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -682663059, u.IsEnabledMessageCompanion(), new Object[0], iIsEnabledMessageCompanion2, 682663061, iIsEnabledMessageCompanion)).doubleValue();
    }

    private static final List WakelockPlusApiCompanion(Function1 function1, Object obj) {
        return (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 549809247, u.IsEnabledMessageCompanion(), new Object[]{function1, obj}, u.IsEnabledMessageCompanion(), -549809244, u.IsEnabledMessageCompanion());
    }

    private static final List ToggleMessageCompanion(List list) {
        return (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1152676447, u.IsEnabledMessageCompanion(), new Object[]{list}, u.IsEnabledMessageCompanion(), 1152676456, u.IsEnabledMessageCompanion());
    }

    static {
        int i = WakelockPlusApiCompanion + 31;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            int i2 = 36 / 0;
        }
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 != 0) {
            objArr[0] = function1;
            objArr[1] = obj;
            int iIsEnabledMessageCompanion = u.IsEnabledMessageCompanion();
            obj2.hashCode();
            throw null;
        }
        objArr[0] = function1;
        objArr[1] = obj;
        int iIsEnabledMessageCompanion2 = u.IsEnabledMessageCompanion();
        List list = (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 549809247, u.IsEnabledMessageCompanion(), objArr, u.IsEnabledMessageCompanion(), -549809244, iIsEnabledMessageCompanion2);
        int i3 = WakelockPlusApi + 95;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return list;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ boolean FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        boolean zMessages_gKt = Messages_gKt(function1, obj);
        if (i3 == 0) {
            int i4 = 42 / 0;
        }
        return zMessages_gKt;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Pair pair) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(pair);
        }
        IsEnabledMessageCompanion(pair);
        throw null;
    }

    public static /* synthetic */ Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Pair pairWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i4 = Messages_gKt + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return pairWakelockPlusApi;
    }

    public static /* synthetic */ List ColorUtils(List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        List list2 = (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1152676447, u.IsEnabledMessageCompanion(), new Object[]{list}, u.IsEnabledMessageCompanion(), 1152676456, u.IsEnabledMessageCompanion());
        int i4 = Messages_gKt + 15;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return list2;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 117;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List listToggleMessage = ToggleMessage(function1, obj);
        int i4 = Messages_gKt + 73;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 66 / 0;
        }
        return listToggleMessage;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(StockPositionInteractorMock stockPositionInteractorMock, List list) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 95;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(stockPositionInteractorMock, list);
        int i4 = Messages_gKt + 19;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return listIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(Ref.BooleanRef booleanRef, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(booleanRef, z);
        int i4 = WakelockPlusApi + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ List ColorUtilsCompanion(Pair pair) {
        return (List) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), 1558048395, u.IsEnabledMessageCompanion(), new Object[]{pair}, u.IsEnabledMessageCompanion(), -1558048395, u.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 87;
        WakelockPlusApi = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            ToggleMessageCompanion(function1, obj);
            throw null;
        }
        SingleSource singleSourceToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        int i3 = Messages_gKt + 59;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            return singleSourceToggleMessageCompanion;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Pair IsEnabledMessageCompanion(StockPositionInteractorMock stockPositionInteractorMock, Long l) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Pair pairIsEnabledMessage = IsEnabledMessage(stockPositionInteractorMock, l);
        int i4 = WakelockPlusApi + 7;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return pairIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(StockPositionInteractorMock stockPositionInteractorMock, List list) {
        return (SingleSource) ColorUtilsCompanion(u.IsEnabledMessageCompanion(), -1589901165, u.IsEnabledMessageCompanion(), new Object[]{stockPositionInteractorMock, list}, u.IsEnabledMessageCompanion(), 1589901166, u.IsEnabledMessageCompanion());
    }
}
