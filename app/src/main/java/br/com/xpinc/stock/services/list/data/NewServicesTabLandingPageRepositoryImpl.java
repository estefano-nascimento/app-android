package br.com.xpinc.stock.services.list.data;

import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import br.com.xpinc.stock.services.list.data.model.NewServicesTabLandingPageResponse;
import br.com.xpinc.stock.services.list.data.model.NewServicesTermsContentResponse;
import br.com.xpinc.stock.services.survey.data.model.SurveyResponse;
import br.com.xpinc.stock.services.survey.domain.model.Survey;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000bJ;\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017"}, d2 = {"Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepositoryImpl;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabLandingPageRepository;", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;", "service", "<init>", "(Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;)V", "", "serviceId", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTabLandingPageResponse;", "getLandingPage", "(I)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/list/data/model/NewServicesTermsContentResponse;", "getTermsContent", "", "otpCode", "antifraudId", "productAggregateId", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "postAcceptance", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/survey/domain/model/Survey;", "getSurvey", "Lbr/com/xpinc/stock/services/list/data/NewServicesTabService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NewServicesTabLandingPageRepositoryImpl implements NewServicesTabLandingPageRepository {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final NewServicesTabService service;

    @Inject
    public NewServicesTabLandingPageRepositoryImpl(NewServicesTabService newServicesTabService) {
        Intrinsics.checkNotNullParameter(newServicesTabService, "");
        this.service = newServicesTabService;
    }

    private static final SingleSource getLandingPage$lambda$1(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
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

    @Override // br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository
    public final Single<NewServicesTabLandingPageResponse> getLandingPage(int serviceId) {
        int i = 2 % 2;
        Single<Response<NewServicesTabLandingPageResponse>> landingPage = this.service.getLandingPage(serviceId);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 61;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$dSnSawVlFh98tPZ_s16Ajd_4upc = NewServicesTabLandingPageRepositoryImpl.$r8$lambda$dSnSawVlFh98tPZ_s16Ajd_4upc((Response) obj);
                if (i4 == 0) {
                    int i5 = 64 / 0;
                }
                int i6 = ColorUtils + 37;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 != 0) {
                    int i7 = 98 / 0;
                }
                return singleSource$r8$lambda$dSnSawVlFh98tPZ_s16Ajd_4upc;
            }
        };
        Single singleFlatMap = landingPage.flatMap(new Function() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda7
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return NewServicesTabLandingPageRepositoryImpl.$r8$lambda$diqC8J9RXRhjEhq8sKOcxPv4hl4(function12, obj);
                }
                NewServicesTabLandingPageRepositoryImpl.$r8$lambda$diqC8J9RXRhjEhq8sKOcxPv4hl4(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource getLandingPage$lambda$0(retrofit2.Response r8) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            okhttp3.Response r1 = r8.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L22
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 89
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            T r8 = r8.body
            io.reactivex.Single r8 = io.reactivex.Single.just(r8)
            goto L4e
        L22:
            okhttp3.ResponseBody r8 = r8.errorBody
            if (r8 == 0) goto L35
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r8)
            if (r8 != 0) goto L42
        L35:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = new br.com.xpinc.stock.commons.data.model.ErrorResponse
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 15
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
        L42:
            br.com.xpinc.stock.commons.exceptions.ServicesException r1 = new br.com.xpinc.stock.commons.exceptions.ServicesException
            r2 = 0
            r1.<init>(r8, r2, r0, r2)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r8 = io.reactivex.Single.error(r1)
        L4e:
            io.reactivex.SingleSource r8 = (io.reactivex.SingleSource) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.getLandingPage$lambda$0(retrofit2.Response):io.reactivex.SingleSource");
    }

    private static final SingleSource getTermsContent$lambda$3(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (SingleSource) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        throw null;
    }

    @Override // br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository
    public final Single<NewServicesTermsContentResponse> getTermsContent(int serviceId) {
        int i = 2 % 2;
        Single<Response<NewServicesTermsContentResponse>> termsContent = this.service.getTermsContent(serviceId);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws IOException {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 125;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceM472$r8$lambda$MwMkUTWLU4Gagervm4F3SLNbUc = NewServicesTabLandingPageRepositoryImpl.m472$r8$lambda$MwMkUTWLU4Gagervm4F3SLNbUc((Response) obj);
                int i5 = IsEnabledMessage + 7;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceM472$r8$lambda$MwMkUTWLU4Gagervm4F3SLNbUc;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = termsContent.flatMap(new Function() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                SingleSource singleSourceM474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    singleSourceM474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q = NewServicesTabLandingPageRepositoryImpl.m474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q(function1, obj);
                    int i4 = 19 / 0;
                } else {
                    singleSourceM474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q = NewServicesTabLandingPageRepositoryImpl.m474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q(function1, obj);
                }
                int i5 = ColorUtilsCompanion + 21;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceM474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource getTermsContent$lambda$2(retrofit2.Response r9) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r1)
            okhttp3.Response r1 = r9.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L19
            T r9 = r9.body
            io.reactivex.Single r9 = io.reactivex.Single.just(r9)
            goto L4f
        L19:
            okhttp3.ResponseBody r9 = r9.errorBody
            r1 = 0
            if (r9 == 0) goto L37
            int r2 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r2 = r2 + 97
            int r3 = r2 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r3
            int r2 = r2 % r0
            if (r2 == 0) goto L30
            br.com.xpinc.stock.commons.data.model.ErrorResponse r9 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r9)
            if (r9 != 0) goto L44
            goto L37
        L30:
            br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r9)
            r1.hashCode()
            throw r1
        L37:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r9 = new br.com.xpinc.stock.commons.data.model.ErrorResponse
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 15
            r8 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7, r8)
        L44:
            br.com.xpinc.stock.commons.exceptions.ServicesException r2 = new br.com.xpinc.stock.commons.exceptions.ServicesException
            r2.<init>(r9, r1, r0, r1)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            io.reactivex.Single r9 = io.reactivex.Single.error(r2)
        L4f:
            io.reactivex.SingleSource r9 = (io.reactivex.SingleSource) r9
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 5
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.getTermsContent$lambda$2(retrofit2.Response):io.reactivex.SingleSource");
    }

    private static final SingleSource postAcceptance$lambda$5(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i4 = FlutterError + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return singleSource;
    }

    @Override // br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository
    public final Single<Feedback> postAcceptance(int serviceId, String otpCode, String antifraudId, String productAggregateId) {
        int i = 2 % 2;
        Single<Response<FeedbackResponse>> singlePostAcceptance = this.service.postAcceptance(serviceId, otpCode, antifraudId, productAggregateId);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 19;
                ColorUtilsCompanion = i3 % 128;
                Response response = (Response) obj;
                if (i3 % 2 != 0) {
                    NewServicesTabLandingPageRepositoryImpl.$r8$lambda$2l9rlMe3gYKPFRAadacY348l7z4(response);
                    throw null;
                }
                SingleSource singleSource$r8$lambda$2l9rlMe3gYKPFRAadacY348l7z4 = NewServicesTabLandingPageRepositoryImpl.$r8$lambda$2l9rlMe3gYKPFRAadacY348l7z4(response);
                int i4 = FlutterError + 35;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return singleSource$r8$lambda$2l9rlMe3gYKPFRAadacY348l7z4;
            }
        };
        Single singleFlatMap = singlePostAcceptance.flatMap(new Function() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 53;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$qNmaCkXphBPIM3o_uWNNNA5fFko = NewServicesTabLandingPageRepositoryImpl.$r8$lambda$qNmaCkXphBPIM3o_uWNNNA5fFko(function1, obj);
                int i5 = ColorUtils + 51;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$qNmaCkXphBPIM3o_uWNNNA5fFko;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource postAcceptance$lambda$4(retrofit2.Response r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 85
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 == 0) goto L7e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r1 = r4.rawResponse
            boolean r1 = r1.isSuccessful()
            if (r1 == 0) goto L49
            T r4 = r4.body
            br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse r4 = (br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse) r4
            if (r4 == 0) goto L38
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 19
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            r2 = 1
            if (r1 == 0) goto L33
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r4 = br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse.toDomain$default(r4, r3, r2, r3)
            goto L37
        L33:
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r4 = br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse.toDomain$default(r4, r3, r2, r3)
        L37:
            r3 = r4
        L38:
            io.reactivex.Single r4 = io.reactivex.Single.just(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r2
            int r1 = r1 % r0
            goto L7b
        L49:
            okhttp3.ResponseBody r4 = r4.errorBody
            if (r4 == 0) goto L6c
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 35
            int r2 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L65
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse r4 = br.com.xpinc.stock.services.feedback.data.ResponseBodyErrorExtensionKt.ColorUtils(r4)
            if (r4 == 0) goto L6c
            br.com.xpinc.stock.services.feedback.domain.model.FeedbackType r1 = br.com.xpinc.stock.services.feedback.domain.model.FeedbackType.SUITABILITY_ERROR
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r4 = r4.toDomain(r1)
            goto L6d
        L65:
            br.com.xpinc.stock.services.feedback.data.ResponseBodyErrorExtensionKt.ColorUtils(r4)
            r3.hashCode()
            throw r3
        L6c:
            r4 = r3
        L6d:
            br.com.xpinc.stock.services.feedback.FeedbackException r1 = new br.com.xpinc.stock.services.feedback.FeedbackException
            r1.<init>(r4, r3, r0, r3)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r4 = io.reactivex.Single.error(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
        L7b:
            io.reactivex.SingleSource r4 = (io.reactivex.SingleSource) r4
            return r4
        L7e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r2)
            okhttp3.Response r4 = r4.rawResponse
            r4.isSuccessful()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.postAcceptance$lambda$4(retrofit2.Response):io.reactivex.SingleSource");
    }

    private static final SingleSource getSurvey$lambda$7(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = ColorUtils + 37;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return singleSource;
        }
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepository
    public final Single<Survey> getSurvey(int serviceId) {
        int i = 2 % 2;
        Single<Response<SurveyResponse>> survey = this.service.getSurvey(serviceId);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 15;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource$r8$lambda$jG0MsdqVGzrJtRmOCAVRd6xJIWo = NewServicesTabLandingPageRepositoryImpl.$r8$lambda$jG0MsdqVGzrJtRmOCAVRd6xJIWo((Response) obj);
                int i5 = ColorUtilsCompanion + 69;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return singleSource$r8$lambda$jG0MsdqVGzrJtRmOCAVRd6xJIWo;
            }
        };
        Single singleFlatMap = survey.flatMap(new Function() { // from class: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 67;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceM473$r8$lambda$mGwg2BQ0RxymyGMTqmXCOPzknE = NewServicesTabLandingPageRepositoryImpl.m473$r8$lambda$mGwg2BQ0RxymyGMTqmXCOPzknE(function1, obj);
                int i5 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return singleSourceM473$r8$lambda$mGwg2BQ0RxymyGMTqmXCOPzknE;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource getSurvey$lambda$6(retrofit2.Response r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            okhttp3.Response r1 = r4.rawResponse
            boolean r1 = r1.isSuccessful()
            r2 = 0
            if (r1 == 0) goto L40
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 81
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r3
            int r1 = r1 % r0
            T r4 = r4.body
            br.com.xpinc.stock.services.survey.data.model.SurveyResponse r4 = (br.com.xpinc.stock.services.survey.data.model.SurveyResponse) r4
            if (r4 == 0) goto L37
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 99
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L30
            br.com.xpinc.stock.services.survey.domain.model.Survey r4 = r4.toDomain()
            goto L38
        L30:
            r4.toDomain()
            r2.hashCode()
            throw r2
        L37:
            r4 = r2
        L38:
            io.reactivex.Single r4 = io.reactivex.Single.just(r4)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            goto L7b
        L40:
            okhttp3.ResponseBody r4 = r4.errorBody
            if (r4 == 0) goto L63
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 83
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r3
            int r1 = r1 % r0
            br.com.xpinc.stock.services.feedback.data.model.FeedbackErrorResponse r4 = br.com.xpinc.stock.services.feedback.data.ResponseBodyErrorExtensionKt.ColorUtils(r4)
            if (r4 == 0) goto L63
            br.com.xpinc.stock.services.feedback.domain.model.FeedbackType r1 = br.com.xpinc.stock.services.feedback.domain.model.FeedbackType.SUITABILITY_ERROR
            br.com.xpinc.stock.services.feedback.domain.model.Feedback r4 = r4.toDomain(r1)
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 83
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r3
            int r1 = r1 % r0
            goto L64
        L63:
            r4 = r2
        L64:
            br.com.xpinc.stock.services.feedback.FeedbackException r1 = new br.com.xpinc.stock.services.feedback.FeedbackException
            r1.<init>(r4, r2, r0, r2)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r4 = io.reactivex.Single.error(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils
            int r1 = r1 + 45
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError = r3
            int r1 = r1 % r0
        L7b:
            io.reactivex.SingleSource r4 = (io.reactivex.SingleSource) r4
            int r1 = br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.FlutterError
            int r1 = r1 + 13
            int r3 = r1 % 128
            br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.ColorUtils = r3
            int r1 = r1 % r0
            if (r1 != 0) goto L89
            return r4
        L89:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.list.data.NewServicesTabLandingPageRepositoryImpl.getSurvey$lambda$6(retrofit2.Response):io.reactivex.SingleSource");
    }

    /* JADX INFO: renamed from: $r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9-K7Q, reason: not valid java name */
    public static /* synthetic */ SingleSource m474$r8$lambda$x31cpBbSr_wzSOQ4YTsmnW9K7Q(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        ColorUtils = i2 % 128;
        Object obj2 = null;
        if (i2 % 2 != 0) {
            getTermsContent$lambda$3(function1, obj);
            throw null;
        }
        SingleSource termsContent$lambda$3 = getTermsContent$lambda$3(function1, obj);
        int i3 = ColorUtils + 55;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return termsContent$lambda$3;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$qNmaCkXphBPIM3o_uWNNNA5fFko(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return postAcceptance$lambda$5(function1, obj);
        }
        postAcceptance$lambda$5(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$mGwg2BQ0R-xymyGMTqmXCOPzknE, reason: not valid java name */
    public static /* synthetic */ SingleSource m473$r8$lambda$mGwg2BQ0RxymyGMTqmXCOPzknE(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return getSurvey$lambda$7(function1, obj);
        }
        getSurvey$lambda$7(function1, obj);
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$jG0MsdqVGzrJtRmOCAVRd6xJIWo(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource survey$lambda$6 = getSurvey$lambda$6(response);
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return survey$lambda$6;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$diqC8J9RXRhjEhq8sKOcxPv4hl4(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return getLandingPage$lambda$1(function1, obj);
        }
        getLandingPage$lambda$1(function1, obj);
        throw null;
    }

    public static /* synthetic */ SingleSource $r8$lambda$dSnSawVlFh98tPZ_s16Ajd_4upc(Response response) throws IOException {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            getLandingPage$lambda$0(response);
            throw null;
        }
        SingleSource landingPage$lambda$0 = getLandingPage$lambda$0(response);
        int i3 = ColorUtils + 63;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return landingPage$lambda$0;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$MwMkUTWLU-4Gagervm4F3SLNbUc, reason: not valid java name */
    public static /* synthetic */ SingleSource m472$r8$lambda$MwMkUTWLU4Gagervm4F3SLNbUc(Response response) throws IOException {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SingleSource termsContent$lambda$2 = getTermsContent$lambda$2(response);
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return termsContent$lambda$2;
    }

    public static /* synthetic */ SingleSource $r8$lambda$2l9rlMe3gYKPFRAadacY348l7z4(Response response) {
        int i = 2 % 2;
        int i2 = FlutterError + 81;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return postAcceptance$lambda$4(response);
        }
        postAcceptance$lambda$4(response);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
