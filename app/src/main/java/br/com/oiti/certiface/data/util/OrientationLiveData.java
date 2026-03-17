package br.com.oiti.certiface.data.util;

import android.hardware.camera2.CameraCharacteristics;
import androidx.view.LiveData;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u000bJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0014¢\u0006\u0004\b\u0006\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/oiti/certiface/data/util/OrientationLiveData;", "Landroidx/lifecycle/LiveData;", "", "", "onActive", "()V", "onInactive", "Lbr/com/oiti/certiface/data/util/OrientationLiveData$listener$1;", "IsEnabledMessageCompanion", "Lbr/com/oiti/certiface/data/util/OrientationLiveData$listener$1;", "ColorUtils", "Companion"}, k = 1, mv = {1, 4, 2})
public final class OrientationLiveData extends LiveData<Integer> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final OrientationLiveData$listener$1 ColorUtils;

    @Override // androidx.view.LiveData
    public final void onActive() {
        super.onActive();
        this.ColorUtils.enable();
    }

    @Override // androidx.view.LiveData
    public final void onInactive() {
        super.onInactive();
        this.ColorUtils.disable();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/oiti/certiface/data/util/OrientationLiveData$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final /* synthetic */ int ColorUtils(CameraCharacteristics cameraCharacteristics, int i) {
            Object obj = cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION);
            Intrinsics.checkNotNull(obj);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            int iIntValue = ((Number) obj).intValue();
            int i2 = 0;
            if (i != 0) {
                if (i == 1) {
                    i2 = 90;
                } else if (i == 2) {
                    i2 = 180;
                } else if (i == 3) {
                    i2 = 270;
                }
            }
            Integer num = (Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING);
            return ((iIntValue - (i2 * ((num == null || num.intValue() != 0) ? -1 : 1))) + SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
        }
    }
}
