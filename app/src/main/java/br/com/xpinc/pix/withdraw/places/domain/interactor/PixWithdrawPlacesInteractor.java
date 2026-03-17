package br.com.xpinc.pix.withdraw.places.domain.interactor;

import br.com.xpinc.financecomponenents.patterns.IMapper;
import br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse;
import br.com.xpinc.pix.withdraw.places.data.IPixWithdrawPlacesRepository;
import br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ>\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/pix/withdraw/places/domain/interactor/PixWithdrawPlacesInteractor;", "Lbr/com/xpinc/pix/withdraw/places/domain/interactor/IPixWithdrawPlacesInteractor;", "Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;", "p0", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/pix/pix_service/model/PixWithdrawPlacesResponse;", "Lbr/com/xpinc/pix/withdraw/places/domain/model/PixWithdrawPlaces;", "p1", "<init>", "(Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;Lbr/com/xpinc/financecomponenents/patterns/IMapper;)V", "", "", "p2", "p3", "p4", "", "ColorUtilsCompanion", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/pix/withdraw/places/data/IPixWithdrawPlacesRepository;", "FlutterError", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixWithdrawPlacesInteractor implements IPixWithdrawPlacesInteractor {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IPixWithdrawPlacesRepository FlutterError;

    @Inject
    public PixWithdrawPlacesInteractor(IPixWithdrawPlacesRepository iPixWithdrawPlacesRepository, IMapper<PixWithdrawPlacesResponse, PixWithdrawPlaces> iMapper) {
        Intrinsics.checkNotNullParameter(iPixWithdrawPlacesRepository, "");
        Intrinsics.checkNotNullParameter(iMapper, "");
        this.FlutterError = iPixWithdrawPlacesRepository;
        this.IsEnabledMessage = iMapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    @Override // br.com.xpinc.pix.withdraw.places.domain.interactor.IPixWithdrawPlacesInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(java.lang.String r13, boolean r14, boolean r15, java.lang.String r16, java.lang.String r17, kotlin.coroutines.Continuation<? super java.util.List<br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces>> r18) {
        /*
            r12 = this;
            r0 = r12
            r1 = r18
            r2 = 2
            int r3 = r2 % r2
            boolean r3 = r1 instanceof br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor$getPlaces$1
            r4 = 1
            if (r3 == r4) goto Lc
            goto L2d
        Lc:
            r3 = r1
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor$getPlaces$1 r3 = (br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor$getPlaces$1) r3
            int r5 = r3.FlutterError
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r5 & r6
            if (r5 == 0) goto L2d
            int r1 = br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.IsEnabledMessage
            int r1 = r1 + 13
            int r5 = r1 % 128
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.ColorUtils = r5
            int r1 = r1 % r2
            if (r1 != 0) goto L27
            int r1 = r3.FlutterError
            int r1 = r1 >> r6
            r3.FlutterError = r1
            goto L32
        L27:
            int r1 = r3.FlutterError
            int r1 = r1 + r6
            r3.FlutterError = r1
            goto L32
        L2d:
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor$getPlaces$1 r3 = new br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor$getPlaces$1
            r3.<init>(r12, r1)
        L32:
            r11 = r3
            java.lang.Object r1 = r11.ColorUtils
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r11.FlutterError
            if (r5 == 0) goto L66
            int r3 = br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.IsEnabledMessage
            int r3 = r3 + 57
            int r6 = r3 % 128
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.ColorUtils = r6
            int r3 = r3 % r2
            if (r3 != 0) goto L4b
            if (r5 != r4) goto L5e
            goto L4d
        L4b:
            if (r5 != r4) goto L5e
        L4d:
            java.lang.Object r3 = r11.IsEnabledMessageCompanion
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor r3 = (br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor) r3
            kotlin.ResultKt.throwOnFailure(r1)
            int r4 = br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.IsEnabledMessage
            int r4 = r4 + 29
            int r5 = r4 % 128
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.ColorUtils = r5
            int r4 = r4 % r2
            goto L8d
        L5e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L66:
            kotlin.ResultKt.throwOnFailure(r1)
            br.com.xpinc.pix.withdraw.places.data.IPixWithdrawPlacesRepository r5 = r0.FlutterError
            r11.IsEnabledMessageCompanion = r0
            r11.FlutterError = r4
            r6 = r13
            r7 = r14
            r8 = r15
            r9 = r16
            r10 = r17
            java.lang.Object r1 = r5.IsEnabledMessage(r6, r7, r8, r9, r10, r11)
            if (r1 != r3) goto L8c
            int r1 = br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.ColorUtils
            int r1 = r1 + 37
            int r4 = r1 % 128
            br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.IsEnabledMessage = r4
            int r1 = r1 % r2
            if (r1 == 0) goto L8b
            r1 = 84
            int r1 = r1 / 0
        L8b:
            return r3
        L8c:
            r3 = r0
        L8d:
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            br.com.xpinc.financecomponenents.patterns.IMapper<br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse, br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces> r2 = r3.IsEnabledMessage
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r4)
            r3.<init>(r4)
            java.util.Collection r3 = (java.util.Collection) r3
            java.util.Iterator r1 = r1.iterator()
        La2:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lb8
            java.lang.Object r4 = r1.next()
            br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse r4 = (br.com.xpinc.pix.pix_service.model.PixWithdrawPlacesResponse) r4
            java.lang.Object r4 = r2.IsEnabledMessageCompanion(r4)
            br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces r4 = (br.com.xpinc.pix.withdraw.places.domain.model.PixWithdrawPlaces) r4
            r3.add(r4)
            goto La2
        Lb8:
            java.util.List r3 = (java.util.List) r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.pix.withdraw.places.domain.interactor.PixWithdrawPlacesInteractor.ColorUtilsCompanion(java.lang.String, boolean, boolean, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
