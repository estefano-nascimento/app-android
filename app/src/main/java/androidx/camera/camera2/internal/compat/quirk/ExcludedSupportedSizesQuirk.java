package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import android.util.Size;
import androidx.camera.core.Logger;
import androidx.camera.core.impl.Quirk;
import com.dynatrace.android.agent.AdkSettings;
import com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ExcludedSupportedSizesQuirk implements Quirk {
    static boolean ColorUtils() {
        return ("OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) || ("OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6T".equalsIgnoreCase(Build.DEVICE));
    }

    public static List<Size> ColorUtilsCompanion(String str, int i) {
        if ("OnePlus".equalsIgnoreCase(Build.BRAND) && "OnePlus6".equalsIgnoreCase(Build.DEVICE)) {
            ArrayList arrayList = new ArrayList();
            if (str.equals(AdkSettings.PLATFORM_TYPE_MOBILE) && i == 256) {
                arrayList.add(new Size(4160, 3120));
                arrayList.add(new Size(4000, ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO));
            }
            return arrayList;
        }
        if (!"OnePlus".equalsIgnoreCase(Build.BRAND) || !"OnePlus6T".equalsIgnoreCase(Build.DEVICE)) {
            Logger.IsEnabledMessageCompanion();
            return Collections.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        if (str.equals(AdkSettings.PLATFORM_TYPE_MOBILE) && i == 256) {
            arrayList2.add(new Size(4160, 3120));
            arrayList2.add(new Size(4000, ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO));
        }
        return arrayList2;
    }
}
