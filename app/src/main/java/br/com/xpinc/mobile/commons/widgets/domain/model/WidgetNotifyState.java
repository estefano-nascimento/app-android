package br.com.xpinc.mobile.commons.widgets.domain.model;

import com.google.common.net.HttpHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\u0003\u000b\f\r"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState;", "", "<init>", "()V", "", "getId", "()Ljava/lang/String;", "id", "Loading", HttpHeaders.REFRESH, "RemoveMe", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Loading;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Refresh;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$RemoveMe;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class WidgetNotifyState {
    public abstract String getId();

    private WidgetNotifyState() {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Loading;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState;", "", "id", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Loading;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Loading extends WidgetNotifyState {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.id = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            StringBuilder sb = new StringBuilder("Loading(id=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = IsEnabledMessageCompanion + 59;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int iHashCode;
            int i = 2 % 2;
            int i2 = ColorUtils + 79;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                iHashCode = this.id.hashCode();
                int i3 = 40 / 0;
            } else {
                iHashCode = this.id.hashCode();
            }
            int i4 = ColorUtils + 79;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        @Override // br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState
        public final String getId() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 81;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            String str = this.id;
            int i4 = i2 + 41;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            obj.hashCode();
            throw null;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = IsEnabledMessageCompanion + 39;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (other instanceof Loading) {
                return !(Intrinsics.areEqual(this.id, ((Loading) other).id) ^ true);
            }
            int i4 = ColorUtils + 95;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }

        public final Loading copy(String id) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Loading loading = new Loading(id);
            int i2 = ColorUtils + 41;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return loading;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            int i3 = i2 % 128;
            IsEnabledMessageCompanion = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            String str = this.id;
            int i4 = i3 + 87;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return str;
        }

        public static /* synthetic */ Loading copy$default(Loading loading, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = ColorUtils + 49;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            if ((i & 1) != 0) {
                str = loading.id;
            }
            Loading loadingCopy = loading.copy(str);
            int i5 = ColorUtils + 3;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return loadingCopy;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Refresh;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState;", "", "id", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$Refresh;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Refresh extends WidgetNotifyState {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;
        private final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Refresh(String str) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            this.id = str;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            StringBuilder sb = new StringBuilder("Refresh(id=");
            sb.append(str);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 125;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = FlutterError + 79;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = this.id.hashCode();
            int i4 = IsEnabledMessageCompanion + 123;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return iHashCode;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        @Override // br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState
        public final String getId() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 71;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            String str = this.id;
            int i5 = i3 + 5;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 91;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof Refresh)) {
                int i4 = IsEnabledMessageCompanion + 23;
                FlutterError = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (Intrinsics.areEqual(this.id, ((Refresh) other).id)) {
                return true;
            }
            int i6 = FlutterError + 81;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final Refresh copy(String id) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Refresh refresh = new Refresh(id);
            int i2 = IsEnabledMessageCompanion + 49;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return refresh;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 109;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            String str = this.id;
            int i5 = i2 + 103;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 23 / 0;
            }
            return str;
        }

        public static /* synthetic */ Refresh copy$default(Refresh refresh, String str, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError + 23;
            int i4 = i3 % 128;
            IsEnabledMessageCompanion = i4;
            if (i3 % 2 != 0 && (i & 1) != 0) {
                int i5 = i4 + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                str = refresh.id;
            }
            Refresh refreshCopy = refresh.copy(str);
            int i7 = FlutterError + 57;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 22 / 0;
            }
            return refreshCopy;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$RemoveMe;", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState;", "", "id", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;", "item", "<init>", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;)V", "component1", "()Ljava/lang/String;", "component2", "()Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;", "copy", "(Ljava/lang/String;Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;)Lbr/com/xpinc/mobile/commons/widgets/domain/model/WidgetNotifyState$RemoveMe;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "Lbr/com/xpinc/mobile/commons/widgets/domain/model/ItemToRemove;", "getItem"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RemoveMe extends WidgetNotifyState {
        private static int ColorUtils = 1;
        private static int FlutterError;
        private final String id;
        private final ItemToRemove item;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RemoveMe(String str, ItemToRemove itemToRemove) {
            super(null);
            Intrinsics.checkNotNullParameter(str, "");
            Intrinsics.checkNotNullParameter(itemToRemove, "");
            this.id = str;
            this.item = itemToRemove;
        }

        public final String toString() {
            int i = 2 % 2;
            String str = this.id;
            ItemToRemove itemToRemove = this.item;
            StringBuilder sb = new StringBuilder("RemoveMe(id=");
            sb.append(str);
            sb.append(", item=");
            sb.append(itemToRemove);
            sb.append(")");
            String string = sb.toString();
            int i2 = FlutterError + 117;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return string;
        }

        public final int hashCode() {
            int i = 2 % 2;
            int i2 = ColorUtils + 91;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            int iHashCode = (this.id.hashCode() * 31) + this.item.hashCode();
            int i4 = ColorUtils + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return iHashCode;
        }

        public final ItemToRemove getItem() {
            int i = 2 % 2;
            int i2 = ColorUtils + 61;
            int i3 = i2 % 128;
            FlutterError = i3;
            if (i2 % 2 != 0) {
                throw null;
            }
            ItemToRemove itemToRemove = this.item;
            int i4 = i3 + 29;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return itemToRemove;
        }

        @Override // br.com.xpinc.mobile.commons.widgets.domain.model.WidgetNotifyState
        public final String getId() {
            int i = 2 % 2;
            int i2 = ColorUtils + 47;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            String str = this.id;
            if (i3 != 0) {
                int i4 = 38 / 0;
            }
            return str;
        }

        public final boolean equals(Object other) {
            int i = 2 % 2;
            if (this == other) {
                int i2 = FlutterError + 73;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                return true;
            }
            if (!(other instanceof RemoveMe)) {
                int i4 = FlutterError + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            RemoveMe removeMe = (RemoveMe) other;
            if (Intrinsics.areEqual(this.id, removeMe.id)) {
                return Intrinsics.areEqual(this.item, removeMe.item);
            }
            int i6 = FlutterError + 101;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }

        public final RemoveMe copy(String id, ItemToRemove item) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(id, "");
            Intrinsics.checkNotNullParameter(item, "");
            RemoveMe removeMe = new RemoveMe(id, item);
            int i2 = ColorUtils + 65;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            return removeMe;
        }

        public final ItemToRemove component2() {
            ItemToRemove itemToRemove;
            int i = 2 % 2;
            int i2 = FlutterError;
            int i3 = i2 + 83;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                itemToRemove = this.item;
                int i4 = 4 / 0;
            } else {
                itemToRemove = this.item;
            }
            int i5 = i2 + 39;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return itemToRemove;
        }

        public final String component1() {
            int i = 2 % 2;
            int i2 = ColorUtils;
            int i3 = i2 + 109;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            String str = this.id;
            int i4 = i2 + 41;
            FlutterError = i4 % 128;
            if (i4 % 2 == 0) {
                return str;
            }
            throw null;
        }

        public static /* synthetic */ RemoveMe copy$default(RemoveMe removeMe, String str, ItemToRemove itemToRemove, int i, Object obj) {
            int i2 = 2 % 2;
            int i3 = FlutterError;
            int i4 = i3 + 59;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
                int i5 = i3 + 47;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    String str2 = removeMe.id;
                    throw null;
                }
                str = removeMe.id;
            }
            if ((i & 2) != 0) {
                itemToRemove = removeMe.item;
            }
            return removeMe.copy(str, itemToRemove);
        }
    }

    public /* synthetic */ WidgetNotifyState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
