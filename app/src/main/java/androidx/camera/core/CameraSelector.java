package androidx.camera.core;

import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.LensFacingCameraFilter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraSelector {
    public static final CameraSelector ColorUtilsCompanion;
    public static final CameraSelector IsEnabledMessage;
    public LinkedHashSet<CameraFilter> IsEnabledMessageCompanion;

    @Retention(RetentionPolicy.SOURCE)
    public @interface LensFacing {
    }

    static {
        Builder builder = new Builder();
        builder.IsEnabledMessage.add(new LensFacingCameraFilter(0));
        ColorUtilsCompanion = new CameraSelector(builder.IsEnabledMessage);
        Builder builder2 = new Builder();
        builder2.IsEnabledMessage.add(new LensFacingCameraFilter(1));
        IsEnabledMessage = new CameraSelector(builder2.IsEnabledMessage);
    }

    public CameraSelector(LinkedHashSet<CameraFilter> linkedHashSet) {
        this.IsEnabledMessageCompanion = linkedHashSet;
    }

    public final List<CameraInfo> ColorUtilsCompanion(List<CameraInfo> list) {
        ArrayList arrayList = new ArrayList(list);
        List<CameraInfo> arrayList2 = new ArrayList<>(list);
        Iterator<CameraFilter> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            arrayList2 = it.next().FlutterError(Collections.unmodifiableList(arrayList2));
            if (arrayList2.isEmpty()) {
                throw new IllegalArgumentException("No available camera can be found.");
            }
            if (!arrayList.containsAll(arrayList2)) {
                throw new IllegalArgumentException("The output isn't contained in the input.");
            }
            arrayList.retainAll(arrayList2);
        }
        return arrayList2;
    }

    public final LinkedHashSet<CameraInternal> FlutterError(LinkedHashSet<CameraInternal> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<CameraInternal> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().ToggleMessage());
        }
        List<CameraInfo> listColorUtilsCompanion = ColorUtilsCompanion(arrayList);
        LinkedHashSet<CameraInternal> linkedHashSet2 = new LinkedHashSet<>();
        for (CameraInternal cameraInternal : linkedHashSet) {
            if (listColorUtilsCompanion.contains(cameraInternal.ToggleMessage())) {
                linkedHashSet2.add(cameraInternal);
            }
        }
        return linkedHashSet2;
    }

    public final Integer IsEnabledMessageCompanion() {
        Integer num = null;
        for (CameraFilter cameraFilter : this.IsEnabledMessageCompanion) {
            if (cameraFilter instanceof LensFacingCameraFilter) {
                Integer numValueOf = Integer.valueOf(((LensFacingCameraFilter) cameraFilter).IsEnabledMessage);
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public static final class Builder {
        public final LinkedHashSet<CameraFilter> IsEnabledMessage;

        public Builder() {
            this.IsEnabledMessage = new LinkedHashSet<>();
        }

        private Builder(LinkedHashSet<CameraFilter> linkedHashSet) {
            this.IsEnabledMessage = new LinkedHashSet<>(linkedHashSet);
        }

        public static Builder FlutterError(CameraSelector cameraSelector) {
            return new Builder(cameraSelector.IsEnabledMessageCompanion);
        }
    }
}
