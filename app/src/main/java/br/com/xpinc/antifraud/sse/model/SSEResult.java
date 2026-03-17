package br.com.xpinc.antifraud.sse.model;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.sse.EventSource;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEResult;", "", "<init>", "()V", "Failure", "Event", "Open", "Close", "Lbr/com/xpinc/antifraud/sse/model/SSEResult$Close;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult$Event;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult$Failure;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult$Open;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SSEResult {
    private SSEResult() {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEResult$Failure;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "", "throwable", "Lokhttp3/Response;", "response", "<init>", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Ljava/lang/Throwable;", "component3", "()Lokhttp3/Response;", "copy", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)Lbr/com/xpinc/antifraud/sse/model/SSEResult$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource", "Ljava/lang/Throwable;", "getThrowable", "Lokhttp3/Response;", "getResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure extends SSEResult {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;
        private final EventSource eventSource;
        private final Response response;
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Failure(EventSource eventSource, Throwable th, Response response) {
            super(null);
            Intrinsics.checkNotNullParameter(eventSource, "");
            this.eventSource = eventSource;
            this.throwable = th;
            this.response = response;
        }

        public final String toString() {
            int i = 2 % 2;
            EventSource eventSource = this.eventSource;
            Throwable th = this.throwable;
            Response response = this.response;
            StringBuilder sb = new StringBuilder("Failure(eventSource=");
            sb.append(eventSource);
            sb.append(", throwable=");
            sb.append(th);
            sb.append(", response=");
            sb.append(response);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtils + 17;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            Throwable th;
            int iHashCode2;
            int i = 2 % 2;
            int i2 = ColorUtils + 111;
            ColorUtilsCompanion = i2 % 128;
            int iHashCode3 = 0;
            if (i2 % 2 != 0) {
                iHashCode = this.eventSource.hashCode();
                th = this.throwable;
                iHashCode2 = 1;
                if (th != null) {
                    iHashCode3 = 1;
                    iHashCode2 = iHashCode3;
                    iHashCode3 = th.hashCode();
                }
                int i3 = ColorUtilsCompanion + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            } else {
                iHashCode = this.eventSource.hashCode();
                th = this.throwable;
                if (th == null) {
                    iHashCode2 = 0;
                    int i32 = ColorUtilsCompanion + 43;
                    ColorUtils = i32 % 128;
                    int i42 = i32 % 2;
                }
                iHashCode2 = iHashCode3;
                iHashCode3 = th.hashCode();
            }
            Response response = this.response;
            if (response != null) {
                iHashCode2 = response.hashCode();
            }
            return (((iHashCode * 31) + iHashCode3) * 31) + iHashCode2;
        }

        public final Throwable getThrowable() {
            int i = 2 % 2;
            int i2 = ColorUtils + 121;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Throwable th = this.throwable;
            int i5 = i3 + 99;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return th;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Response getResponse() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return this.response;
            }
            throw null;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 53;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                return eventSource;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Failure)) {
                return false;
            }
            Failure failure = (Failure) other;
            if (!Intrinsics.areEqual(this.eventSource, failure.eventSource)) {
                return false;
            }
            Object obj = null;
            if (Intrinsics.areEqual(this.throwable, failure.throwable)) {
                if (!Intrinsics.areEqual(this.response, failure.response)) {
                    int i2 = ColorUtilsCompanion + 39;
                    ColorUtils = i2 % 128;
                    int i3 = i2 % 2;
                    return false;
                }
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    return true;
                }
                throw null;
            }
            int i5 = ColorUtilsCompanion;
            int i6 = i5 + 113;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 65;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }

        public final Failure copy(EventSource eventSource, Throwable throwable, Response response) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Failure failure = new Failure(eventSource, throwable, response);
            int i2 = ColorUtilsCompanion + 41;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return failure;
        }

        public final Response component3() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 89;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            Response response = this.response;
            int i4 = i2 + 123;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return response;
            }
            throw null;
        }

        public final Throwable component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 57;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Throwable th = this.throwable;
            int i5 = i3 + 71;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return th;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 7;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            EventSource eventSource = this.eventSource;
            int i4 = i3 + 75;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return eventSource;
            }
            throw null;
        }

        public static /* synthetic */ Failure copy$default(Failure failure, EventSource eventSource, Throwable th, Response response, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                eventSource = failure.eventSource;
            }
            if ((i & 2) != 0) {
                th = failure.throwable;
            }
            if ((i & 4) != 0) {
                int i3 = ColorUtilsCompanion + 85;
                int i4 = i3 % 128;
                ColorUtils = i4;
                int i5 = i3 % 2;
                response = failure.response;
                int i6 = i4 + 123;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
            Failure failureCopy = failure.copy(eventSource, th, response);
            int i8 = ColorUtils + 125;
            ColorUtilsCompanion = i8 % 128;
            if (i8 % 2 == 0) {
                return failureCopy;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ>\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001a\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001d\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b \u0010\r"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEResult$Event;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "", "id", "type", "data", "<init>", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Ljava/lang/String;", "component3", "component4", "copy", "(Lokhttp3/sse/EventSource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/antifraud/sse/model/SSEResult$Event;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Lokhttp3/sse/EventSource;", "getEventSource", "Ljava/lang/String;", "getId", "getType", "getData"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Event extends SSEResult {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final String data;
        private final EventSource eventSource;
        private final String id;
        private final String type;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(EventSource eventSource, String str, String str2, String str3) {
            super(null);
            Intrinsics.checkNotNullParameter(eventSource, "");
            this.eventSource = eventSource;
            this.id = str;
            this.type = str2;
            this.data = str3;
        }

        public final String toString() {
            int i = 2 % 2;
            EventSource eventSource = this.eventSource;
            String str = this.id;
            String str2 = this.type;
            String str3 = this.data;
            StringBuilder sb = new StringBuilder("Event(eventSource=");
            sb.append(eventSource);
            sb.append(", id=");
            sb.append(str);
            sb.append(", type=");
            sb.append(str2);
            sb.append(", data=");
            sb.append(str3);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 83;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode2 = this.eventSource.hashCode();
            String str = this.id;
            int iHashCode3 = str == null ? 0 : str.hashCode();
            String str2 = this.type;
            if (str2 == null) {
                int i4 = FlutterError + 123;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                iHashCode = 0;
            } else {
                iHashCode = str2.hashCode();
            }
            String str3 = this.data;
            return (((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode) * 31) + (str3 != null ? str3.hashCode() : 0);
        }

        public final String getType() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.type;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 49;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 21;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = FlutterError + 81;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return this.eventSource;
            }
            throw null;
        }

        public final String getData() {
            int i = 2 % 2;
            int i2 = FlutterError + 125;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            String str = this.data;
            int i5 = i3 + 43;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            if (!Intrinsics.areEqual(this.eventSource, event.eventSource)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.id, event.id)) {
                int i2 = FlutterError + 45;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.type, event.type)) {
                return false;
            }
            if (Intrinsics.areEqual(this.data, event.data)) {
                return true;
            }
            int i4 = IsEnabledMessageCompanion + 71;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Event copy(EventSource eventSource, String id, String type, String data) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Event event = new Event(eventSource, id, type, data);
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return event;
            }
            throw null;
        }

        public final String component4() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 87;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.data;
            int i5 = i2 + 61;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 35;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                return this.type;
            }
            throw null;
        }

        public final String component2() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 37;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.id;
            if (i3 == 0) {
                int i4 = 40 / 0;
            }
            return str;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 89;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 23;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 88 / 0;
            }
            return eventSource;
        }

        public static /* synthetic */ Event copy$default(Event event, EventSource eventSource, String str, String str2, String str3, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                eventSource = event.eventSource;
                int i3 = IsEnabledMessageCompanion + 23;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 59;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    str = event.id;
                    int i6 = 85 / 0;
                } else {
                    str = event.id;
                }
            }
            if ((i & 4) != 0) {
                int i7 = FlutterError + 65;
                IsEnabledMessageCompanion = i7 % 128;
                if (i7 % 2 != 0) {
                    String str4 = event.type;
                    throw null;
                }
                str2 = event.type;
            }
            if ((i & 8) != 0) {
                int i8 = IsEnabledMessageCompanion + 11;
                FlutterError = i8 % 128;
                int i9 = i8 % 2;
                str3 = event.data;
            }
            return event.copy(eventSource, str, str2, str3);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEResult$Open;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "Lokhttp3/Response;", "response", "<init>", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Lokhttp3/Response;", "copy", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)Lbr/com/xpinc/antifraud/sse/model/SSEResult$Open;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource", "Lokhttp3/Response;", "getResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Open extends SSEResult {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private final EventSource eventSource;
        private final Response response;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Open(EventSource eventSource, Response response) {
            super(null);
            Intrinsics.checkNotNullParameter(eventSource, "");
            this.eventSource = eventSource;
            this.response = response;
        }

        public final String toString() {
            int i = 2 % 2;
            EventSource eventSource = this.eventSource;
            Response response = this.response;
            StringBuilder sb = new StringBuilder("Open(eventSource=");
            sb.append(eventSource);
            sb.append(", response=");
            sb.append(response);
            sb.append(")");
            String string = sb.toString();
            int i2 = ColorUtilsCompanion + 77;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 8 / 0;
            }
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 31;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                this.eventSource.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode2 = this.eventSource.hashCode();
            Response response = this.response;
            if (response == null) {
                int i3 = ColorUtilsCompanion + 55;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                iHashCode = 0;
            } else {
                iHashCode = response.hashCode();
            }
            return (iHashCode2 * 31) + iHashCode;
        }

        public final Response getResponse() {
            Response response;
            int i = 2 % 2;
            int i2 = ColorUtils + 83;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 == 0) {
                response = this.response;
                int i4 = 41 / 0;
            } else {
                response = this.response;
            }
            int i5 = i3 + 7;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return response;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 13;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return this.eventSource;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Open)) {
                return false;
            }
            Open open = (Open) other;
            if (!Intrinsics.areEqual(this.eventSource, open.eventSource)) {
                int i2 = ColorUtilsCompanion + 83;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.response, open.response)) {
                return true;
            }
            int i4 = ColorUtils;
            int i5 = i4 + 39;
            ColorUtilsCompanion = i5 % 128;
            boolean z = i5 % 2 == 0;
            int i6 = i4 + 101;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return z;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Open copy(EventSource eventSource, Response response) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Open open = new Open(eventSource, response);
            int i2 = ColorUtilsCompanion + 35;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                return open;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Response component2() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 27;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            Response response = this.response;
            int i5 = i2 + 21;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return response;
            }
            throw null;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 39;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            EventSource eventSource = this.eventSource;
            if (i3 == 0) {
                int i4 = 74 / 0;
            }
            return eventSource;
        }

        public static /* synthetic */ Open copy$default(Open open, EventSource eventSource, Response response, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion + 25;
            int i4 = i3 % 128;
            ColorUtils = i4;
            int i5 = i3 % 2;
            if ((i & 1) != 0) {
                int i6 = i4 + 89;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                eventSource = open.eventSource;
                int i8 = i4 + 7;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 == 0) {
                    int i9 = 4 % 4;
                }
            }
            if ((i & 2) != 0) {
                int i10 = ColorUtilsCompanion + 35;
                ColorUtils = i10 % 128;
                int i11 = i10 % 2;
                response = open.response;
            }
            return open.copy(eventSource, response);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/sse/model/SSEResult$Close;", "Lbr/com/xpinc/antifraud/sse/model/SSEResult;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "<init>", "(Lokhttp3/sse/EventSource;)V", "component1", "()Lokhttp3/sse/EventSource;", "copy", "(Lokhttp3/sse/EventSource;)Lbr/com/xpinc/antifraud/sse/model/SSEResult$Close;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Close extends SSEResult {
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final EventSource eventSource;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Close(EventSource eventSource) {
            super(null);
            Intrinsics.checkNotNullParameter(eventSource, "");
            this.eventSource = eventSource;
        }

        public final String toString() {
            int i = 2 % 2;
            EventSource eventSource = this.eventSource;
            StringBuilder sb = new StringBuilder("Close(eventSource=");
            sb.append(eventSource);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 63;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.eventSource.hashCode();
            int i4 = FlutterError + 51;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 3;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i2 + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return eventSource;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Close)) {
                int i2 = IsEnabledMessageCompanion + 51;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.eventSource, ((Close) other).eventSource)) {
                return true;
            }
            int i4 = FlutterError + 87;
            int i5 = i4 % 128;
            IsEnabledMessageCompanion = i5;
            int i6 = i4 % 2;
            int i7 = i5 + 107;
            FlutterError = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 86 / 0;
            }
            return false;
        }

        public final Close copy(EventSource eventSource) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Close close = new Close(eventSource);
            int i2 = FlutterError + 113;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return close;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 109;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return eventSource;
        }

        public static /* synthetic */ Close copy$default(Close close, EventSource eventSource, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 119;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            int i5 = i & 1;
            if (i3 % 2 == 0 ? i5 != 0 : i5 != 0) {
                int i6 = i4 + 3;
                FlutterError = i6 % 128;
                int i7 = i6 % 2;
                eventSource = close.eventSource;
            }
            return close.copy(eventSource);
        }
    }

    public /* synthetic */ SSEResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
