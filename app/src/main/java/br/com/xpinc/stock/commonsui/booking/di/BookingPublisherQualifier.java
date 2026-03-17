package br.com.xpinc.stock.commonsui.booking.di;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Qualifier;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
@Qualifier
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/di/BookingPublisherQualifier;", "", "Lbr/com/xpinc/stock/commonsui/booking/di/BookingPublisherQualifier$Publisher;", "value", "Publisher"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface BookingPublisherQualifier {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/commonsui/booking/di/BookingPublisherQualifier$Publisher;", "", "<init>", "(Ljava/lang/String;I)V", "ColorUtils", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publisher {
        private static final /* synthetic */ EnumEntries ColorUtilsCompanion;
        private static final /* synthetic */ Publisher[] FlutterError;
        private static int IsEnabledMessageCompanion = 0;
        private static int Messages_gKt = 1;
        private static int ToggleMessage = 0;
        private static int ToggleMessageCompanion = 1;
        public static final Publisher ColorUtils = new Publisher("ALL_LISTENER_CONNECTION", 0);
        public static final Publisher IsEnabledMessage = new Publisher("CHANGE_NUMBER_LINES_BOOK", 1);

        private Publisher(String str, int i) {
        }

        static {
            Publisher[] publisherArrColorUtils = ColorUtils();
            FlutterError = publisherArrColorUtils;
            ColorUtilsCompanion = EnumEntriesKt.enumEntries(publisherArrColorUtils);
            int i = ToggleMessage + 51;
            Messages_gKt = i % 128;
            int i2 = i % 2;
        }

        public static Publisher valueOf(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 95;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return (Publisher) Enum.valueOf(Publisher.class, str);
            }
            int i3 = 78 / 0;
            return (Publisher) Enum.valueOf(Publisher.class, str);
        }

        public static Publisher[] values() {
            Publisher[] publisherArr;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 97;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                publisherArr = (Publisher[]) FlutterError.clone();
                int i3 = 26 / 0;
            } else {
                publisherArr = (Publisher[]) FlutterError.clone();
            }
            int i4 = IsEnabledMessageCompanion + 93;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return publisherArr;
        }

        private static final /* synthetic */ Publisher[] ColorUtils() {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 93;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            int i4 = i2 % 2;
            Publisher[] publisherArr = {ColorUtils, IsEnabledMessage};
            int i5 = i3 + 5;
            ToggleMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return publisherArr;
        }
    }
}
