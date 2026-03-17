package androidx.core.view.accessibility;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AccessibilityNodeProviderCompat {
    private final Object ColorUtilsCompanion;

    public void ColorUtilsCompanion(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, String str, Bundle bundle) {
    }

    public AccessibilityNodeInfoCompat IsEnabledMessage(int i) {
        return null;
    }

    public List<AccessibilityNodeInfoCompat> IsEnabledMessage(String str, int i) {
        return null;
    }

    public boolean IsEnabledMessage(int i, int i2, Bundle bundle) {
        return false;
    }

    public AccessibilityNodeInfoCompat IsEnabledMessageCompanion(int i) {
        return null;
    }

    static class AccessibilityNodeProviderApi19 extends AccessibilityNodeProvider {
        final AccessibilityNodeProviderCompat ColorUtils;

        AccessibilityNodeProviderApi19(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            this.ColorUtils = accessibilityNodeProviderCompat;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(i);
            if (accessibilityNodeInfoCompatIsEnabledMessageCompanion == null) {
                return null;
            }
            return accessibilityNodeInfoCompatIsEnabledMessageCompanion.IPostMessageServiceStub();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText(String str, int i) {
            List<AccessibilityNodeInfoCompat> listIsEnabledMessage = this.ColorUtils.IsEnabledMessage(str, i);
            if (listIsEnabledMessage == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listIsEnabledMessage.size();
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add(listIsEnabledMessage.get(i2).IPostMessageServiceStub());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i, int i2, Bundle bundle) {
            return this.ColorUtils.IsEnabledMessage(i, i2, bundle);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatIsEnabledMessage = this.ColorUtils.IsEnabledMessage(i);
            if (accessibilityNodeInfoCompatIsEnabledMessage == null) {
                return null;
            }
            return accessibilityNodeInfoCompatIsEnabledMessage.IPostMessageServiceStub();
        }
    }

    static class AccessibilityNodeProviderApi26 extends AccessibilityNodeProviderApi19 {
        AccessibilityNodeProviderApi26(AccessibilityNodeProviderCompat accessibilityNodeProviderCompat) {
            super(accessibilityNodeProviderCompat);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.ColorUtils.ColorUtilsCompanion(i, AccessibilityNodeInfoCompat.ColorUtils(accessibilityNodeInfo), str, bundle);
        }
    }

    public AccessibilityNodeProviderCompat() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.ColorUtilsCompanion = new AccessibilityNodeProviderApi26(this);
        } else {
            this.ColorUtilsCompanion = new AccessibilityNodeProviderApi19(this);
        }
    }

    public AccessibilityNodeProviderCompat(Object obj) {
        this.ColorUtilsCompanion = obj;
    }

    public Object FlutterError() {
        return this.ColorUtilsCompanion;
    }
}
