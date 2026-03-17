package br.com.xpinc.stock.services.list.domain;

import br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor;
import br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor;
import br.com.xpinc.stock.commons.remoteConfig.RemoteConfigRepository;
import br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import com.jakewharton.rxbinding2.support.design.widget.RxAppBarLayout;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J%\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\r2\u0006\u0010\u0003\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0010R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\u000f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u001dR\u001b\u0010\u001b\u001a\u00020\u00138GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u000f\u0010\u001f"}, d2 = {"Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractorImpl;", "Lbr/com/xpinc/stock/services/list/domain/NewServicesTabLandingPageInteractor;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "p0", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "p1", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "p2", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "p3", "<init>", "(Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;)V", "", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "IsEnabledMessage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "FlutterError", "", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "IsEnabledMessageCompanion", "(IZ)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "Lbr/com/xpinc/stock/commons/otpprovider/domain/OtpProviderInteractor;", "ColorUtils", "Lbr/com/xpinc/stock/commons/antifraud/domain/AntifraudInteractor;", "Lbr/com/xpinc/stock/commons/remoteConfig/RemoteConfigRepository;", "Lkotlin/Lazy;", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageInteractorImpl implements NewServicesTabLandingPageInteractor {
    private static int ToggleMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AntifraudInteractor IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final OtpProviderInteractor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final NewServicesTabLandingPageRepository ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final RemoteConfigRepository FlutterError;

    public static /* synthetic */ Object ColorUtils(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i2 | i4 | i3);
        int i8 = ~i4;
        int i9 = (~(i8 | i3)) | (~((~i3) | i2));
        int i10 = (~(i3 | (~i2))) | i8;
        int i11 = i2 + i4 + i + ((-2044576983) * i6) + (1743660113 * i5);
        int i12 = i11 * i11;
        int i13 = ((1047202342 * i2) - 713031680) + (164951516 * i4) + (i7 * 441125413) + (441125413 * i9) + ((-441125413) * i10) + (606076928 * i) + (689963008 * i6) + ((-299892736) * i5) + ((-1081737216) * i12);
        int i14 = ((i2 * 2048727874) - 782056376) + (i4 * 2048728756) + (i7 * (-441)) + (i9 * (-441)) + (i10 * 441) + (i * 2048728315) + (i6 * 2142076211) + (i5 * (-1448904853)) + (i12 * 1885470720);
        int i15 = i13 + (i14 * i14 * (-1618345984));
        return i15 != 1 ? i15 != 2 ? ColorUtils(objArr) : IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    @Inject
    public NewServicesTabLandingPageInteractorImpl(NewServicesTabLandingPageRepository newServicesTabLandingPageRepository, OtpProviderInteractor otpProviderInteractor, AntifraudInteractor antifraudInteractor, RemoteConfigRepository remoteConfigRepository) {
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageRepository, "");
        Intrinsics.checkNotNullParameter(otpProviderInteractor, "");
        Intrinsics.checkNotNullParameter(antifraudInteractor, "");
        Intrinsics.checkNotNullParameter(remoteConfigRepository, "");
        this.ColorUtilsCompanion = newServicesTabLandingPageRepository;
        this.IsEnabledMessageCompanion = otpProviderInteractor;
        this.IsEnabledMessage = antifraudInteractor;
        this.FlutterError = remoteConfigRepository;
        this.ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda4
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 35;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return Boolean.valueOf(((Boolean) NewServicesTabLandingPageInteractorImpl.ColorUtils(new Object[]{this.IsEnabledMessage}, RxAppBarLayout.ColorUtilsCompanion(), 1843295672, RxAppBarLayout.ColorUtilsCompanion(), -1843295670, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())).booleanValue());
                }
                Boolean.valueOf(((Boolean) NewServicesTabLandingPageInteractorImpl.ColorUtils(new Object[]{this.IsEnabledMessage}, RxAppBarLayout.ColorUtilsCompanion(), 1843295672, RxAppBarLayout.ColorUtilsCompanion(), -1843295670, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())).booleanValue());
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) this.ColorUtils.getValue()).booleanValue();
        int i4 = ToggleMessage + 45;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 32 / 0;
        }
        return zBooleanValue;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        boolean zIsEnabledMessage;
        NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl = (NewServicesTabLandingPageInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractorImpl, "");
            zIsEnabledMessage = newServicesTabLandingPageInteractorImpl.FlutterError.IsEnabledMessage("stocks_financial_service_antifraud_SDK");
            int i3 = 55 / 0;
        } else {
            Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractorImpl, "");
            zIsEnabledMessage = newServicesTabLandingPageInteractorImpl.FlutterError.IsEnabledMessage("stocks_financial_service_antifraud_SDK");
        }
        int i4 = ToggleMessage + 117;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return Boolean.valueOf(zIsEnabledMessage);
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor
    public final Single<NewServicesTabLandingPageResponse> IsEnabledMessage(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion.getLandingPage(p0);
        }
        this.ColorUtilsCompanion.getLandingPage(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor
    public final Single<NewServicesTermsContentResponse> FlutterError(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.getTermsContent(p0);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Single<NewServicesTermsContentResponse> termsContent = this.ColorUtilsCompanion.getTermsContent(p0);
        int i3 = WakelockPlusApi + 55;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return termsContent;
    }

    private static final SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 25;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = 11 / 0;
        return singleSource;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl = (NewServicesTabLandingPageInteractorImpl) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        String str = (String) objArr[2];
        String str2 = (String) objArr[3];
        int i = 2 % 2;
        int i2 = ToggleMessage + 39;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Single singlePostAcceptance$default = NewServicesTabLandingPageRepository.DefaultImpls.postAcceptance$default(newServicesTabLandingPageInteractorImpl.ColorUtilsCompanion, iIntValue, null, str2, str, 2, null);
        int i4 = ToggleMessage + 65;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return singlePostAcceptance$default;
        }
        throw null;
    }

    private static final SingleSource IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 43;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = ToggleMessage + 19;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002e, code lost:
    
        r12 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, "");
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003f, code lost:
    
        if (IsEnabledMessage() == false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0041, code lost:
    
        r0 = r10.IsEnabledMessage.IsEnabledMessage(r12, br.com.xpinc.stock.commons.antifraud.domain.AntifraudProduct.IsEnabledMessageCompanion.FlutterError());
        r2 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda0(r10, r11, r12);
        r11 = r0.flatMap(new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda1(r2));
        kotlin.jvm.internal.Intrinsics.checkNotNull(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x005f, code lost:
    
        r12 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor.DefaultImpls.ColorUtilsCompanion(r10.IsEnabledMessageCompanion);
        r1 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda2(r10, r11);
        r11 = r12.flatMap(new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda3(r1));
        kotlin.jvm.internal.Intrinsics.checkNotNull(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0076, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:?, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if ((!r12) != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r12 == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        r2 = r2 + 109;
        br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl.ToggleMessage = r2 % 128;
        r2 = r2 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002d, code lost:
    
        return br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository.DefaultImpls.postAcceptance$default(r10.ColorUtilsCompanion, r11, null, null, null, 12, null);
     */
    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final io.reactivex.Single<br.com.xpinc.stock.services.feedback.domain.model.Feedback> IsEnabledMessageCompanion(final int r11, boolean r12) {
        /*
            r10 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl.ToggleMessage
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L17
            r1 = 11
            int r1 = r1 / 0
            r12 = r12 ^ 1
            if (r12 == 0) goto L2e
            goto L19
        L17:
            if (r12 != 0) goto L2e
        L19:
            int r2 = r2 + 109
            int r12 = r2 % 128
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl.ToggleMessage = r12
            int r2 = r2 % r0
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository r3 = r10.ColorUtilsCompanion
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 12
            r9 = 0
            r4 = r11
            io.reactivex.Single r11 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository.DefaultImpls.postAcceptance$default(r3, r4, r5, r6, r7, r8, r9)
            return r11
        L2e:
            java.util.UUID r12 = java.util.UUID.randomUUID()
            java.lang.String r12 = r12.toString()
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r12, r0)
            boolean r0 = r10.IsEnabledMessage()
            if (r0 == 0) goto L5f
            br.com.xpinc.stock.commons.antifraud.domain.AntifraudInteractor r0 = r10.IsEnabledMessage
            br.com.xpinc.stock.commons.antifraud.domain.AntifraudProduct r1 = br.com.xpinc.stock.commons.antifraud.domain.AntifraudProduct.IsEnabledMessageCompanion
            int r1 = r1.FlutterError()
            io.reactivex.Single r0 = r0.IsEnabledMessage(r12, r1)
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda1 r1 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda1
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda0 r2 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda0
            r2.<init>()
            r1.<init>()
            io.reactivex.Single r11 = r0.flatMap(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
            goto L76
        L5f:
            br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor r12 = r10.IsEnabledMessageCompanion
            io.reactivex.Single r12 = br.com.xpinc.stock.commons.otpprovider.domain.OtpProviderInteractor.DefaultImpls.ColorUtilsCompanion(r12)
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda3 r0 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda3
            br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda2 r1 = new br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl$$ExternalSyntheticLambda2
            r1.<init>()
            r0.<init>()
            io.reactivex.Single r11 = r12.flatMap(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r11)
        L76:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractorImpl.IsEnabledMessageCompanion(int, boolean):io.reactivex.Single");
    }

    private static final SingleSource IsEnabledMessageCompanion(NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl, int i, String str) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 107;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        Intrinsics.checkNotNullParameter(newServicesTabLandingPageInteractorImpl, "");
        Intrinsics.checkNotNullParameter(str, "");
        Single singlePostAcceptance$default = NewServicesTabLandingPageRepository.DefaultImpls.postAcceptance$default(newServicesTabLandingPageInteractorImpl.ColorUtilsCompanion, i, str, null, null, 12, null);
        int i5 = WakelockPlusApi + 87;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singlePostAcceptance$default;
    }

    @Override // br.com.xpinc.stock.services.list.domain.NewServicesTabLandingPageInteractor
    public final Single<Survey> ColorUtilsCompanion(int p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Single<Survey> survey = this.ColorUtilsCompanion.getSurvey(p0);
        int i4 = ToggleMessage + 111;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return survey;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl = (NewServicesTabLandingPageInteractorImpl) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zBooleanValue = ((Boolean) ColorUtils(new Object[]{newServicesTabLandingPageInteractorImpl}, RxAppBarLayout.ColorUtilsCompanion(), -1948696079, RxAppBarLayout.ColorUtilsCompanion(), 1948696080, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())).booleanValue();
        int i4 = WakelockPlusApi + 47;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        throw null;
    }

    private static final SingleSource FlutterError(NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl, int i, String str, String str2) {
        return (SingleSource) ColorUtils(new Object[]{newServicesTabLandingPageInteractorImpl, Integer.valueOf(i), str, str2}, RxAppBarLayout.ColorUtilsCompanion(), 818506250, RxAppBarLayout.ColorUtilsCompanion(), -818506250, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
    }

    private static final boolean ColorUtilsCompanion(NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl) {
        return ((Boolean) ColorUtils(new Object[]{newServicesTabLandingPageInteractorImpl}, RxAppBarLayout.ColorUtilsCompanion(), -1948696079, RxAppBarLayout.ColorUtilsCompanion(), 1948696080, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion())).booleanValue();
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl, int i, String str, String str2) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 61;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        SingleSource singleSource = (SingleSource) ColorUtils(new Object[]{newServicesTabLandingPageInteractorImpl, Integer.valueOf(i), str, str2}, RxAppBarLayout.ColorUtilsCompanion(), 818506250, RxAppBarLayout.ColorUtilsCompanion(), -818506250, RxAppBarLayout.ColorUtilsCompanion(), RxAppBarLayout.ColorUtilsCompanion());
        int i5 = WakelockPlusApi + 29;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleSource;
    }

    public static /* synthetic */ SingleSource ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = WakelockPlusApi + 71;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return singleSourceIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        if (i3 != 0) {
            int i4 = 64 / 0;
        }
        int i5 = ToggleMessage + 81;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 != 0) {
            return singleSourceIsEnabledMessageCompanion;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtils(NewServicesTabLandingPageInteractorImpl newServicesTabLandingPageInteractorImpl, int i, String str) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 33;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        SingleSource singleSourceIsEnabledMessageCompanion = IsEnabledMessageCompanion(newServicesTabLandingPageInteractorImpl, i, str);
        int i5 = WakelockPlusApi + 19;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceIsEnabledMessageCompanion;
    }
}
