package br.com.xpinc.termspolicy.core.data.service.interceptor;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyApimInterceptor;", "Lokhttp3/Interceptor;", "<init>", "()V", "Companion", "Header"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class TermsPolicyApimInterceptor implements Interceptor {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessageCompanion = 1;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyApimInterceptor$Header;", "", "", "p0", "<init>", "(Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Header {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String IsEnabledMessage;

        private Header(String str) {
            this.IsEnabledMessage = str;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Header(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = ColorUtilsCompanion;
                int i3 = i2 + 19;
                FlutterError = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    obj.hashCode();
                    throw null;
                }
                int i4 = i2 + 85;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
                str = null;
            }
            this(str);
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            StringBuilder sb = new StringBuilder("Header(IsEnabledMessage=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 101;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            String str = this.IsEnabledMessage;
            if (str == null) {
                int i2 = ColorUtilsCompanion + 51;
                FlutterError = i2 % 128;
                return i2 % 2 == 0 ? 1 : 0;
            }
            int iHashCode = str.hashCode();
            int i3 = FlutterError + 19;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 4 / 3;
            }
            return iHashCode;
        }

        public final boolean equals(Object p0) {
            int i = 2 % 2;
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Header)) {
                int i2 = FlutterError + 97;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return false;
                }
                throw null;
            }
            if (!Intrinsics.areEqual(this.IsEnabledMessage, ((Header) p0).IsEnabledMessage)) {
                return false;
            }
            int i3 = FlutterError + 9;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return true;
        }

        public Header() {
            this(null, 1, 0 == true ? 1 : 0);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/termspolicy/core/data/service/interceptor/TermsPolicyApimInterceptor$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtils + 5;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
