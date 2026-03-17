package br.com.xp.push.pendingItem.fragments.pdf.domain;

import br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IInteractor;", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;", "p0", "<init>", "(Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;)V", "", "Lio/reactivex/Single;", "Lkotlin/Pair;", "", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "ColorUtils", "Lbr/com/xp/push/pendingItem/fragments/pdf/domain/PdfViewContract$IRepository;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewInteractor implements PdfViewContract.IInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final PdfViewContract.IRepository FlutterError;

    @Inject
    public PdfViewInteractor(PdfViewContract.IRepository iRepository) {
        Intrinsics.checkNotNullParameter(iRepository, "");
        this.FlutterError = iRepository;
    }

    private static final Pair ColorUtilsCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 43;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Pair pair = (Pair) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewContract.IInteractor
    public final Single<Pair<Boolean, InputStream>> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<Response<ResponseBody>> singleColorUtils = this.FlutterError.ColorUtils(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewInteractor$$ExternalSyntheticLambda0
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pairM368$r8$lambda$OkKJ13zHPSnZ0tYzmMiVq_WhM = PdfViewInteractor.m368$r8$lambda$OkKJ13zHPSnZ0tYzmMiVq_WhM((Response) obj);
                int i5 = IsEnabledMessage + 61;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return pairM368$r8$lambda$OkKJ13zHPSnZ0tYzmMiVq_WhM;
                }
                throw null;
            }
        };
        Single map = singleColorUtils.map(new Function() { // from class: br.com.xp.push.pendingItem.fragments.pdf.domain.PdfViewInteractor$$ExternalSyntheticLambda1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 63;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Pair pair$r8$lambda$eiroMPwTpBIBesKRPUXgETCMdOg = PdfViewInteractor.$r8$lambda$eiroMPwTpBIBesKRPUXgETCMdOg(function1, obj);
                int i5 = IsEnabledMessageCompanion + 83;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return pair$r8$lambda$eiroMPwTpBIBesKRPUXgETCMdOg;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = ColorUtilsCompanion + 83;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final Pair ColorUtils(Response response) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(response, "");
        boolean zIsSuccessful = response.rawResponse.isSuccessful();
        T t = response.body;
        Intrinsics.checkNotNull(t);
        Pair pair = new Pair(Boolean.valueOf(zIsSuccessful), ((ResponseBody) t).byteStream());
        int i2 = IsEnabledMessageCompanion + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return pair;
        }
        throw null;
    }

    public static /* synthetic */ Pair $r8$lambda$eiroMPwTpBIBesKRPUXgETCMdOg(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Pair pairColorUtilsCompanion = ColorUtilsCompanion(function1, obj);
        int i4 = IsEnabledMessageCompanion + 73;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 91 / 0;
        }
        return pairColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: $r8$lambda$OkKJ13z-HPSnZ0tYzmMiV-q_WhM, reason: not valid java name */
    public static /* synthetic */ Pair m368$r8$lambda$OkKJ13zHPSnZ0tYzmMiVq_WhM(Response response) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(response);
            throw null;
        }
        Pair pairColorUtils = ColorUtils(response);
        int i3 = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return pairColorUtils;
    }
}
