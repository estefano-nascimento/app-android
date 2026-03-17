package com.appsflyer.internal;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public interface AFd1ySDK {
    AFa1uSDK values(Context context);

    public static final class AFa1uSDK {
        public final String AFInAppEventType;
        public final float values;

        public AFa1uSDK(float f, String str) {
            this.values = f;
            this.AFInAppEventType = str;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("BatteryData(level=");
            sb.append(this.values);
            sb.append(", charging=");
            sb.append(this.AFInAppEventType);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            int iFloatToIntBits = Float.floatToIntBits(this.values);
            String str = this.AFInAppEventType;
            return (iFloatToIntBits * 31) + (str == null ? 0 : str.hashCode());
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AFa1uSDK)) {
                return false;
            }
            AFa1uSDK aFa1uSDK = (AFa1uSDK) obj;
            return Intrinsics.areEqual((Object) Float.valueOf(this.values), (Object) Float.valueOf(aFa1uSDK.values)) && Intrinsics.areEqual(this.AFInAppEventType, aFa1uSDK.AFInAppEventType);
        }
    }
}
