package br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain;

import io.reactivex.Single;
import io.reactivex.functions.Function;
import java.io.InputStream;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b"}, d2 = {"Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractorImpl;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfInteractor;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;", "p0", "<init>", "(Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;)V", "", "Lio/reactivex/Single;", "Ljava/io/InputStream;", "IsEnabledMessage", "(Ljava/lang/String;)Lio/reactivex/Single;", "Lbr/com/xp/push/shoppingCart/presentation/fragment/pdf/domain/PushPdfRepository;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushPdfInteractorImpl implements PushPdfInteractor {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final PushPdfRepository FlutterError;

    @Inject
    public PushPdfInteractorImpl(PushPdfRepository pushPdfRepository) {
        Intrinsics.checkNotNullParameter(pushPdfRepository, "");
        this.FlutterError = pushPdfRepository;
    }

    private static final InputStream IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        InputStream inputStream = (InputStream) function1.invoke(obj);
        int i4 = IsEnabledMessageCompanion + 63;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 21 / 0;
        }
        return inputStream;
    }

    @Override // br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractor
    public final Single<InputStream> IsEnabledMessage(String p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Single<ResponseBody> singleIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion(p0);
        final Function1 function1 = new Function1() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractorImpl$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 35;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                InputStream inputStream$r8$lambda$4rcrc6bgFX9t1O8jTfwmOrLE1No = PushPdfInteractorImpl.$r8$lambda$4rcrc6bgFX9t1O8jTfwmOrLE1No((ResponseBody) obj);
                int i5 = ColorUtils + 3;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return inputStream$r8$lambda$4rcrc6bgFX9t1O8jTfwmOrLE1No;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        };
        Single map = singleIsEnabledMessageCompanion.map(new Function() { // from class: br.com.xp.push.shoppingCart.presentation.fragment.pdf.domain.PushPdfInteractorImpl$$ExternalSyntheticLambda1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 5;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Function1 function12 = function1;
                if (i4 != 0) {
                    return PushPdfInteractorImpl.$r8$lambda$UAWD5q4dWP0oJ2Tkzs0A1LEfL5g(function12, obj);
                }
                PushPdfInteractorImpl.$r8$lambda$UAWD5q4dWP0oJ2Tkzs0A1LEfL5g(function12, obj);
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "");
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return map;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final InputStream IsEnabledMessageCompanion(ResponseBody responseBody) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(responseBody, "");
        InputStream inputStreamByteStream = responseBody.byteStream();
        int i4 = FlutterError + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return inputStreamByteStream;
        }
        throw null;
    }

    public static /* synthetic */ InputStream $r8$lambda$UAWD5q4dWP0oJ2Tkzs0A1LEfL5g(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        InputStream inputStreamIsEnabledMessage = IsEnabledMessage(function1, obj);
        int i4 = IsEnabledMessageCompanion + 15;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return inputStreamIsEnabledMessage;
    }

    public static /* synthetic */ InputStream $r8$lambda$4rcrc6bgFX9t1O8jTfwmOrLE1No(ResponseBody responseBody) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 73;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        InputStream inputStreamIsEnabledMessageCompanion = IsEnabledMessageCompanion(responseBody);
        int i4 = IsEnabledMessageCompanion + 31;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return inputStreamIsEnabledMessageCompanion;
    }
}
