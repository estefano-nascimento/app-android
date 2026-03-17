package br.com.xpinc.finance.financecomponents.resultlistener;

import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$1;

/* JADX INFO: loaded from: classes.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR%\u0010\r\u001a\f\u0012\b\u0012\u0006*\u00020\u00040\u00040\t8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8TX\u0095\u0084\u0002¢\u0006\u0006\n\u0004\b\r\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListenerImpl;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResultListener;", "<init>", "()V", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResult;", "p0", "", "FlutterError", "(Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResult;)V", "Lio/reactivex/subjects/PublishSubject;", "IsEnabledMessage", "Lkotlin/Lazy;", "()Lio/reactivex/subjects/PublishSubject;", "ColorUtils", "Lio/reactivex/Observable;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ActivityResultListenerImpl extends ActivityResultListener {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListenerImpl$$ExternalSyntheticLambda0
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 99;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            PublishSubject publishSubjectColorUtils = ActivityResultListenerImpl.ColorUtils();
            int i4 = ColorUtilsCompanion + 105;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return publishSubjectColorUtils;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListenerImpl$$ExternalSyntheticLambda1
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            ActivityResultListenerImpl activityResultListenerImpl = this.IsEnabledMessage;
            if (i3 == 0) {
                return ActivityResultListenerImpl.IsEnabledMessage(activityResultListenerImpl);
            }
            ActivityResultListenerImpl.IsEnabledMessage(activityResultListenerImpl);
            throw null;
        }
    });

    public static /* synthetic */ Object FlutterError(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~(i | i6);
        int i8 = i3 | i7;
        int i9 = (~(i6 | (~i3))) | i;
        int i10 = i + i3 + i2 + ((-1932811043) * i5) + (1521317780 * i4);
        int i11 = i10 * i10;
        int i12 = ((i * (-919556932)) - 154402816) + ((-919556932) * i3) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i2) + ((-2098724864) * i5) + ((-1398800384) * i4) + ((-1444151296) * i11);
        int i13 = (i * 1794637580) + 2133191799 + (i3 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i2 * 1794637741) + (i5 * (-1844343719)) + (i4 * (-1188939004)) + (i11 * (-394526720));
        return i12 + ((i13 * i13) * 821297152) != 1 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    @Inject
    public ActivityResultListenerImpl() {
    }

    private static final PublishSubject ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return publishSubjectIsEnabledMessage;
    }

    private final PublishSubject<ActivityResult> IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PublishSubject<ActivityResult> publishSubject = (PublishSubject) this.ColorUtils.getValue();
        int i3 = IsEnabledMessageCompanion + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return publishSubject;
    }

    private static final Observable ColorUtilsCompanion(ActivityResultListenerImpl activityResultListenerImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(activityResultListenerImpl, "");
        Observable<ActivityResult> observableHide = activityResultListenerImpl.IsEnabledMessage().hide();
        int i4 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 58 / 0;
        }
        return observableHide;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Function1 function1 = (Function1) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        boolean zBooleanValue = ((Boolean) function1.invoke(obj)).booleanValue();
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return Boolean.valueOf(zBooleanValue);
        }
        throw null;
    }

    private static final boolean IsEnabledMessageCompanion(Class cls, ActivityResult activityResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(activityResult, "");
        boolean zAreEqual = Intrinsics.areEqual(activityResult.getClass(), cls);
        int i4 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zAreEqual;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        ActivityResultListenerImpl activityResultListenerImpl = (ActivityResultListenerImpl) objArr[0];
        ActivityResult activityResult = (ActivityResult) objArr[1];
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 17;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activityResult, "");
            activityResultListenerImpl.IsEnabledMessage().onNext(activityResult);
            throw null;
        }
        Intrinsics.checkNotNullParameter(activityResult, "");
        activityResultListenerImpl.IsEnabledMessage().onNext(activityResult);
        int i3 = ColorUtilsCompanion + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.resultlistener.ActivityResultListener
    public final void FlutterError(ActivityResult p0) {
        FlutterError(-1613100241, new Object[]{this, p0}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 1613100241, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils());
    }

    private static final boolean IsEnabledMessageCompanion(Function1 function1, Object obj) {
        return ((Boolean) FlutterError(-743449468, new Object[]{function1, obj}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 743449469, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ PublishSubject ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        PublishSubject publishSubjectColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return publishSubjectColorUtilsCompanion;
    }

    public static /* synthetic */ Observable IsEnabledMessage(ActivityResultListenerImpl activityResultListenerImpl) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(activityResultListenerImpl);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Observable observableColorUtilsCompanion = ColorUtilsCompanion(activityResultListenerImpl);
        int i3 = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return observableColorUtilsCompanion;
    }

    public static /* synthetic */ boolean IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ((Boolean) FlutterError(-743449468, new Object[]{function1, obj}, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 743449469, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
        }
        Object[] objArr = {function1, obj};
        int i3 = 10 / 0;
        return ((Boolean) FlutterError(-743449468, objArr, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), 743449469, FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils(), FlowKt__ErrorsKt$catchImpl$1.ColorUtils())).booleanValue();
    }

    public static /* synthetic */ boolean ColorUtilsCompanion(Class cls, ActivityResult activityResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = IsEnabledMessageCompanion(cls, activityResult);
        int i4 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zIsEnabledMessageCompanion;
    }
}
