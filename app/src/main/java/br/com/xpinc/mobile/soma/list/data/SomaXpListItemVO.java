package br.com.xpinc.mobile.soma.list.data;

import android.os.Parcel;
import android.os.Parcelable;
import br.com.xpinc.mobile.soma.list.data.ItemType;
import br.com.xpinc.mobile.soma.list.data.TimelineItemCardType;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "Landroid/os/Parcelable;", "<init>", "()V", "Header", "Item", "HeaderSkeleton", "ItemSkeleton", "Empty", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$HeaderSkeleton;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$ItemSkeleton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SomaXpListItemVO implements Parcelable {
    private SomaXpListItemVO() {
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Header;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "", "title", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getValue"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Header extends SomaXpListItemVO {
        public static final Parcelable.Creator<Header> CREATOR = new Creator();
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError;
        private static int IsEnabledMessage;
        private final String title;
        private final String value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(String str, String str2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.value = str2;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Header(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i & 2) != 0) {
                int i2 = ColorUtilsCompanion + 107;
                int i3 = i2 % 128;
                FlutterError = i3;
                if (i2 % 2 != 0) {
                    throw null;
                }
                int i4 = i3 + 61;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 2 % 2;
                }
                str2 = null;
            }
            this(str, str2);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Header> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Header[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Header[] headerArrFlutterError = FlutterError(i);
                if (i4 != 0) {
                    int i5 = 10 / 0;
                }
                return headerArrFlutterError;
            }

            private static Header[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 27;
                int i4 = i3 % 128;
                IsEnabledMessageCompanion = i4;
                int i5 = i3 % 2;
                Header[] headerArr = new Header[i];
                int i6 = i4 + 93;
                ColorUtils = i6 % 128;
                if (i6 % 2 != 0) {
                    return headerArr;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Header createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 31;
                ColorUtils = i2 % 128;
                if (i2 % 2 == 0) {
                    FlutterError(parcel);
                    throw null;
                }
                Header headerFlutterError = FlutterError(parcel);
                int i3 = IsEnabledMessageCompanion + 3;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                return headerFlutterError;
            }

            private static Header FlutterError(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Header header = new Header(parcel.readString(), parcel.readString());
                int i2 = IsEnabledMessageCompanion + 67;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return header;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeString(this.title);
            p0.writeString(this.value);
            int i4 = ColorUtilsCompanion + 47;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = FlutterError + 107;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 95;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                return str;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 123;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 79;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 43 / 0;
            }
            return str;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 7;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 9;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 43 / 0;
            }
            return 0;
        }

        static {
            int i = IsEnabledMessage + 71;
            ColorUtils = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fBS\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b%\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010("}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Item;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "", "id", "title", "value", "Lbr/com/xpinc/mobile/soma/list/data/ItemType;", "type", "", "Lbr/com/xpinc/mobile/soma/list/data/TitleSubtitleVO;", "subtitle", "imageUrl", "Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;", SpaySdk.EXTRA_CARD_TYPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/list/data/ItemType;Ljava/util/List;Ljava/lang/String;Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "getTitle", "getValue", "Lbr/com/xpinc/mobile/soma/list/data/ItemType;", "getType", "()Lbr/com/xpinc/mobile/soma/list/data/ItemType;", "Ljava/util/List;", "getSubtitle", "()Ljava/util/List;", "getImageUrl", "Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;", "getCardType", "()Lbr/com/xpinc/mobile/soma/list/data/TimelineItemCardType;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Item extends SomaXpListItemVO {
        public static final Parcelable.Creator<Item> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion;
        private final TimelineItemCardType cardType;
        private final String id;
        private final String imageUrl;
        private final List<TitleSubtitleVO> subtitle;
        private final String title;
        private final ItemType type;
        private final String value;

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Item(String str, String str2, String str3, ItemType itemType, List list, String str4, TimelineItemCardType timelineItemCardType, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str5;
            String str6;
            TimelineItemCardType timelineItemCardType2;
            if ((i & 1) != 0) {
                int i2 = IsEnabledMessageCompanion + 63;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
                str5 = null;
            } else {
                str5 = str;
            }
            if ((i & 32) != 0) {
                int i5 = IsEnabledMessageCompanion;
                int i6 = i5 + 73;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
                int i8 = i5 + 13;
                ColorUtilsCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 2 % 2;
                }
                str6 = null;
            } else {
                str6 = str4;
            }
            if ((i & 64) != 0) {
                int i10 = IsEnabledMessageCompanion + 7;
                ColorUtilsCompanion = i10 % 128;
                if (i10 % 2 == 0) {
                    throw null;
                }
                timelineItemCardType2 = null;
            } else {
                timelineItemCardType2 = timelineItemCardType;
            }
            this(str5, str2, str3, itemType, (List<TitleSubtitleVO>) list, str6, timelineItemCardType2);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Item(String str, String str2, String str3, ItemType itemType, List<TitleSubtitleVO> list, String str4, TimelineItemCardType timelineItemCardType) {
            super(null);
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(itemType, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.id = str;
            this.title = str2;
            this.value = str3;
            this.type = itemType;
            this.subtitle = list;
            this.imageUrl = str4;
            this.cardType = timelineItemCardType;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Item(String str, String str2, String str3, String str4, List list, String str5, String str6, int i, DefaultConstructorMarker defaultConstructorMarker) {
            String str7;
            String str8;
            String str9;
            if ((i & 1) != 0) {
                int i2 = 2 % 2;
                str7 = null;
            } else {
                str7 = str;
            }
            if ((i & 32) != 0) {
                int i3 = IsEnabledMessageCompanion + 117;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    int i4 = 10 / 0;
                }
                str8 = null;
            } else {
                str8 = str5;
            }
            if ((i & 64) != 0) {
                int i5 = IsEnabledMessageCompanion + 23;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
                int i6 = 2 % 2;
                str9 = null;
            } else {
                str9 = str6;
            }
            this(str7, str2, str3, str4, (List<TitleSubtitleVO>) list, str8, str9);
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public Item(String str, String str2, String str3, String str4, List<TitleSubtitleVO> list, String str5, String str6) {
            Intrinsics.checkNotNullParameter(str2, "");
            Intrinsics.checkNotNullParameter(str3, "");
            Intrinsics.checkNotNullParameter(str4, "");
            Intrinsics.checkNotNullParameter(list, "");
            ItemType.Companion companion = ItemType.INSTANCE;
            ItemType itemTypeIsEnabledMessage = ItemType.Companion.IsEnabledMessage(str4);
            TimelineItemCardType timelineItemCardTypeColorUtilsCompanion = null;
            if (str6 != null) {
                int i = ColorUtilsCompanion + 115;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    TimelineItemCardType.Companion companion2 = TimelineItemCardType.INSTANCE;
                    timelineItemCardTypeColorUtilsCompanion = TimelineItemCardType.Companion.ColorUtilsCompanion(str6);
                    int i2 = IsEnabledMessageCompanion + 9;
                    ColorUtilsCompanion = i2 % 128;
                    if (i2 % 2 == 0) {
                        int i3 = 4 % 3;
                    } else {
                        int i4 = 2 % 2;
                    }
                } else {
                    TimelineItemCardType.Companion companion3 = TimelineItemCardType.INSTANCE;
                    TimelineItemCardType.Companion.ColorUtilsCompanion(str6);
                    timelineItemCardTypeColorUtilsCompanion.hashCode();
                    throw null;
                }
            }
            this(str, str2, str3, itemTypeIsEnabledMessage, list, (String) null, timelineItemCardTypeColorUtilsCompanion, 32, (DefaultConstructorMarker) null);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeString(this.id);
            p0.writeString(this.title);
            p0.writeString(this.value);
            p0.writeString(this.type.name());
            List<TitleSubtitleVO> list = this.subtitle;
            p0.writeInt(list.size());
            Iterator<TitleSubtitleVO> it = list.iterator();
            while (!(!it.hasNext())) {
                it.next().writeToParcel(p0, p1);
            }
            p0.writeString(this.imageUrl);
            TimelineItemCardType timelineItemCardType = this.cardType;
            if (timelineItemCardType == null) {
                p0.writeInt(0);
                return;
            }
            p0.writeInt(1);
            p0.writeString(timelineItemCardType.name());
            int i4 = ColorUtilsCompanion + 35;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String getValue() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 9;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.value;
            int i5 = i3 + 117;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final ItemType getType() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 45;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            ItemType itemType = this.type;
            int i4 = i3 + 7;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return itemType;
            }
            throw null;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 97;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            String str = this.title;
            int i4 = i2 + 35;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 6 / 0;
            }
            return str;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Item> {
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Item[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 25;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Item[] itemArrFlutterError = FlutterError(i);
                int i5 = ColorUtils + 119;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 46 / 0;
                }
                return itemArrFlutterError;
            }

            private static Item[] FlutterError(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils;
                int i4 = i3 + 111;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Item[] itemArr = new Item[i];
                int i6 = i3 + 93;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    return itemArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Item createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 37;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    ColorUtilsCompanion(parcel);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                Item itemColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i3 = ColorUtils + 41;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    int i4 = 54 / 0;
                }
                return itemColorUtilsCompanion;
            }

            private static Item ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                ItemType itemTypeValueOf = ItemType.valueOf(parcel.readString());
                int i2 = parcel.readInt();
                ArrayList arrayList = new ArrayList(i2);
                int i3 = IsEnabledMessageCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                int i5 = 0;
                while (i5 != i2) {
                    int i6 = ColorUtils + 109;
                    IsEnabledMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        arrayList.add(TitleSubtitleVO.CREATOR.createFromParcel(parcel));
                        i5 += 34;
                    } else {
                        arrayList.add(TitleSubtitleVO.CREATOR.createFromParcel(parcel));
                        i5++;
                    }
                }
                return new Item(string, string2, string3, itemTypeValueOf, arrayList, parcel.readString(), parcel.readInt() == 0 ? null : TimelineItemCardType.valueOf(parcel.readString()));
            }
        }

        public final List<TitleSubtitleVO> getSubtitle() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 55;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            List<TitleSubtitleVO> list = this.subtitle;
            int i5 = i3 + 83;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 48 / 0;
            }
            return list;
        }

        public final String getImageUrl() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 99;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.imageUrl;
            int i5 = i2 + 47;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 79;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 29;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final TimelineItemCardType getCardType() {
            TimelineItemCardType timelineItemCardType;
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion;
            int i3 = i2 + 61;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                timelineItemCardType = this.cardType;
                int i4 = 74 / 0;
            } else {
                timelineItemCardType = this.cardType;
            }
            int i5 = i2 + 19;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            return timelineItemCardType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtilsCompanion = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = FlutterError + 13;
            ColorUtils = i % 128;
            if (i % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$HeaderSkeleton;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class HeaderSkeleton extends SomaXpListItemVO {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;
        public static final HeaderSkeleton INSTANCE = new HeaderSkeleton();
        public static final Parcelable.Creator<HeaderSkeleton> CREATOR = new Creator();

        private HeaderSkeleton() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<HeaderSkeleton> {
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ HeaderSkeleton[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 43;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                HeaderSkeleton[] headerSkeletonArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = IsEnabledMessageCompanion + 37;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return headerSkeletonArrIsEnabledMessageCompanion;
            }

            private static HeaderSkeleton[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 59;
                IsEnabledMessageCompanion = i3 % 128;
                HeaderSkeleton[] headerSkeletonArr = new HeaderSkeleton[i];
                if (i3 % 2 == 0) {
                    int i4 = 11 / 0;
                }
                return headerSkeletonArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ HeaderSkeleton createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtils + 31;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessage(parcel);
                }
                IsEnabledMessage(parcel);
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static HeaderSkeleton IsEnabledMessage(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 7;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                HeaderSkeleton headerSkeleton = HeaderSkeleton.INSTANCE;
                int i4 = ColorUtils + 77;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 31 / 0;
                }
                return headerSkeleton;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 7;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(i3 != 0 ? 0 : 1);
            int i4 = ColorUtils + 61;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 19;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 85;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return 0;
        }

        static {
            int i = IsEnabledMessageCompanion + 99;
            FlutterError = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$ItemSkeleton;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "<init>", "()V", "", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ItemSkeleton extends SomaXpListItemVO {
        private static int ColorUtilsCompanion = 1;
        private static int FlutterError = 0;
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;
        public static final ItemSkeleton INSTANCE = new ItemSkeleton();
        public static final Parcelable.Creator<ItemSkeleton> CREATOR = new Creator();

        private ItemSkeleton() {
            super(null);
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<ItemSkeleton> {
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ ItemSkeleton[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 5;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                ItemSkeleton[] itemSkeletonArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = FlutterError + 93;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return itemSkeletonArrIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static ItemSkeleton[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 43;
                int i4 = i3 % 128;
                ColorUtilsCompanion = i4;
                int i5 = i3 % 2;
                ItemSkeleton[] itemSkeletonArr = new ItemSkeleton[i];
                int i6 = i4 + 113;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    return itemSkeletonArr;
                }
                throw null;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ ItemSkeleton createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = FlutterError + 111;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                ItemSkeleton itemSkeletonColorUtilsCompanion = ColorUtilsCompanion(parcel);
                int i4 = ColorUtilsCompanion + 69;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return itemSkeletonColorUtilsCompanion;
            }

            private static ItemSkeleton ColorUtilsCompanion(Parcel parcel) {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                parcel.readInt();
                ItemSkeleton itemSkeleton = ItemSkeleton.INSTANCE;
                int i4 = FlutterError + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return itemSkeleton;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeInt(1);
            int i4 = IsEnabledMessage + 107;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 85;
            int i3 = i2 % 128;
            IsEnabledMessage = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 103;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return 0;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        static {
            int i = FlutterError + 33;
            IsEnabledMessageCompanion = i % 128;
            if (i % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0016\u0010\n"}, d2 = {"Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO$Empty;", "Lbr/com/xpinc/mobile/soma/list/data/SomaXpListItemVO;", "", "title", "", "iconRes", "iconTint", "<init>", "(Ljava/lang/String;II)V", "describeContents", "()I", "Landroid/os/Parcel;", "p0", "p1", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "I", "getIconRes", "getIconTint"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Empty extends SomaXpListItemVO {
        public static final Parcelable.Creator<Empty> CREATOR = new Creator();
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;
        private static int IsEnabledMessageCompanion = 1;
        private final int iconRes;
        private final int iconTint;
        private final String title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Empty(String str, int i, int i2) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.title = str;
            this.iconRes = i;
            this.iconTint = i2;
        }

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Empty> {
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Empty[] newArray(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Empty[] emptyArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(i);
                int i5 = IsEnabledMessage + 55;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return emptyArrIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            private static Empty[] IsEnabledMessageCompanion(int i) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 15;
                int i4 = i3 % 128;
                IsEnabledMessage = i4;
                int i5 = i3 % 2;
                Empty[] emptyArr = new Empty[i];
                int i6 = i4 + 85;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 72 / 0;
                }
                return emptyArr;
            }

            @Override // android.os.Parcelable.Creator
            public final /* synthetic */ Empty createFromParcel(Parcel parcel) {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 35;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Empty emptyFlutterError = FlutterError(parcel);
                if (i3 == 0) {
                    int i4 = 29 / 0;
                }
                int i5 = IsEnabledMessage + 83;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return emptyFlutterError;
            }

            private static Empty FlutterError(Parcel parcel) {
                int i = 2 % 2;
                Intrinsics.checkNotNullParameter(parcel, "");
                Empty empty = new Empty(parcel.readString(), parcel.readInt(), parcel.readInt());
                int i2 = IsEnabledMessage + 67;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return empty;
            }
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel p0, int p1) {
            int i = 2 % 2;
            int i2 = FlutterError + 9;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            p0.writeString(this.title);
            p0.writeInt(this.iconRes);
            p0.writeInt(this.iconTint);
            int i4 = FlutterError + 13;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }

        public final String getTitle() {
            int i = 2 % 2;
            int i2 = FlutterError + 93;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            String str = this.title;
            int i5 = i3 + 43;
            FlutterError = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 11 / 0;
            }
            return str;
        }

        public final int getIconTint() {
            int i = 2 % 2;
            int i2 = FlutterError + 35;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            int i4 = this.iconTint;
            int i5 = i3 + 79;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return i4;
        }

        public final int getIconRes() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 35;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = this.iconRes;
            int i6 = i2 + 109;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return i5;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 47;
            FlutterError = i2 % 128;
            return i2 % 2 == 0 ? 1 : 0;
        }

        static {
            int i = ColorUtils + 67;
            IsEnabledMessageCompanion = i % 128;
            int i2 = i % 2;
        }
    }

    public /* synthetic */ SomaXpListItemVO(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
