package androidx.camera.camera2.internal.compat.quirk;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.camera.camera2.internal.compat.CameraCharacteristicsCompat;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import androidx.core.util.Preconditions;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class JpegHalCorruptImageQuirk implements SoftwareJpegEncodingPreferredQuirk {
    private static final Set<String> ColorUtilsCompanion = new HashSet(Arrays.asList("heroqltevzw", "heroqltetmo"));
    private static final Set<Integer> IsEnabledMessage;

    static {
        HashSet hashSet = new HashSet();
        IsEnabledMessage = hashSet;
        hashSet.add(1);
        if (Build.VERSION.SDK_INT >= 24) {
            hashSet.add(3);
        }
    }

    static boolean ColorUtils(CameraCharacteristicsCompat cameraCharacteristicsCompat) {
        return ColorUtilsCompanion.contains(Build.DEVICE.toLowerCase(Locale.US)) && IsEnabledMessage.contains(Integer.valueOf(((Integer) Preconditions.IsEnabledMessage((Integer) cameraCharacteristicsCompat.IsEnabledMessageCompanion(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL))).intValue()));
    }
}
