package br.com.xpinc.stock.exchange.data.signalr;

import br.com.xpinc.mobile.commons.reporter.ReporterImpl;
import br.com.xpinc.stock.exchange.data.model.QuotePositionRequest;
import br.com.xpinc.stock.exchange.data.model.QuoteSnapshotResponse;
import br.com.xpinc.stock.exchange.data.model.SecurityListResponse;
import br.com.xpinc.stock.exchange.data.model.SignalRConnectionState;
import br.com.xpinc.stock.exchange.data.model.StockConnectionStateResult;
import br.com.xpinc.stock.exchange.data.service.ExchangeQuoteService;
import br.com.xpinc.stock.exchange.data.service.ExchangeSecurityListService;
import br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource;
import br.com.xpinc.stock.exchange.domain.extension.QuoteExtensionsKt;
import br.com.xpinc.stock.exchange.domain.model.Quote;
import br.com.xpinc.stock.exchange.domain.model.StockConnectionResult;
import br.com.xpinc.stock.exchange.model.QuoteResponse;
import br.com.xpinc.stock.exchange.model.QuoteResponseKt;
import br.com.xpinc.stock.exchange.model.SignalRConnectionExtensionKt;
import com.microsoft.signalr.Action1;
import com.microsoft.signalr.HubConnectionState;
import com.qualtrics.digital.ViewCounter;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.Maybe;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import io.reactivex.processors.PublishProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0003\u0018\u0000 B2\u00020\u0001:\u0001BBE\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u00132\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010\u001e\u001a\u00020\u00172\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0011¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010 \u001a\u00020\u001f2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0011H\u0016¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\"H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010\u001c\u001a\u00020%H\u0016¢\u0006\u0004\b\u001c\u0010&J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020(0'H\u0016¢\u0006\u0004\b\u001e\u0010)J\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020+0*H\u0016¢\u0006\u0004\b \u0010,J!\u0010#\u001a\b\u0012\u0004\u0012\u00020+0*2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00170-¢\u0006\u0004\b#\u0010.J\u000f\u0010\u0015\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u0015\u0010/J1\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00112\u0006\u0010\u0005\u001a\u00020%H\u0016¢\u0006\u0004\b\u001e\u00100J1\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00110*2\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020%¢\u0006\u0004\b\u001c\u00101J\u0015\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u00102R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010 \u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u00105R\u0014\u0010#\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u001c\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00107R\u0014\u0010\u0015\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00109R\u0014\u00106\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010:R\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00140=8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010>R\u001c\u00108\u001a\b\u0012\u0004\u0012\u00020\u00140?8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001e\u0010@R\u001e\u00103\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00118\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b \u0010@"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSourceImpl;", "Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSource;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "p0", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "p1", "Lio/reactivex/Scheduler;", "p2", "p3", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "p4", "Ljava/util/Locale;", "p5", "Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;", "p6", "<init>", "(Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;Lio/reactivex/Scheduler;Lio/reactivex/Scheduler;Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;Ljava/util/Locale;Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;)V", "", "Lbr/com/xpinc/stock/exchange/data/model/SecurityListResponse;", "Lio/reactivex/Maybe;", "Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "IsEnabledMessage", "(Ljava/util/List;)Lio/reactivex/Maybe;", "", "WakelockPlusApi", "()V", "Messages_gKt", "", "ColorUtilsCompanion", "(Ljava/util/List;)V", "FlutterError", "Lio/reactivex/Completable;", "ColorUtils", "(Ljava/util/List;)Lio/reactivex/Completable;", "Lio/reactivex/Flowable;", "IsEnabledMessageCompanion", "()Lio/reactivex/Flowable;", "", "()Z", "Lio/reactivex/Observable;", "Lbr/com/xpinc/stock/exchange/data/model/StockConnectionStateResult;", "()Lio/reactivex/Observable;", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/exchange/domain/model/StockConnectionResult;", "()Lio/reactivex/Single;", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Lio/reactivex/Single;", "()Lio/reactivex/Completable;", "(Ljava/util/List;Z)Lio/reactivex/Maybe;", "(Ljava/util/List;Z)Lio/reactivex/Single;", "(Lbr/com/xpinc/stock/exchange/domain/model/Quote;)Lbr/com/xpinc/stock/exchange/domain/model/Quote;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeSecurityListService;", "Lbr/com/xpinc/stock/exchange/data/service/ExchangeQuoteService;", "ToggleMessageCompanion", "Lio/reactivex/Scheduler;", "ToggleMessage", "Lbr/com/xpinc/stock/exchange/data/signalr/SignalRConnectManager;", "Ljava/util/Locale;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lbr/com/xpinc/mobile/commons/reporter/ReporterImpl;", "Lio/reactivex/processors/PublishProcessor;", "Lio/reactivex/processors/PublishProcessor;", "", "Ljava/util/List;", "ArtificialStackFrames", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ExchangeQuoteSignalRDataSourceImpl implements ExchangeQuoteSignalRDataSource {
    private static int ArtificialStackFrames = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 1;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public List<String> ArtificialStackFrames;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public PublishProcessor<Quote> WakelockPlusApi;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public List<Quote> ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public List<SecurityListResponse> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SignalRConnectManager IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Locale ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final Scheduler ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Scheduler IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final ExchangeQuoteService ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final ExchangeSecurityListService FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final ReporterImpl Messages_gKt;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i5 | i6);
        int i8 = i3 | i7;
        int i9 = (~(i6 | (~i3))) | i5;
        int i10 = i5 + i3 + i + ((-1932811043) * i2) + (1521317780 * i4);
        int i11 = i10 * i10;
        int i12 = ((i5 * (-919556932)) - 154402816) + ((-919556932) * i3) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i) + ((-2098724864) * i2) + ((-1398800384) * i4) + ((-1444151296) * i11);
        int i13 = (i5 * 1794637580) + 2133191799 + (i3 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i * 1794637741) + (i2 * (-1844343719)) + (i4 * (-1188939004)) + (i11 * (-394526720));
        switch (i12 + (i13 * i13 * 821297152)) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                return IsEnabledMessage(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return WakelockPlusApiCompanion(objArr);
            case 6:
                return Messages_gKt(objArr);
            case 7:
                return ToggleMessage(objArr);
            case 8:
                Function1 function1 = (Function1) objArr[0];
                Object obj = objArr[1];
                int i14 = 2 % 2;
                int i15 = ArtificialStackFrames + 37;
                WakelockPlusApiCompanioncodec2 = i15 % 128;
                int i16 = i15 % 2;
                Quote quoteWakelockPlusApiCompanionExternalSyntheticLambda1 = WakelockPlusApiCompanionExternalSyntheticLambda1(function1, obj);
                int i17 = ArtificialStackFrames + 61;
                WakelockPlusApiCompanioncodec2 = i17 % 128;
                int i18 = i17 % 2;
                return quoteWakelockPlusApiCompanionExternalSyntheticLambda1;
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                return WakelockPlusApi(objArr);
            case 11:
                return ArtificialStackFrames(objArr);
            default:
                return ColorUtilsCompanion(objArr);
        }
    }

    @Inject
    public ExchangeQuoteSignalRDataSourceImpl(ExchangeSecurityListService exchangeSecurityListService, ExchangeQuoteService exchangeQuoteService, @Named(IsEnabledMessage = "MainScheduler") Scheduler scheduler, @Named(IsEnabledMessage = "IOScheduler") Scheduler scheduler2, SignalRConnectManager signalRConnectManager, Locale locale, ReporterImpl reporterImpl) {
        Intrinsics.checkNotNullParameter(exchangeSecurityListService, "");
        Intrinsics.checkNotNullParameter(exchangeQuoteService, "");
        Intrinsics.checkNotNullParameter(scheduler, "");
        Intrinsics.checkNotNullParameter(scheduler2, "");
        Intrinsics.checkNotNullParameter(signalRConnectManager, "");
        Intrinsics.checkNotNullParameter(locale, "");
        Intrinsics.checkNotNullParameter(reporterImpl, "");
        this.FlutterError = exchangeSecurityListService;
        this.ColorUtils = exchangeQuoteService;
        this.IsEnabledMessageCompanion = scheduler;
        this.ColorUtilsCompanion = scheduler2;
        this.IsEnabledMessage = signalRConnectManager;
        this.ToggleMessageCompanion = locale;
        this.Messages_gKt = reporterImpl;
        PublishProcessor<Quote> publishProcessorFlutterError = PublishProcessor.FlutterError();
        Intrinsics.checkNotNullExpressionValue(publishProcessorFlutterError, "");
        this.WakelockPlusApi = publishProcessorFlutterError;
        this.ToggleMessage = new ArrayList();
        this.ArtificialStackFrames = CollectionsKt.emptyList();
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Maybe<List<Quote>> IsEnabledMessage(List<SecurityListResponse> p0) {
        ArrayList arrayListEmptyList;
        int i = 2 % 2;
        if (p0 != null) {
            List<SecurityListResponse> list = p0;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            int i2 = WakelockPlusApiCompanioncodec2 + 35;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            while (it.hasNext()) {
                int i4 = WakelockPlusApiCompanioncodec2 + 43;
                ArtificialStackFrames = i4 % 128;
                int i5 = i4 % 2;
                String stock = ((SecurityListResponse) it.next()).getStock();
                if (stock == null) {
                    stock = "";
                }
                arrayList.add(stock);
                int i6 = ArtificialStackFrames + 49;
                WakelockPlusApiCompanioncodec2 = i6 % 128;
                int i7 = i6 % 2;
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        this.ArtificialStackFrames = arrayListEmptyList;
        this.WakelockPlusApiCompanion = p0;
        Messages_gKt();
        Maybe<List<Quote>> maybeJust = Maybe.just(CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(maybeJust, "");
        return maybeJust;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        r3 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r3;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final void IsEnabledMessage(br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl r6, br.com.xpinc.stock.exchange.model.QuoteResponse r7) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 37
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L7b
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            io.reactivex.processors.PublishProcessor<br.com.xpinc.stock.exchange.domain.model.Quote> r1 = r6.WakelockPlusApi
            if (r7 == 0) goto L77
            int r2 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 39
            int r4 = r2 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames = r4
            int r2 = r2 % r0
            if (r2 == 0) goto L71
            java.util.List<br.com.xpinc.stock.exchange.data.model.SecurityListResponse> r0 = r6.WakelockPlusApiCompanion
            if (r0 == 0) goto L6a
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L2d:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L68
            int r2 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r2 = r2 + 73
            int r4 = r2 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames = r4
            int r2 = r2 % 2
            if (r2 == 0) goto L56
            java.lang.Object r2 = r0.next()
            r4 = r2
            br.com.xpinc.stock.exchange.data.model.SecurityListResponse r4 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r4
            java.lang.String r4 = r4.getStock()
            java.lang.String r5 = r7.getSymbol()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L2d
            r3 = r2
            goto L68
        L56:
            java.lang.Object r6 = r0.next()
            br.com.xpinc.stock.exchange.data.model.SecurityListResponse r6 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r6
            java.lang.String r6 = r6.getStock()
            java.lang.String r7 = r7.getSymbol()
            kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            throw r3
        L68:
            br.com.xpinc.stock.exchange.data.model.SecurityListResponse r3 = (br.com.xpinc.stock.exchange.data.model.SecurityListResponse) r3
        L6a:
            java.util.Locale r6 = r6.ToggleMessageCompanion
            br.com.xpinc.stock.exchange.domain.model.Quote r3 = br.com.xpinc.stock.exchange.model.QuoteResponseKt.IsEnabledMessageCompanion(r7, r3, r6)
            goto L77
        L71:
            java.util.List<br.com.xpinc.stock.exchange.data.model.SecurityListResponse> r6 = r6.WakelockPlusApiCompanion
            r3.hashCode()
            throw r3
        L77:
            r1.onNext(r3)
            return
        L7b:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r2)
            io.reactivex.processors.PublishProcessor<br.com.xpinc.stock.exchange.domain.model.Quote> r6 = r6.WakelockPlusApi
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessage(br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl, br.com.xpinc.stock.exchange.model.QuoteResponse):void");
    }

    private void WakelockPlusApi() {
        int i = 2 % 2;
        try {
            this.IsEnabledMessage.ColorUtils().on("QuoteUpdate", new Action1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda10
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // com.microsoft.signalr.Action1
                public final void invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 85;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessageCompanion(this.FlutterError, (QuoteResponse) obj);
                    int i5 = IsEnabledMessage + 3;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }
            }, QuoteResponse.class);
            this.IsEnabledMessage.ColorUtils().invoke("SubscribeQuotes", this.ArtificialStackFrames);
            int i2 = ArtificialStackFrames + 95;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception e) {
            this.Messages_gKt.FlutterError(e);
        }
    }

    private static final Unit IsEnabledMessage(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
            exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi();
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void Messages_gKt() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 61;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        if (this.IsEnabledMessage.ColorUtils().getConnectionState() == HubConnectionState.DISCONNECTED) {
            return;
        }
        WakelockPlusApi();
        int i4 = ArtificialStackFrames + 123;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void FlutterError(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, QuoteResponse quoteResponse) {
        Iterator it;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        PublishProcessor<Quote> publishProcessor = exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi;
        Quote quoteIsEnabledMessageCompanion = null;
        Object obj = null;
        SecurityListResponse securityListResponse = null;
        if (quoteResponse != null) {
            List<SecurityListResponse> list = exchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanion;
            if (list != null) {
                int i2 = ArtificialStackFrames + 49;
                WakelockPlusApiCompanioncodec2 = i2 % 128;
                if (i2 % 2 != 0) {
                    it = list.iterator();
                    int i3 = 12 / 0;
                } else {
                    it = list.iterator();
                }
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i4 = WakelockPlusApiCompanioncodec2 + 45;
                    ArtificialStackFrames = i4 % 128;
                    int i5 = i4 % 2;
                    Object next = it.next();
                    if (Intrinsics.areEqual(((SecurityListResponse) next).getStock(), quoteResponse.getSymbol())) {
                        obj = next;
                        break;
                    }
                }
                securityListResponse = (SecurityListResponse) obj;
            }
            quoteIsEnabledMessageCompanion = QuoteResponseKt.IsEnabledMessageCompanion(quoteResponse, securityListResponse, exchangeQuoteSignalRDataSourceImpl.ToggleMessageCompanion);
        }
        publishProcessor.onNext(quoteIsEnabledMessageCompanion);
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        final ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        List list = (List) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        QuotePositionRequest quotePositionRequest = new QuotePositionRequest(list, false);
        try {
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().on("QuoteUpdate", new Action1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // com.microsoft.signalr.Action1
                public final void invoke(Object obj) {
                    int i2 = 2 % 2;
                    int i3 = FlutterError + 51;
                    IsEnabledMessage = i3 % 128;
                    int i4 = i3 % 2;
                    ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessageCompanion, (QuoteResponse) obj}, ViewCounter.IsEnabledMessageCompanion(), -586968382, ViewCounter.IsEnabledMessageCompanion(), 586968387, ViewCounter.IsEnabledMessageCompanion());
                    int i5 = IsEnabledMessage + 109;
                    FlutterError = i5 % 128;
                    int i6 = i5 % 2;
                }
            }, QuoteResponse.class);
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().invoke("SubscribeQuoteBySymbols", quotePositionRequest);
            int i2 = WakelockPlusApiCompanioncodec2 + 111;
            ArtificialStackFrames = i2 % 128;
            int i3 = i2 % 2;
            return null;
        } catch (Exception e) {
            exchangeQuoteSignalRDataSourceImpl.Messages_gKt.FlutterError(e);
            return null;
        }
    }

    private static final Unit ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl, list}, ViewCounter.IsEnabledMessageCompanion(), 228024477, ViewCounter.IsEnabledMessageCompanion(), -228024475, ViewCounter.IsEnabledMessageCompanion());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanioncodec2 + 97;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private void FlutterError(final List<String> p0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 51;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ExchangeQuoteSignalRDataSource.DefaultImpls.FlutterError(this);
        this.ArtificialStackFrames = p0;
        if (this.IsEnabledMessage.ColorUtils().getConnectionState() != HubConnectionState.DISCONNECTED) {
            ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0}, ViewCounter.IsEnabledMessageCompanion(), 228024477, ViewCounter.IsEnabledMessageCompanion(), -228024475, ViewCounter.IsEnabledMessageCompanion());
            return;
        }
        int i4 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Completable ColorUtils(final List<String> p0) {
        int i = 2 % 2;
        Completable completableFromCallable = Completable.fromCallable(new Callable() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda13
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 71;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Object objIsEnabledMessageCompanion = ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtils, p0);
                int i5 = IsEnabledMessage + 65;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return objIsEnabledMessageCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableFromCallable, "");
        int i2 = ArtificialStackFrames + 83;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return completableFromCallable;
    }

    private static final Object ColorUtils(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list) {
        Unit unit;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 43;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        try {
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().invoke("UnsubscribeQuotes", list);
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().remove("QuoteUpdate");
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().remove("SubscribeQuotes");
            exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().remove("QuotesSnapshot");
            unit = Unit.INSTANCE;
        } catch (Exception e) {
            exchangeQuoteSignalRDataSourceImpl.Messages_gKt.FlutterError(e);
            unit = Unit.INSTANCE;
        }
        int i4 = ArtificialStackFrames + 77;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Quote WakelockPlusApiCompanionExternalSyntheticLambda1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Quote quote = (Quote) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 31;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return quote;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Flowable<Quote> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        Flowable<Quote> flowableOnBackpressureLatest = this.WakelockPlusApi.onBackpressureLatest();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Quote quoteIsEnabledMessage = ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessage(this.ColorUtils, (Quote) obj);
                int i5 = FlutterError + 95;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return quoteIsEnabledMessage;
                }
                throw null;
            }
        };
        Flowable map = flowableOnBackpressureLatest.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    throw null;
                }
                Quote quote = (Quote) ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), -1540311629, ViewCounter.IsEnabledMessageCompanion(), 1540311637, ViewCounter.IsEnabledMessageCompanion());
                int i4 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return quote;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        Quote quote = (Quote) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Quote quoteFlutterError = exchangeQuoteSignalRDataSourceImpl.FlutterError(quote);
        int i4 = WakelockPlusApiCompanioncodec2 + 33;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 98 / 0;
        }
        return quoteFlutterError;
    }

    private static /* synthetic */ Object ArtificialStackFrames(Object[] objArr) {
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 27;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 59;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zIsEnabledMessageCompanion);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (StockConnectionStateResult) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Observable<StockConnectionStateResult> FlutterError() {
        int i = 2 % 2;
        Observable<SignalRConnectionState> observableIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda22
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 13;
                FlutterError = i3 % 128;
                SignalRConnectionState signalRConnectionState = (SignalRConnectionState) obj;
                if (i3 % 2 == 0) {
                    return ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(signalRConnectionState);
                }
                ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(signalRConnectionState);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Observable map = observableIsEnabledMessage.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda23
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 101;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockConnectionStateResult stockConnectionStateResultColorUtils = ExchangeQuoteSignalRDataSourceImpl.ColorUtils(function1, obj);
                int i5 = ColorUtilsCompanion + 95;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 50 / 0;
                }
                return stockConnectionStateResultColorUtils;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        return map;
    }

    private static final StockConnectionStateResult ColorUtils(SignalRConnectionState signalRConnectionState) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(signalRConnectionState, "");
        StockConnectionStateResult stockConnectionStateResultIsEnabledMessageCompanion = SignalRConnectionExtensionKt.IsEnabledMessageCompanion(signalRConnectionState);
        int i4 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return stockConnectionStateResultIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Single<StockConnectionResult> ColorUtils() {
        int i = 2 % 2;
        Single<StockConnectionResult> single = this.IsEnabledMessage.FlutterError().toSingle(new Callable() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                StockConnectionResult stockConnectionResultFlutterError = ExchangeQuoteSignalRDataSourceImpl.FlutterError(this.ColorUtils);
                int i5 = ColorUtilsCompanion + 51;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 51 / 0;
                }
                return stockConnectionResultFlutterError;
            }
        });
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return single;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        StockConnectionResult stockConnectionResult = new StockConnectionResult(null, exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.IsEnabledMessageCompanion(), null, 5, null);
        int i2 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return stockConnectionResult;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        final Function0 function0 = (Function0) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        Single single = exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.FlutterError().toSingle(new Callable() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda11
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StockConnectionResult stockConnectionResultColorUtilsCompanion = ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(this.IsEnabledMessageCompanion, function0);
                int i5 = IsEnabledMessage + 23;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return stockConnectionResultColorUtilsCompanion;
            }
        });
        Intrinsics.checkNotNullExpressionValue(single, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 119;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return single;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final br.com.xpinc.stock.exchange.domain.model.StockConnectionResult ColorUtils(br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl r9, kotlin.jvm.functions.Function0 r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r1 = r1 + 57
            int r2 = r1 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames = r2
            int r1 = r1 % r0
            r2 = 1
            java.lang.String r3 = ""
            if (r1 != 0) goto L25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager r1 = r9.IsEnabledMessage
            boolean r1 = r1.IsEnabledMessageCompanion()
            r3 = 90
            int r3 = r3 / 0
            r1 = r1 ^ r2
            if (r1 == r2) goto L49
            goto L34
        L25:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r3)
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager r1 = r9.IsEnabledMessage
            boolean r1 = r1.IsEnabledMessageCompanion()
            if (r1 == r2) goto L34
            goto L49
        L34:
            int r1 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames
            int r1 = r1 + 51
            int r3 = r1 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2 = r3
            int r1 = r1 % r0
            r10.invoke()
            int r10 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2
            int r10 = r10 + 89
            int r1 = r10 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames = r1
            int r10 = r10 % r0
        L49:
            br.com.xpinc.stock.exchange.domain.model.StockConnectionResult r10 = new br.com.xpinc.stock.exchange.domain.model.StockConnectionResult
            r4 = 0
            br.com.xpinc.stock.exchange.data.signalr.SignalRConnectManager r9 = r9.IsEnabledMessage
            boolean r5 = r9.IsEnabledMessageCompanion()
            r6 = 0
            r7 = 5
            r8 = 0
            r3 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            int r9 = br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ArtificialStackFrames
            int r9 = r9 + r2
            int r1 = r9 % 128
            br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanioncodec2 = r1
            int r9 = r9 % r0
            if (r9 != 0) goto L64
            return r10
        L64:
            r9 = 0
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ColorUtils(br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl, kotlin.jvm.functions.Function0):br.com.xpinc.stock.exchange.domain.model.StockConnectionResult");
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Completable IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Completable completableColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanioncodec2 + 69;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return completableColorUtilsCompanion;
    }

    private static final SingleSource ICustomTabsCallback(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final Maybe<List<Quote>> FlutterError(List<String> p0, final boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<List<SecurityListResponse>>> singleColorUtils = this.FlutterError.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda14
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 113;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(this.ColorUtilsCompanion, p1, (Response) obj);
                int i5 = ColorUtils + 69;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Maybe<List<Quote>> maybe = singleColorUtils.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda15
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 == 0) {
                    return ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanion(function12, obj);
                }
                ExchangeQuoteSignalRDataSourceImpl.WakelockPlusApiCompanion(function12, obj);
                throw null;
            }
        }).toMaybe();
        Intrinsics.checkNotNullExpressionValue(maybe, "");
        int i2 = WakelockPlusApiCompanioncodec2 + 67;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 57 / 0;
        }
        return maybe;
    }

    private static final SingleSource IsEnabledMessage(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, boolean z, Response response) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 47;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(response, "");
        Single single = (Single) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl, (List) response.body, Boolean.valueOf(z)}, ViewCounter.IsEnabledMessageCompanion(), 1955462244, ViewCounter.IsEnabledMessageCompanion(), -1955462235, ViewCounter.IsEnabledMessageCompanion());
        int i4 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return single;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        ArrayList arrayListEmptyList;
        final ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        final List list = (List) objArr[1];
        final boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        ExchangeQuoteService exchangeQuoteService = exchangeQuoteSignalRDataSourceImpl.ColorUtils;
        if (list != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            int i4 = ArtificialStackFrames + 53;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            while (!(!it.hasNext())) {
                String stock = ((SecurityListResponse) it.next()).getStock();
                if (stock == null) {
                    int i6 = ArtificialStackFrames + 113;
                    WakelockPlusApiCompanioncodec2 = i6 % 128;
                    if (i6 % 2 != 0) {
                        throw null;
                    }
                    stock = "";
                }
                arrayList.add(stock);
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        Single<Response<List<QuoteSnapshotResponse>>> singleSubscribeOn = exchangeQuoteService.ColorUtils(arrayListEmptyList).observeOn(exchangeQuoteSignalRDataSourceImpl.IsEnabledMessageCompanion).subscribeOn(exchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda17
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessageCompanion + 13;
                ColorUtilsCompanion = i8 % 128;
                int i9 = i8 % 2;
                SingleSource singleSource = (SingleSource) ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{Boolean.valueOf(zBooleanValue), list, exchangeQuoteSignalRDataSourceImpl, (Response) obj}, ViewCounter.IsEnabledMessageCompanion(), -1446684195, ViewCounter.IsEnabledMessageCompanion(), 1446684201, ViewCounter.IsEnabledMessageCompanion());
                int i10 = IsEnabledMessageCompanion + 87;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 != 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        SingleSource singleSourceFlatMap = singleSubscribeOn.flatMap(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda18
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i7 = 2 % 2;
                int i8 = IsEnabledMessage + 41;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                SingleSource singleSourceFlutterError = ExchangeQuoteSignalRDataSourceImpl.FlutterError(function1, obj);
                int i10 = IsEnabledMessage + 19;
                FlutterError = i10 % 128;
                if (i10 % 2 == 0) {
                    return singleSourceFlutterError;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleSourceFlatMap, "");
        return singleSourceFlatMap;
    }

    private static final SingleSource WakelockPlusApi(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 115;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSource;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource ColorUtils(boolean r16, java.util.List r17, br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl r18, retrofit2.Response r19) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl.ColorUtils(boolean, java.util.List, br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl, retrofit2.Response):io.reactivex.SingleSource");
    }

    private Quote FlutterError(Quote p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Double value = p0.getValue();
        if (value != null) {
            p0.setValueString(QuoteExtensionsKt.IsEnabledMessage(p0, value.doubleValue(), this.ToggleMessageCompanion));
        }
        Double lowValue = p0.getLowValue();
        if (lowValue != null) {
            p0.setLowValueString(QuoteExtensionsKt.IsEnabledMessage(p0, lowValue.doubleValue(), this.ToggleMessageCompanion));
        }
        Double highValue = p0.getHighValue();
        if (highValue != null) {
            int i2 = ArtificialStackFrames + 23;
            WakelockPlusApiCompanioncodec2 = i2 % 128;
            if (i2 % 2 != 0) {
                p0.setHighValueString(QuoteExtensionsKt.IsEnabledMessage(p0, highValue.doubleValue(), this.ToggleMessageCompanion));
                throw null;
            }
            p0.setHighValueString(QuoteExtensionsKt.IsEnabledMessage(p0, highValue.doubleValue(), this.ToggleMessageCompanion));
        }
        Double opening = p0.getOpening();
        if (opening != null) {
            p0.setOpeningString(QuoteExtensionsKt.IsEnabledMessage(p0, opening.doubleValue(), this.ToggleMessageCompanion));
        }
        Double previousClosing = p0.getPreviousClosing();
        if (previousClosing != null) {
            p0.setPreviousClosingString(QuoteExtensionsKt.IsEnabledMessage(p0, previousClosing.doubleValue(), this.ToggleMessageCompanion));
        }
        Double vWap = p0.getVWap();
        if (vWap != null) {
            p0.setVWapString(QuoteExtensionsKt.IsEnabledMessage(p0, vWap.doubleValue(), this.ToggleMessageCompanion));
            int i3 = WakelockPlusApiCompanioncodec2 + 75;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
        }
        Double bestBuyValue = p0.getBestBuyValue();
        if (bestBuyValue != null) {
            int i5 = ArtificialStackFrames + 83;
            WakelockPlusApiCompanioncodec2 = i5 % 128;
            int i6 = i5 % 2;
            p0.setBestBuyValueString(QuoteExtensionsKt.IsEnabledMessage(p0, bestBuyValue.doubleValue(), this.ToggleMessageCompanion));
        }
        Double bestSellValue = p0.getBestSellValue();
        if (bestSellValue != null) {
            int i7 = ArtificialStackFrames + 73;
            WakelockPlusApiCompanioncodec2 = i7 % 128;
            int i8 = i7 % 2;
            p0.setBestSellValueString(QuoteExtensionsKt.IsEnabledMessage(p0, bestSellValue.doubleValue(), this.ToggleMessageCompanion));
            int i9 = ArtificialStackFrames + 47;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
        }
        return p0;
    }

    private static final void ArtificialStackFrames(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 57;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i4 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtils(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 33;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
            ReporterImpl reporterImpl = exchangeQuoteSignalRDataSourceImpl.Messages_gKt;
            Intrinsics.checkNotNull(th);
            reporterImpl.FlutterError(th);
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        ReporterImpl reporterImpl2 = exchangeQuoteSignalRDataSourceImpl.Messages_gKt;
        Intrinsics.checkNotNull(th);
        reporterImpl2.FlutterError(th);
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanioncodec2 + 15;
        ArtificialStackFrames = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 91 / 0;
        }
        return unit2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 5;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Flowable flowable = (Flowable) function1.invoke(obj);
        int i4 = WakelockPlusApiCompanioncodec2 + 5;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 96 / 0;
        }
        return flowable;
    }

    private static final void ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list, QuoteResponse quoteResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 41;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        Object objIsEnabledMessageCompanion = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(list, "");
            PublishProcessor<Quote> publishProcessor = exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi;
            objIsEnabledMessageCompanion.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        PublishProcessor<Quote> publishProcessor2 = exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi;
        if (quoteResponse != null) {
            Iterator it = list.iterator();
            int i3 = WakelockPlusApiCompanioncodec2 + 59;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((SecurityListResponse) next).getStock(), quoteResponse.getSymbol())) {
                    objIsEnabledMessageCompanion = next;
                    break;
                }
            }
            objIsEnabledMessageCompanion = QuoteResponseKt.IsEnabledMessageCompanion(quoteResponse, (SecurityListResponse) objIsEnabledMessageCompanion, exchangeQuoteSignalRDataSourceImpl.ToggleMessageCompanion);
        }
        publishProcessor2.onNext((Quote) objIsEnabledMessageCompanion);
    }

    private static final Flowable ColorUtils(final ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, final List list, Completable completable) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(completable, "");
        exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().on("QuoteUpdate", new Action1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda19
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // com.microsoft.signalr.Action1
            public final void invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessage(this.ColorUtilsCompanion, list, (QuoteResponse) obj);
                int i5 = ColorUtils + 77;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        }, QuoteResponse.class);
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        int i2 = ArtificialStackFrames + 105;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 3 % 4;
        }
        while (it.hasNext()) {
            int i4 = ArtificialStackFrames + 75;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
            String stock = ((SecurityListResponse) it.next()).getStock();
            if (stock == null) {
                int i6 = WakelockPlusApiCompanioncodec2 + 31;
                ArtificialStackFrames = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 26 / 0;
                }
                stock = "";
            }
            arrayList.add(stock);
        }
        exchangeQuoteSignalRDataSourceImpl.IsEnabledMessage.ColorUtils().invoke("SubscribeQuotes", arrayList);
        Flowable<Quote> flowableOnBackpressureLatest = exchangeQuoteSignalRDataSourceImpl.WakelockPlusApi.onBackpressureLatest();
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda20
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 87;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                Quote quoteIsEnabledMessageCompanion = ExchangeQuoteSignalRDataSourceImpl.IsEnabledMessageCompanion(this.ColorUtilsCompanion, (Quote) obj);
                if (i10 == 0) {
                    int i11 = 35 / 0;
                }
                return quoteIsEnabledMessageCompanion;
            }
        };
        return flowableOnBackpressureLatest.map(new Function() { // from class: br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSourceImpl$$ExternalSyntheticLambda21
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i8 = 2 % 2;
                int i9 = ColorUtilsCompanion + 119;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                Quote quoteColorUtilsCompanion = ExchangeQuoteSignalRDataSourceImpl.ColorUtilsCompanion(function1, obj);
                int i11 = FlutterError + 69;
                ColorUtilsCompanion = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = 4 / 0;
                }
                return quoteColorUtilsCompanion;
            }
        });
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Quote quote = (Quote) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 73;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return quote;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    private static final Quote FlutterError(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 21;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
            Intrinsics.checkNotNullParameter(quote, "");
            exchangeQuoteSignalRDataSourceImpl.FlutterError(quote);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(exchangeQuoteSignalRDataSourceImpl, "");
        Intrinsics.checkNotNullParameter(quote, "");
        Quote quoteFlutterError = exchangeQuoteSignalRDataSourceImpl.FlutterError(quote);
        int i3 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 28 / 0;
        }
        return quoteFlutterError;
    }

    private static final CompletableSource ToggleMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        CompletableSource completableSource = (CompletableSource) function1.invoke(obj);
        int i4 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return completableSource;
    }

    private static final CompletableSource IsEnabledMessage(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 15;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stockConnectionResult, "");
            stockConnectionResult.getConnected();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stockConnectionResult, "");
        Completable completableComplete = stockConnectionResult.getConnected() ? Completable.complete() : Completable.error(new TimeoutException());
        int i3 = ArtificialStackFrames + 59;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 78 / 0;
        }
        return completableComplete;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/exchange/data/signalr/ExchangeQuoteSignalRDataSourceImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        List list = (List) objArr[1];
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[2];
        Response response = (Response) objArr[3];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 39;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(zBooleanValue, list, exchangeQuoteSignalRDataSourceImpl, response);
        }
        ColorUtils(zBooleanValue, list, exchangeQuoteSignalRDataSourceImpl, response);
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl = (ExchangeQuoteSignalRDataSourceImpl) objArr[0];
        QuoteResponse quoteResponse = (QuoteResponse) objArr[1];
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 119;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FlutterError(exchangeQuoteSignalRDataSourceImpl, quoteResponse);
        if (i3 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.exchange.data.signalr.ExchangeQuoteSignalRDataSource
    public final boolean ColorUtilsCompanion() {
        return ((Boolean) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this}, ViewCounter.IsEnabledMessageCompanion(), 1222101391, ViewCounter.IsEnabledMessageCompanion(), -1222101380, ViewCounter.IsEnabledMessageCompanion())).booleanValue();
    }

    private void ColorUtilsCompanion(List<String> p0) {
        ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0}, ViewCounter.IsEnabledMessageCompanion(), 228024477, ViewCounter.IsEnabledMessageCompanion(), -228024475, ViewCounter.IsEnabledMessageCompanion());
    }

    private Single<List<Quote>> ColorUtilsCompanion(List<SecurityListResponse> p0, boolean p1) {
        return (Single) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0, Boolean.valueOf(p1)}, ViewCounter.IsEnabledMessageCompanion(), 1955462244, ViewCounter.IsEnabledMessageCompanion(), -1955462235, ViewCounter.IsEnabledMessageCompanion());
    }

    private Single<StockConnectionResult> IsEnabledMessageCompanion(Function0<Unit> p0) {
        return (Single) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{this, p0}, ViewCounter.IsEnabledMessageCompanion(), -560265850, ViewCounter.IsEnabledMessageCompanion(), 560265851, ViewCounter.IsEnabledMessageCompanion());
    }

    private static final Flowable WakelockPlusApiCompanioncodec2(Function1 function1, Object obj) {
        return (Flowable) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1818346343, ViewCounter.IsEnabledMessageCompanion(), -1818346339, ViewCounter.IsEnabledMessageCompanion());
    }

    private static final Quote WakelockPlusApiCodec(Function1 function1, Object obj) {
        return (Quote) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1452816925, ViewCounter.IsEnabledMessageCompanion(), -1452816925, ViewCounter.IsEnabledMessageCompanion());
    }

    private static final Quote ColorUtils(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Quote quote) {
        return (Quote) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl, quote}, ViewCounter.IsEnabledMessageCompanion(), -2136050645, ViewCounter.IsEnabledMessageCompanion(), 2136050652, ViewCounter.IsEnabledMessageCompanion());
    }

    private static final StockConnectionStateResult WakelockPlusApiCompanionExternalSyntheticLambda0(Function1 function1, Object obj) {
        return (StockConnectionStateResult) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1770137095, ViewCounter.IsEnabledMessageCompanion(), -1770137092, ViewCounter.IsEnabledMessageCompanion());
    }

    private static final StockConnectionResult ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl) {
        return (StockConnectionResult) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl}, ViewCounter.IsEnabledMessageCompanion(), 1631048187, ViewCounter.IsEnabledMessageCompanion(), -1631048177, ViewCounter.IsEnabledMessageCompanion());
    }

    static {
        int i = WakelockPlusApiCodec + 77;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ StockConnectionResult FlutterError(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 43;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return (StockConnectionResult) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl}, ViewCounter.IsEnabledMessageCompanion(), 1631048187, ViewCounter.IsEnabledMessageCompanion(), -1631048177, ViewCounter.IsEnabledMessageCompanion());
        }
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 5;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(exchangeQuoteSignalRDataSourceImpl);
        int i4 = WakelockPlusApiCompanioncodec2 + 111;
        ArtificialStackFrames = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 67 / 0;
        }
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ StockConnectionResult ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Function0 function0) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 29;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        StockConnectionResult stockConnectionResultColorUtils = ColorUtils(exchangeQuoteSignalRDataSourceImpl, function0);
        int i4 = ArtificialStackFrames + 1;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return stockConnectionResultColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, boolean z, Response response) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 9;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(exchangeQuoteSignalRDataSourceImpl, z, response);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(exchangeQuoteSignalRDataSourceImpl, z, response);
        int i3 = ArtificialStackFrames + 35;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceIsEnabledMessage;
    }

    public static /* synthetic */ SingleSource WakelockPlusApiCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 11;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceICustomTabsCallback = ICustomTabsCallback(function1, obj);
        if (i3 != 0) {
            int i4 = 56 / 0;
        }
        int i5 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return singleSourceICustomTabsCallback;
        }
        throw null;
    }

    public static /* synthetic */ Quote IsEnabledMessageCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 125;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Quote quoteFlutterError = FlutterError(exchangeQuoteSignalRDataSourceImpl, quote);
        int i4 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return quoteFlutterError;
        }
        throw null;
    }

    public static /* synthetic */ Flowable ToggleMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 103;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Flowable flowable = (Flowable) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1818346343, ViewCounter.IsEnabledMessageCompanion(), -1818346339, ViewCounter.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return flowable;
    }

    public static /* synthetic */ Unit FlutterError(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 87;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(exchangeQuoteSignalRDataSourceImpl, list);
        int i4 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ Object IsEnabledMessageCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 25;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Object objColorUtils = ColorUtils(exchangeQuoteSignalRDataSourceImpl, list);
        int i4 = ArtificialStackFrames + 13;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return objColorUtils;
    }

    public static /* synthetic */ CompletableSource Messages_gKt(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceToggleMessageCompanion = ToggleMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        int i5 = ArtificialStackFrames + 17;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 == 0) {
            return completableSourceToggleMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ StockConnectionStateResult ColorUtilsCompanion(SignalRConnectionState signalRConnectionState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 117;
        ArtificialStackFrames = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils(signalRConnectionState);
            obj.hashCode();
            throw null;
        }
        StockConnectionStateResult stockConnectionStateResultColorUtils = ColorUtils(signalRConnectionState);
        int i3 = ArtificialStackFrames + 95;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            return stockConnectionStateResultColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ StockConnectionStateResult ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 107;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 == 0) {
            return (StockConnectionStateResult) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1770137095, ViewCounter.IsEnabledMessageCompanion(), -1770137092, ViewCounter.IsEnabledMessageCompanion());
        }
        Object[] objArr = {function1, obj};
        int i3 = 88 / 0;
        return (StockConnectionStateResult) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), objArr, ViewCounter.IsEnabledMessageCompanion(), 1770137095, ViewCounter.IsEnabledMessageCompanion(), -1770137092, ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Quote ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 49;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        Quote quote = (Quote) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), 1452816925, ViewCounter.IsEnabledMessageCompanion(), -1452816925, ViewCounter.IsEnabledMessageCompanion());
        int i4 = ArtificialStackFrames + 75;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        if (i4 % 2 == 0) {
            return quote;
        }
        throw null;
    }

    public static /* synthetic */ void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 45;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ArtificialStackFrames(function1, obj);
        int i4 = ArtificialStackFrames + 69;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(boolean z, List list, ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Response response) {
        return (SingleSource) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{Boolean.valueOf(z), list, exchangeQuoteSignalRDataSourceImpl, response}, ViewCounter.IsEnabledMessageCompanion(), -1446684195, ViewCounter.IsEnabledMessageCompanion(), 1446684201, ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ CompletableSource ColorUtils(StockConnectionResult stockConnectionResult) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 53;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        CompletableSource completableSourceIsEnabledMessage = IsEnabledMessage(stockConnectionResult);
        int i4 = ArtificialStackFrames + 21;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return completableSourceIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Throwable th) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 45;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(exchangeQuoteSignalRDataSourceImpl, th);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtils = ColorUtils(exchangeQuoteSignalRDataSourceImpl, th);
        int i3 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, QuoteResponse quoteResponse) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 3;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(exchangeQuoteSignalRDataSourceImpl, quoteResponse);
        if (i3 != 0) {
            int i4 = 44 / 0;
        }
        int i5 = WakelockPlusApiCompanioncodec2 + 17;
        ArtificialStackFrames = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Flowable ColorUtilsCompanion(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list, Completable completable) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 99;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(exchangeQuoteSignalRDataSourceImpl, list, completable);
            throw null;
        }
        Flowable flowableColorUtils = ColorUtils(exchangeQuoteSignalRDataSourceImpl, list, completable);
        int i3 = ArtificialStackFrames + 27;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return flowableColorUtils;
    }

    public static /* synthetic */ Quote IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return (Quote) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{function1, obj}, ViewCounter.IsEnabledMessageCompanion(), -1540311629, ViewCounter.IsEnabledMessageCompanion(), 1540311637, ViewCounter.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Quote IsEnabledMessage(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, Quote quote) {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 23;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        Quote quote2 = (Quote) ColorUtilsCompanion(ViewCounter.IsEnabledMessageCompanion(), new Object[]{exchangeQuoteSignalRDataSourceImpl, quote}, ViewCounter.IsEnabledMessageCompanion(), -2136050645, ViewCounter.IsEnabledMessageCompanion(), 2136050652, ViewCounter.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCompanioncodec2 + 111;
        ArtificialStackFrames = i4 % 128;
        int i5 = i4 % 2;
        return quote2;
    }

    public static /* synthetic */ void IsEnabledMessage(ExchangeQuoteSignalRDataSourceImpl exchangeQuoteSignalRDataSourceImpl, List list, QuoteResponse quoteResponse) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 105;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(exchangeQuoteSignalRDataSourceImpl, list, quoteResponse);
        if (i3 == 0) {
            int i4 = 43 / 0;
        }
    }

    public static /* synthetic */ SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 31;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 == 0) {
            WakelockPlusApi(function1, obj);
            throw null;
        }
        SingleSource singleSourceWakelockPlusApi = WakelockPlusApi(function1, obj);
        int i3 = ArtificialStackFrames + 19;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceWakelockPlusApi;
    }
}
