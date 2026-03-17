package br.com.xpinc.finance.financecomponents.resultlistener;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 176)
public final class ActivityListenerKt$listen$1 implements Function1<ActivityResult, Boolean> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;
    public static final ActivityListenerKt$listen$1 FlutterError = new ActivityListenerKt$listen$1();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private static Boolean IsEnabledMessageCompanion(ActivityResult activityResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 37;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(activityResult, "");
            Intrinsics.reifiedOperationMarker(3, CoreConstants.Wrapper.Type.REACT_NATIVE);
        } else {
            Intrinsics.checkNotNullParameter(activityResult, "");
            Intrinsics.reifiedOperationMarker(3, CoreConstants.Wrapper.Type.REACT_NATIVE);
        }
        return Boolean.valueOf(activityResult instanceof ActivityResult);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Boolean invoke(ActivityResult activityResult) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Boolean boolIsEnabledMessageCompanion = IsEnabledMessageCompanion(activityResult);
        int i4 = ColorUtils + 111;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return boolIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
