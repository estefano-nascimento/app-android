package br.com.xpinc.acquisition.analytics.domain;

import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import br.com.xpinc.acquisition.analytics.model.AcquisitionAnalyticsEventVO;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0019\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0006\u0010\n"}, d2 = {"Landroidx/fragment/app/Fragment;", "Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "p0", "ColorUtils", "(Landroidx/fragment/app/Fragment;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "Landroid/widget/LinearLayout;", "IsEnabledMessage", "(Landroid/widget/LinearLayout;Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;", "", "p1", "(Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;Ljava/lang/String;)Lbr/com/xpinc/acquisition/analytics/model/AcquisitionAnalyticsEventVO;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionAnalyticsExtensionsKt {
    private static int ColorUtils = 1;
    private static int FlutterError;

    public static final AcquisitionAnalyticsEventVO ColorUtils(Fragment fragment, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = "";
        Intrinsics.checkNotNullParameter(fragment, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        String simpleName = Reflection.getOrCreateKotlinClass(fragment.getClass()).getSimpleName();
        if (simpleName == null) {
            int i4 = ColorUtils + 113;
            int i5 = i4 % 128;
            FlutterError = i5;
            if (i4 % 2 != 0) {
                throw null;
            }
            int i6 = i5 + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
        } else {
            str = simpleName;
        }
        return IsEnabledMessage(acquisitionAnalyticsEventVO, str);
    }

    public static final AcquisitionAnalyticsEventVO IsEnabledMessage(LinearLayout linearLayout, AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(linearLayout, "");
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        String simpleName = Reflection.getOrCreateKotlinClass(linearLayout.getClass()).getSimpleName();
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVOIsEnabledMessage = IsEnabledMessage(acquisitionAnalyticsEventVO, simpleName != null ? simpleName : "");
        int i4 = ColorUtils + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionAnalyticsEventVOIsEnabledMessage;
    }

    private static AcquisitionAnalyticsEventVO IsEnabledMessage(AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVO, String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionAnalyticsEventVO, "");
        Intrinsics.checkNotNullParameter(str, "");
        Map mutableMap = MapsKt.toMutableMap(acquisitionAnalyticsEventVO.getParameters());
        mutableMap.put(FirebaseAnalytics.Param.SCREEN_CLASS, str);
        AcquisitionAnalyticsEventVO acquisitionAnalyticsEventVOCopy$default = AcquisitionAnalyticsEventVO.copy$default(acquisitionAnalyticsEventVO, null, null, mutableMap, 3, null);
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return acquisitionAnalyticsEventVOCopy$default;
        }
        throw null;
    }
}
