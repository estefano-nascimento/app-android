package br.com.xpinc.stock.commonsui.characteristic.di;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.inject.Qualifier;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes2.dex */
@Qualifier
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\b\u0012\u0006\u0010\u0003\u001a\u00020\u0002"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicPublisherQualifier;", "", "Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicPublisherQualifier$Publisher;", "value", "Publisher"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface StockCharacteristicPublisherQualifier {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Lbr/com/xpinc/stock/commonsui/characteristic/di/StockCharacteristicPublisherQualifier$Publisher;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Publisher {
        private static final /* synthetic */ Publisher[] ColorUtilsCompanion;
        private static final /* synthetic */ EnumEntries FlutterError;
        private static int IsEnabledMessage = 0;
        private static int ToggleMessage = 1;
        private static int ToggleMessageCompanion = 1;
        private static int WakelockPlusApi;
        public static final Publisher IsEnabledMessageCompanion = new Publisher("CHANGE_NUMBER_LINES", 0);
        public static final Publisher ColorUtils = new Publisher("PUBLISH_SUBJECT_QUOTE", 1);

        private Publisher(String str, int i) {
        }

        static {
            Publisher[] publisherArrFlutterError = FlutterError();
            ColorUtilsCompanion = publisherArrFlutterError;
            FlutterError = EnumEntriesKt.enumEntries(publisherArrFlutterError);
            int i = ToggleMessage + 91;
            WakelockPlusApi = i % 128;
            int i2 = i % 2;
        }

        public static Publisher valueOf(String str) {
            int i = 2 % 2;
            int i2 = ToggleMessageCompanion + 53;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Publisher publisher = (Publisher) Enum.valueOf(Publisher.class, str);
            int i4 = ToggleMessageCompanion + 17;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 == 0) {
                return publisher;
            }
            throw null;
        }

        public static Publisher[] values() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 31;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Publisher[] publisherArr = (Publisher[]) ColorUtilsCompanion.clone();
            int i4 = ToggleMessageCompanion + 73;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            return publisherArr;
        }

        private static final /* synthetic */ Publisher[] FlutterError() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ToggleMessageCompanion = i2 % 128;
            Publisher[] publisherArr = new Publisher[2];
            if (i2 % 2 == 0) {
                publisherArr[0] = IsEnabledMessageCompanion;
                publisherArr[1] = ColorUtils;
            } else {
                publisherArr[0] = IsEnabledMessageCompanion;
                publisherArr[1] = ColorUtils;
            }
            return publisherArr;
        }
    }
}
