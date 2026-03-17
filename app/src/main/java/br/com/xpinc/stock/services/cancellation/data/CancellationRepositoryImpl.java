package br.com.xpinc.stock.services.cancellation.data;

import br.com.xpinc.stock.commons.data.model.ErrorResponse;
import br.com.xpinc.stock.commons.exceptions.ServicesException;
import br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt;
import br.com.xpinc.stock.services.cancellation.data.model.CancellationReasonsResponse;
import br.com.xpinc.stock.services.cancellation.data.model.ServiceCancellationRequest;
import br.com.xpinc.stock.services.feedback.data.model.FeedbackResponse;
import br.com.xpinc.stock.services.feedback.domain.model.Feedback;
import com.qualtrics.digital.AbstractC0374c;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.functions.Function;
import java.io.IOException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\r2\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepositoryImpl;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationRepository;", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;", "p0", "<init>", "(Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;)V", "", "", "p1", "p2", "p3", "p4", "p5", "Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/feedback/domain/model/Feedback;", "IsEnabledMessage", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xpinc/stock/services/cancellation/data/model/CancellationReasonsResponse;", "FlutterError", "(I)Lio/reactivex/Single;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/services/cancellation/data/CancellationService;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CancellationRepositoryImpl implements CancellationRepository {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final CancellationService IsEnabledMessageCompanion;

    public static /* synthetic */ Object FlutterError(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~(i7 | i);
        int i9 = (~(i7 | i3)) | i8 | (~(i | i3));
        int i10 = (~((~i) | i5)) | (~(i5 | i3));
        int i11 = (~((~i3) | i7)) | i8;
        int i12 = i5 + i + i2 + (1821889583 * i4) + ((-349070011) * i6);
        int i13 = i12 * i12;
        int i14 = (575745661 * i5) + 325058560 + (1920428227 * i) + (i9 * 448227522) + ((-448227522) * i10) + (448227522 * i11) + (1472200704 * i2) + (473956352 * i4) + (1723858944 * i6) + ((-1436549120) * i13);
        int i15 = (i5 * 921699331) + 387174459 + (i * 921699517) + (i9 * 62) + (i10 * (-62)) + (i11 * 62) + (i2 * 921699455) + (i4 * 347275089) + (i6 * 1925323067) + (i13 * 94371840);
        return i14 + ((i15 * i15) * (-174063616)) != 1 ? IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    @Inject
    public CancellationRepositoryImpl(CancellationService cancellationService) {
        Intrinsics.checkNotNullParameter(cancellationService, "");
        this.IsEnabledMessageCompanion = cancellationService;
    }

    private static final SingleSource FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        SingleSource singleSource = (SingleSource) function1.invoke(obj);
        int i3 = IsEnabledMessage + 69;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 40 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.services.cancellation.data.CancellationRepository
    public final Single<Feedback> IsEnabledMessage(int p0, String p1, int p2, String p3, String p4, String p5) {
        int i = 2 % 2;
        Single<Response<FeedbackResponse>> singleIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0, p1, p4, p5, new ServiceCancellationRequest(p2, p3));
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 11;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessageCompanion = CancellationRepositoryImpl.IsEnabledMessageCompanion((Response) obj);
                int i5 = ColorUtils + 69;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return singleSourceIsEnabledMessageCompanion;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single singleFlatMap = singleIsEnabledMessageCompanion.flatMap(new Function() { // from class: br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 115;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceColorUtilsCompanion = CancellationRepositoryImpl.ColorUtilsCompanion(function1, obj);
                int i5 = FlutterError + 15;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSourceColorUtilsCompanion;
                }
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return singleFlatMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final SingleSource FlutterError(Response response) {
        ErrorResponse errorResponse;
        Single singleError;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        Feedback domain$default = null;
        if (response.rawResponse.code() == 200) {
            FeedbackResponse feedbackResponse = (FeedbackResponse) response.body;
            if (feedbackResponse != null) {
                int i2 = FlutterError + 77;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                domain$default = FeedbackResponse.toDomain$default(feedbackResponse, null, 1, null);
            }
            singleError = Single.just(domain$default);
            Intrinsics.checkNotNull(singleError);
            int i4 = FlutterError + 71;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } else {
            ResponseBody responseBody = response.errorBody;
            if (responseBody == null || (errorResponse = ResponseBodyExtensionsKt.IsEnabledMessageCompanion(responseBody)) == null) {
                errorResponse = new ErrorResponse(null, null, null, null, 15, null);
            }
            singleError = Single.error(new ServicesException(errorResponse, null, 2, null));
            Intrinsics.checkNotNull(singleError);
        }
        return singleError;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        SingleSource singleSource;
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
            int i3 = 99 / 0;
        } else {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            singleSource = (SingleSource) function1.invoke(obj);
        }
        int i4 = IsEnabledMessage + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 44 / 0;
        }
        return singleSource;
    }

    @Override // br.com.xpinc.stock.services.cancellation.data.CancellationRepository
    public final Single<CancellationReasonsResponse> FlutterError(int p0) {
        int i = 2 % 2;
        Single<Response<CancellationReasonsResponse>> singleIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSource = (SingleSource) CancellationRepositoryImpl.FlutterError(new Object[]{(Response) obj}, -1140319568, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1140319569, AbstractC0374c.IsEnabledMessage());
                int i5 = ColorUtils + 95;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return singleSource;
                }
                throw null;
            }
        };
        Single singleFlatMap = singleIsEnabledMessage.flatMap(new Function() { // from class: br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                SingleSource singleSourceIsEnabledMessage = CancellationRepositoryImpl.IsEnabledMessage(function1, obj);
                if (i4 != 0) {
                    int i5 = 65 / 0;
                }
                return singleSourceIsEnabledMessage;
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleFlatMap, "");
        int i2 = IsEnabledMessage + 79;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return singleFlatMap;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final io.reactivex.SingleSource ColorUtils(retrofit2.Response r8) throws java.io.IOException {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            okhttp3.Response r1 = r8.rawResponse
            int r1 = r1.code()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != r2) goto L19
            T r8 = r8.body
            io.reactivex.Single r8 = io.reactivex.Single.just(r8)
            goto L5b
        L19:
            okhttp3.ResponseBody r8 = r8.errorBody
            if (r8 == 0) goto L39
            int r1 = br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl.FlutterError
            int r1 = r1 + 93
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl.IsEnabledMessage = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L33
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r8)
            r1 = 59
            int r1 = r1 / 0
            if (r8 != 0) goto L46
            goto L39
        L33:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = br.com.xpinc.stock.commons.extensions.ResponseBodyExtensionsKt.IsEnabledMessageCompanion(r8)
            if (r8 != 0) goto L46
        L39:
            br.com.xpinc.stock.commons.data.model.ErrorResponse r8 = new br.com.xpinc.stock.commons.data.model.ErrorResponse
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 15
            r7 = 0
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
        L46:
            br.com.xpinc.stock.commons.exceptions.ServicesException r1 = new br.com.xpinc.stock.commons.exceptions.ServicesException
            r2 = 0
            r1.<init>(r8, r2, r0, r2)
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            io.reactivex.Single r8 = io.reactivex.Single.error(r1)
            int r1 = br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl.IsEnabledMessage
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl.FlutterError = r2
            int r1 = r1 % r0
        L5b:
            io.reactivex.SingleSource r8 = (io.reactivex.SingleSource) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.cancellation.data.CancellationRepositoryImpl.ColorUtils(retrofit2.Response):io.reactivex.SingleSource");
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) throws IOException {
        Response response = (Response) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(response);
            throw null;
        }
        SingleSource singleSourceColorUtils = ColorUtils(response);
        int i3 = FlutterError + 69;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return singleSourceColorUtils;
    }

    private static final SingleSource ColorUtils(Function1 function1, Object obj) {
        return (SingleSource) FlutterError(new Object[]{function1, obj}, 1063741915, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1063741915, AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource IsEnabledMessageCompanion(Response response) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(response);
        int i4 = IsEnabledMessage + 57;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 62 / 0;
        }
        return singleSourceFlutterError;
    }

    public static /* synthetic */ SingleSource IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 61;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSource = (SingleSource) FlutterError(new Object[]{function1, obj}, 1063741915, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), -1063741915, AbstractC0374c.IsEnabledMessage());
        int i4 = IsEnabledMessage + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return singleSource;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Response response) {
        return (SingleSource) FlutterError(new Object[]{response}, -1140319568, AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), AbstractC0374c.IsEnabledMessage(), 1140319569, AbstractC0374c.IsEnabledMessage());
    }

    public static /* synthetic */ SingleSource ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SingleSource singleSourceFlutterError = FlutterError(function1, obj);
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
        int i5 = FlutterError + 23;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return singleSourceFlutterError;
    }
}
