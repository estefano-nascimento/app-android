package br.com.xpinc.pix.withdraw.search.domain.interactor;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse;
import br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse;
import br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity;
import br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\rH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\t0\r2\u0006\u0010\u0003\u001a\u00020\u0010H\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016"}, d2 = {"Lbr/com/xpinc/pix/withdraw/search/domain/interactor/PixWithdrawSearchInteractor;", "Lbr/com/xpinc/pix/withdraw/search/domain/interactor/IPixWithdrawSearchInteractor;", "Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawStateResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawState;", "p1", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawCityResponse;", "Lbr/com/xpinc/pix/withdraw/search/domain/model/PixWithdrawCity;", "p2", "<init>", "(Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;Lbr/com/xpinc/financecomponenents/patterns/IMapper;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "", "IsEnabledMessage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "ColorUtils", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "FlutterError", "Lbr/com/xpinc/pix/withdraw/search/data/repository/IPixWithdrawSearchRepository;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawSearchInteractor implements IPixWithdrawSearchInteractor {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final IMapper<PixWithdrawCityResponse, PixWithdrawCity> IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IPixWithdrawSearchRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IMapper<PixWithdrawStateResponse, PixWithdrawState> ColorUtils;

    @Inject
    public PixWithdrawSearchInteractor(IPixWithdrawSearchRepository iPixWithdrawSearchRepository, IMapper<PixWithdrawStateResponse, PixWithdrawState> iMapper, IMapper<PixWithdrawCityResponse, PixWithdrawCity> iMapper2) {
        Intrinsics.checkNotNullParameter(iPixWithdrawSearchRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        Intrinsics.checkNotNullParameter(iMapper2, "");
        this.ColorUtilsCompanion = iPixWithdrawSearchRepository;
        this.ColorUtils = iMapper;
        this.IsEnabledMessage = iMapper2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState>> r6) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r6 instanceof br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawStates$1
            if (r1 == 0) goto L17
            r1 = r6
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawStates$1 r1 = (br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawStates$1) r1
            int r2 = r1.FlutterError
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L17
            int r6 = r1.FlutterError
            int r6 = r6 + r3
            r1.FlutterError = r6
            goto L1c
        L17:
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawStates$1 r1 = new br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawStates$1
            r1.<init>(r5, r6)
        L1c:
            java.lang.Object r6 = r1.ColorUtils
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.FlutterError
            r4 = 1
            if (r3 == 0) goto L42
            if (r3 != r4) goto L3a
            int r2 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion
            int r2 = r2 + 25
            int r3 = r2 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion = r3
            int r2 = r2 % r0
            java.lang.Object r1 = r1.IsEnabledMessageCompanion
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor r1 = (br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor) r1
            kotlin.ResultKt.throwOnFailure(r6)
            goto L5c
        L3a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L42:
            kotlin.ResultKt.throwOnFailure(r6)
            br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository r6 = r5.ColorUtilsCompanion
            r1.IsEnabledMessageCompanion = r5
            r1.FlutterError = r4
            java.lang.Object r6 = r6.IsEnabledMessageCompanion(r1)
            if (r6 != r2) goto L5b
            int r6 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion
            int r6 = r6 + 93
            int r1 = r6 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion = r1
            int r6 = r6 % r0
            return r2
        L5b:
            r1 = r5
        L5c:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            br.com.xpinc.financecomponenents.patterns.IMapper<br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse, br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState> r1 = r1.ColorUtils
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r6 = r6.iterator()
        L71:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L90
            int r3 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion
            int r3 = r3 + 111
            int r4 = r3 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion = r4
            int r3 = r3 % r0
            java.lang.Object r3 = r6.next()
            br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse r3 = (br.com.xpinc.pix.pix_service.model.PixWithdrawStateResponse) r3
            java.lang.Object r3 = r1.IsEnabledMessageCompanion(r3)
            br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState r3 = (br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawState) r3
            r2.add(r3)
            goto L71
        L90:
            java.util.List r2 = (java.util.List) r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessage(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    @Override // br.com.xpinc.pix.withdraw.search.domain.interactor.IPixWithdrawSearchInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtils(java.lang.String r6, kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity>> r7) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            boolean r1 = r7 instanceof br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawCities$1
            if (r1 == 0) goto L31
            r1 = r7
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawCities$1 r1 = (br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawCities$1) r1
            int r2 = r1.ColorUtilsCompanion
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 & r3
            if (r2 == 0) goto L31
            int r7 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion
            int r7 = r7 + 121
            int r2 = r7 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion = r2
            int r7 = r7 % r0
            if (r7 == 0) goto L22
            int r7 = r1.ColorUtilsCompanion
            int r7 = r7 * r3
            r1.ColorUtilsCompanion = r7
            goto L27
        L22:
            int r7 = r1.ColorUtilsCompanion
            int r7 = r7 + r3
            r1.ColorUtilsCompanion = r7
        L27:
            int r7 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion
            int r7 = r7 + 29
            int r2 = r7 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion = r2
            int r7 = r7 % r0
            goto L36
        L31:
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawCities$1 r1 = new br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor$getPixWithdrawCities$1
            r1.<init>(r5, r7)
        L36:
            java.lang.Object r7 = r1.IsEnabledMessage
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r1.ColorUtilsCompanion
            r4 = 1
            if (r3 == 0) goto L53
            if (r3 != r4) goto L4b
            java.lang.Object r6 = r1.ColorUtils
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor r6 = (br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L73
        L4b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L53:
            kotlin.ResultKt.throwOnFailure(r7)
            br.com.xpinc.pix.withdraw.search.data.repository.IPixWithdrawSearchRepository r7 = r5.ColorUtilsCompanion
            r1.ColorUtils = r5
            r1.ColorUtilsCompanion = r4
            java.lang.Object r7 = r7.IsEnabledMessageCompanion(r6, r1)
            if (r7 != r2) goto L72
            int r6 = br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.IsEnabledMessageCompanion
            int r6 = r6 + 57
            int r7 = r6 % 128
            br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtilsCompanion = r7
            int r6 = r6 % r0
            if (r6 == 0) goto L71
            r6 = 77
            int r6 = r6 / 0
        L71:
            return r2
        L72:
            r6 = r5
        L73:
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            br.com.xpinc.financecomponenents.patterns.IMapper<br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse, br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity> r6 = r6.IsEnabledMessage
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r7, r1)
            r0.<init>(r1)
            java.util.Collection r0 = (java.util.Collection) r0
            java.util.Iterator r7 = r7.iterator()
        L88:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L9e
            java.lang.Object r1 = r7.next()
            br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse r1 = (br.com.xpinc.pix.pix_service.model.PixWithdrawCityResponse) r1
            java.lang.Object r1 = r6.IsEnabledMessageCompanion(r1)
            br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity r1 = (br.com.xpinc.pix.withdraw.search.domain.model.PixWithdrawCity) r1
            r0.add(r1)
            goto L88
        L9e:
            java.util.List r0 = (java.util.List) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.search.domain.interactor.PixWithdrawSearchInteractor.ColorUtils(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
