package br.com.xpinc.antifraud.domain.models;

import com.adobe.marketing.mobile.flutter.flutter_aepcore.FlutterAEPCoreDataBridge;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.sse.EventSource;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\t\n\u000b\f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse;", "", "<init>", "()V", "Failure", "Event", "Open", "Close", "EventType", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Close;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Event;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Failure;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Open;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class AntifraudResponseListenResponse {
    private AntifraudResponseListenResponse() {
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ2\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Failure;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "", "throwable", "Lokhttp3/Response;", "response", "<init>", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Ljava/lang/Throwable;", "component3", "()Lokhttp3/Response;", "copy", "(Lokhttp3/sse/EventSource;Ljava/lang/Throwable;Lokhttp3/Response;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Failure;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource", "Ljava/lang/Throwable;", "getThrowable", "Lokhttp3/Response;", "getResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Failure extends AntifraudResponseListenResponse {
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
            int i2 = ColorUtilsCompanion + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.eventSource.hashCode();
            Throwable th = this.throwable;
            int iHashCode3 = 0;
            if (th == null) {
                int i2 = ColorUtils + 81;
                int i3 = i2 % 128;
                ColorUtilsCompanion = i3;
                iHashCode = i2 % 2 != 0 ? 1 : 0;
                int i4 = i3 + 51;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            } else {
                iHashCode = th.hashCode();
            }
            Response response = this.response;
            if (response != null) {
                iHashCode3 = response.hashCode();
                int i6 = ColorUtilsCompanion + 69;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            return (((iHashCode2 * 31) + iHashCode) * 31) + iHashCode3;
        }

        public final Throwable getThrowable() {
            int i = 2 % 2;
            int i2 = ColorUtils + 29;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            Throwable th = this.throwable;
            int i4 = i3 + 21;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return th;
        }

        public final Response getResponse() {
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            Response response = this.response;
            int i5 = i3 + 25;
            ColorUtils = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 40 / 0;
            }
            return response;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            EventSource eventSource = this.eventSource;
            if (i3 == 0) {
                int i4 = 99 / 0;
            }
            return eventSource;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtils + 43;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Failure)) {
                int i4 = ColorUtils + 97;
                ColorUtilsCompanion = i4 % 128;
                return i4 % 2 != 0;
            }
            Failure failure = (Failure) other;
            if (Intrinsics.areEqual(this.eventSource, failure.eventSource)) {
                return Intrinsics.areEqual(this.throwable, failure.throwable) && !(Intrinsics.areEqual(this.response, failure.response) ^ true);
            }
            int i5 = ColorUtilsCompanion + 23;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }

        public final Failure copy(EventSource eventSource, Throwable throwable, Response response) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Failure failure = new Failure(eventSource, throwable, response);
            int i2 = ColorUtilsCompanion + 95;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 17 / 0;
            }
            return failure;
        }

        public final Response component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 23;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            Response response = this.response;
            int i5 = i3 + 123;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 65 / 0;
            }
            return response;
        }

        public final Throwable component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 115;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            Throwable th = this.throwable;
            int i4 = i2 + 87;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return th;
            }
            throw null;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 71;
            int i3 = i2 % 128;
            ColorUtils = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 117;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return eventSource;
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
                int i3 = ColorUtils + 83;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                response = failure.response;
            }
            Failure failureCopy = failure.copy(eventSource, th, response);
            int i5 = ColorUtils + 93;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return failureCopy;
            }
            throw null;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016JD\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0014J\u0010\u0010\u001f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0012R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0014R\u001c\u0010\n\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0016"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Event;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "type", "", "antifraudId", "", "status", "action", "<init>", "(Lokhttp3/sse/EventSource;Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;Ljava/lang/String;ILjava/lang/Integer;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "component3", "()Ljava/lang/String;", "component4", "()I", "component5", "()Ljava/lang/Integer;", "copy", "(Lokhttp3/sse/EventSource;Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;Ljava/lang/String;ILjava/lang/Integer;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Event;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "Lokhttp3/sse/EventSource;", "getEventSource", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "getType", "Ljava/lang/String;", "getAntifraudId", "I", "getStatus", "Ljava/lang/Integer;", "getAction"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Event extends AntifraudResponseListenResponse {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;
        private final Integer action;
        private final String antifraudId;
        private final EventSource eventSource;
        private final int status;
        private final EventType type;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Event(EventSource eventSource, EventType eventType, String str, int i, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i2 & 4) != 0) {
                int i3 = IsEnabledMessage + 25;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                str = "";
            }
            String str2 = str;
            int value = (i2 & 8) != 0 ? AntifraudOperationStatus.NOTHING_TO_DO.getValue() : i;
            if ((i2 & 16) != 0) {
                int i5 = ColorUtilsCompanion + 23;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                int i7 = 2 % 2;
                num = null;
            }
            this(eventSource, eventType, str2, value, num);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Event(EventSource eventSource, EventType eventType, String str, int i, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(eventSource, "");
            Intrinsics.checkNotNullParameter(eventType, "");
            Intrinsics.checkNotNullParameter(str, "");
            this.eventSource = eventSource;
            this.type = eventType;
            this.antifraudId = str;
            this.status = i;
            this.action = num;
        }

        public final String toString() {
            int i = 2 % 2;
            EventSource eventSource = this.eventSource;
            EventType eventType = this.type;
            String str = this.antifraudId;
            int i2 = this.status;
            Integer num = this.action;
            StringBuilder sb = new StringBuilder("Event(eventSource=");
            sb.append(eventSource);
            sb.append(", type=");
            sb.append(eventType);
            sb.append(", antifraudId=");
            sb.append(str);
            sb.append(", status=");
            sb.append(i2);
            sb.append(", action=");
            sb.append(num);
            sb.append(")");
            String string = sb.toString();
            int i3 = IsEnabledMessage + 23;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            return string;
        }

        public final int hashCode() {
            int i;
            int i2 = 2 % 2;
            int i3 = IsEnabledMessage + 29;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                this.eventSource.hashCode();
                this.type.hashCode();
                this.antifraudId.hashCode();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.eventSource.hashCode();
            int iHashCode2 = this.type.hashCode();
            int iHashCode3 = this.antifraudId.hashCode();
            int i4 = this.status;
            Integer num = this.action;
            if (num == null) {
                int i5 = IsEnabledMessage + 79;
                ColorUtilsCompanion = i5 % 128;
                i = i5 % 2 == 0 ? 1 : 0;
            } else {
                int iHashCode4 = num.hashCode();
                int i6 = IsEnabledMessage + 35;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                i = iHashCode4;
            }
            return (((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + i4) * 31) + i;
        }

        public final EventType getType() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 69;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            EventType eventType = this.type;
            int i4 = i2 + 101;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return eventType;
        }

        public final int getStatus() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 83;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            int i4 = this.status;
            if (i3 != 0) {
                int i5 = 25 / 0;
            }
            return i4;
        }

        public final EventSource getEventSource() {
            EventSource eventSource;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 39;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                eventSource = this.eventSource;
                int i4 = 81 / 0;
            } else {
                eventSource = this.eventSource;
            }
            int i5 = i2 + 61;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return eventSource;
            }
            throw null;
        }

        public final String getAntifraudId() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                return this.antifraudId;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Integer getAction() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 5;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            Object obj = null;
            if (i2 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            Integer num = this.action;
            int i4 = i3 + 99;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return num;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                int i2 = ColorUtilsCompanion + 5;
                int i3 = i2 % 128;
                IsEnabledMessage = i3;
                int i4 = i2 % 2;
                int i5 = i3 + 3;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 79 / 0;
                }
                return false;
            }
            Event event = (Event) other;
            if (!Intrinsics.areEqual(this.eventSource, event.eventSource) || !Intrinsics.areEqual(this.type, event.type) || !Intrinsics.areEqual(this.antifraudId, event.antifraudId)) {
                return false;
            }
            if (this.status == event.status) {
                return Intrinsics.areEqual(this.action, event.action);
            }
            int i7 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }

        public final Event copy(EventSource eventSource, EventType type, String antifraudId, int status, Integer action) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Intrinsics.checkNotNullParameter(type, "");
            Intrinsics.checkNotNullParameter(antifraudId, "");
            Event event = new Event(eventSource, type, antifraudId, status, action);
            int i2 = ColorUtilsCompanion + 9;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return event;
        }

        public final Integer component5() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 5;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            Integer num = this.action;
            int i5 = i3 + 125;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return num;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final int component4() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 117;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.status;
            int i6 = i2 + 87;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return i5;
        }

        public final String component3() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 115;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            String str = this.antifraudId;
            int i5 = i3 + 85;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 36 / 0;
            }
            return str;
        }

        public final EventType component2() {
            EventType eventType;
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 9;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                eventType = this.type;
                int i4 = 40 / 0;
            } else {
                eventType = this.type;
            }
            int i5 = i2 + 23;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return eventType;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 47;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return eventSource;
            }
            throw null;
        }

        public static /* synthetic */ Event copy$default(Event event, EventSource eventSource, EventType eventType, String str, int i, Integer num, int i2, Object obj) {
            int i3 = 2 % 2;
            if ((i2 & 1) != 0) {
                int i4 = ColorUtilsCompanion + 109;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                eventSource = event.eventSource;
            }
            EventSource eventSource2 = eventSource;
            if ((i2 & 2) != 0) {
                int i6 = ColorUtilsCompanion + 65;
                IsEnabledMessage = i6 % 128;
                int i7 = i6 % 2;
                eventType = event.type;
                if (i7 != 0) {
                    int i8 = 35 / 0;
                }
            }
            EventType eventType2 = eventType;
            if ((i2 & 4) != 0) {
                int i9 = IsEnabledMessage + 51;
                ColorUtilsCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    String str2 = event.antifraudId;
                    throw null;
                }
                str = event.antifraudId;
            }
            String str3 = str;
            if ((i2 & 8) != 0) {
                int i10 = ColorUtilsCompanion;
                int i11 = i10 + 93;
                IsEnabledMessage = i11 % 128;
                if (i11 % 2 != 0) {
                    int i12 = event.status;
                    throw null;
                }
                i = event.status;
                int i13 = i10 + 101;
                IsEnabledMessage = i13 % 128;
                int i14 = i13 % 2;
            }
            int i15 = i;
            if ((i2 & 16) != 0) {
                num = event.action;
            }
            return event.copy(eventSource2, eventType2, str3, i15, num);
        }
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Open;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "Lokhttp3/Response;", "response", "<init>", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)V", "component1", "()Lokhttp3/sse/EventSource;", "component2", "()Lokhttp3/Response;", "copy", "(Lokhttp3/sse/EventSource;Lokhttp3/Response;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Open;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource", "Lokhttp3/Response;", "getResponse"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Open extends AntifraudResponseListenResponse {
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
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
            int i2 = FlutterError + 79;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                return string;
            }
            throw null;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int iHashCode2 = this.eventSource.hashCode();
            Response response = this.response;
            if (response == null) {
                int i2 = ColorUtilsCompanion + 61;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                iHashCode = 0;
            } else {
                iHashCode = response.hashCode();
            }
            int i4 = (iHashCode2 * 31) + iHashCode;
            int i5 = FlutterError + 61;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final Response getResponse() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 123;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            Response response = this.response;
            int i5 = i2 + 69;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                return response;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 81;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            EventSource eventSource = this.eventSource;
            if (i3 == 0) {
                int i4 = 34 / 0;
            }
            return eventSource;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = ColorUtilsCompanion + 79;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Open)) {
                return false;
            }
            Open open = (Open) other;
            if (!Intrinsics.areEqual(this.eventSource, open.eventSource)) {
                return false;
            }
            if (Intrinsics.areEqual(this.response, open.response)) {
                return true;
            }
            int i4 = ColorUtilsCompanion + 41;
            FlutterError = i4 % 128;
            return i4 % 2 == 0;
        }

        public final Open copy(EventSource eventSource, Response response) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Open open = new Open(eventSource, response);
            int i2 = FlutterError + 33;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return open;
        }

        public final Response component2() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 1;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            Response response = this.response;
            int i5 = i3 + 125;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return response;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 109;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i3 + 23;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                return eventSource;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static /* synthetic */ Open copy$default(Open open, EventSource eventSource, Response response, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = ColorUtilsCompanion + 59;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    eventSource = open.eventSource;
                    int i4 = 63 / 0;
                } else {
                    eventSource = open.eventSource;
                }
            }
            if ((i & 2) != 0) {
                int i5 = FlutterError + 105;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    response = open.response;
                    int i6 = 7 / 0;
                } else {
                    response = open.response;
                }
            }
            return open.copy(eventSource, response);
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Close;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse;", "Lokhttp3/sse/EventSource;", FlutterAEPCoreDataBridge.EVENT_SOURCE_KEY, "<init>", "(Lokhttp3/sse/EventSource;)V", "component1", "()Lokhttp3/sse/EventSource;", "copy", "(Lokhttp3/sse/EventSource;)Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$Close;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lokhttp3/sse/EventSource;", "getEventSource"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Close extends AntifraudResponseListenResponse {
        private static int ColorUtilsCompanion = 0;
        private static int IsEnabledMessageCompanion = 1;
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
            int i2 = IsEnabledMessageCompanion + 125;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 25;
            IsEnabledMessageCompanion = i2 % 128;
            Object obj = null;
            if (i2 % 2 == 0) {
                this.eventSource.hashCode();
                obj.hashCode();
                throw null;
            }
            int iHashCode = this.eventSource.hashCode();
            int i3 = ColorUtilsCompanion + 113;
            IsEnabledMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                return iHashCode;
            }
            obj.hashCode();
            throw null;
        }

        public final EventSource getEventSource() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion;
            int i3 = i2 + 93;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i2 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return eventSource;
            }
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 69;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (this == other) {
                int i4 = i3 + 89;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return true;
            }
            if (other instanceof Close) {
                return Intrinsics.areEqual(this.eventSource, ((Close) other).eventSource);
            }
            int i6 = i3 + 95;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Close copy(EventSource eventSource) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(eventSource, "");
            Close close = new Close(eventSource);
            int i2 = ColorUtilsCompanion + 55;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return close;
        }

        public final EventSource component1() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 43;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            EventSource eventSource = this.eventSource;
            int i5 = i2 + 109;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return eventSource;
        }

        public static /* synthetic */ Close copy$default(Close close, EventSource eventSource, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    EventSource eventSource2 = close.eventSource;
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                eventSource = close.eventSource;
            }
            Close closeCopy = close.copy(eventSource);
            int i4 = ColorUtilsCompanion + 33;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return closeCopy;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "", "<init>", "()V", "HealthCheck", "Data", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType$Data;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType$HealthCheck;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class EventType {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType$HealthCheck;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class HealthCheck extends EventType {
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;
            public static final HealthCheck INSTANCE = new HealthCheck();

            private HealthCheck() {
                super(null);
            }

            static {
                int i = ColorUtilsCompanion + 105;
                ColorUtils = i % 128;
                int i2 = i % 2;
            }
        }

        private EventType() {
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType$Data;", "Lbr/com/xpinc/antifraud/domain/models/AntifraudResponseListenResponse$EventType;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Data extends EventType {
            private static int ColorUtils = 0;
            private static int FlutterError = 1;
            public static final Data INSTANCE = new Data();

            private Data() {
                super(null);
            }

            static {
                int i = FlutterError + 63;
                ColorUtils = i % 128;
                if (i % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        public /* synthetic */ EventType(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ AntifraudResponseListenResponse(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
