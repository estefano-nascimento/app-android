package br.com.xpinc.credit.network.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0006\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0005\u000b\f\r\u000e\u000f"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V", "Generic", "Network", "Unauthorized", "Response", "Custom", "Type", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Custom;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Generic;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Network;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Response;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Unauthorized;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class NetworkErrorType extends Exception {
    private NetworkErrorType() {
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Generic;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Generic extends NetworkErrorType {
        private static int ColorUtils = 1;
        public static final Generic INSTANCE = new Generic();
        private static int IsEnabledMessageCompanion;

        private Generic() {
            super(null);
        }

        static {
            int i = IsEnabledMessageCompanion + 31;
            ColorUtils = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Network;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Network extends NetworkErrorType {
        private static int ColorUtils = 0;
        public static final Network INSTANCE = new Network();
        private static int IsEnabledMessage = 1;

        private Network() {
            super(null);
        }

        static {
            int i = IsEnabledMessage + 33;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Unauthorized;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Unauthorized extends NetworkErrorType {
        private static int ColorUtilsCompanion = 1;
        public static final Unauthorized INSTANCE = new Unauthorized();
        private static int IsEnabledMessage;

        private Unauthorized() {
            super(null);
        }

        static {
            int i = ColorUtilsCompanion + 119;
            IsEnabledMessage = i % 128;
            int i2 = i % 2;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\tJ4\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\t"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Response;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "", "type", "title", "subtitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/network/model/NetworkErrorType$Response;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getType", "getTitle", "getSubtitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Response extends NetworkErrorType {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private final String subtitle;
        private final String title;
        private final String type;

        public Response(String str, String str2, String str3) {
            super(null);
            this.type = str;
            this.title = str2;
            this.subtitle = str3;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            String str = this.type;
            String str2 = this.title;
            String str3 = this.subtitle;
            StringBuilder sb = new StringBuilder("Response(type=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", subtitle=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            String str = this.type;
            int iHashCode2 = 0;
            if (str == null) {
                int i2 = ColorUtilsCompanion + 125;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str.hashCode();
            }
            String str2 = this.title;
            int iHashCode3 = str2 == null ? 0 : str2.hashCode();
            String str3 = this.subtitle;
            if (str3 != null) {
                int i4 = ColorUtilsCompanion + 31;
                FlutterError = i4 % 128;
                if (i4 % 2 == 0) {
                    str3.hashCode();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                iHashCode2 = str3.hashCode();
            }
            return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 105;
            int i3 = i2 % 128;
            FlutterError = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.type;
            int i4 = i3 + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 21;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 11;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.subtitle;
            int i5 = i3 + 85;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Response)) {
                return false;
            }
            Response response = (Response) other;
            if (!Intrinsics.areEqual(this.type, response.type)) {
                int i2 = ColorUtilsCompanion + 99;
                FlutterError = i2 % 128;
                return i2 % 2 == 0;
            }
            if (Intrinsics.areEqual(this.title, response.title)) {
                return Intrinsics.areEqual(this.subtitle, response.subtitle);
            }
            int i3 = FlutterError + 101;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return false;
        }

        public final Response copy(String type, String title, String subtitle) {
            int i = 2 % 2;
            Response response = new Response(type, title, subtitle);
            int i2 = FlutterError + 91;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 77 / 0;
            }
            return response;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 109;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.subtitle;
            int i5 = i2 + 9;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 64 / 0;
            }
            return str;
        }

        public final String component2() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 1;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                str = this.title;
                int i4 = 81 / 0;
            } else {
                str = this.title;
            }
            int i5 = i2 + 37;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component1() {
            String str;
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 37;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 == 0) {
                str = this.type;
                int i4 = 53 / 0;
            } else {
                str = this.type;
            }
            int i5 = i3 + 19;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ Response copy$default(Response response, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                str = response.type;
                int i3 = FlutterError + 125;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                str2 = response.title;
            }
            if ((i & 4) != 0) {
                int i5 = FlutterError + 109;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    String str4 = response.subtitle;
                    throw null;
                }
                str3 = response.subtitle;
            }
            return response.copy(str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000eJ\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u000eJB\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\"\u0010\u000eR\u001a\u0010\b\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b#\u0010\u000e"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Custom;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType;", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;", "type", "", "imageResource", "title", "subtitle", "buttonTitle", "<init>", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "copy", "(Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/credit/network/model/NetworkErrorType$Custom;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;", "getType", "Ljava/lang/String;", "getImageResource", "getTitle", "getSubtitle", "getButtonTitle"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Custom extends NetworkErrorType {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String buttonTitle;
        private final String imageResource;
        private final String subtitle;
        private final String title;
        private final Type type;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Custom(Type type, String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 1) != 0) {
                int i2 = FlutterError + 65;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    type = Type.ERROR;
                    int i3 = FlutterError + 51;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        int i4 = 2 % 2;
                    }
                } else {
                    Type type2 = Type.ERROR;
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
            this(type, str, str2, str3, str4);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Custom(Type type, String str, String str2, String str3, String str4) {
            super(null);
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            this.type = type;
            this.imageResource = str;
            this.title = str2;
            this.subtitle = str3;
            this.buttonTitle = str4;
        }

        @Override // java.lang.Throwable
        public final String toString() {
            int i = 2 % 2;
            Type type = this.type;
            String str = this.imageResource;
            String str2 = this.title;
            String str3 = this.subtitle;
            String str4 = this.buttonTitle;
            StringBuilder sb = new StringBuilder("Custom(type=");
            sb.append(type);
            sb.append(", imageResource=");
            sb.append(str);
            sb.append(", title=");
            sb.append(str2);
            sb.append(", subtitle=");
            sb.append(str3);
            sb.append(", buttonTitle=");
            sb.append(str4);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 71;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 25;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (((((((this.type.hashCode() * 31) + this.imageResource.hashCode()) * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.buttonTitle.hashCode();
            int i4 = ColorUtils + 21;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final Type getType() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.type;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 113;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.title;
            int i4 = i3 + 107;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getSubtitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            String str = this.subtitle;
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final String getImageResource() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.imageResource;
            if (i3 != 0) {
                int i4 = 67 / 0;
            }
            return str;
        }

        public final String getButtonTitle() {
            int i = 2 % 2;
            int i2 = ColorUtils + 95;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.buttonTitle;
            int i4 = i3 + 43;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = FlutterError + 55;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            if (this == other) {
                int i5 = i3 + 81;
                FlutterError = i5 % 128;
                if (i5 % 2 == 0) {
                    return true;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (!(other instanceof Custom)) {
                return false;
            }
            Custom custom = (Custom) other;
            if (this.type != custom.type) {
                return false;
            }
            if (!Intrinsics.areEqual(this.imageResource, custom.imageResource)) {
                int i6 = FlutterError + 23;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.title, custom.title)) {
                return Intrinsics.areEqual(this.subtitle, custom.subtitle) && Intrinsics.areEqual(this.buttonTitle, custom.buttonTitle);
            }
            int i8 = ColorUtils + 111;
            FlutterError = i8 % 128;
            return i8 % 2 != 0;
        }

        public final Custom copy(Type type, String imageResource, String title, String subtitle, String buttonTitle) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(imageResource, "");
            Intrinsics.checkNotNullParameter(title, "");
            Intrinsics.checkNotNullParameter(subtitle, "");
            Intrinsics.checkNotNullParameter(buttonTitle, "");
            Custom custom = new Custom(type, imageResource, title, subtitle, buttonTitle);
            int i2 = FlutterError + 29;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return custom;
        }

        public final String component5() {
            int i = 2 % 2;
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.buttonTitle;
            int i5 = i3 + 89;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component4() {
            String str;
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                str = this.subtitle;
                int i4 = 48 / 0;
            } else {
                str = this.subtitle;
            }
            int i5 = i3 + 11;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = FlutterError + 41;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.title;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = ColorUtils + 103;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return this.imageResource;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Type component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Type type = this.type;
            int i5 = i3 + 67;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return type;
        }

        public static /* synthetic */ Custom copy$default(Custom custom, Type type, String str, String str2, String str3, String str4, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils;
            int i4 = i3 + 119;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            if ((i & 1) != 0) {
                int i6 = i3 + 83;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    Type type2 = custom.type;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                type = custom.type;
            }
            Type type3 = type;
            if ((i & 2) != 0) {
                int i7 = FlutterError + 29;
                ColorUtils = i7 % 128;
                int i8 = i7 % 2;
                str = custom.imageResource;
                if (i8 == 0) {
                    int i9 = 16 / 0;
                }
            }
            String str5 = str;
            if ((i & 4) != 0) {
                str2 = custom.title;
            }
            String str6 = str2;
            if ((i & 8) != 0) {
                str3 = custom.subtitle;
            }
            String str7 = str3;
            if ((i & 16) != 0) {
                str4 = custom.buttonTitle;
                int i10 = FlutterError + 65;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
            }
            return custom.copy(type3, str5, str6, str7, str4);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/credit/network/model/NetworkErrorType$Type;", "", "<init>", "(Ljava/lang/String;I)V", "INFO", "ERROR"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        private static int ColorUtils = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final Type INFO = new Type("INFO", 0);
        public static final Type ERROR = new Type("ERROR", 1);

        private Type(String str, int i) {
        }

        static {
            Type[] typeArr$values = $values();
            $VALUES = typeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr$values);
            int i = IsEnabledMessageCompanion + 9;
            IsEnabledMessage = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static Type valueOf(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 15;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Type type = (Type) Enum.valueOf(Type.class, str);
            int i4 = ColorUtils + 33;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 16 / 0;
            }
            return type;
        }

        public static Type[] values() {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Type[] typeArr = (Type[]) $VALUES.clone();
            int i3 = ColorUtils + 77;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return typeArr;
        }

        public static EnumEntries<Type> getEntries() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            FlutterError = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            EnumEntries<Type> enumEntries = $ENTRIES;
            int i4 = i2 + 81;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return enumEntries;
            }
            throw null;
        }

        private static final /* synthetic */ Type[] $values() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 65;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            Type[] typeArr = {INFO, ERROR};
            int i5 = i2 + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return typeArr;
        }
    }

    public /* synthetic */ NetworkErrorType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
