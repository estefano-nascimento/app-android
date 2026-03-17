package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.eventhub.EventHubConstants;
import com.adobe.marketing.mobile.util.DataReader;
import com.adobe.marketing.mobile.util.MapUtils;
import com.adobe.marketing.mobile.util.StringUtils;
import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class ImplementationDetails {
    private static final byte[] $$a = {4, 32, -127, -11, -15, 0, -6, -9, 1, 0, Ascii.SI, -13};
    private static final int $$b = 177;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:11:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(byte r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 * 5
            int r6 = r6 + 97
            int r8 = r8 * 4
            int r0 = r8 + 3
            byte[] r1 = com.adobe.marketing.mobile.ImplementationDetails.$$a
            int r7 = r7 * 2
            int r7 = 6 - r7
            byte[] r0 = new byte[r0]
            int r8 = r8 + 2
            r2 = 0
            if (r1 != 0) goto L18
            r3 = r7
            r4 = r2
            goto L2d
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L28:
            r3 = r1[r7]
            r5 = r3
            r3 = r6
            r6 = r5
        L2d:
            int r7 = r7 + 1
            int r6 = -r6
            int r6 = r6 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adobe.marketing.mobile.ImplementationDetails.a(byte, byte, byte, java.lang.Object[]):void");
    }

    ImplementationDetails() {
    }

    static Map<String, Object> fromEventHubState(Map<String, Object> map) {
        String string;
        if (MapUtils.isNullOrEmpty(map)) {
            return null;
        }
        String coreVersion = getCoreVersion(map);
        String wrapperName = getWrapperName(getWrapperType(map));
        HashMap map2 = new HashMap();
        byte b = $$a[5];
        Object[] objArr = new Object[1];
        a(b, r2[8], b, objArr);
        map2.put("environment", (String) objArr[0]);
        StringBuilder sb = new StringBuilder();
        sb.append(coreVersion);
        sb.append("+3.0.2");
        map2.put(EventHubConstants.EventDataKeys.VERSION, sb.toString());
        StringBuilder sb2 = new StringBuilder("https://ns.adobe.com/experience/mobilesdk/android");
        if (StringUtils.isNullOrEmpty(wrapperName)) {
            string = "";
        } else {
            StringBuilder sb3 = new StringBuilder("/");
            sb3.append(wrapperName);
            string = sb3.toString();
        }
        sb2.append(string);
        map2.put("name", sb2.toString());
        return new HashMap<String, Object>(map2) { // from class: com.adobe.marketing.mobile.ImplementationDetails.1
            final /* synthetic */ Map val$implementationDetails;

            {
                this.val$implementationDetails = map2;
                put("implementationDetails", map2);
            }
        };
    }

    private static String getCoreVersion(Map<String, Object> map) {
        if (map == null) {
            return Global.UNKNOWN;
        }
        String strOptString = DataReader.optString(map, EventHubConstants.EventDataKeys.VERSION, null);
        return StringUtils.isNullOrEmpty(strOptString) ? Global.UNKNOWN : strOptString;
    }

    private static String getWrapperType(Map<String, Object> map) {
        if (map == null) {
            return null;
        }
        if (!map.containsKey(EventHubConstants.EventDataKeys.WRAPPER)) {
            return WrapperType.NONE.getWrapperTag();
        }
        return DataReader.optString(DataReader.optTypedMap(Object.class, map, EventHubConstants.EventDataKeys.WRAPPER, null), "type", null);
    }

    private static String getWrapperName(String str) {
        if (WrapperType.NONE.getWrapperTag().equals(str)) {
            return "";
        }
        WrapperType wrapperTypeFromString = WrapperType.fromString(str);
        if (wrapperTypeFromString == WrapperType.CORDOVA) {
            return "cordova";
        }
        if (wrapperTypeFromString != WrapperType.FLUTTER) {
            return wrapperTypeFromString == WrapperType.REACT_NATIVE ? "reactnative" : wrapperTypeFromString == WrapperType.UNITY ? "unity" : wrapperTypeFromString == WrapperType.XAMARIN ? "xamarin" : Global.UNKNOWN;
        }
        byte b = $$a[8];
        Object[] objArr = new Object[1];
        a(b, r3[5], b, objArr);
        return (String) objArr[0];
    }
}
